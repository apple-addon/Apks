package p369Rc;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.C3498g;
import p245Lc.InterfaceC3493b;
import p622ed.C18271d;
import p622ed.C18277j;

/* JADX INFO: renamed from: Rc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5081A implements InterfaceC2366k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C5099n f17298a;

    /* JADX INFO: renamed from: b */
    public final C3498g f17299b;

    /* JADX INFO: renamed from: Rc.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements C5099n.b {

        /* JADX INFO: renamed from: a */
        public final C5109x f17300a;

        /* JADX INFO: renamed from: b */
        public final C18271d f17301b;

        public a(C5109x c5109x, C18271d c18271d) {
            this.f17300a = c5109x;
            this.f17301b = c18271d;
        }

        @Override // p369Rc.C5099n.b
        /* JADX INFO: renamed from: a */
        public final void mo7369a() {
            C5109x c5109x = this.f17300a;
            synchronized (c5109x) {
                c5109x.f17380c = c5109x.f17378a.length;
            }
        }

        @Override // p369Rc.C5099n.b
        /* JADX INFO: renamed from: b */
        public final void mo7370b(InterfaceC3493b interfaceC3493b, Bitmap bitmap) throws IOException {
            IOException iOException = this.f17301b.f58744b;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                interfaceC3493b.mo5416c(bitmap);
                throw iOException;
            }
        }
    }

    public C5081A(C5099n c5099n, C3498g c3498g) {
        this.f17298a = c5099n;
        this.f17299b = c3498g;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(InputStream inputStream, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(InputStream inputStream, int i10, int i11, C2364i c2364i) throws IOException {
        boolean z10;
        C5109x c5109x;
        C18271d c18271d;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof C5109x) {
            c5109x = (C5109x) inputStream2;
            z10 = false;
        } else {
            z10 = true;
            c5109x = new C5109x(inputStream2, this.f17299b);
        }
        ArrayDeque arrayDeque = C18271d.f58742c;
        synchronized (arrayDeque) {
            c18271d = (C18271d) arrayDeque.poll();
        }
        if (c18271d == null) {
            c18271d = new C18271d();
        }
        C18271d c18271d2 = c18271d;
        c18271d2.f58743a = c5109x;
        C18277j c18277j = new C18277j(c18271d2);
        a aVar = new a(c5109x, c18271d2);
        try {
            C5099n c5099n = this.f17298a;
            C5090e c5090eM7396a = c5099n.m7396a(new InterfaceC5105t.b(c18277j, c5099n.f17354d, c5099n.f17353c), i10, i11, c2364i, aVar);
            c18271d2.f58744b = null;
            c18271d2.f58743a = null;
            synchronized (arrayDeque) {
                arrayDeque.offer(c18271d2);
            }
            return c5090eM7396a;
        } finally {
            c18271d2.f58744b = null;
            c18271d2.f58743a = null;
            ArrayDeque arrayDeque2 = C18271d.f58742c;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(c18271d2);
                if (z10) {
                    c5109x.m7407b();
                }
            }
        }
    }
}
