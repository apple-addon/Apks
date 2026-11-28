package p757m1;

import p195J3.C2462J;

/* JADX INFO: renamed from: m1.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20461B0 implements InterfaceC20459A0 {

    /* JADX INFO: renamed from: a */
    public final String f66470a;

    /* JADX INFO: renamed from: b */
    public final C20496T0 f66471b = new C20496T0(null);

    /* JADX INFO: renamed from: c */
    public final C20541r f66472c = new C20541r(null);

    /* JADX INFO: renamed from: d */
    public final C20496T0 f66473d = new C20496T0(null);

    /* JADX INFO: renamed from: e */
    public final C20541r f66474e = new C20541r(null);

    public C20461B0(String str) {
        this.f66470a = str;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: a */
    public final C20496T0 mo27005a() {
        return this.f66471b;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: b */
    public final C20541r mo27006b() {
        return this.f66472c;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: c */
    public final C20541r mo27007c() {
        return this.f66474e;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: d */
    public final C20496T0 mo27008d() {
        return this.f66473d;
    }

    public final String toString() {
        String str = this.f66470a;
        return str != null ? C2462J.m3878c(')', "RectRulers(", str) : super.toString();
    }
}
