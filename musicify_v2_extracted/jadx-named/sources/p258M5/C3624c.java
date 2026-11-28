package p258M5;

import com.google.android.gms.internal.measurement.C17067T4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17060S4;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import dk.C18174b;
import dk.InterfaceC18177e;
import fk.C18556j0;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p371Re.InterfaceC5193Q;
import p489Xc.InterfaceC7797d;
import p489Xc.InterfaceC7799f;
import p521Z3.C8198l;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p659gj.C18791j;
import p738kj.C19955d;
import p903uj.AbstractC23607z;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: M5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3624c implements InterfaceC5193Q, InterfaceC7797d, InterfaceC8202p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12405a;

    public /* synthetic */ C3624c(int i10) {
        this.f12405a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC23815d m5634e(InterfaceC18177e interfaceC18177e) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        if (interfaceC18177e instanceof C18174b) {
            return ((C18174b) interfaceC18177e).f58459b;
        }
        if (interfaceC18177e instanceof C18556j0) {
            return m5634e(((C18556j0) interfaceC18177e).f59876a);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m5635f(AbstractC23607z abstractC23607z) {
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d != null && ((C18791j.m24946b(interfaceC1144hMo1235d) && C18791j.m24950f(interfaceC1144hMo1235d) && !C19955d.m26453g((InterfaceC1138e) interfaceC1144hMo1235d).equals(C0428s.f1472h)) || C18791j.m24952h(abstractC23607z))) {
            return true;
        }
        InterfaceC1144h interfaceC1144hMo1235d2 = abstractC23607z.mo25157n0().mo1235d();
        InterfaceC1143g0 interfaceC1143g0 = interfaceC1144hMo1235d2 instanceof InterfaceC1143g0 ? (InterfaceC1143g0) interfaceC1144hMo1235d2 : null;
        return interfaceC1143g0 != null && m5635f(C0748c.m1373n(interfaceC1143g0));
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f12405a) {
            case 1:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21737f());
            default:
                return Boolean.valueOf(((InterfaceC17060S4) C17067T4.f55048b.get()).mo21289a());
        }
    }

    @Override // p489Xc.InterfaceC7797d
    /* JADX INFO: renamed from: c */
    public void mo5636c(InterfaceC7799f interfaceC7799f) {
        interfaceC7799f.mo10254k();
    }

    @Override // p521Z3.InterfaceC8202p
    public InterfaceC8183M track(int i10, int i11) {
        return new C8198l();
    }

    @Override // p521Z3.InterfaceC8202p
    public void endTracks() {
    }

    @Override // p521Z3.InterfaceC8202p
    /* JADX INFO: renamed from: b */
    public void mo5365b(InterfaceC8176F interfaceC8176F) {
    }

    @Override // p489Xc.InterfaceC7797d
    /* JADX INFO: renamed from: d */
    public void mo5637d(InterfaceC7799f interfaceC7799f) {
    }
}
