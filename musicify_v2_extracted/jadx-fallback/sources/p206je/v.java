package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends p206je.u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f61171h;

    public v(byte[] r3) {
            r2 = this;
            r0 = 0
            r1 = 25
            byte[] r0 = java.util.Arrays.copyOfRange(r3, r0, r1)
            r2.<init>(r0)
            r2.f61171h = r3
            return
    }

    @Override // p206je.u
    public final byte[] A() {
            r0 = this;
            byte[] r0 = r0.f61171h
            return r0
    }
}
