package com.apple.android.music.common.views;

import ad.C8488h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import bd.AbstractC9948g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.CustomImageView;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p689i7.C19120e;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12126c0 extends C12081H {

    /* JADX INFO: renamed from: b */
    public final Set<AbstractC9948g<Bitmap>> f43772b;

    /* JADX INFO: renamed from: c */
    public Bitmap f43773c;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC9948g<Bitmap> {

        /* JADX INFO: renamed from: b */
        public final int f43774b;

        /* JADX INFO: renamed from: c */
        public final int f43775c;

        /* JADX INFO: renamed from: d */
        public final Canvas f43776d;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC26165a implements Runnable {
            public RunnableC26165a() {
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
            @Override // java.lang.Runnable
            public final void run() {
                C12126c0.this.f43539a.mo15763c();
            }
        }

        public a(Canvas canvas, int i10, int i11) {
            this.f43776d = canvas;
            this.f43774b = i10;
            this.f43775c = i11;
        }

        /* JADX WARN: Type inference failed for: r6v9, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: d */
        public final void mo9651d(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            synchronized (C12126c0.this.f43772b) {
                try {
                    if (!C12126c0.this.f43772b.isEmpty()) {
                        int i10 = this.f43774b;
                        int i11 = this.f43775c;
                        this.f43776d.drawBitmap(bitmap, (i10 % 2) * i11, (i10 / 2) * i11, (Paint) null);
                        C12126c0.this.f43772b.remove(this);
                        if (C12126c0.this.f43772b.isEmpty()) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                C12126c0 c12126c0 = C12126c0.this;
                                c12126c0.f43539a.mo15764d(c12126c0.f43773c);
                            } else {
                                new Handler(Looper.getMainLooper()).post(new RunnableC12128d0(this));
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: g */
        public final void mo9652g(Drawable drawable) {
            this.f43776d.drawColor(0);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // bd.AbstractC9942a, bd.InterfaceC9950i
        /* JADX INFO: renamed from: i */
        public final void mo11001i(Drawable drawable) {
            synchronized (C12126c0.this.f43772b) {
                try {
                    if (!C12126c0.this.f43772b.isEmpty()) {
                        C12126c0.this.f43772b.remove(this);
                        if (C12126c0.this.f43772b.isEmpty()) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                C12126c0.this.f43539a.mo15763c();
                            } else {
                                new Handler(Looper.getMainLooper()).post(new RunnableC26165a());
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C12126c0(CustomImageView customImageView) {
        super(customImageView);
        this.f43772b = Collections.synchronizedSet(new HashSet());
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
    @Override // com.apple.android.music.common.views.C12081H, com.apple.android.music.common.views.InterfaceC12132f0
    /* JADX INFO: renamed from: b */
    public final void mo16151b(ImageView imageView, int i10, int i11, String... strArr) {
        m16194e();
        if (i10 <= 0 || i11 <= 0 || strArr == null) {
            this.f43539a.mo15763c();
            return;
        }
        int iMin = Math.min(strArr.length, 4);
        String[] strArr2 = new String[iMin];
        int i12 = 0;
        for (int i13 = 0; i13 < iMin; i13++) {
            String str = strArr[i13];
            if (str != null && !str.isEmpty()) {
                int i14 = 0;
                while (true) {
                    if (i14 >= i12) {
                        strArr2[i12] = str;
                        i12++;
                        break;
                    } else if (strArr2[i14].equals(str)) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
        }
        synchronized (this.f43772b) {
            m16195f(imageView, i10, i11, strArr2, i12);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m16194e() {
        synchronized (this.f43772b) {
            try {
                for (AbstractC9948g<Bitmap> abstractC9948g : this.f43772b) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    ComponentCallbacks2C16267c.m20092b(contextM15193a).m10258c(contextM15193a).m20112n(abstractC9948g);
                }
                this.f43772b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f43773c != null) {
            this.f43773c = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m16195f(ImageView imageView, int i10, int i11, String[] strArr, int i12) {
        Set<AbstractC9948g<Bitmap>> set;
        if (this.f43773c == null && i10 > 0 && i11 > 0) {
            this.f43773c = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        }
        int i13 = i10 / 2;
        Canvas canvas = new Canvas(this.f43773c);
        C8488h c8488hMo9564c = new C8488h().mo9576t(i13, i13).mo9564c();
        int i14 = 0;
        int i15 = 0;
        int i16 = 4;
        while (true) {
            set = this.f43772b;
            if (i15 >= i12) {
                break;
            }
            if (strArr[i15] != null) {
                a aVar = new a(canvas, i15, i13);
                set.add(aVar);
                C19120e.c cVar = new C19120e.c(strArr[i15], i13, i13, aVar);
                cVar.f61274g = imageView;
                cVar.f61271d = c8488hMo9564c;
                C19120e.m25345f(cVar);
                i16--;
            }
            i15++;
        }
        for (int i17 = 3; i17 >= 4 - i16; i17--) {
            if (strArr[i14] != null) {
                a aVar2 = new a(canvas, i17, i13);
                set.add(aVar2);
                C19120e.c cVar2 = new C19120e.c(strArr[i17], i13, i13, aVar2);
                cVar2.f61274g = imageView;
                cVar2.f61271d = c8488hMo9564c;
                C19120e.m25345f(cVar2);
                if (i14 < i12 - 1) {
                    i14++;
                }
            }
        }
    }
}
