package p064Ck;

import android.location.Location;
import com.apple.android.music.library3.librarypin.C13019q;
import java.io.IOException;
import java.io.StringWriter;
import kotlin.Unit;
import p067D1.C0748c;
import p170I.C2126l0;
import p192J0.C2436d;
import p192J0.InterfaceC2438f;
import p213K0.C3068a;
import p229Kg.C3317d;
import p229Kg.C3318e;
import p295O1.C4296j;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p379S1.InterfaceC5694S;
import p418U.C6509L;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7192b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ck.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0711q0 implements InterfaceC0704n, InterfaceC5694S, InterfaceC7192b, InterfaceC2438f {

    /* JADX INFO: renamed from: a */
    public final Object f2389a;

    public /* synthetic */ C0711q0(Object obj) {
        this.f2389a = obj;
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: U */
    public Object mo1278U(float f10, C2126l0 c2126l0, C0671T c0671t) {
        return C0748c.m1362c((C6509L) this.f2389a, f10, c2126l0, c0671t);
    }

    @Override // p379S1.InterfaceC5694S
    /* JADX INFO: renamed from: a */
    public long mo1292a(C4297k c4297k, long j10, EnumC4300n enumC4300n, long j11) {
        long j12 = ((C4296j) ((InterfaceC21222a) this.f2389a).invoke()).f14583a;
        int iM16758f = C13019q.m16758f(c4297k.f14585a + ((int) (j12 >> 32)), (int) (j11 >> 32), (int) (j10 >> 32), enumC4300n == EnumC4300n.Ltr);
        return (((long) C13019q.m16758f(c4297k.f14586b + ((int) (j12 & 4294967295L)), (int) (j11 & 4294967295L), (int) (j10 & 4294967295L), true)) & 4294967295L) | (((long) iM16758f) << 32);
    }

    /* JADX INFO: renamed from: b */
    public String m1293b(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            C3317d c3317d = (C3317d) this.f2389a;
            C3318e c3318e = new C3318e(stringWriter, c3317d.f11139a, c3317d.f11140b, c3317d.f11141c, c3317d.f11142d);
            c3318e.m5201h(obj);
            c3318e.m5203j();
            c3318e.f11145b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        boolean zMo9675o = abstractC7201k.mo9675o();
        C7202l c7202l = (C7202l) this.f2389a;
        if (zMo9675o) {
            c7202l.m9688d((Location) abstractC7201k.mo9671k());
        } else {
            Exception excMo9670j = abstractC7201k.mo9670j();
            if (excMo9670j != null) {
                c7202l.m9685a(excMo9670j);
            }
        }
        return c7202l.f24506a;
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: n0 */
    public InterfaceC0702m mo1279n0() {
        return new C0709p0(((C6509L) this.f2389a).m8759j());
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: t */
    public int mo1281t() {
        return ((C6509L) this.f2389a).m8758i();
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: u */
    public int mo1282u() {
        return ((C6509L) this.f2389a).m8757h();
    }

    @Override // p064Ck.InterfaceC0704n
    /* JADX INFO: renamed from: y */
    public Unit mo1283y(int i10, int i11) {
        ((C6509L) this.f2389a).m8760k(i10, i11);
        return Unit.f64582a;
    }

    public C0711q0() {
        C2436d c2436d = new C2436d();
        this.f2389a = c2436d;
        if (c2436d.f7928b) {
            return;
        }
        if (c2436d.f7929c) {
            C3068a.m4888a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
        }
        c2436d.m3837a();
        c2436d.f7929c = true;
    }
}
