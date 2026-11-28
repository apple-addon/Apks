package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements U0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f64930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0 f64931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B0 f64932d;

    public V0(String str) {
        this.f64930b = str;
        this.f64931c = new B0(str);
        this.f64932d = new B0(str.concat(" maximum"));
    }

    @Override // p252m1.U0
    public final A0 b() {
        return this.f64931c;
    }

    @Override // p252m1.U0
    public final A0 c() {
        return this.f64932d;
    }

    public final String toString() {
        return this.f64930b;
    }
}
