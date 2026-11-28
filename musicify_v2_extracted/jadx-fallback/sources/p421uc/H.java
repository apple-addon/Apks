package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum H extends java.lang.Enum<p421uc.H> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p421uc.H[] $VALUES = null;
    public static final uc.H.a Companion = null;
    public static final p421uc.H HORIZONTAL = null;
    public static final p421uc.H VERTICAL = null;
    private static final float maxHeightHorizontal = 0.0f;
    private static final float minHeightHorizontal = 0.0f;
    private static final float minHeightVertical = 0.0f;
    private static final float minWidthHorizontal = 0.0f;
    private static final float minWidthVertical = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            uc.H r0 = new uc.H
            java.lang.String r1 = "HORIZONTAL"
            r2 = 0
            r0.<init>(r1, r2)
            p421uc.H.HORIZONTAL = r0
            uc.H r1 = new uc.H
            java.lang.String r2 = "VERTICAL"
            r3 = 1
            r1.<init>(r2, r3)
            p421uc.H.VERTICAL = r1
            uc.H[] r0 = new p421uc.H[]{r0, r1}
            p421uc.H.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p421uc.H.$ENTRIES = r0
            uc.H$a r0 = new uc.H$a
            r0.<init>()
            p421uc.H.Companion = r0
            r0 = 220(0xdc, float:3.08E-43)
            float r0 = (float) r0
            p421uc.H.minWidthVertical = r0
            r0 = 224(0xe0, float:3.14E-43)
            float r0 = (float) r0
            p421uc.H.minHeightVertical = r0
            r0 = 460(0x1cc, float:6.45E-43)
            float r0 = (float) r0
            p421uc.H.minWidthHorizontal = r0
            r0 = 302(0x12e, float:4.23E-43)
            float r0 = (float) r0
            p421uc.H.minHeightHorizontal = r0
            r0 = 400(0x190, float:5.6E-43)
            float r0 = (float) r0
            p421uc.H.maxHeightHorizontal = r0
            return
    }

    public H() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static final /* synthetic */ float a() {
            float r0 = p421uc.H.maxHeightHorizontal
            return r0
    }

    public static final /* synthetic */ float e() {
            float r0 = p421uc.H.minHeightHorizontal
            return r0
    }

    public static final /* synthetic */ float g() {
            float r0 = p421uc.H.minHeightVertical
            return r0
    }

    public static final /* synthetic */ float n() {
            float r0 = p421uc.H.minWidthHorizontal
            return r0
    }

    public static final /* synthetic */ float o() {
            float r0 = p421uc.H.minWidthVertical
            return r0
    }

    public static p421uc.H valueOf(java.lang.String r1) {
            java.lang.Class<uc.H> r0 = p421uc.H.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            uc.H r1 = (p421uc.H) r1
            return r1
    }

    public static p421uc.H[] values() {
            uc.H[] r0 = p421uc.H.$VALUES
            java.lang.Object r0 = r0.clone()
            uc.H[] r0 = (p421uc.H[]) r0
            return r0
    }
}
