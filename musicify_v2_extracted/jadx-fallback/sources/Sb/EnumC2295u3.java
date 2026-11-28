package Sb;

/* JADX INFO: renamed from: Sb.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2295u3 extends java.lang.Enum<Sb.EnumC2295u3> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.EnumC2295u3[] $VALUES = null;
    public static final Sb.EnumC2295u3 Filled = null;
    public static final Sb.EnumC2295u3 OutlinedKey = null;
    public static final Sb.EnumC2295u3 OutlinedSecondary = null;

    static {
            Sb.u3 r0 = new Sb.u3
            java.lang.String r1 = "Filled"
            r2 = 0
            r0.<init>(r1, r2)
            Sb.EnumC2295u3.Filled = r0
            Sb.u3 r1 = new Sb.u3
            java.lang.String r2 = "OutlinedKey"
            r3 = 1
            r1.<init>(r2, r3)
            Sb.EnumC2295u3.OutlinedKey = r1
            Sb.u3 r2 = new Sb.u3
            java.lang.String r3 = "OutlinedSecondary"
            r4 = 2
            r2.<init>(r3, r4)
            Sb.EnumC2295u3.OutlinedSecondary = r2
            Sb.u3[] r0 = new Sb.EnumC2295u3[]{r0, r1, r2}
            Sb.EnumC2295u3.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.EnumC2295u3.$ENTRIES = r0
            return
    }

    public EnumC2295u3() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Sb.EnumC2295u3 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.u3> r0 = Sb.EnumC2295u3.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.u3 r1 = (Sb.EnumC2295u3) r1
            return r1
    }

    public static Sb.EnumC2295u3[] values() {
            Sb.u3[] r0 = Sb.EnumC2295u3.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.u3[] r0 = (Sb.EnumC2295u3[]) r0
            return r0
    }
}
