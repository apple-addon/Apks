package J4;

import C3.C1004w;

/* JADX INFO: renamed from: J4.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1395f0 implements C1004w.a, C1373a3.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8564b;

    public /* synthetic */ C1395f0(Object obj, int i10) {
        this.f8564b = obj;
        this.f8563a = i10;
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f8564b).f8389f.f8095t.setRepeatMode(C1463t.s(this.f8563a));
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onDeviceVolumeChanged(this.f8563a, ((C1391e1) this.f8564b).f8512q.f8816u);
    }
}
