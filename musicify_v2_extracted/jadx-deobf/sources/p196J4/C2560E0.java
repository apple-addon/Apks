package p196J4;

import p047C3.C0549w;
import p163Hd.C1949l;
import p286Nd.C3982l;
import p328Pd.InterfaceC4612b;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2560E0 implements C0549w.a, InterfaceC4612b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8129a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8130b;

    public /* synthetic */ C2560E0(Object obj, Object obj2) {
        this.f8129a = obj;
        this.f8130b = obj2;
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        return ((C3982l) this.f8129a).f13580c.mo6812V((C1949l) this.f8130b);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        C2745m4 c2745m4 = (C2745m4) this.f8129a;
        ((InterfaceC25705F.c) obj).onTimelineChanged(c2745m4.f8908j, ((Integer) this.f8130b).intValue());
    }
}
