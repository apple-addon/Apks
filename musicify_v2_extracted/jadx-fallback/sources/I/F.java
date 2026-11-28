package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F extends I.InterfaceC1249l<java.lang.Float> {
    @Override // I.InterfaceC1249l
    default I.j1 a(I.S0 r1) {
            r0 = this;
            I.p1 r1 = new I.p1
            r1.<init>(r0)
            return r1
    }

    default float b(float r7, float r8, float r9) {
            r6 = this;
            long r1 = r6.e(r7, r8, r9)
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            float r6 = r0.d(r1, r3, r4, r5)
            return r6
    }

    float c(long r1, float r3, float r4, float r5);

    float d(long r1, float r3, float r4, float r5);

    long e(float r1, float r2, float r3);
}
