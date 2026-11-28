package U1;

/* JADX INFO: renamed from: U1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2419b implements U1.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21776b;

    public AbstractC2419b(Y1.f r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f21775a = r2
            r2 = -2
            java.lang.String r0 = "start"
            if (r3 == r2) goto L1b
            r2 = -1
            if (r3 == r2) goto L19
            if (r3 == 0) goto L16
            r2 = 1
            if (r3 == r2) goto L13
            goto L1b
        L13:
            java.lang.String r0 = "right"
            goto L1b
        L16:
            java.lang.String r0 = "left"
            goto L1b
        L19:
            java.lang.String r0 = "end"
        L1b:
            r1.f21776b = r0
            return
    }

    @Override // U1.I
    public final void b(U1.j.b r4, float r5, float r6) {
            r3 = this;
            int r0 = r4.f21805b
            r1 = -2
            java.lang.String r2 = "start"
            if (r0 == r1) goto L18
            r1 = -1
            if (r0 == r1) goto L16
            if (r0 == 0) goto L13
            r1 = 1
            if (r0 == r1) goto L10
            goto L18
        L10:
            java.lang.String r2 = "right"
            goto L18
        L13:
            java.lang.String r2 = "left"
            goto L18
        L16:
            java.lang.String r2 = "end"
        L18:
            Y1.a r0 = new Y1.a
            r1 = 0
            char[] r1 = new char[r1]
            r0.<init>(r1)
            java.lang.Object r4 = r4.f21804a
            java.lang.String r4 = r4.toString()
            Y1.h r4 = Y1.h.s(r4)
            r0.s(r4)
            Y1.h r4 = Y1.h.s(r2)
            r0.s(r4)
            Y1.e r4 = new Y1.e
            r4.<init>(r5)
            r0.s(r4)
            Y1.e r4 = new Y1.e
            r4.<init>(r6)
            r0.s(r4)
            Y1.f r4 = r3.f21775a
            java.lang.String r3 = r3.f21776b
            r4.P(r3, r0)
            return
    }
}
