package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Debug;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.utils.C15557f1;
import com.google.android.renderscript.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: com.apple.android.music.common.views.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12150o0 extends C12152p0 {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f43827h = 0;

    /* JADX INFO: renamed from: e */
    public boolean f43828e;

    /* JADX INFO: renamed from: f */
    public Bitmap f43829f;

    /* JADX INFO: renamed from: g */
    public CollectionItemView f43830g;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC0875g<Boolean, C10530b<File>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f43831a;

        public a(Context context) {
            this.f43831a = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.io.FileOutputStream] */
        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final C10530b<File> mo32311apply(Boolean bool) throws Throwable {
            int iRound;
            FileOutputStream fileOutputStream;
            int i10 = C12150o0.f43827h;
            C12150o0 c12150o0 = C12150o0.this;
            boolean z10 = c12150o0.f43828e;
            ?? r10 = 0;
            if (!bool.booleanValue()) {
                return new C10530b<>(null);
            }
            Context context = this.f43831a;
            int i11 = C15557f1.f52645a;
            int i12 = context.getResources().getDisplayMetrics().widthPixels;
            CollectionItemView collectionItemView = c12150o0.f43830g;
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
            if (c12150o0.f43828e) {
                return new C10530b<>(null);
            }
            Bitmap inputBitmap = c12150o0.f43829f;
            float f10 = LyricsBackgroundLayerView.f47310b0;
            ArrayList arrayList = new ArrayList();
            float f11 = 1000.0f / 24;
            int iRound2 = Math.round(context.getResources().getDimension(R.dimen.player_thumbnail_height) / 2.0f);
            Toolkit toolkit = Toolkit.f56847a;
            C19981l.m26525g(inputBitmap, "inputBitmap");
            Bitmap bitmapM22597b = Toolkit.m22597b(inputBitmap, iRound2, iRound2);
            bitmapM22597b.getWidth();
            bitmapM22597b.getHeight();
            long jRound = 0;
            while (jRound < 1) {
                arrayList.add(LyricsBackgroundLayerView.m17253b(bitmapM22597b, i14, i15, jRound, context));
                jRound += (long) Math.round(f11);
                long nativeHeapSize = Debug.getNativeHeapSize();
                if (((nativeHeapSize - Debug.getNativeHeapFreeSize()) * 100) / nativeHeapSize > 99.0f) {
                    break;
                }
            }
            int i16 = C12150o0.f43827h;
            int i17 = C15557f1.m19403g().densityDpi;
            if (arrayList.isEmpty()) {
                return new C10530b<>(null);
            }
            File file = new File(context.getExternalFilesDir(null).getAbsolutePath() + "/" + c12150o0.getBitmapName());
            file.getAbsolutePath();
            try {
                if (c12150o0.f43828e) {
                    return new C10530b<>(null);
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        ((Bitmap) arrayList.get(0)).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        C10530b<File> c10530b = new C10530b<>(file);
                        fileOutputStream.close();
                        return c10530b;
                    } catch (FileNotFoundException unused) {
                        C10530b<File> c10530b2 = new C10530b<>(null);
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return c10530b2;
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
                r10 = c12150o0;
            }
        }
    }

    public C12150o0(Context context) {
        super(context);
    }

    @Override // com.apple.android.music.common.views.C12152p0, com.apple.android.music.common.views.InterfaceC12132f0.a
    /* JADX INFO: renamed from: d */
    public final void mo15764d(Bitmap bitmap) {
        this.f43829f = bitmap;
        super.mo15764d(bitmap);
    }

    @Override // com.apple.android.music.common.views.C12152p0
    public String getBitmapName() {
        return "stickerBackground.png";
    }

    @Override // com.apple.android.music.common.views.C12152p0
    public int getLayoutRes() {
        return R.layout.instagram_background;
    }

    public void setSharePlatform(CollectionItemView collectionItemView) {
        this.f43830g = collectionItemView;
    }
}
