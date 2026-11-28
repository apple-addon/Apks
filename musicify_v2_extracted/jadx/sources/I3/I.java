package I3;

import C3.C1004w;
import J4.C1373a3;
import J4.C1452q2;
import J4.C1463t;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements C1004w.a, C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6986b;

    public /* synthetic */ I(Object obj, int i10) {
        this.f6986b = obj;
        this.f6985a = i10;
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f6986b).f8389f.f8095t.setShuffleModeEnabled(C1463t.u(this.f6985a));
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onMediaItemTransition((C7059w) this.f6986b, this.f6985a);
    }
}
