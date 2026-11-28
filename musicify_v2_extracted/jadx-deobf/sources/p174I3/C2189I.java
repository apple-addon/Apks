package p174I3;

import p047C3.C0549w;
import p196J4.C2672a3;
import p196J4.C2767q2;
import p196J4.C2782t;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2189I implements C0549w.a, C2672a3.g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7053a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7054b;

    public /* synthetic */ C2189I(Object obj, int i10) {
        this.f7054b = obj;
        this.f7053a = i10;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f7054b).f8482f.f8187t.setShuffleModeEnabled(C2782t.m4638u(this.f7053a));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onMediaItemTransition((C25744w) this.f7054b, this.f7053a);
    }
}
