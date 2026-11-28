package p466x0;

/* JADX INFO: renamed from: x0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC6727c0 extends java.lang.Enum<p466x0.EnumC6727c0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p466x0.EnumC6727c0[] $VALUES = null;
    public static final p466x0.EnumC6727c0 Focused = null;
    public static final p466x0.EnumC6727c0 UnfocusedEmpty = null;
    public static final p466x0.EnumC6727c0 UnfocusedNotEmpty = null;

    static {
            x0.c0 r0 = new x0.c0
            java.lang.String r1 = "Focused"
            r2 = 0
            r0.<init>(r1, r2)
            p466x0.EnumC6727c0.Focused = r0
            x0.c0 r1 = new x0.c0
            java.lang.String r2 = "UnfocusedEmpty"
            r3 = 1
            r1.<init>(r2, r3)
            p466x0.EnumC6727c0.UnfocusedEmpty = r1
            x0.c0 r2 = new x0.c0
            java.lang.String r3 = "UnfocusedNotEmpty"
            r4 = 2
            r2.<init>(r3, r4)
            p466x0.EnumC6727c0.UnfocusedNotEmpty = r2
            x0.c0[] r0 = new p466x0.EnumC6727c0[]{r0, r1, r2}
            p466x0.EnumC6727c0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p466x0.EnumC6727c0.$ENTRIES = r0
            return
    }

    public EnumC6727c0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p466x0.EnumC6727c0 valueOf(java.lang.String r1) {
            java.lang.Class<x0.c0> r0 = p466x0.EnumC6727c0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            x0.c0 r1 = (p466x0.EnumC6727c0) r1
            return r1
    }

    public static p466x0.EnumC6727c0[] values() {
            x0.c0[] r0 = p466x0.EnumC6727c0.$VALUES
            java.lang.Object r0 = r0.clone()
            x0.c0[] r0 = (p466x0.EnumC6727c0[]) r0
            return r0
    }
}
