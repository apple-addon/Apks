package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class B extends Gj.A {
    public static java.lang.String m0(int r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto L18
            int r0 = r2.length()
            if (r1 <= r0) goto Le
            r1 = r0
        Le:
            java.lang.String r1 = r2.substring(r1)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L18:
            java.lang.String r2 = "Requested character count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = J3.C1358q.d(r1, r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static char n0(java.lang.CharSequence r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length()
            if (r0 == 0) goto L11
            r0 = 0
            char r1 = r1.charAt(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Char sequence is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.Character o0(java.lang.String r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length()
            if (r0 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            r0 = 0
            char r1 = r1.charAt(r0)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            return r1
    }

    public static char p0(java.lang.CharSequence r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length()
            if (r0 == 0) goto L14
            int r0 = Gj.A.K(r1)
            char r1 = r1.charAt(r0)
            return r1
        L14:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Char sequence is empty."
            r1.<init>(r0)
            throw r1
    }

    public static java.lang.String q0(int r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto L19
            int r0 = r2.length()
            if (r1 <= r0) goto Le
            r1 = r0
        Le:
            r0 = 0
            java.lang.String r1 = r2.substring(r0, r1)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L19:
            java.lang.String r2 = "Requested character count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = J3.C1358q.d(r1, r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static java.lang.String r0(int r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 < 0) goto L19
            int r0 = r2.length()
            if (r1 <= r0) goto Le
            r1 = r0
        Le:
            int r0 = r0 - r1
            java.lang.String r1 = r2.substring(r0)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L19:
            java.lang.String r2 = "Requested character count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r1 = J3.C1358q.d(r1, r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }
}
