package p112F3;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;
import p047C3.InterfaceC0524g;
import p413Tf.C6477s;
import p413Tf.InterfaceC6476r;
import p533Zf.InterfaceExecutorServiceC8298r;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: F3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1252j implements InterfaceC0524g {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC6476r<InterfaceExecutorServiceC8298r> f3754e = C6477s.m8705a(new C1249g());

    /* JADX INFO: renamed from: a */
    public final InterfaceExecutorServiceC8298r f3755a;

    /* JADX INFO: renamed from: b */
    public final C1257o.a f3756b;

    /* JADX INFO: renamed from: c */
    public final int f3757c;

    /* JADX INFO: renamed from: d */
    public final boolean f3758d;

    /* JADX INFO: renamed from: F3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f3759a;

        /* JADX INFO: renamed from: b */
        public int f3760b = -1;

        /* JADX INFO: renamed from: c */
        public boolean f3761c;

        public a(Context context) {
            this.f3759a = context;
        }
    }

    public C1252j(a aVar) {
        aVar.getClass();
        this.f3756b = new C1257o.a(aVar.f3759a);
        InterfaceExecutorServiceC8298r interfaceExecutorServiceC8298r = f3754e.get();
        interfaceExecutorServiceC8298r.getClass();
        this.f3755a = interfaceExecutorServiceC8298r;
        this.f3757c = aVar.f3760b;
        this.f3758d = aVar.f3761c;
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC8297q<Bitmap> mo1017b(final Uri uri) {
        return this.f3755a.submit(new Callable() { // from class: F3.i
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                Uri uri2 = uri;
                C1252j c1252j = this.f3752a;
                InterfaceC1248f interfaceC1248fCreateDataSource = c1252j.f3756b.createDataSource();
                int i10 = c1252j.f3757c;
                try {
                    C1256n c1256n = new C1256n(uri2, 1, null, 0L, 0L, -1L, null, 0, Collections.EMPTY_MAP);
                    C1257o c1257o = (C1257o) interfaceC1248fCreateDataSource;
                    c1257o.mo2166b(c1256n);
                    byte[] bArrCopyOf = new byte[1024];
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 != -1) {
                        if (i12 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                        }
                        i11 = c1257o.read(bArrCopyOf, i12, bArrCopyOf.length - i12);
                        if (i11 != -1) {
                            i12 += i11;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i12);
                    Bitmap bitmapM2174a = C1245c.m2174a(bArrCopyOf2, bArrCopyOf2.length, i10);
                    if (c1252j.f3758d && Build.VERSION.SDK_INT >= 31) {
                        bitmapM2174a = bitmapM2174a.asShared();
                    }
                    return bitmapM2174a;
                } finally {
                    ((C1257o) interfaceC1248fCreateDataSource).close();
                }
            }
        });
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC8297q<Bitmap> mo1018c(final byte[] bArr) {
        return this.f3755a.submit(new Callable() { // from class: F3.h
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                C1252j c1252j = this.f3750a;
                c1252j.getClass();
                byte[] bArr2 = bArr;
                Bitmap bitmapM2174a = C1245c.m2174a(bArr2, bArr2.length, c1252j.f3757c);
                return (!c1252j.f3758d || Build.VERSION.SDK_INT < 31) ? bitmapM2174a : bitmapM2174a.asShared();
            }
        });
    }
}
