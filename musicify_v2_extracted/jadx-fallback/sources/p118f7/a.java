package p118f7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final p020ai.z a(gk.l r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof gk.B
            r1 = 0
            if (r0 == 0) goto Ld
            gk.B r2 = (gk.B) r2
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L1b
            java.lang.String r2 = gk.m.g(r2)
            if (r2 == 0) goto L1b
            ai.z r2 = Fi.i.n(r2)
            return r2
        L1b:
            return r1
    }
}
