package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final p476xb.d a(java.util.ArrayList r3, xb.d.c r4) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r3.next()
            r2 = r0
            xb.d r2 = (p476xb.d) r2
            xb.d$c r2 = r2.type()
            if (r2 != r4) goto L9
            goto L1f
        L1e:
            r0 = r1
        L1f:
            boolean r3 = r0 instanceof p476xb.d
            if (r3 == 0) goto L26
            xb.d r0 = (p476xb.d) r0
            return r0
        L26:
            return r1
    }
}
