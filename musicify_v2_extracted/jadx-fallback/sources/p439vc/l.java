package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum l extends java.lang.Enum<p439vc.l> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p439vc.l[] $VALUES = null;
    public static final vc.l.a Companion = null;
    public static final p439vc.l Grid = null;
    public static final p439vc.l ScrollingList = null;
    private static final float scrollListMinHeight = 0.0f;
    private static final float scrollListMinWidth = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            vc.l r0 = new vc.l
            java.lang.String r1 = "ScrollingList"
            r2 = 0
            r0.<init>(r1, r2)
            p439vc.l.ScrollingList = r0
            vc.l r1 = new vc.l
            java.lang.String r2 = "Grid"
            r3 = 1
            r1.<init>(r2, r3)
            p439vc.l.Grid = r1
            vc.l[] r0 = new p439vc.l[]{r0, r1}
            p439vc.l.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p439vc.l.$ENTRIES = r0
            vc.l$a r0 = new vc.l$a
            r0.<init>()
            p439vc.l.Companion = r0
            r0 = 180(0xb4, float:2.52E-43)
            float r0 = (float) r0
            p439vc.l.scrollListMinWidth = r0
            r0 = 144(0x90, float:2.02E-43)
            float r0 = (float) r0
            p439vc.l.scrollListMinHeight = r0
            return
    }

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static final /* synthetic */ float a() {
            float r0 = p439vc.l.scrollListMinHeight
            return r0
    }

    public static final /* synthetic */ float e() {
            float r0 = p439vc.l.scrollListMinWidth
            return r0
    }

    public static p439vc.l valueOf(java.lang.String r1) {
            java.lang.Class<vc.l> r0 = p439vc.l.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            vc.l r1 = (p439vc.l) r1
            return r1
    }

    public static p439vc.l[] values() {
            vc.l[] r0 = p439vc.l.$VALUES
            java.lang.Object r0 = r0.clone()
            vc.l[] r0 = (p439vc.l[]) r0
            return r0
    }
}
