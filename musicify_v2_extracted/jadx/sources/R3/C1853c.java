package R3;

import Z3.C2802j;
import Z3.InterfaceC2806n;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: R3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1853c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.r f16708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC2806n f16709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2802j f16710c;

    public C1853c(Z3.r rVar) {
        this.f16708a = rVar;
    }

    public final long a() {
        C2802j c2802j = this.f16710c;
        if (c2802j != null) {
            return c2802j.f28092d;
        }
        return -1L;
    }

    public final void b(F3.f fVar, Uri uri, Map map, long j10, long j11, F f10) throws IOException {
        boolean z10;
        C2802j c2802j = new C2802j(fVar, j10, j11);
        this.f16710c = c2802j;
        if (this.f16709b != null) {
            return;
        }
        InterfaceC2806n[] interfaceC2806nArrA = this.f16708a.a(uri, map);
        Uf.E.a aVarU = Uf.E.u(interfaceC2806nArrA.length);
        boolean z11 = true;
        if (interfaceC2806nArrA.length == 1) {
            this.f16709b = interfaceC2806nArrA[0];
        } else {
            for (InterfaceC2806n interfaceC2806n : interfaceC2806nArrA) {
                try {
                    if (interfaceC2806n.b(c2802j)) {
                        this.f16709b = interfaceC2806n;
                        c2802j.f28094f = 0;
                        break;
                    } else {
                        aVarU.e(interfaceC2806n.e());
                        z10 = this.f16709b != null || c2802j.f28092d == j10;
                    }
                } catch (EOFException unused) {
                    z10 = this.f16709b != null || c2802j.f28092d == j10;
                } catch (Throwable th2) {
                    if (this.f16709b == null && c2802j.f28092d != j10) {
                        z11 = false;
                    }
                    F3.m.y(z11);
                    c2802j.f28094f = 0;
                    throw th2;
                }
                F3.m.y(z10);
                c2802j.f28094f = 0;
            }
            if (this.f16709b == null) {
                StringBuilder sb2 = new StringBuilder("None of the available extractors (");
                Tf.f fVar2 = new Tf.f(", ");
                Iterator it = Uf.S.a(new H4.b(), Uf.E.A(interfaceC2806nArrA)).iterator();
                StringBuilder sb3 = new StringBuilder();
                fVar2.a(sb3, it);
                sb2.append(sb3.toString());
                sb2.append(") could read the stream.");
                String string = sb2.toString();
                uri.getClass();
                throw new U(string, aVarU.g());
            }
        }
        this.f16709b.a(f10);
    }
}
