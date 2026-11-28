package T0;

/* JADX INFO: renamed from: T0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC2335c extends java.lang.Enum<T0.EnumC2335c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ T0.EnumC2335c[] $VALUES = null;
    public static final T0.EnumC2335c Cancelled = null;
    public static final T0.EnumC2335c None = null;
    public static final T0.EnumC2335c RedirectCancelled = null;
    public static final T0.EnumC2335c Redirected = null;

    static {
            T0.c r0 = new T0.c
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            T0.EnumC2335c.None = r0
            T0.c r1 = new T0.c
            java.lang.String r2 = "Cancelled"
            r3 = 1
            r1.<init>(r2, r3)
            T0.EnumC2335c.Cancelled = r1
            T0.c r2 = new T0.c
            java.lang.String r3 = "Redirected"
            r4 = 2
            r2.<init>(r3, r4)
            T0.EnumC2335c.Redirected = r2
            T0.c r3 = new T0.c
            java.lang.String r4 = "RedirectCancelled"
            r5 = 3
            r3.<init>(r4, r5)
            T0.EnumC2335c.RedirectCancelled = r3
            T0.c[] r0 = new T0.EnumC2335c[]{r0, r1, r2, r3}
            T0.EnumC2335c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            T0.EnumC2335c.$ENTRIES = r0
            return
    }

    public EnumC2335c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static T0.EnumC2335c valueOf(java.lang.String r1) {
            java.lang.Class<T0.c> r0 = T0.EnumC2335c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            T0.c r1 = (T0.EnumC2335c) r1
            return r1
    }

    public static T0.EnumC2335c[] values() {
            T0.c[] r0 = T0.EnumC2335c.$VALUES
            java.lang.Object r0 = r0.clone()
            T0.c[] r0 = (T0.EnumC2335c[]) r0
            return r0
    }
}
