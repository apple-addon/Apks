package F3;

import C3.InterfaceC0989g;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC0989g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Tf.r<Zf.r> f3743e = Tf.s.a(new g());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zf.r f3744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.a f3745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3747d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f3748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3749b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3750c;

        public a(Context context) {
            this.f3748a = context;
        }
    }

    public j(a aVar) {
        aVar.getClass();
        this.f3745b = new o.a(aVar.f3748a);
        Zf.r rVar = f3743e.get();
        rVar.getClass();
        this.f3744a = rVar;
        this.f3746c = aVar.f3749b;
        this.f3747d = aVar.f3750c;
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> b(final Uri uri) {
        return this.f3744a.submit(new Callable() { // from class: F3.i
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                Uri uri2 = uri;
                j jVar = this.f3741a;
                f fVarCreateDataSource = jVar.f3745b.createDataSource();
                int i10 = jVar.f3746c;
                try {
                    n nVar = new n(uri2, 1, null, 0L, 0L, -1L, null, 0, Collections.EMPTY_MAP);
                    o oVar = (o) fVarCreateDataSource;
                    oVar.b(nVar);
                    byte[] bArrCopyOf = new byte[1024];
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 != -1) {
                        if (i12 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                        }
                        i11 = oVar.read(bArrCopyOf, i12, bArrCopyOf.length - i12);
                        if (i11 != -1) {
                            i12 += i11;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i12);
                    Bitmap bitmapA = C1120c.a(bArrCopyOf2, bArrCopyOf2.length, i10);
                    if (jVar.f3747d && Build.VERSION.SDK_INT >= 31) {
                        bitmapA = bitmapA.asShared();
                    }
                    return bitmapA;
                } finally {
                    ((o) fVarCreateDataSource).close();
                }
            }
        });
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> c(final byte[] bArr) {
        return this.f3744a.submit(new Callable() { // from class: F3.h
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                j jVar = this.f3739a;
                jVar.getClass();
                byte[] bArr2 = bArr;
                Bitmap bitmapA = C1120c.a(bArr2, bArr2.length, jVar.f3746c);
                return (!jVar.f3747d || Build.VERSION.SDK_INT < 31) ? bitmapA : bitmapA.asShared();
            }
        });
    }
}
