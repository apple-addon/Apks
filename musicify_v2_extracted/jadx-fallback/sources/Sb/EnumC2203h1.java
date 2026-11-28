package Sb;

/* JADX INFO: renamed from: Sb.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2203h1 extends java.lang.Enum<Sb.EnumC2203h1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.EnumC2203h1[] $VALUES = null;
    public static final Sb.EnumC2203h1 FAIL_RETRY_SUGGESTED = null;
    public static final Sb.EnumC2203h1 NETWORK_FAIL = null;

    static {
            Sb.h1 r0 = new Sb.h1
            java.lang.String r1 = "NETWORK_FAIL"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.EnumC2203h1.NETWORK_FAIL = r0
            Sb.h1 r1 = new Sb.h1
            java.lang.String r2 = "FAIL_RETRY_SUGGESTED"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.EnumC2203h1.FAIL_RETRY_SUGGESTED = r1
            Sb.h1[] r0 = new Sb.EnumC2203h1[]{r0, r1}
            Sb.EnumC2203h1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.EnumC2203h1.$ENTRIES = r0
            return
    }

    public EnumC2203h1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.EnumC2203h1 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.h1> r0 = Sb.EnumC2203h1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.h1 r1 = (Sb.EnumC2203h1) r1
            return r1
    }

    public static Sb.EnumC2203h1[] values() {
            Sb.h1[] r0 = Sb.EnumC2203h1.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.h1[] r0 = (Sb.EnumC2203h1[]) r0
            return r0
    }
}
