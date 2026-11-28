package J4;

/* JADX INFO: renamed from: J4.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1483x extends J4.B {

    /* JADX INFO: renamed from: J4.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends J4.B.a {
    }

    @Override // J4.B
    public final J4.B.b d(android.content.Context r9, J4.w4 r10, android.os.Bundle r11, android.os.Looper r12, J4.C1389e r13) {
            r8 = this;
            J4.w4$a r0 = r10.f9097a
            boolean r0 = r0.B()
            if (r0 == 0) goto L17
            J4.A r1 = new J4.A
            r13.getClass()
            r3 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L17:
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r8
            J4.y r8 = new J4.y
            r8.<init>(r9, r10, r11, r12, r13)
            return r8
    }
}
