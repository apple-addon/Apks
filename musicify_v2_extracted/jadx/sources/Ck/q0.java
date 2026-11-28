package Ck;

import I.C1250l0;
import Ve.InterfaceC2599b;
import android.location.Location;
import java.io.IOException;
import java.io.StringWriter;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements InterfaceC1029n, S1.S, InterfaceC2599b, J0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2390a;

    public /* synthetic */ q0(Object obj) {
        this.f2390a = obj;
    }

    @Override // Ck.InterfaceC1029n
    public Object U(float f10, C1250l0 c1250l0, T t9) {
        return D1.c.c((U.L) this.f2390a, f10, c1250l0, t9);
    }

    @Override // S1.S
    public long a(O1.k kVar, long j10, O1.n nVar, long j11) {
        long j12 = ((O1.j) ((p308oi.a) this.f2390a).invoke()).f14400a;
        int iF = com.apple.android.music.library3.librarypin.q.f(kVar.f14402a + ((int) (j12 >> 32)), (int) (j11 >> 32), (int) (j10 >> 32), nVar == O1.n.Ltr);
        return (((long) com.apple.android.music.library3.librarypin.q.f(kVar.f14403b + ((int) (j12 & 4294967295L)), (int) (j11 & 4294967295L), (int) (j10 & 4294967295L), true)) & 4294967295L) | (((long) iF) << 32);
    }

    public String b(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            Kg.d dVar = (Kg.d) this.f2390a;
            Kg.e eVar = new Kg.e(stringWriter, dVar.f11014a, dVar.f11015b, dVar.f11016c, dVar.f11017d);
            eVar.h(obj);
            eVar.j();
            eVar.f11020b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        boolean zO = kVar.o();
        Ve.l lVar = (Ve.l) this.f2390a;
        if (zO) {
            lVar.d((Location) kVar.k());
        } else {
            Exception excJ = kVar.j();
            if (excJ != null) {
                lVar.a(excJ);
            }
        }
        return lVar.f24187a;
    }

    @Override // Ck.InterfaceC1029n
    public InterfaceC1028m n0() {
        return new p0(((U.L) this.f2390a).j());
    }

    @Override // Ck.InterfaceC1029n
    public int t() {
        return ((U.L) this.f2390a).i();
    }

    @Override // Ck.InterfaceC1029n
    public int u() {
        return ((U.L) this.f2390a).h();
    }

    @Override // Ck.InterfaceC1029n
    public Unit y(int i10, int i11) {
        ((U.L) this.f2390a).k(i10, i11);
        return Unit.f62964a;
    }

    public q0() {
        J0.d dVar = new J0.d();
        this.f2390a = dVar;
        if (dVar.f7839b) {
            return;
        }
        if (dVar.f7840c) {
            K0.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        dVar.a();
        dVar.f7840c = true;
    }
}
