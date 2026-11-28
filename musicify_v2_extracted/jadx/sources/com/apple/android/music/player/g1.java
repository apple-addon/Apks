package com.apple.android.music.player;

import Rb.C1878g;
import W.C2655n;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.renderscript.Toolkit;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p202ja.C5143u0;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f46926a = new g1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EditorialVideo.Flavor[] f46927b = {EditorialVideo.Flavor.DETAIL_TALL, EditorialVideo.Flavor.DETAIL_SQUARE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f46928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Paint f46929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Canvas f46930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Matrix f46931f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46932a;

        static {
            int[] iArr = new int[EditorialVideo.Flavor.values().length];
            try {
                iArr[EditorialVideo.Flavor.DETAIL_TALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditorialVideo.Flavor.DETAIL_SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46932a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f46933a = {0, 0, -1};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f46934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ TextureView f46935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Bitmap f46936d;

        public b(View view, TextureView textureView, Bitmap bitmap) {
            this.f46934b = view;
            this.f46935c = textureView;
            this.f46936d = bitmap;
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            View view = this.f46934b;
            float y10 = view.getY();
            TextureView textureView = this.f46935c;
            float y11 = (textureView.getY() + textureView.getHeight()) - y10;
            float f10 = 0.5f * y11;
            float fPow = ((((float) Math.pow(view.getWidth(), 2)) / 8) / f10) + (f10 / 2.0f);
            float f11 = (y11 - f10) + fPow;
            float[] fArr = {0.0f, fPow / f11, 1.0f};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Shader.TileMode tileMode2 = Shader.TileMode.MIRROR;
            Bitmap bitmap = this.f46936d;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode2);
            if (Build.VERSION.SDK_INT >= 33) {
                bitmapShader.setFilterMode(2);
            }
            Matrix matrix = g1.f46931f;
            matrix.reset();
            float f12 = i10;
            float f13 = i11;
            matrix.setScale((1.25f * f12) / bitmap.getWidth(), f13 / bitmap.getHeight());
            matrix.postTranslate(((-0.25f) * f12) / 2, -y11);
            bitmapShader.setLocalMatrix(matrix);
            return new ComposeShader(new RadialGradient(f12 / 2.0f, (f13 - f10) + fPow, f11, this.f46933a, fArr, tileMode), bitmapShader, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f46937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f46938b = {0.0f, 0.7f, 0.9f, 1.0f};

        public c(int i10) {
            this.f46937a = new int[]{0, p272n2.a.i(i10, p347qi.a.b(204.0f)), p272n2.a.i(i10, p347qi.a.b(242.25f)), i10};
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            return new LinearGradient(0.0f, 0.0f, 0.0f, i11 * 0.4f, this.f46937a, this.f46938b, Shader.TileMode.CLAMP);
        }
    }

    static {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.4f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        f46928c = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setStyle(Paint.Style.FILL);
        f46929d = paint2;
        f46930e = new Canvas();
        f46931f = new Matrix();
    }

    public static final void a(TextureView textureView, View view, View view2, Bitmap bitmap) {
        Bitmap bitmap2;
        if (textureView == null || view == null) {
            return;
        }
        System.currentTimeMillis();
        if (bitmap != null) {
            Toolkit toolkit = Toolkit.f55374a;
            bitmap2 = Toolkit.b(bitmap, Math.max(((int) Math.ceil((textureView.getWidth() / 8.0f) / 10)) * 10, 2), Math.max(p347qi.a.b(textureView.getHeight() / 16.0f), 2));
        } else {
            bitmap2 = textureView.getBitmap(Math.max(((int) Math.ceil((textureView.getWidth() / 8.0f) / 10)) * 10, 2), Math.max(p347qi.a.b(textureView.getHeight() / 16.0f), 2));
        }
        if (bitmap2 != null) {
            int iMax = (int) Math.max(bitmap2.getHeight() / 8.0f, 2.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, bitmap2.getWidth(), iMax, Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.l.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = f46930e;
            canvas.setBitmap(bitmapCreateBitmap);
            canvas.drawBitmap(bitmap2, new Rect(0, bitmap2.getHeight() - iMax, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), f46928c);
            canvas.setBitmap(null);
            Bitmap bitmapA = Toolkit.a(Toolkit.f55374a, bitmapCreateBitmap, 25);
            canvas.setBitmap(bitmapA);
            int[] iArr = {textureView.getContext().getColor(R.color.player_motion_color_overlay_black_scrim), textureView.getContext().getColor(R.color.player_motion_color_overlay_white_scrim)};
            for (int i10 = 0; i10 < 2; i10++) {
                int i11 = iArr[i10];
                Paint paint = f46929d;
                paint.setColor(i11);
                canvas.drawPaint(paint);
            }
            canvas.setBitmap(null);
            b bVar = new b(view, textureView, bitmapA);
            PaintDrawable paintDrawable = new PaintDrawable();
            Paint paint2 = paintDrawable.getPaint();
            paint2.setAntiAlias(true);
            paint2.setDither(true);
            paint2.setFilterBitmap(true);
            paintDrawable.setShape(new RectShape());
            paintDrawable.setShaderFactory(bVar);
            view.setBackground(paintDrawable);
            float f10 = 2;
            float f11 = f10 * f10;
            Bitmap bitmapB = Toolkit.b(bitmapA, 2, 2);
            int iRed = 0;
            int iGreen = 0;
            int iBlue = 0;
            for (int i12 = 0; i12 < 2; i12++) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int pixel = bitmapB.getPixel(i12, i13);
                    iRed += Color.red(pixel);
                    iGreen += Color.green(pixel);
                    iBlue += Color.blue(pixel);
                }
            }
            c cVar = new c(Color.rgb(p347qi.a.b(iRed / f11), p347qi.a.b(iGreen / f11), p347qi.a.b(iBlue / f11)));
            if (view2 != null) {
                PaintDrawable paintDrawable2 = new PaintDrawable();
                Paint paint3 = paintDrawable2.getPaint();
                paint3.setAntiAlias(true);
                paint3.setDither(true);
                paintDrawable2.setShape(new RectShape());
                paintDrawable2.setShaderFactory(cVar);
                view2.setBackground(paintDrawable2);
            }
        }
    }

    public static final void b(TextureView textureView) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView != null ? textureView.getSurfaceTextureListener() : null;
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        if (dVar != null) {
            dVar.e();
            textureView.setSurfaceTextureListener(null);
        }
    }

    public static final String c(PlaybackItem playbackItem, float f10, EditorialVideo.Flavor flavor) {
        Artwork previewFrame;
        kotlin.jvm.internal.l.g(flavor, "flavor");
        int i10 = a.f46932a[flavor.ordinal()];
        boolean z10 = false;
        if (i10 == 1 ? !(0.4f > f10 || f10 > 0.75f) : i10 == 2) {
            z10 = true;
        }
        if ((playbackItem instanceof Song) && z10) {
            Map<String, Object> editorialVideos = ((Song) playbackItem).getEditorialVideos();
            Object obj = editorialVideos != null ? editorialVideos.get(flavor.getTitle()) : null;
            EditorialVideo editorialVideo = obj instanceof EditorialVideo ? (EditorialVideo) obj : null;
            if (editorialVideo != null && (previewFrame = editorialVideo.getPreviewFrame()) != null) {
                return previewFrame.getUrl();
            }
        }
        return null;
    }

    public static final String d(PlaybackItem playbackItem, float f10, EditorialVideo.Flavor... flavors) {
        kotlin.jvm.internal.l.g(flavors, "flavors");
        Song song = playbackItem instanceof Song ? (Song) playbackItem : null;
        if (song != null) {
            return e(song, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavors, flavors.length));
        }
        return null;
    }

    public static final String e(Song song, float f10, EditorialVideo.Flavor... flavors) {
        String video;
        kotlin.jvm.internal.l.g(song, "song");
        kotlin.jvm.internal.l.g(flavors, "flavors");
        int length = flavors.length;
        int i10 = 0;
        while (true) {
            video = null;
            if (i10 >= length) {
                break;
            }
            EditorialVideo.Flavor flavor = flavors[i10];
            int i11 = a.f46932a[flavor.ordinal()];
            if (i11 == 1 ? !(0.4f > f10 || f10 > 0.75f) : i11 == 2) {
                Map<String, Object> editorialVideos = song.getEditorialVideos();
                Object obj = editorialVideos != null ? editorialVideos.get(flavor.getTitle()) : null;
                EditorialVideo editorialVideo = obj instanceof EditorialVideo ? (EditorialVideo) obj : null;
                if (editorialVideo != null) {
                    video = editorialVideo.getVideo();
                }
            }
            if (video != null) {
                break;
            }
            i10++;
        }
        return video;
    }

    public static final boolean f(PlaybackItem playbackItem, float f10, PlaybackItem playbackItem2) {
        if (playbackItem2 == null) {
            return true;
        }
        if (!(playbackItem instanceof Song) || !(playbackItem2 instanceof Song)) {
            return false;
        }
        EditorialVideo.Flavor[] flavorArr = f46927b;
        String strE = e((Song) playbackItem, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length));
        return (((strE == null || strE.length() == 0) && C5143u0.c()) || kotlin.jvm.internal.l.c(strE, e((Song) playbackItem2, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)))) ? false : true;
    }

    public static final boolean g(TextureView textureView, String str, String str2) {
        if (str2 != null && str.equals(str2)) {
            return false;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView != null ? textureView.getSurfaceTextureListener() : null;
        if (!(surfaceTextureListener instanceof Y7.d)) {
            Objects.toString(surfaceTextureListener);
            return true;
        }
        Y7.d dVar = (Y7.d) surfaceTextureListener;
        if (str.equals(dVar.f26792a)) {
            return false;
        }
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            dVar.onSurfaceTextureDestroyed(surfaceTexture);
        }
        b(textureView);
        return true;
    }

    public static final void h(String str, TextureView textureView, Y7.a motionMgrRegistry, String str2, Size size, p308oi.a aVar, C1878g c1878g) {
        kotlin.jvm.internal.l.g(motionMgrRegistry, "motionMgrRegistry");
        if (textureView != null) {
            Y7.d dVar = new Y7.d(str, motionMgrRegistry, null, str2, aVar, c1878g);
            C2655n c2655n = new C2655n(dVar, 8);
            if (size != null) {
                dVar.f(size.getWidth(), size.getHeight());
                if (size.getWidth() == 0 || size.getHeight() == 0) {
                    size.getWidth();
                    size.getHeight();
                }
            } else if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                c2655n.invoke(textureView);
            } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
                textureView.addOnLayoutChangeListener(new h1(c2655n));
            } else {
                c2655n.invoke(textureView);
            }
            textureView.setSurfaceTextureListener(dVar);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                dVar.d(surfaceTexture);
            }
        }
    }

    public static final void i(String str, InterfaceC6171w0 interfaceC6171w0, PlayerTransitionImageView playerTransitionImageView, PlaybackItem playbackItem, boolean z10, com.apple.android.music.player.fragment.I0 i10) {
        if (playerTransitionImageView == null) {
            return;
        }
        Context context = playerTransitionImageView.getContext();
        playerTransitionImageView.setImageDrawable(null);
        int iB = (playbackItem == null || interfaceC6171w0 == null) ? 0 : interfaceC6171w0.b(playbackItem);
        if (com.apple.android.music.common.G.d(playbackItem)) {
            playerTransitionImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            playerTransitionImageView.setImageDrawable(context.getDrawable(iB));
            return;
        }
        if (str == null || str.length() == 0) {
            if (playbackItem == null || playbackItem.isInLibrary() || iB == 0) {
                return;
            }
            playerTransitionImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            playerTransitionImageView.setImageDrawable(context.getDrawable(iB));
            return;
        }
        if (z10 && playbackItem != null) {
            long collectionPersistentId = playbackItem.getCollectionPersistentId();
            if (p179i7.a.i(collectionPersistentId)) {
                str = p179i7.a.f(collectionPersistentId);
            }
        }
        f46926a.getClass();
        p015ad.h hVar = new p015ad.h();
        hVar.B(playerTransitionImageView.getContext().getTheme());
        if (iB != 0) {
            hVar.j(playerTransitionImageView.getContext().getTheme().getDrawable(iB));
        }
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (!mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.a.a())) {
            p144gc.d dVarD = p144gc.d.d();
            Context context2 = playerTransitionImageView.getContext();
            dVarD.getClass();
            if (p144gc.d.e(context2)) {
                File file = p179i7.a.f59678a;
                if (str != null && str.contains("https:")) {
                    hVar.o();
                }
            }
        }
        if (p179i7.a.k(str)) {
            playerTransitionImageView.h(hVar, null, str);
            return;
        }
        int dimensionPixelSize = playerTransitionImageView.getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
        float width = playerTransitionImageView.getWidth() / playerTransitionImageView.getHeight();
        int iB2 = (Math.abs(width) > Float.MAX_VALUE || width <= 0.0f) ? dimensionPixelSize : p347qi.a.b(dimensionPixelSize * width);
        String strB = p179i7.e.b(str, true);
        p199j7.a aVar = p199j7.a.BOUNDED_BOX;
        String strK = p179i7.e.k(strB, aVar, iB2, dimensionPixelSize);
        V8.e eVar = new V8.e();
        eVar.f23519a = strK;
        eVar.f23520b = strB;
        eVar.f23521c = aVar;
        com.bumptech.glide.k<Bitmap> kVarJ = com.bumptech.glide.c.e(playerTransitionImageView).j();
        Ic.b bVar = Ic.b.PREFER_ARGB_8888;
        kVarJ.k(bVar);
        kVarJ.S(eVar);
        kVarJ.a(hVar);
        if (i10 != null) {
            kVarJ.Q(i10);
        }
        if (p179i7.e.e(str) && playerTransitionImageView.getWidth() > 0 && playerTransitionImageView.getHeight() > 0) {
            str = p179i7.e.k(str, aVar, playerTransitionImageView.getWidth(), playerTransitionImageView.getHeight());
        }
        com.bumptech.glide.k<Bitmap> kVarJ2 = com.bumptech.glide.c.e(playerTransitionImageView).j();
        kVarJ2.k(bVar);
        kVarJ2.V(kVarJ);
        kVarJ2.T(str);
        kVarJ2.a(hVar);
        if (i10 != null) {
            kVarJ2.Q(i10);
        }
        kVarJ2.P(playerTransitionImageView.getImageViewTarget(), null, kVarJ2, p103ed.e.f57228a);
    }
}
