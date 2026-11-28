package p312p1;

/* JADX INFO: renamed from: p1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5656f extends Aj.C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p312p1.C5656f f67906d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.text.BreakIterator f67907c;

    @Override // Aj.C
    public final int[] e(int r5) {
            r4 = this;
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            goto L59
        Lc:
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            if (r5 < r0) goto L17
            goto L59
        L17:
            if (r5 >= 0) goto L1a
            r5 = 0
        L1a:
            boolean r0 = r4.k(r5)
            r2 = -1
            java.lang.String r3 = "impl"
            if (r0 != 0) goto L43
            boolean r0 = r4.k(r5)
            if (r0 == 0) goto L34
            if (r5 == 0) goto L43
            int r0 = r5 + (-1)
            boolean r0 = r4.k(r0)
            if (r0 != 0) goto L34
            goto L43
        L34:
            java.text.BreakIterator r0 = r4.f67907c
            if (r0 == 0) goto L3f
            int r5 = r0.following(r5)
            if (r5 != r2) goto L1a
            goto L59
        L3f:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L43:
            java.text.BreakIterator r0 = r4.f67907c
            if (r0 == 0) goto L5a
            int r0 = r0.following(r5)
            if (r0 == r2) goto L59
            boolean r2 = r4.j(r0)
            if (r2 != 0) goto L54
            goto L59
        L54:
            int[] r4 = r4.f(r5, r0)
            return r4
        L59:
            return r1
        L5a:
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    @Override // Aj.C
    public final int[] h(int r5) {
            r4 = this;
            java.lang.String r0 = r4.g()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            goto L53
        Lc:
            if (r5 > 0) goto Lf
            goto L53
        Lf:
            if (r5 <= r0) goto L12
            r5 = r0
        L12:
            r0 = -1
            java.lang.String r2 = "impl"
            if (r5 <= 0) goto L34
            int r3 = r5 + (-1)
            boolean r3 = r4.k(r3)
            if (r3 != 0) goto L34
            boolean r3 = r4.j(r5)
            if (r3 != 0) goto L34
            java.text.BreakIterator r3 = r4.f67907c
            if (r3 == 0) goto L30
            int r5 = r3.preceding(r5)
            if (r5 != r0) goto L12
            goto L53
        L30:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L34:
            java.text.BreakIterator r3 = r4.f67907c
            if (r3 == 0) goto L54
            int r2 = r3.preceding(r5)
            if (r2 == r0) goto L53
            boolean r0 = r4.k(r2)
            if (r0 == 0) goto L53
            if (r2 == 0) goto L4e
            int r0 = r2 + (-1)
            boolean r0 = r4.k(r0)
            if (r0 != 0) goto L53
        L4e:
            int[] r4 = r4.f(r2, r5)
            return r4
        L53:
            return r1
        L54:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    public final boolean j(int r2) {
            r1 = this;
            if (r2 <= 0) goto L1c
            int r0 = r2 + (-1)
            boolean r0 = r1.k(r0)
            if (r0 == 0) goto L1c
            java.lang.String r0 = r1.g()
            int r0 = r0.length()
            if (r2 == r0) goto L1a
            boolean r1 = r1.k(r2)
            if (r1 != 0) goto L1c
        L1a:
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    public final boolean k(int r2) {
            r1 = this;
            if (r2 < 0) goto L19
            java.lang.String r0 = r1.g()
            int r0 = r0.length()
            if (r2 >= r0) goto L19
            java.lang.String r1 = r1.g()
            int r1 = r1.codePointAt(r2)
            boolean r1 = java.lang.Character.isLetterOrDigit(r1)
            return r1
        L19:
            r1 = 0
            return r1
    }
}
