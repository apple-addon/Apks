package p130fj;

/* JADX INFO: renamed from: fj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC4952a extends java.lang.Enum<p130fj.EnumC4952a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p130fj.EnumC4952a[] $VALUES = null;
    public static final p130fj.EnumC4952a ALWAYS_PARENTHESIZED = null;
    public static final p130fj.EnumC4952a NO_ARGUMENTS = null;
    public static final p130fj.EnumC4952a UNLESS_EMPTY = null;
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;

    static {
            fj.a r0 = new fj.a
            java.lang.String r1 = "NO_ARGUMENTS"
            r2 = 0
            r3 = 3
            r0.<init>(r1, r2, r3)
            p130fj.EnumC4952a.NO_ARGUMENTS = r0
            fj.a r1 = new fj.a
            java.lang.String r2 = "UNLESS_EMPTY"
            r3 = 1
            r4 = 2
            r1.<init>(r2, r3, r4)
            p130fj.EnumC4952a.UNLESS_EMPTY = r1
            fj.a r2 = new fj.a
            java.lang.String r5 = "ALWAYS_PARENTHESIZED"
            r2.<init>(r4, r5, r3, r3)
            p130fj.EnumC4952a.ALWAYS_PARENTHESIZED = r2
            fj.a[] r0 = new p130fj.EnumC4952a[]{r0, r1, r2}
            p130fj.EnumC4952a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p130fj.EnumC4952a.$ENTRIES = r0
            return
    }

    public EnumC4952a(int r1, java.lang.String r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>(r2, r1)
            r0.includeAnnotationArguments = r3
            r0.includeEmptyAnnotationArguments = r4
            return
    }

    public /* synthetic */ EnumC4952a(java.lang.String r3, int r4, int r5) {
            r2 = this;
            r0 = 1
            r5 = r5 & r0
            r1 = 0
            if (r5 == 0) goto L6
            r0 = r1
        L6:
            r2.<init>(r4, r3, r0, r1)
            return
    }

    public static p130fj.EnumC4952a valueOf(java.lang.String r1) {
            java.lang.Class<fj.a> r0 = p130fj.EnumC4952a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            fj.a r1 = (p130fj.EnumC4952a) r1
            return r1
    }

    public static p130fj.EnumC4952a[] values() {
            fj.a[] r0 = p130fj.EnumC4952a.$VALUES
            java.lang.Object r0 = r0.clone()
            fj.a[] r0 = (p130fj.EnumC4952a[]) r0
            return r0
    }

    public final boolean a() {
            r0 = this;
            boolean r0 = r0.includeAnnotationArguments
            return r0
    }

    public final boolean e() {
            r0 = this;
            boolean r0 = r0.includeEmptyAnnotationArguments
            return r0
    }
}
