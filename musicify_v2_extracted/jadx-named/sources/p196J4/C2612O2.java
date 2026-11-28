package p196J4;

import android.text.TextUtils;
import p047C3.C0550x;
import p217K4.C3232y;
import p434Uf.AbstractC6765E;
import p533Zf.C8293m;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: J4.O2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2612O2 implements C2672a3.g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2672a3 f8306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3232y f8307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8308c;

    public /* synthetic */ C2612O2(C2672a3 c2672a3, C3232y c3232y, int i10) {
        this.f8306a = c2672a3;
        this.f8307b = c3232y;
        this.f8308c = i10;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public final void mo219f(C2767q2.e eVar) {
        C2672a3 c2672a3 = this.f8306a;
        c2672a3.getClass();
        C3232y c3232y = this.f8307b;
        if (TextUtils.isEmpty(c3232y.f10794a)) {
            C0550x.m1062g("onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        InterfaceFutureC8297q interfaceFutureC8297qM4227r = c2672a3.f8482f.m4227r(eVar, AbstractC6765E.m9119E(C2782t.m4627j(c3232y)));
        C2684c3 c2684c3 = new C2684c3(c2672a3, eVar, this.f8308c);
        interfaceFutureC8297qM4227r.mo8594o(new C8293m.a(interfaceFutureC8297qM4227r, c2684c3), EnumC8288h.INSTANCE);
    }
}
