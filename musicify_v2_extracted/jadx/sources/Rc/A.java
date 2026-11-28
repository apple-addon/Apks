package Rc;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Ic.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f17080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g f17081b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements n.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f17082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p103ed.d f17083b;

        public a(x xVar, p103ed.d dVar) {
            this.f17082a = xVar;
            this.f17083b = dVar;
        }

        @Override // Rc.n.b
        public final void a() {
            x xVar = this.f17082a;
            synchronized (xVar) {
                xVar.f17161c = xVar.f17159a.length;
            }
        }

        @Override // Rc.n.b
        public final void b(Lc.b bVar, Bitmap bitmap) throws IOException {
            IOException iOException = this.f17083b.f57227b;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                bVar.c(bitmap);
                throw iOException;
            }
        }
    }

    public A(n nVar, Lc.g gVar) {
        this.f17080a = nVar;
        this.f17081b = gVar;
    }

    @Override // Ic.k
    public final boolean a(InputStream inputStream, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(InputStream inputStream, int i10, int i11, Ic.i iVar) throws IOException {
        boolean z10;
        x xVar;
        p103ed.d dVar;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof x) {
            xVar = (x) inputStream2;
            z10 = false;
        } else {
            z10 = true;
            xVar = new x(inputStream2, this.f17081b);
        }
        ArrayDeque arrayDeque = p103ed.d.f57225c;
        synchronized (arrayDeque) {
            dVar = (p103ed.d) arrayDeque.poll();
        }
        if (dVar == null) {
            dVar = new p103ed.d();
        }
        p103ed.d dVar2 = dVar;
        dVar2.f57226a = xVar;
        p103ed.j jVar = new p103ed.j(dVar2);
        a aVar = new a(xVar, dVar2);
        try {
            n nVar = this.f17080a;
            C1885e c1885eA = nVar.a(new t.b(jVar, nVar.f17135d, nVar.f17134c), i10, i11, iVar, aVar);
            dVar2.f57227b = null;
            dVar2.f57226a = null;
            synchronized (arrayDeque) {
                arrayDeque.offer(dVar2);
            }
            return c1885eA;
        } finally {
            dVar2.f57227b = null;
            dVar2.f57226a = null;
            ArrayDeque arrayDeque2 = p103ed.d.f57225c;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(dVar2);
                if (z10) {
                    xVar.b();
                }
            }
        }
    }
}
