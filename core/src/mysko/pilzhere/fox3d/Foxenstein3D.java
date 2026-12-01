package mysko.pilzhere.fox3d;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;

import mysko.pilzhere.fox3d.assets.managers.AssetsManager;
import mysko.pilzhere.fox3d.constants.Constants;
import mysko.pilzhere.fox3d.filters.OverlapFilterManager;
import mysko.pilzhere.fox3d.input.GameInputProcessor;
import mysko.pilzhere.fox3d.maps.MapBuilder;
import mysko.pilzhere.fox3d.models.ModelMaker;
import mysko.pilzhere.fox3d.rect.RectManager;
import mysko.pilzhere.fox3d.screens.MainMenuScreen;
import mysko.pilzhere.fox3d.utils.EntityManager;

public class Foxenstein3D extends Game {
    private SpriteBatch batch;
    private ModelBatch modelBatch;
    private FrameBuffer frameBuffer;

    private AssetsManager assetsManager;
    private EntityManager entityManager;
    private RectManager rectManager;
    private ModelMaker modelMaker;
    private OverlapFilterManager overlapFilterManager;
    private MapBuilder mapBuilder;
    private GameInputProcessor gameInput;

    public boolean gameIsPaused = false;

    private float timeSinceLaunch;
    private float currentAmbientVolume = 0.1f;
    private float currentSfxVolume = 0.25f;
    private float currentMusicVolume = 0.05f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        modelBatch = new ModelBatch();
        createNewMainFbo(Constants.FBO_WIDTH_ORIGINAL, Constants.FBO_HEIGHT_ORIGINAL);

        assetsManager = new AssetsManager();
        assetsManager.finishLoading();

        overlapFilterManager = new OverlapFilterManager();
        modelMaker = new ModelMaker(this);
        entityManager = new EntityManager();
        rectManager = new RectManager(this);
        mapBuilder = new MapBuilder(this);

        gameInput = new GameInputProcessor();
        Gdx.input.setInputProcessor(gameInput);
        setScreen(new MainMenuScreen(this));
    }

    public void createNewMainFbo(final int width, final int height) {
        if (frameBuffer != null) {
            frameBuffer.dispose();
        }
        frameBuffer = new FrameBuffer(Format.RGB888, width, height, true);
        frameBuffer.getColorBufferTexture().setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
    }

    @Override
    public void dispose() {
        // Game.dispose() safely disposes the active screen when one exists.
        super.dispose();
        if (batch != null) {
            batch.dispose();
        }
        if (modelBatch != null) {
            modelBatch.dispose();
        }
        if (frameBuffer != null) {
            frameBuffer.dispose();
        }
        if (assetsManager != null) {
            assetsManager.dispose();
        }
    }

    public float getAmbientVolume() {
        return currentAmbientVolume;
    }

    public AssetsManager getAssMan() {
        return assetsManager;
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public ModelMaker getCellBuilder() {
        return modelMaker;
    }

    public EntityManager getEntMan() {
        return entityManager;
    }

    public FrameBuffer getFbo() {
        return frameBuffer;
    }

    public GameInputProcessor getGameInput() {
        return gameInput;
    }

    public MapBuilder getMapBuilder() {
        return mapBuilder;
    }

    public ModelBatch getMdlBatch() {
        return modelBatch;
    }

    public float getMusicVolume() {
        return currentMusicVolume;
    }

    public OverlapFilterManager getOverlapFilterMan() {
        return overlapFilterManager;
    }

    public RectManager getRectMan() {
        return rectManager;
    }

    public float getSfxVolume() {
        return currentSfxVolume;
    }

    public float getTimeSinceLaunch() {
        return timeSinceLaunch;
    }

    @Override
    public void render() {
        final float delta = Gdx.graphics.getDeltaTime();
        timeSinceLaunch += delta;

        Gdx.gl.glClearColor(1, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (getScreen() != null) {
            getScreen().render(delta);
        }
        if (gameInput != null) {
            gameInput.resetScrolled();
        }
    }

    public void setAmbientVolume(final float currentAmbientVolume) {
        this.currentAmbientVolume = currentAmbientVolume;
    }

    public void setMusicVolume(final float newMusicVolume) {
        currentMusicVolume = newMusicVolume;
    }

    public void setSfxVolume(final float currentSfxVolume) {
        this.currentSfxVolume = currentSfxVolume;
    }
}
