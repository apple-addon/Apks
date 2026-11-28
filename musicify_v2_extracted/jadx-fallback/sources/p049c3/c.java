package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c extends java.lang.Enum<p049c3.c> implements androidx.glance.appwidget.protobuf.C2902z.a {
    private static final /* synthetic */ p049c3.c[] $VALUES = null;
    public static final p049c3.c CROP = null;
    public static final int CROP_VALUE = 2;
    public static final p049c3.c FILL_BOUNDS = null;
    public static final int FILL_BOUNDS_VALUE = 3;
    public static final p049c3.c FIT = null;
    public static final int FIT_VALUE = 1;
    public static final p049c3.c UNRECOGNIZED = null;
    public static final p049c3.c UNSPECIFIED_CONTENT_SCALE = null;
    public static final int UNSPECIFIED_CONTENT_SCALE_VALUE = 0;
    private static final androidx.glance.appwidget.protobuf.C2902z.b<p049c3.c> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.C2902z.b<p049c3.c> {
    }

    static {
            c3.c r0 = new c3.c
            java.lang.String r1 = "UNSPECIFIED_CONTENT_SCALE"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p049c3.c.UNSPECIFIED_CONTENT_SCALE = r0
            c3.c r1 = new c3.c
            java.lang.String r2 = "FIT"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p049c3.c.FIT = r1
            c3.c r2 = new c3.c
            java.lang.String r3 = "CROP"
            r4 = 2
            r2.<init>(r3, r4, r4)
            p049c3.c.CROP = r2
            c3.c r3 = new c3.c
            java.lang.String r4 = "FILL_BOUNDS"
            r5 = 3
            r3.<init>(r4, r5, r5)
            p049c3.c.FILL_BOUNDS = r3
            c3.c r4 = new c3.c
            r5 = -1
            java.lang.String r6 = "UNRECOGNIZED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            p049c3.c.UNRECOGNIZED = r4
            c3.c[] r0 = new p049c3.c[]{r0, r1, r2, r3, r4}
            p049c3.c.$VALUES = r0
            c3.c$a r0 = new c3.c$a
            r0.<init>()
            p049c3.c.internalValueMap = r0
            return
    }

    public c(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p049c3.c valueOf(java.lang.String r1) {
            java.lang.Class<c3.c> r0 = p049c3.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            c3.c r1 = (p049c3.c) r1
            return r1
    }

    public static p049c3.c[] values() {
            c3.c[] r0 = p049c3.c.$VALUES
            java.lang.Object r0 = r0.clone()
            c3.c[] r0 = (p049c3.c[]) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
            r1 = this;
            c3.c r0 = p049c3.c.UNRECOGNIZED
            if (r1 == r0) goto L7
            int r1 = r1.value
            return r1
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't get the number of an unknown enum value."
            r1.<init>(r0)
            throw r1
    }
}
