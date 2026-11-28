package p024b0;

/* JADX INFO: renamed from: b0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3031p implements p308oi.l<p133g1.b, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p024b0.C3031p f34628a = null;

    static {
            b0.p r0 = new b0.p
            r0.<init>()
            p024b0.C3031p.f34628a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p133g1.b r1) {
            r0 = this;
            g1.b r1 = (p133g1.b) r1
            android.view.KeyEvent r0 = r1.f58485a
            b0.P0$a r1 = p024b0.P0.f34338a
            b0.N0 r0 = r1.a(r0)
            b0.N0 r1 = p024b0.N0.COPY
            if (r0 == r1) goto L15
            b0.N0 r1 = p024b0.N0.CUT
            if (r0 != r1) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = 1
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
