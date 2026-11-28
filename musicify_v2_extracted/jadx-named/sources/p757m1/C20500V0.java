package p757m1;

/* JADX INFO: renamed from: m1.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20500V0 implements InterfaceC20498U0 {

    /* JADX INFO: renamed from: b */
    public final String f66581b;

    /* JADX INFO: renamed from: c */
    public final C20461B0 f66582c;

    /* JADX INFO: renamed from: d */
    public final C20461B0 f66583d;

    public C20500V0(String str) {
        this.f66581b = str;
        this.f66582c = new C20461B0(str);
        this.f66583d = new C20461B0(str.concat(" maximum"));
    }

    @Override // p757m1.InterfaceC20498U0
    /* JADX INFO: renamed from: b */
    public final InterfaceC20459A0 mo27051b() {
        return this.f66582c;
    }

    @Override // p757m1.InterfaceC20498U0
    /* JADX INFO: renamed from: c */
    public final InterfaceC20459A0 mo27052c() {
        return this.f66583d;
    }

    public final String toString() {
        return this.f66581b;
    }
}
