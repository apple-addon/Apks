package p312p1;

/* JADX INFO: renamed from: p1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5646b extends Aj.C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p312p1.C5646b f67883d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.text.BreakIterator f67884c;

    @Override // Aj.C
    public final int[] e(int r5) {
            r4 = this;
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r5 < r0) goto Lf
            return r1
        Lf:
            if (r5 >= 0) goto L12
            r5 = 0
        L12:
            java.text.BreakIterator r0 = r4.f67884c
            java.lang.String r2 = "impl"
            if (r0 == 0) goto L42
            boolean r0 = r0.isBoundary(r5)
            r3 = -1
            if (r0 != 0) goto L2e
            java.text.BreakIterator r0 = r4.f67884c
            if (r0 == 0) goto L2a
            int r5 = r0.following(r5)
            if (r5 != r3) goto L12
            return r1
        L2a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2e:
            java.text.BreakIterator r0 = r4.f67884c
            if (r0 == 0) goto L3e
            int r0 = r0.following(r5)
            if (r0 != r3) goto L39
            return r1
        L39:
            int[] r4 = r4.f(r5, r0)
            return r4
        L3e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L42:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // Aj.C
    public final int[] h(int r5) {
            r4 = this;
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r5 > 0) goto Lf
            return r1
        Lf:
            if (r5 <= r0) goto L12
            r5 = r0
        L12:
            java.text.BreakIterator r0 = r4.f67884c
            java.lang.String r2 = "impl"
            if (r0 == 0) goto L42
            boolean r0 = r0.isBoundary(r5)
            r3 = -1
            if (r0 != 0) goto L2e
            java.text.BreakIterator r0 = r4.f67884c
            if (r0 == 0) goto L2a
            int r5 = r0.preceding(r5)
            if (r5 != r3) goto L12
            return r1
        L2a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2e:
            java.text.BreakIterator r0 = r4.f67884c
            if (r0 == 0) goto L3e
            int r0 = r0.preceding(r5)
            if (r0 != r3) goto L39
            return r1
        L39:
            int[] r4 = r4.f(r0, r5)
            return r4
        L3e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L42:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
