package K3;

/* JADX INFO: renamed from: K3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1615s extends java.lang.Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10421a;

    public C1615s(int r3, int r4, int r5, int r6, p509z3.r r7, boolean r8, K3.InterfaceC1606i.d r9) {
            r2 = this;
            java.lang.String r0 = "AudioTrack init failed 0 Config("
            java.lang.String r1 = ", "
            java.lang.StringBuilder r3 = A.e.d(r0, r3, r1, r4, r1)
            java.lang.String r4 = ") "
            I3.C1283d.f(r3, r5, r1, r6, r4)
            r3.append(r7)
            if (r8 == 0) goto L15
            java.lang.String r4 = " (recoverable)"
            goto L17
        L15:
            java.lang.String r4 = ""
        L17:
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r9)
            r2.f10421a = r8
            return
    }
}
