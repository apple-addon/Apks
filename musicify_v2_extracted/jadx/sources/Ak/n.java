package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f668a;

    public n(E<?> e10) {
        StringBuilder sb2 = new StringBuilder("HTTP ");
        jk.D d10 = e10.f622a;
        int i10 = d10.f61296d;
        sb2.append(i10);
        sb2.append(" ");
        sb2.append(d10.f61295c);
        super(sb2.toString());
        this.f668a = i10;
    }
}
