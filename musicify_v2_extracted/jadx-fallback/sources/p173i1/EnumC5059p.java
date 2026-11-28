package p173i1;

/* JADX INFO: renamed from: i1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5059p extends java.lang.Enum<p173i1.EnumC5059p> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p173i1.EnumC5059p[] $VALUES = null;
    public static final p173i1.EnumC5059p Final = null;
    public static final p173i1.EnumC5059p Initial = null;
    public static final p173i1.EnumC5059p Main = null;

    static {
            i1.p r0 = new i1.p
            java.lang.String r1 = "Initial"
            r2 = 0
            r0.<init>(r1, r2)
            p173i1.EnumC5059p.Initial = r0
            i1.p r1 = new i1.p
            java.lang.String r2 = "Main"
            r3 = 1
            r1.<init>(r2, r3)
            p173i1.EnumC5059p.Main = r1
            i1.p r2 = new i1.p
            java.lang.String r3 = "Final"
            r4 = 2
            r2.<init>(r3, r4)
            p173i1.EnumC5059p.Final = r2
            i1.p[] r0 = new p173i1.EnumC5059p[]{r0, r1, r2}
            p173i1.EnumC5059p.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p173i1.EnumC5059p.$ENTRIES = r0
            return
    }

    public EnumC5059p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p173i1.EnumC5059p valueOf(java.lang.String r1) {
            java.lang.Class<i1.p> r0 = p173i1.EnumC5059p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            i1.p r1 = (p173i1.EnumC5059p) r1
            return r1
    }

    public static p173i1.EnumC5059p[] values() {
            i1.p[] r0 = p173i1.EnumC5059p.$VALUES
            java.lang.Object r0 = r0.clone()
            i1.p[] r0 = (p173i1.EnumC5059p[]) r0
            return r0
    }
}
