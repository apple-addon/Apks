package Re;

/* JADX INFO: renamed from: Re.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1901d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Boolean f17792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Boolean f17793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Long f17794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Long f17795f;

    public AbstractC1901d(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f17790a = r1
            r0.f17791b = r2
            return
    }

    public static java.lang.Boolean b(long r1, com.google.android.gms.internal.measurement.C4638l1 r3) {
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> Lc
            r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> Lc
            r1 = 0
            java.lang.Boolean r1 = e(r0, r3, r1)     // Catch: java.lang.NumberFormatException -> Lc
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static java.lang.Boolean c(java.lang.Boolean r0, boolean r1) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            boolean r0 = r0.booleanValue()
            if (r0 == r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    public static java.lang.Boolean d(java.lang.String r7, com.google.android.gms.internal.measurement.C4652n1 r8, Re.C1947m0 r9) {
            p283ne.C5538m.h(r8)
            r0 = 0
            if (r7 != 0) goto L8
            goto L106
        L8:
            boolean r1 = r8.B()
            if (r1 == 0) goto L106
            com.google.android.gms.internal.measurement.n1$b r1 = r8.u()
            com.google.android.gms.internal.measurement.n1$b r2 = com.google.android.gms.internal.measurement.C4652n1.b.zza
            if (r1 != r2) goto L18
            goto L106
        L18:
            com.google.android.gms.internal.measurement.n1$b r1 = r8.u()
            com.google.android.gms.internal.measurement.n1$b r2 = com.google.android.gms.internal.measurement.C4652n1.b.zzg
            if (r1 != r2) goto L28
            int r1 = r8.t()
            if (r1 != 0) goto L30
            goto L106
        L28:
            boolean r1 = r8.A()
            if (r1 != 0) goto L30
            goto L106
        L30:
            com.google.android.gms.internal.measurement.n1$b r1 = r8.u()
            boolean r3 = r8.y()
            if (r3 != 0) goto L4c
            com.google.android.gms.internal.measurement.n1$b r4 = com.google.android.gms.internal.measurement.C4652n1.b.zzb
            if (r1 == r4) goto L4c
            if (r1 != r2) goto L41
            goto L4c
        L41:
            java.lang.String r2 = r8.w()
            java.util.Locale r4 = java.util.Locale.ENGLISH
            java.lang.String r2 = r2.toUpperCase(r4)
            goto L50
        L4c:
            java.lang.String r2 = r8.w()
        L50:
            int r4 = r8.t()
            if (r4 != 0) goto L58
            r8 = r0
            goto L86
        L58:
            java.util.List r8 = r8.x()
            if (r3 == 0) goto L5f
            goto L86
        L5f:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r8.size()
            r4.<init>(r5)
            java.util.Iterator r8 = r8.iterator()
        L6c:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L82
            java.lang.Object r5 = r8.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Locale r6 = java.util.Locale.ENGLISH
            java.lang.String r5 = r5.toUpperCase(r6)
            r4.add(r5)
            goto L6c
        L82:
            java.util.List r8 = java.util.Collections.unmodifiableList(r4)
        L86:
            com.google.android.gms.internal.measurement.n1$b r4 = com.google.android.gms.internal.measurement.C4652n1.b.zzb
            if (r1 != r4) goto L8c
            r5 = r2
            goto L8d
        L8c:
            r5 = r0
        L8d:
            com.google.android.gms.internal.measurement.n1$b r6 = com.google.android.gms.internal.measurement.C4652n1.b.zzg
            if (r1 != r6) goto L9b
            if (r8 == 0) goto L106
            boolean r6 = r8.isEmpty()
            if (r6 == 0) goto L9e
            goto L106
        L9b:
            if (r2 != 0) goto L9e
            goto L106
        L9e:
            if (r3 != 0) goto La9
            if (r1 != r4) goto La3
            goto La9
        La3:
            java.util.Locale r4 = java.util.Locale.ENGLISH
            java.lang.String r7 = r7.toUpperCase(r4)
        La9:
            int[] r4 = Re.v4.f18168a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            switch(r1) {
                case 1: goto Le5;
                case 2: goto Ldc;
                case 3: goto Ld3;
                case 4: goto Lca;
                case 5: goto Lc1;
                case 6: goto Lb5;
                default: goto Lb4;
            }
        Lb4:
            goto L106
        Lb5:
            if (r8 != 0) goto Lb8
            goto L106
        Lb8:
            boolean r7 = r8.contains(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Lc1:
            boolean r7 = r7.equals(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Lca:
            boolean r7 = r7.contains(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Ld3:
            boolean r7 = r7.endsWith(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Ldc:
            boolean r7 = r7.startsWith(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Le5:
            if (r5 != 0) goto Le8
            goto L106
        Le8:
            if (r3 == 0) goto Lec
            r8 = 0
            goto Lee
        Lec:
            r8 = 66
        Lee:
            java.util.regex.Pattern r8 = java.util.regex.Pattern.compile(r5, r8)     // Catch: java.util.regex.PatternSyntaxException -> Lff
            java.util.regex.Matcher r7 = r8.matcher(r7)     // Catch: java.util.regex.PatternSyntaxException -> Lff
            boolean r7 = r7.matches()     // Catch: java.util.regex.PatternSyntaxException -> Lff
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.util.regex.PatternSyntaxException -> Lff
            return r7
        Lff:
            java.lang.String r7 = "Invalid regular expression in REGEXP audience filter. expression"
            Re.o0 r8 = r9.f17994j
            r8.a(r5, r7)
        L106:
            return r0
    }

    public static java.lang.Boolean e(java.math.BigDecimal r8, com.google.android.gms.internal.measurement.C4638l1 r9, double r10) {
            p283ne.C5538m.h(r9)
            boolean r0 = r9.z()
            r1 = 0
            if (r0 == 0) goto L119
            com.google.android.gms.internal.measurement.l1$b r0 = r9.t()
            com.google.android.gms.internal.measurement.l1$b r2 = com.google.android.gms.internal.measurement.C4638l1.b.zza
            if (r0 != r2) goto L14
            goto L119
        L14:
            com.google.android.gms.internal.measurement.l1$b r0 = r9.t()
            com.google.android.gms.internal.measurement.l1$b r2 = com.google.android.gms.internal.measurement.C4638l1.b.zze
            if (r0 != r2) goto L2a
            boolean r0 = r9.D()
            if (r0 == 0) goto L119
            boolean r0 = r9.C()
            if (r0 != 0) goto L32
            goto L119
        L2a:
            boolean r0 = r9.A()
            if (r0 != 0) goto L32
            goto L119
        L32:
            com.google.android.gms.internal.measurement.l1$b r0 = r9.t()
            com.google.android.gms.internal.measurement.l1$b r3 = r9.t()
            if (r3 != r2) goto L67
            java.lang.String r3 = r9.x()
            boolean r3 = Re.j4.S(r3)
            if (r3 == 0) goto L119
            java.lang.String r3 = r9.w()
            boolean r3 = Re.j4.S(r3)
            if (r3 != 0) goto L52
            goto L119
        L52:
            java.math.BigDecimal r3 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L119
            java.lang.String r4 = r9.x()     // Catch: java.lang.NumberFormatException -> L119
            r3.<init>(r4)     // Catch: java.lang.NumberFormatException -> L119
            java.math.BigDecimal r4 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L119
            java.lang.String r9 = r9.w()     // Catch: java.lang.NumberFormatException -> L119
            r4.<init>(r9)     // Catch: java.lang.NumberFormatException -> L119
            r9 = r3
            r3 = r1
            goto L7e
        L67:
            java.lang.String r3 = r9.v()
            boolean r3 = Re.j4.S(r3)
            if (r3 != 0) goto L73
            goto L119
        L73:
            java.math.BigDecimal r3 = new java.math.BigDecimal     // Catch: java.lang.NumberFormatException -> L119
            java.lang.String r9 = r9.v()     // Catch: java.lang.NumberFormatException -> L119
            r3.<init>(r9)     // Catch: java.lang.NumberFormatException -> L119
            r9 = r1
            r4 = r9
        L7e:
            if (r0 != r2) goto L84
            if (r9 != 0) goto L86
            goto L119
        L84:
            if (r3 == 0) goto L119
        L86:
            int[] r2 = Re.v4.f18169b
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 0
            r5 = 1
            if (r0 == r5) goto L10b
            r6 = 2
            if (r0 == r6) goto Lfd
            r7 = 3
            if (r0 == r7) goto Lb3
            r10 = 4
            if (r0 == r10) goto L9d
            goto L119
        L9d:
            if (r9 != 0) goto La1
            goto L119
        La1:
            int r9 = r8.compareTo(r9)
            if (r9 < 0) goto Lae
            int r8 = r8.compareTo(r4)
            if (r8 > 0) goto Lae
            r2 = r5
        Lae:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        Lb3:
            if (r3 == 0) goto L119
            r0 = 0
            int r9 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r9 == 0) goto Lf1
            java.math.BigDecimal r9 = new java.math.BigDecimal
            r9.<init>(r10)
            java.math.BigDecimal r0 = new java.math.BigDecimal
            r0.<init>(r6)
            java.math.BigDecimal r9 = r9.multiply(r0)
            java.math.BigDecimal r9 = r3.subtract(r9)
            int r9 = r8.compareTo(r9)
            if (r9 <= 0) goto Lec
            java.math.BigDecimal r9 = new java.math.BigDecimal
            r9.<init>(r10)
            java.math.BigDecimal r10 = new java.math.BigDecimal
            r10.<init>(r6)
            java.math.BigDecimal r9 = r9.multiply(r10)
            java.math.BigDecimal r9 = r3.add(r9)
            int r8 = r8.compareTo(r9)
            if (r8 >= 0) goto Lec
            r2 = r5
        Lec:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        Lf1:
            int r8 = r8.compareTo(r3)
            if (r8 != 0) goto Lf8
            r2 = r5
        Lf8:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        Lfd:
            if (r3 == 0) goto L119
            int r8 = r8.compareTo(r3)
            if (r8 <= 0) goto L106
            r2 = r5
        L106:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        L10b:
            if (r3 == 0) goto L119
            int r8 = r8.compareTo(r3)
            if (r8 >= 0) goto L114
            r2 = r5
        L114:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            return r8
        L119:
            return r1
    }

    public abstract int a();

    public abstract boolean f();

    public abstract boolean g();
}
