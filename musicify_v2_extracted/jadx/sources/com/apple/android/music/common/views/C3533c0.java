package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.CustomImageView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.apple.android.music.common.views.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3533c0 extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<p037bd.g<Bitmap>> f42566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f42567c;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends p037bd.g<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f42569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Canvas f42570d;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0511a implements Runnable {
            public RunnableC0511a() {
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
            @Override // java.lang.Runnable
            public final void run() {
                C3533c0.this.f42341a.c();
            }
        }

        public a(Canvas canvas, int i10, int i11) {
            this.f42570d = canvas;
            this.f42568b = i10;
            this.f42569c = i11;
        }

        /* JADX WARN: Type inference failed for: r6v9, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // p037bd.i
        public final void d(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            synchronized (C3533c0.this.f42566b) {
                try {
                    if (!C3533c0.this.f42566b.isEmpty()) {
                        int i10 = this.f42568b;
                        int i11 = this.f42569c;
                        this.f42570d.drawBitmap(bitmap, (i10 % 2) * i11, (i10 / 2) * i11, (Paint) null);
                        C3533c0.this.f42566b.remove(this);
                        if (C3533c0.this.f42566b.isEmpty()) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                C3533c0 c3533c0 = C3533c0.this;
                                c3533c0.f42341a.d(c3533c0.f42567c);
                            } else {
                                new Handler(Looper.getMainLooper()).post(new RunnableC3535d0(this));
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p037bd.a, p037bd.i
        public final void g(Drawable drawable) {
            this.f42570d.drawColor(0);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
        @Override // p037bd.a, p037bd.i
        public final void i(Drawable drawable) {
            synchronized (C3533c0.this.f42566b) {
                try {
                    if (!C3533c0.this.f42566b.isEmpty()) {
                        C3533c0.this.f42566b.remove(this);
                        if (C3533c0.this.f42566b.isEmpty()) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                C3533c0.this.f42341a.c();
                            } else {
                                new Handler(Looper.getMainLooper()).post(new RunnableC0511a());
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C3533c0(CustomImageView customImageView) {
        super(customImageView);
        this.f42566b = Collections.synchronizedSet(new HashSet());
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [android.view.View, com.apple.android.music.common.views.f0$a] */
    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void b(ImageView imageView, int i10, int i11, String... strArr) {
        e();
        if (i10 <= 0 || i11 <= 0 || strArr == null) {
            this.f42341a.c();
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
        synchronized (this.f42566b) {
            f(imageView, i10, i11, strArr2, i12);
        }
    }

    public final void e() {
        synchronized (this.f42566b) {
            try {
                for (p037bd.g<Bitmap> gVar : this.f42566b) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Context contextA = AppleMusicApplication.a.a();
                    com.bumptech.glide.c.b(contextA).c(contextA).n(gVar);
                }
                this.f42566b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f42567c != null) {
            this.f42567c = null;
        }
    }

    public final void f(ImageView imageView, int i10, int i11, String[] strArr, int i12) {
        Set<p037bd.g<Bitmap>> set;
        if (this.f42567c == null && i10 > 0 && i11 > 0) {
            this.f42567c = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        }
        int i13 = i10 / 2;
        Canvas canvas = new Canvas(this.f42567c);
        p015ad.h hVarC = new p015ad.h().t(i13, i13).c();
        int i14 = 0;
        int i15 = 0;
        int i16 = 4;
        while (true) {
            set = this.f42566b;
            if (i15 >= i12) {
                break;
            }
            if (strArr[i15] != null) {
                a aVar = new a(canvas, i15, i13);
                set.add(aVar);
                i7.e.c cVar = new i7.e.c(strArr[i15], i13, i13, aVar);
                cVar.f59706g = imageView;
                cVar.f59703d = hVarC;
                p179i7.e.f(cVar);
                i16--;
            }
            i15++;
        }
        for (int i17 = 3; i17 >= 4 - i16; i17--) {
            if (strArr[i14] != null) {
                a aVar2 = new a(canvas, i17, i13);
                set.add(aVar2);
                i7.e.c cVar2 = new i7.e.c(strArr[i17], i13, i13, aVar2);
                cVar2.f59706g = imageView;
                cVar2.f59703d = hVarC;
                p179i7.e.f(cVar2);
                if (i14 < i12 - 1) {
                    i14++;
                }
            }
        }
    }
}
