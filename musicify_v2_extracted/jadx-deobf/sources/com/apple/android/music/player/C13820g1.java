package com.apple.android.music.player;

import ad.C8488h;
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
import com.apple.android.music.common.C11502G;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.fragment.C13676I0;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.google.android.renderscript.Toolkit;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p183Ic.EnumC2357b;
import p368Rb.C5061g;
import p446V8.C7055e;
import p457W.C7340n;
import p505Y7.InterfaceC7942a;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p622ed.C18272e;
import p658gc.C18715d;
import p689i7.C19116a;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p712ja.C19465u0;
import p771n2.C20727a;
import p803oi.InterfaceC21222a;
import p829q8.InterfaceC22696w0;
import p837qi.C22829a;

/* JADX INFO: renamed from: com.apple.android.music.player.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13820g1 {

    /* JADX INFO: renamed from: a */
    public static final C13820g1 f48200a = new C13820g1();

    /* JADX INFO: renamed from: b */
    public static final EditorialVideo.Flavor[] f48201b = {EditorialVideo.Flavor.DETAIL_TALL, EditorialVideo.Flavor.DETAIL_SQUARE};

    /* JADX INFO: renamed from: c */
    public static final Paint f48202c;

    /* JADX INFO: renamed from: d */
    public static final Paint f48203d;

    /* JADX INFO: renamed from: e */
    public static final Canvas f48204e;

    /* JADX INFO: renamed from: f */
    public static final Matrix f48205f;

    /* JADX INFO: renamed from: com.apple.android.music.player.g1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48206a;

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
            f48206a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.g1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a */
        public final int[] f48207a = {0, 0, -1};

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f48208b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ TextureView f48209c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Bitmap f48210d;

        public b(View view, TextureView textureView, Bitmap bitmap) {
            this.f48208b = view;
            this.f48209c = textureView;
            this.f48210d = bitmap;
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            View view = this.f48208b;
            float y10 = view.getY();
            TextureView textureView = this.f48209c;
            float y11 = (textureView.getY() + textureView.getHeight()) - y10;
            float f10 = 0.5f * y11;
            float fPow = ((((float) Math.pow(view.getWidth(), 2)) / 8) / f10) + (f10 / 2.0f);
            float f11 = (y11 - f10) + fPow;
            float[] fArr = {0.0f, fPow / f11, 1.0f};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            Shader.TileMode tileMode2 = Shader.TileMode.MIRROR;
            Bitmap bitmap = this.f48210d;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode2);
            if (Build.VERSION.SDK_INT >= 33) {
                bitmapShader.setFilterMode(2);
            }
            Matrix matrix = C13820g1.f48205f;
            matrix.reset();
            float f12 = i10;
            float f13 = i11;
            matrix.setScale((1.25f * f12) / bitmap.getWidth(), f13 / bitmap.getHeight());
            matrix.postTranslate(((-0.25f) * f12) / 2, -y11);
            bitmapShader.setLocalMatrix(matrix);
            return new ComposeShader(new RadialGradient(f12 / 2.0f, (f13 - f10) + fPow, f11, this.f48207a, fArr, tileMode), bitmapShader, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.g1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a */
        public final int[] f48211a;

        /* JADX INFO: renamed from: b */
        public final float[] f48212b = {0.0f, 0.7f, 0.9f, 1.0f};

        public c(int i10) {
            this.f48211a = new int[]{0, C20727a.m27293i(i10, C22829a.m29134b(204.0f)), C20727a.m27293i(i10, C22829a.m29134b(242.25f)), i10};
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            return new LinearGradient(0.0f, 0.0f, 0.0f, i11 * 0.4f, this.f48211a, this.f48212b, Shader.TileMode.CLAMP);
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
        f48202c = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setStyle(Paint.Style.FILL);
        f48203d = paint2;
        f48204e = new Canvas();
        f48205f = new Matrix();
    }

    /* JADX INFO: renamed from: a */
    public static final void m17452a(TextureView textureView, View view, View view2, Bitmap bitmap) {
        Bitmap bitmap2;
        if (textureView == null || view == null) {
            return;
        }
        System.currentTimeMillis();
        if (bitmap != null) {
            Toolkit toolkit = Toolkit.f56847a;
            bitmap2 = Toolkit.m22597b(bitmap, Math.max(((int) Math.ceil((textureView.getWidth() / 8.0f) / 10)) * 10, 2), Math.max(C22829a.m29134b(textureView.getHeight() / 16.0f), 2));
        } else {
            bitmap2 = textureView.getBitmap(Math.max(((int) Math.ceil((textureView.getWidth() / 8.0f) / 10)) * 10, 2), Math.max(C22829a.m29134b(textureView.getHeight() / 16.0f), 2));
        }
        if (bitmap2 != null) {
            int iMax = (int) Math.max(bitmap2.getHeight() / 8.0f, 2.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, bitmap2.getWidth(), iMax, Bitmap.Config.ARGB_8888);
            C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = f48204e;
            canvas.setBitmap(bitmapCreateBitmap);
            canvas.drawBitmap(bitmap2, new Rect(0, bitmap2.getHeight() - iMax, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), f48202c);
            canvas.setBitmap(null);
            Bitmap bitmapM22596a = Toolkit.m22596a(Toolkit.f56847a, bitmapCreateBitmap, 25);
            canvas.setBitmap(bitmapM22596a);
            int[] iArr = {textureView.getContext().getColor(R.color.player_motion_color_overlay_black_scrim), textureView.getContext().getColor(R.color.player_motion_color_overlay_white_scrim)};
            for (int i10 = 0; i10 < 2; i10++) {
                int i11 = iArr[i10];
                Paint paint = f48203d;
                paint.setColor(i11);
                canvas.drawPaint(paint);
            }
            canvas.setBitmap(null);
            b bVar = new b(view, textureView, bitmapM22596a);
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
            Bitmap bitmapM22597b = Toolkit.m22597b(bitmapM22596a, 2, 2);
            int iRed = 0;
            int iGreen = 0;
            int iBlue = 0;
            for (int i12 = 0; i12 < 2; i12++) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int pixel = bitmapM22597b.getPixel(i12, i13);
                    iRed += Color.red(pixel);
                    iGreen += Color.green(pixel);
                    iBlue += Color.blue(pixel);
                }
            }
            c cVar = new c(Color.rgb(C22829a.m29134b(iRed / f11), C22829a.m29134b(iGreen / f11), C22829a.m29134b(iBlue / f11)));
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

    /* JADX INFO: renamed from: b */
    public static final void m17453b(TextureView textureView) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView != null ? textureView.getSurfaceTextureListener() : null;
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        if (textureViewSurfaceTextureListenerC7945d != null) {
            textureViewSurfaceTextureListenerC7945d.m10406e();
            textureView.setSurfaceTextureListener(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m17454c(PlaybackItem playbackItem, float f10, EditorialVideo.Flavor flavor) {
        Artwork previewFrame;
        C19981l.m26525g(flavor, "flavor");
        int i10 = a.f48206a[flavor.ordinal()];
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

    /* JADX INFO: renamed from: d */
    public static final String m17455d(PlaybackItem playbackItem, float f10, EditorialVideo.Flavor... flavors) {
        C19981l.m26525g(flavors, "flavors");
        Song song = playbackItem instanceof Song ? (Song) playbackItem : null;
        if (song != null) {
            return m17456e(song, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavors, flavors.length));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final String m17456e(Song song, float f10, EditorialVideo.Flavor... flavors) {
        String video;
        C19981l.m26525g(song, "song");
        C19981l.m26525g(flavors, "flavors");
        int length = flavors.length;
        int i10 = 0;
        while (true) {
            video = null;
            if (i10 >= length) {
                break;
            }
            EditorialVideo.Flavor flavor = flavors[i10];
            int i11 = a.f48206a[flavor.ordinal()];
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

    /* JADX INFO: renamed from: f */
    public static final boolean m17457f(PlaybackItem playbackItem, float f10, PlaybackItem playbackItem2) {
        if (playbackItem2 == null) {
            return true;
        }
        if (!(playbackItem instanceof Song) || !(playbackItem2 instanceof Song)) {
            return false;
        }
        EditorialVideo.Flavor[] flavorArr = f48201b;
        String strM17456e = m17456e((Song) playbackItem, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length));
        return (((strM17456e == null || strM17456e.length() == 0) && C19465u0.m25821c()) || C19981l.m26521c(strM17456e, m17456e((Song) playbackItem2, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)))) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m17458g(TextureView textureView, String str, String str2) {
        if (str2 != null && str.equals(str2)) {
            return false;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView != null ? textureView.getSurfaceTextureListener() : null;
        if (!(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
            Objects.toString(surfaceTextureListener);
            return true;
        }
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
        if (str.equals(textureViewSurfaceTextureListenerC7945d.f27156a)) {
            return false;
        }
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            textureViewSurfaceTextureListenerC7945d.onSurfaceTextureDestroyed(surfaceTexture);
        }
        m17453b(textureView);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final void m17459h(String str, TextureView textureView, InterfaceC7942a motionMgrRegistry, String str2, Size size, InterfaceC21222a interfaceC21222a, C5061g c5061g) {
        C19981l.m26525g(motionMgrRegistry, "motionMgrRegistry");
        if (textureView != null) {
            TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = new TextureViewSurfaceTextureListenerC7945d(str, motionMgrRegistry, null, str2, interfaceC21222a, c5061g);
            C7340n c7340n = new C7340n(textureViewSurfaceTextureListenerC7945d, 8);
            if (size != null) {
                textureViewSurfaceTextureListenerC7945d.m10407f(size.getWidth(), size.getHeight());
                if (size.getWidth() == 0 || size.getHeight() == 0) {
                    size.getWidth();
                    size.getHeight();
                }
            } else if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                c7340n.invoke(textureView);
            } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
                textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13823h1(c7340n));
            } else {
                c7340n.invoke(textureView);
            }
            textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                textureViewSurfaceTextureListenerC7945d.m10405d(surfaceTexture);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m17460i(String str, InterfaceC22696w0 interfaceC22696w0, PlayerTransitionImageView playerTransitionImageView, PlaybackItem playbackItem, boolean z10, C13676I0 c13676i0) {
        if (playerTransitionImageView == null) {
            return;
        }
        Context context = playerTransitionImageView.getContext();
        playerTransitionImageView.setImageDrawable(null);
        int iMo16509b = (playbackItem == null || interfaceC22696w0 == null) ? 0 : interfaceC22696w0.mo16509b(playbackItem);
        if (C11502G.m15778d(playbackItem)) {
            playerTransitionImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            playerTransitionImageView.setImageDrawable(context.getDrawable(iMo16509b));
            return;
        }
        if (str == null || str.length() == 0) {
            if (playbackItem == null || playbackItem.isInLibrary() || iMo16509b == 0) {
                return;
            }
            playerTransitionImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            playerTransitionImageView.setImageDrawable(context.getDrawable(iMo16509b));
            return;
        }
        if (z10 && playbackItem != null) {
            long collectionPersistentId = playbackItem.getCollectionPersistentId();
            if (C19116a.m25331i(collectionPersistentId)) {
                str = C19116a.m25328f(collectionPersistentId);
            }
        }
        f48200a.getClass();
        C8488h c8488h = new C8488h();
        c8488h.mo9557B(playerTransitionImageView.getContext().getTheme());
        if (iMo16509b != 0) {
            c8488h.mo9570j(playerTransitionImageView.getContext().getTheme().getDrawable(iMo16509b));
        }
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (!mediaPlaybackPreferences.getUseCellularData(AppleMusicApplication.C10541a.m15193a())) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context2 = playerTransitionImageView.getContext();
            c18715dM24829d.getClass();
            if (C18715d.m24830e(context2)) {
                File file = C19116a.f61246a;
                if (str != null && str.contains("https:")) {
                    c8488h.mo9572o();
                }
            }
        }
        if (C19116a.m25333k(str)) {
            playerTransitionImageView.mo15760h(c8488h, null, str);
            return;
        }
        int dimensionPixelSize = playerTransitionImageView.getResources().getDimensionPixelSize(R.dimen.small_list_image_height);
        float width = playerTransitionImageView.getWidth() / playerTransitionImageView.getHeight();
        int iM29134b = (Math.abs(width) > Float.MAX_VALUE || width <= 0.0f) ? dimensionPixelSize : C22829a.m29134b(dimensionPixelSize * width);
        String strM25341b = C19120e.m25341b(str, true);
        EnumC19326a enumC19326a = EnumC19326a.BOUNDED_BOX;
        String strM25350k = C19120e.m25350k(strM25341b, enumC19326a, iM29134b, dimensionPixelSize);
        C7055e c7055e = new C7055e();
        c7055e.f23823a = strM25350k;
        c7055e.f23824b = strM25341b;
        c7055e.f23825c = enumC19326a;
        C16277k<Bitmap> c16277kMo9591j = ComponentCallbacks2C16267c.m20095e(playerTransitionImageView).mo9591j();
        EnumC2357b enumC2357b = EnumC2357b.PREFER_ARGB_8888;
        c16277kMo9591j.mo9589k(enumC2357b);
        c16277kMo9591j.mo9586S(c7055e);
        c16277kMo9591j.mo9562a(c8488h);
        if (c13676i0 != null) {
            c16277kMo9591j.mo9584Q(c13676i0);
        }
        if (C19120e.m25344e(str) && playerTransitionImageView.getWidth() > 0 && playerTransitionImageView.getHeight() > 0) {
            str = C19120e.m25350k(str, enumC19326a, playerTransitionImageView.getWidth(), playerTransitionImageView.getHeight());
        }
        C16277k<Bitmap> c16277kMo9591j2 = ComponentCallbacks2C16267c.m20095e(playerTransitionImageView).mo9591j();
        c16277kMo9591j2.mo9589k(enumC2357b);
        c16277kMo9591j2.mo9588V(c16277kMo9591j);
        c16277kMo9591j2.mo9587T(str);
        c16277kMo9591j2.mo9562a(c8488h);
        if (c13676i0 != null) {
            c16277kMo9591j2.mo9584Q(c13676i0);
        }
        c16277kMo9591j2.m20110P(playerTransitionImageView.getImageViewTarget(), null, c16277kMo9591j2, C18272e.f58745a);
    }
}
