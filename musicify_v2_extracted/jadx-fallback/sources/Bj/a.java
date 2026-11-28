package Bj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1553a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f1553a = r1
            r0.<init>()
            return
    }

    public static final java.lang.String b(java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            if (r0 != 0) goto Lc
            return r3
        Lc:
            r0 = 0
            char r0 = r3.charAt(r0)
            r1 = 97
            if (r1 > r0) goto L35
            r1 = 123(0x7b, float:1.72E-43)
            if (r0 >= r1) goto L35
            int r1 = r3.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            char r0 = java.lang.Character.toUpperCase(r0)
            r2.append(r0)
            r0 = 1
            int r1 = r3.length()
            r2.append(r3, r0, r1)
            java.lang.String r3 = r2.toString()
        L35:
            return r3
    }

    public static java.lang.String c(long r2) {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "dd/MM/yyyy HH:mm:ss"
            r0.<init>(r1)
            java.lang.String r1 = "Etc/UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = r0.format(r2)
            return r2
    }

    public static java.lang.String d(int r10, java.lang.StringBuilder r11) {
            r0 = 60
            r1 = 3600(0xe10, float:5.045E-42)
            r2 = 0
            if (r10 < r1) goto L12
            int r1 = r10 / 3600
            long r4 = (long) r1
            long r6 = (long) r10
            r8 = 3600(0xe10, double:1.7786E-320)
            long r8 = r8 * r4
            long r6 = r6 - r8
            int r10 = (int) r6
            goto L13
        L12:
            r4 = r2
        L13:
            if (r10 < r0) goto L1f
            int r0 = r10 / 60
            long r0 = (long) r0
            long r6 = (long) r10
            r8 = 60
            long r8 = r8 * r0
            long r6 = r6 - r8
            int r10 = (int) r6
            goto L20
        L1f:
            r0 = r2
        L20:
            long r6 = (long) r10
            r10 = 0
            r11.setLength(r10)
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            r8 = 2132019180(0x7f1407ec, float:1.9676688E38)
            java.lang.String r10 = r10.getString(r8)
            java.util.Formatter r8 = new java.util.Formatter
            java.util.Locale r9 = java.util.Locale.getDefault()
            r8.<init>(r11, r9)
            int r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r11 <= 0) goto L5a
            java.lang.Long r11 = java.lang.Long.valueOf(r4)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r10 = new java.lang.Object[]{r11, r10, r0, r10, r1}
            java.lang.String r11 = "%01d%s%02d%s%02d"
            java.util.Formatter r10 = r8.format(r11, r10)
            java.lang.String r10 = r10.toString()
            return r10
        L5a:
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r10 = new java.lang.Object[]{r11, r10, r0}
            java.lang.String r11 = "%01d%s%02d"
            java.util.Formatter r10 = r8.format(r11, r10)
            java.lang.String r10 = r10.toString()
            return r10
    }

    public static java.lang.String e(android.content.Context r7, int r8) {
            r0 = 60
            r1 = 3600(0xe10, float:5.045E-42)
            r2 = 0
            if (r8 < r1) goto Lc
            int r3 = r8 / 3600
            int r1 = r1 * r3
            int r8 = r8 - r1
            goto Ld
        Lc:
            r3 = r2
        Ld:
            if (r8 < r0) goto L13
            int r2 = r8 / 60
            int r0 = r0 * r2
            int r8 = r8 - r0
        L13:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2132019180(0x7f1407ec, float:1.9676688E38)
            java.lang.String r0 = r0.getString(r1)
            r1 = 2132019766(0x7f140a36, float:1.9677876E38)
            java.lang.String r4 = "%s %d%s%02d %s"
            if (r3 <= 0) goto L48
            java.lang.String r8 = r7.getString(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            android.content.res.Resources r7 = r7.getResources()
            r6 = 2131886104(0x7f120018, float:1.9406777E38)
            int r3 = r3 + r2
            java.lang.String r7 = r7.getQuantityString(r6, r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r1, r0, r5, r7}
            java.lang.String r7 = java.lang.String.format(r4, r7)
            return r7
        L48:
            if (r2 <= 0) goto L6b
            java.lang.String r1 = r7.getString(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            android.content.res.Resources r7 = r7.getResources()
            r6 = 2131886107(0x7f12001b, float:1.9406784E38)
            int r2 = r2 + r8
            java.lang.String r7 = r7.getQuantityString(r6, r2)
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r3, r0, r5, r7}
            java.lang.String r7 = java.lang.String.format(r4, r7)
            return r7
        L6b:
            java.lang.String r0 = r7.getString(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            android.content.res.Resources r7 = r7.getResources()
            r2 = 2131886120(0x7f120028, float:1.940681E38)
            java.lang.String r7 = r7.getQuantityString(r2, r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r7}
            java.lang.String r8 = "%s %d %s"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            return r7
    }

    public static android.graphics.drawable.Drawable f(android.content.Context r1, int r2) {
            q.N r0 = p330q.N.b()
            android.graphics.drawable.Drawable r1 = r0.d(r1, r2)
            return r1
    }

    public static java.lang.String g(android.content.Context r8, int r9) {
            int r0 = r9 / 60
            r1 = 60
            int r9 = r9 % r1
            if (r0 < r1) goto Lc
            int r1 = r0 / 60
            int r0 = r0 % 60
            goto Ld
        Lc:
            r1 = 0
        Ld:
            r2 = 2131886119(0x7f120027, float:1.9406808E38)
            r3 = 2131886106(0x7f12001a, float:1.9406781E38)
            java.lang.String r4 = " "
            if (r1 <= 0) goto L63
            android.content.res.Resources r5 = r8.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2131886103(0x7f120017, float:1.9406775E38)
            java.lang.String r1 = r5.getQuantityString(r7, r1, r6)
            android.content.res.Resources r5 = r8.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r0 = r5.getQuantityString(r3, r0, r6)
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r8 = r8.getQuantityString(r2, r9, r3)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r9.append(r4)
            r9.append(r0)
            r9.append(r4)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            return r8
        L63:
            android.content.res.Resources r1 = r8.getResources()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r0 = r1.getQuantityString(r3, r0, r5)
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r8 = r8.getQuantityString(r2, r9, r1)
            java.lang.String r8 = J3.C1334e.a(r0, r4, r8)
            return r8
    }

    public static final Ei.InterfaceC1075h h(Ei.InterfaceC1078k r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.k r0 = r2.d()
            r1 = 0
            if (r0 == 0) goto L25
            boolean r2 = r2 instanceof Ei.I
            if (r2 == 0) goto L11
            return r1
        L11:
            Ei.k r2 = r0.d()
            boolean r2 = r2 instanceof Ei.I
            if (r2 != 0) goto L1e
            Ei.h r2 = h(r0)
            return r2
        L1e:
            boolean r2 = r0 instanceof Ei.InterfaceC1075h
            if (r2 == 0) goto L25
            Ei.h r0 = (Ei.InterfaceC1075h) r0
            return r0
        L25:
            return r1
    }

    public static final boolean i(android.view.KeyEvent r1) {
            int r1 = r1.getFlags()
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final boolean j(int r0, java.lang.String r1) {
            char r0 = r1.charAt(r0)
            r1 = 65
            if (r1 > r0) goto Le
            r1 = 91
            if (r0 >= r1) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    public static final java.lang.String k(p087dj.f r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = r6.e()
            java.lang.String r1 = "asString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.HashSet r2 = p130fj.y.f58256a
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L4a
            r2 = 0
            r3 = r2
        L18:
            int r4 = r0.length()
            if (r3 >= r4) goto L30
            char r4 = r0.charAt(r3)
            boolean r5 = java.lang.Character.isLetterOrDigit(r4)
            if (r5 != 0) goto L2d
            r5 = 95
            if (r4 == r5) goto L2d
            goto L4a
        L2d:
            int r3 = r3 + 1
            goto L18
        L30:
            int r3 = r0.length()
            if (r3 != 0) goto L37
            goto L4a
        L37:
            int r0 = r0.codePointAt(r2)
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r0)
            if (r0 != 0) goto L42
            goto L4a
        L42:
            java.lang.String r6 = r6.e()
            kotlin.jvm.internal.l.f(r6, r1)
            return r6
        L4a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = r6.e()
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.String r1 = "`"
            java.lang.String r6 = r1.concat(r6)
            r0.append(r6)
            r6 = 96
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }

    public static final java.lang.String l(java.util.List r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            dj.f r1 = (p087dj.f) r1
            int r2 = r0.length()
            if (r2 <= 0) goto L20
            java.lang.String r2 = "."
            r0.append(r2)
        L20:
            java.lang.String r1 = k(r1)
            r0.append(r1)
            goto L9
        L28:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static final java.lang.String m(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            java.lang.String r0 = "lowerRendered"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lowerPrefix"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "upperRendered"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "upperPrefix"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "foldedPrefix"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            boolean r1 = Gj.w.E(r2, r3, r0)
            if (r1 == 0) goto L61
            boolean r0 = Gj.w.E(r4, r5, r0)
            if (r0 == 0) goto L61
            int r3 = r3.length()
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            int r5 = r5.length()
            java.lang.String r4 = r4.substring(r5)
            kotlin.jvm.internal.l.f(r4, r3)
            java.lang.String r3 = r6.concat(r2)
            boolean r5 = r2.equals(r4)
            if (r5 == 0) goto L49
            return r3
        L49:
            boolean r2 = p(r2, r4)
            if (r2 == 0) goto L61
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            r3 = 33
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
        L61:
            r2 = 0
            return r2
    }

    public static final Ei.InterfaceC1072e n(Hi.N r4, p087dj.c r5, Mi.c r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "lookupLocation"
            kotlin.jvm.internal.l.g(r6, r0)
            dj.d r0 = r5.f56897a
            boolean r1 = r0.c()
            r2 = 0
            if (r1 == 0) goto L19
            goto L5b
        L19:
            dj.c r1 = r5.b()
            Ei.P r1 = r4.o0(r1)
            nj.l r1 = r1.l()
            dj.f r3 = r0.f()
            nj.a r1 = (p288nj.a) r1
            Ei.h r1 = r1.g(r3, r6)
            boolean r3 = r1 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L36
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            goto L37
        L36:
            r1 = r2
        L37:
            if (r1 == 0) goto L3a
            return r1
        L3a:
            dj.c r5 = r5.b()
            Ei.e r4 = n(r4, r5, r6)
            if (r4 == 0) goto L53
            nj.l r4 = r4.S()
            if (r4 == 0) goto L53
            dj.f r5 = r0.f()
            Ei.h r4 = r4.g(r5, r6)
            goto L54
        L53:
            r4 = r2
        L54:
            boolean r5 = r4 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L5b
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            return r4
        L5b:
            return r2
    }

    public static final java.lang.String o(java.lang.String r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.length()
            r0.<init>(r1)
            int r1 = r5.length()
            r2 = 0
        L13:
            if (r2 >= r1) goto L2b
            char r3 = r5.charAt(r2)
            r4 = 65
            if (r4 > r3) goto L25
            r4 = 91
            if (r3 >= r4) goto L25
            char r3 = java.lang.Character.toLowerCase(r3)
        L25:
            r0.append(r3)
            int r2 = r2 + 1
            goto L13
        L2b:
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }

    public static final boolean p(java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "lower"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "upper"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "?"
            java.lang.String r1 = ""
            java.lang.String r1 = Gj.w.B(r4, r0, r1)
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L44
            r1 = 0
            boolean r2 = Gj.w.x(r4, r0, r1)
            if (r2 == 0) goto L29
            java.lang.String r0 = r3.concat(r0)
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 != 0) goto L44
        L29:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "("
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r3 = ")?"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L43
            goto L44
        L43:
            return r1
        L44:
            r3 = 1
            return r3
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1553a
            switch(r2) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.Z4 r2 = com.google.android.gms.internal.measurement.Z4.f53671b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.Y4 r2 = (com.google.android.gms.internal.measurement.Y4) r2
            boolean r2 = r2.f()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.y()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
