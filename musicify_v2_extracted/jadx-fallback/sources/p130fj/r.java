package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum r extends java.lang.Enum<p130fj.r> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.r[] $VALUES = null;
    public static final p130fj.r ACTUAL = null;
    public static final java.util.Set<p130fj.r> ALL = null;
    public static final java.util.Set<p130fj.r> ALL_EXCEPT_ANNOTATIONS = null;
    public static final p130fj.r ANNOTATIONS = null;
    public static final p130fj.r CONST = null;
    public static final fj.r.a Companion = null;
    public static final p130fj.r DATA = null;
    public static final p130fj.r EXPECT = null;
    public static final p130fj.r FUN = null;
    public static final p130fj.r INLINE = null;
    public static final p130fj.r INNER = null;
    public static final p130fj.r LATEINIT = null;
    public static final p130fj.r MEMBER_KIND = null;
    public static final p130fj.r MODALITY = null;
    public static final p130fj.r OVERRIDE = null;
    public static final p130fj.r VALUE = null;
    public static final p130fj.r VISIBILITY = null;
    private final boolean includeByDefault;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            fj.r r0 = new fj.r
            java.lang.String r1 = "VISIBILITY"
            r14 = 0
            r2 = 1
            r0.<init>(r1, r14, r2)
            p130fj.r.VISIBILITY = r0
            fj.r r1 = new fj.r
            java.lang.String r3 = "MODALITY"
            r1.<init>(r3, r2, r2)
            p130fj.r.MODALITY = r1
            fj.r r3 = new fj.r
            java.lang.String r4 = "OVERRIDE"
            r5 = 2
            r3.<init>(r4, r5, r2)
            p130fj.r.OVERRIDE = r3
            r4 = r3
            fj.r r3 = new fj.r
            java.lang.String r5 = "ANNOTATIONS"
            r6 = 3
            r3.<init>(r5, r6, r14)
            p130fj.r.ANNOTATIONS = r3
            r5 = r4
            fj.r r4 = new fj.r
            java.lang.String r6 = "INNER"
            r7 = 4
            r4.<init>(r6, r7, r2)
            p130fj.r.INNER = r4
            r6 = r5
            fj.r r5 = new fj.r
            java.lang.String r7 = "MEMBER_KIND"
            r8 = 5
            r5.<init>(r7, r8, r2)
            p130fj.r.MEMBER_KIND = r5
            r7 = r6
            fj.r r6 = new fj.r
            java.lang.String r8 = "DATA"
            r9 = 6
            r6.<init>(r8, r9, r2)
            p130fj.r.DATA = r6
            r8 = r7
            fj.r r7 = new fj.r
            java.lang.String r9 = "INLINE"
            r10 = 7
            r7.<init>(r9, r10, r2)
            p130fj.r.INLINE = r7
            r9 = r8
            fj.r r8 = new fj.r
            java.lang.String r10 = "EXPECT"
            r11 = 8
            r8.<init>(r10, r11, r2)
            p130fj.r.EXPECT = r8
            r10 = r9
            fj.r r9 = new fj.r
            java.lang.String r11 = "ACTUAL"
            r12 = 9
            r9.<init>(r11, r12, r2)
            p130fj.r.ACTUAL = r9
            r11 = r10
            fj.r r10 = new fj.r
            java.lang.String r12 = "CONST"
            r13 = 10
            r10.<init>(r12, r13, r2)
            p130fj.r.CONST = r10
            r12 = r11
            fj.r r11 = new fj.r
            java.lang.String r13 = "LATEINIT"
            r15 = 11
            r11.<init>(r13, r15, r2)
            p130fj.r.LATEINIT = r11
            r13 = r12
            fj.r r12 = new fj.r
            java.lang.String r15 = "FUN"
            r14 = 12
            r12.<init>(r15, r14, r2)
            p130fj.r.FUN = r12
            r14 = r13
            fj.r r13 = new fj.r
            java.lang.String r15 = "VALUE"
            r16 = r0
            r0 = 13
            r13.<init>(r15, r0, r2)
            p130fj.r.VALUE = r13
            r2 = r14
            r0 = r16
            fj.r[] r0 = new p130fj.r[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            p130fj.r.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p130fj.r.$ENTRIES = r0
            fj.r$a r0 = new fj.r$a
            r0.<init>()
            p130fj.r.Companion = r0
            fj.r[] r0 = values()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r0.length
            r14 = 0
        Lc0:
            if (r14 >= r2) goto Lce
            r3 = r0[r14]
            boolean r4 = r3.includeByDefault
            if (r4 == 0) goto Lcb
            r1.add(r3)
        Lcb:
            int r14 = r14 + 1
            goto Lc0
        Lce:
            java.util.Set r0 = p042bi.v.R0(r1)
            p130fj.r.ALL_EXCEPT_ANNOTATIONS = r0
            fj.r[] r0 = values()
            java.util.Set r0 = p042bi.n.q0(r0)
            p130fj.r.ALL = r0
            return
    }

    public r(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.includeByDefault = r3
            return
    }

    public static p130fj.r valueOf(java.lang.String r1) {
            java.lang.Class<fj.r> r0 = p130fj.r.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.r r1 = (p130fj.r) r1
            return r1
    }

    public static p130fj.r[] values() {
            fj.r[] r0 = p130fj.r.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.r[] r0 = (p130fj.r[]) r0
            return r0
    }
}
