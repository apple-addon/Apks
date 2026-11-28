package p360R3;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p112F3.C1255m;
import p112F3.InterfaceC1248f;
import p155H4.C1894b;
import p413Tf.C6464f;
import p434Uf.AbstractC6765E;
import p434Uf.C6778S;
import p521Z3.C8196j;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;

/* JADX INFO: renamed from: R3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4980c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8204r f16918a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8200n f16919b;

    /* JADX INFO: renamed from: c */
    public C8196j f16920c;

    public C4980c(InterfaceC8204r interfaceC8204r) {
        this.f16918a = interfaceC8204r;
    }

    /* JADX INFO: renamed from: a */
    public final long m7276a() {
        C8196j c8196j = this.f16920c;
        if (c8196j != null) {
            return c8196j.f28489d;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public final void m7277b(InterfaceC1248f interfaceC1248f, Uri uri, Map map, long j10, long j11, C4962F c4962f) throws IOException {
        boolean z10;
        C8196j c8196j = new C8196j(interfaceC1248f, j10, j11);
        this.f16920c = c8196j;
        if (this.f16919b != null) {
            return;
        }
        InterfaceC8200n[] interfaceC8200nArrMo10732a = this.f16918a.mo10732a(uri, map);
        AbstractC6765E.a aVarM9124u = AbstractC6765E.m9124u(interfaceC8200nArrMo10732a.length);
        boolean z11 = true;
        if (interfaceC8200nArrMo10732a.length == 1) {
            this.f16919b = interfaceC8200nArrMo10732a[0];
        } else {
            for (InterfaceC8200n interfaceC8200n : interfaceC8200nArrMo10732a) {
                try {
                    if (interfaceC8200n.mo2598b(c8196j)) {
                        this.f16919b = interfaceC8200n;
                        c8196j.f28491f = 0;
                        break;
                    } else {
                        aVarM9124u.m9113e(interfaceC8200n.mo10740e());
                        z10 = this.f16919b != null || c8196j.f28489d == j10;
                    }
                } catch (EOFException unused) {
                    z10 = this.f16919b != null || c8196j.f28489d == j10;
                } catch (Throwable th2) {
                    if (this.f16919b == null && c8196j.f28489d != j10) {
                        z11 = false;
                    }
                    C1255m.m2211y(z11);
                    c8196j.f28491f = 0;
                    throw th2;
                }
                C1255m.m2211y(z10);
                c8196j.f28491f = 0;
            }
            if (this.f16919b == null) {
                StringBuilder sb2 = new StringBuilder("None of the available extractors (");
                C6464f c6464f = new C6464f(", ");
                Iterator it = C6778S.m9160a(new C1894b(), AbstractC6765E.m9117A(interfaceC8200nArrMo10732a)).iterator();
                StringBuilder sb3 = new StringBuilder();
                c6464f.m8697a(sb3, it);
                sb2.append(sb3.toString());
                sb2.append(") could read the stream.");
                String string = sb2.toString();
                uri.getClass();
                throw new C4976U(string, aVarM9124u.m9128g());
            }
        }
        this.f16919b.mo2597a(c4962f);
    }
}
