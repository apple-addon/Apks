package p757m1;

/* JADX INFO: renamed from: m1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20531m implements InterfaceC20527k {
    @Override // p757m1.InterfaceC20527k
    /* JADX INFO: renamed from: a */
    public final long mo27071a(long j10, long j11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
        int i10 = C20475I0.f66486a;
        return jFloatToRawIntBits;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20531m)) {
            return false;
        }
        ((C20531m) obj).getClass();
        return Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f);
    }

    public final String toString() {
        return "FixedScale(value=1.0)";
    }
}
