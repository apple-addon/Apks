package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Debug;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.utils.f1;
import com.google.android.renderscript.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class o0 extends p0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f42621h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f42623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CollectionItemView f42624g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Dh.g<Boolean, com.apple.android.mediaservices.utils.b<File>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f42625a;

        public a(Context context) {
            this.f42625a = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.io.FileOutputStream] */
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.mediaservices.utils.b<File> mo3apply(Boolean bool) throws Throwable {
            int iRound;
            FileOutputStream fileOutputStream;
            int i10 = o0.f42621h;
            o0 o0Var = o0.this;
            boolean z10 = o0Var.f42622e;
            ?? r10 = 0;
            if (!bool.booleanValue()) {
                return new com.apple.android.mediaservices.utils.b<>(null);
            }
            Context context = this.f42625a;
            int i11 = f1.f51264a;
            int i12 = context.getResources().getDisplayMetrics().widthPixels;
            CollectionItemView collectionItemView = o0Var.f42624g;
            if (collectionItemView == null || !"instagram".equals(collectionItemView.getId())) {
                iRound = context.getResources().getDisplayMetrics().heightPixels;
            } else if (i12 > 720) {
                iRound = Math.round((i12 * 18) / 9.0f);
                int i13 = context.getResources().getDisplayMetrics().heightPixels;
                if (iRound > i13) {
                    iRound = Math.min(i13, Math.round((i12 * 16) / 9.0f));
                }
            } else {
                iRound = 1280;
                i12 = 720;
            }
            int i14 = i12;
            int i15 = iRound;
            if (o0Var.f42622e) {
                return new com.apple.android.mediaservices.utils.b<>(null);
            }
            Bitmap inputBitmap = o0Var.f42623f;
            float f10 = LyricsBackgroundLayerView.f46044b0;
            ArrayList arrayList = new ArrayList();
            float f11 = 1000.0f / 24;
            int iRound2 = Math.round(context.getResources().getDimension(R.dimen.player_thumbnail_height) / 2.0f);
            Toolkit toolkit = Toolkit.f55374a;
            kotlin.jvm.internal.l.g(inputBitmap, "inputBitmap");
            Bitmap bitmapB = Toolkit.b(inputBitmap, iRound2, iRound2);
            bitmapB.getWidth();
            bitmapB.getHeight();
            long jRound = 0;
            while (jRound < 1) {
                arrayList.add(LyricsBackgroundLayerView.b(bitmapB, i14, i15, jRound, context));
                jRound += (long) Math.round(f11);
                long nativeHeapSize = Debug.getNativeHeapSize();
                if (((nativeHeapSize - Debug.getNativeHeapFreeSize()) * 100) / nativeHeapSize > 99.0f) {
                    break;
                }
            }
            int i16 = o0.f42621h;
            int i17 = f1.g().densityDpi;
            if (arrayList.isEmpty()) {
                return new com.apple.android.mediaservices.utils.b<>(null);
            }
            File file = new File(context.getExternalFilesDir(null).getAbsolutePath() + "/" + o0Var.getBitmapName());
            file.getAbsolutePath();
            try {
                if (o0Var.f42622e) {
                    return new com.apple.android.mediaservices.utils.b<>(null);
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        ((Bitmap) arrayList.get(0)).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        com.apple.android.mediaservices.utils.b<File> bVar = new com.apple.android.mediaservices.utils.b<>(file);
                        fileOutputStream.close();
                        return bVar;
                    } catch (FileNotFoundException unused) {
                        com.apple.android.mediaservices.utils.b<File> bVar2 = new com.apple.android.mediaservices.utils.b<>(null);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return bVar2;
                    }
                } catch (FileNotFoundException unused2) {
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r10 != 0) {
                        r10.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r10 = o0Var;
            }
        }
    }

    public o0(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.views.p0, com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(Bitmap bitmap) {
        this.f42623f = bitmap;
        super.d(bitmap);
    }

    @Override // com.apple.android.music.common.views.p0
    public String getBitmapName() {
        return "stickerBackground.png";
    }

    @Override // com.apple.android.music.common.views.p0
    public int getLayoutRes() {
        return R.layout.instagram_background;
    }

    public void setSharePlatform(CollectionItemView collectionItemView) {
        this.f42624g = collectionItemView;
    }
}
