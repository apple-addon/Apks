package B1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.CharSequence f778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.text.BreakIterator f781d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(int r1) {
                int r1 = java.lang.Character.getType(r1)
                r0 = 23
                if (r1 == r0) goto L23
                r0 = 20
                if (r1 == r0) goto L23
                r0 = 22
                if (r1 == r0) goto L23
                r0 = 30
                if (r1 == r0) goto L23
                r0 = 29
                if (r1 == r0) goto L23
                r0 = 24
                if (r1 == r0) goto L23
                r0 = 21
                if (r1 != r0) goto L21
                goto L23
            L21:
                r1 = 0
                return r1
            L23:
                r1 = 1
                return r1
        }
    }

    public d(java.lang.CharSequence r3, int r4, java.util.Locale r5) {
            r2 = this;
            r2.<init>()
            r2.f778a = r3
            int r0 = r3.length()
            if (r0 < 0) goto Lc
            goto L11
        Lc:
            java.lang.String r0 = "input start index is outside the CharSequence"
            F1.a.a(r0)
        L11:
            if (r4 < 0) goto L1a
            int r0 = r3.length()
            if (r4 > r0) goto L1a
            goto L1f
        L1a:
            java.lang.String r0 = "input end index is outside the CharSequence"
            F1.a.a(r0)
        L1f:
            java.text.BreakIterator r5 = java.text.BreakIterator.getWordInstance(r5)
            r2.f781d = r5
            r0 = -50
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            r2.f779b = r0
            int r0 = r3.length()
            int r1 = r4 + 50
            int r0 = java.lang.Math.min(r0, r1)
            r2.f780c = r0
            A1.l r2 = new A1.l
            r2.<init>(r4, r3)
            r5.setText(r2)
            return
    }

    public final void a(int r5) {
            r4 = this;
            r0 = 0
            int r1 = r4.f779b
            int r4 = r4.f780c
            if (r5 > r4) goto La
            if (r1 > r5) goto La
            r0 = 1
        La:
            if (r0 != 0) goto L25
            java.lang.String r0 = "Invalid offset: "
            java.lang.String r2 = ". Valid range is ["
            java.lang.String r3 = " , "
            java.lang.StringBuilder r5 = A.e.d(r0, r5, r2, r1, r3)
            r5.append(r4)
            r4 = 93
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            F1.a.a(r4)
        L25:
            return
    }

    public final boolean b(int r4) {
            r3 = this;
            int r0 = r3.f779b
            r1 = 1
            int r0 = r0 + r1
            int r2 = r3.f780c
            if (r4 > r2) goto L3b
            if (r0 > r4) goto L3b
            java.lang.CharSequence r3 = r3.f778a
            int r0 = java.lang.Character.codePointBefore(r3, r4)
            boolean r0 = java.lang.Character.isLetterOrDigit(r0)
            if (r0 == 0) goto L17
            goto L3a
        L17:
            int r4 = r4 - r1
            char r0 = r3.charAt(r4)
            boolean r0 = java.lang.Character.isSurrogate(r0)
            if (r0 == 0) goto L23
            goto L3a
        L23:
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 == 0) goto L3b
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            int r2 = r0.c()
            if (r2 != r1) goto L3b
            int r3 = r0.b(r4, r3)
            r4 = -1
            if (r3 == r4) goto L3b
        L3a:
            return r1
        L3b:
            r3 = 0
            return r3
    }

    public final boolean c(int r3) {
            r2 = this;
            int r0 = r2.f779b
            int r0 = r0 + 1
            int r1 = r2.f780c
            if (r3 > r1) goto L15
            if (r0 > r3) goto L15
            java.lang.CharSequence r2 = r2.f778a
            int r2 = java.lang.Character.codePointBefore(r2, r3)
            boolean r2 = B1.d.a.a(r2)
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final boolean d(int r3) {
            r2 = this;
            r2.a(r3)
            java.text.BreakIterator r0 = r2.f781d
            boolean r0 = r0.isBoundary(r3)
            if (r0 == 0) goto L3b
            boolean r0 = r2.f(r3)
            if (r0 == 0) goto L21
            int r0 = r3 + (-1)
            boolean r0 = r2.f(r0)
            if (r0 == 0) goto L21
            int r0 = r3 + 1
            boolean r0 = r2.f(r0)
            if (r0 != 0) goto L3b
        L21:
            r0 = 1
            if (r3 <= 0) goto L3a
            java.lang.CharSequence r1 = r2.f778a
            int r1 = r1.length()
            int r1 = r1 - r0
            if (r3 >= r1) goto L3a
            boolean r1 = r2.e(r3)
            if (r1 != 0) goto L3b
            int r3 = r3 + r0
            boolean r2 = r2.e(r3)
            if (r2 != 0) goto L3b
        L3a:
            return r0
        L3b:
            r2 = 0
            return r2
    }

    public final boolean e(int r5) {
            r4 = this;
            int r0 = r5 + (-1)
            java.lang.CharSequence r4 = r4.f778a
            char r1 = r4.charAt(r0)
            java.lang.Character$UnicodeBlock r1 = java.lang.Character.UnicodeBlock.of(r1)
            java.lang.Character$UnicodeBlock r2 = java.lang.Character.UnicodeBlock.HIRAGANA
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L24
            char r1 = r4.charAt(r5)
            java.lang.Character$UnicodeBlock r1 = java.lang.Character.UnicodeBlock.of(r1)
            java.lang.Character$UnicodeBlock r3 = java.lang.Character.UnicodeBlock.KATAKANA
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L42
        L24:
            char r5 = r4.charAt(r5)
            java.lang.Character$UnicodeBlock r5 = java.lang.Character.UnicodeBlock.of(r5)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r2)
            if (r5 == 0) goto L44
            char r4 = r4.charAt(r0)
            java.lang.Character$UnicodeBlock r4 = java.lang.Character.UnicodeBlock.of(r4)
            java.lang.Character$UnicodeBlock r5 = java.lang.Character.UnicodeBlock.KATAKANA
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L44
        L42:
            r4 = 1
            return r4
        L44:
            r4 = 0
            return r4
    }

    public final boolean f(int r4) {
            r3 = this;
            int r0 = r3.f780c
            if (r4 >= r0) goto L39
            int r0 = r3.f779b
            if (r0 > r4) goto L39
            java.lang.CharSequence r3 = r3.f778a
            int r0 = java.lang.Character.codePointAt(r3, r4)
            boolean r0 = java.lang.Character.isLetterOrDigit(r0)
            r1 = 1
            if (r0 == 0) goto L16
            goto L38
        L16:
            char r0 = r3.charAt(r4)
            boolean r0 = java.lang.Character.isSurrogate(r0)
            if (r0 == 0) goto L21
            goto L38
        L21:
            boolean r0 = androidx.emoji2.text.c.d()
            if (r0 == 0) goto L39
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            int r2 = r0.c()
            if (r2 != r1) goto L39
            int r3 = r0.b(r4, r3)
            r4 = -1
            if (r3 == r4) goto L39
        L38:
            return r1
        L39:
            r3 = 0
            return r3
    }

    public final boolean g(int r2) {
            r1 = this;
            int r0 = r1.f780c
            if (r2 >= r0) goto L13
            int r0 = r1.f779b
            if (r0 > r2) goto L13
            java.lang.CharSequence r1 = r1.f778a
            int r1 = java.lang.Character.codePointAt(r1, r2)
            boolean r1 = B1.d.a.a(r1)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int h(int r2) {
            r1 = this;
            r1.a(r2)
            java.text.BreakIterator r0 = r1.f781d
            int r2 = r0.following(r2)
            int r0 = r2 + (-1)
            boolean r0 = r1.f(r0)
            if (r0 == 0) goto L22
            boolean r0 = r1.f(r2)
            if (r0 == 0) goto L22
            boolean r0 = r1.e(r2)
            if (r0 != 0) goto L22
            int r1 = r1.h(r2)
            return r1
        L22:
            return r2
    }

    public final int i(int r2) {
            r1 = this;
            r1.a(r2)
            java.text.BreakIterator r0 = r1.f781d
            int r2 = r0.preceding(r2)
            boolean r0 = r1.f(r2)
            if (r0 == 0) goto L20
            boolean r0 = r1.b(r2)
            if (r0 == 0) goto L20
            boolean r0 = r1.e(r2)
            if (r0 != 0) goto L20
            int r1 = r1.i(r2)
            return r1
        L20:
            return r2
    }
}
