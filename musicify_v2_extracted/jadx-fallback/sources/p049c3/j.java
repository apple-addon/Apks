package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum j extends java.lang.Enum<p049c3.j> implements androidx.glance.appwidget.protobuf.C2902z.a {
    private static final /* synthetic */ p049c3.j[] $VALUES = null;
    public static final p049c3.j BACKGROUND_NODE = null;
    public static final int BACKGROUND_NODE_VALUE = 1;
    public static final p049c3.j DEFAULT_IDENTITY = null;
    public static final int DEFAULT_IDENTITY_VALUE = 0;
    public static final p049c3.j UNRECOGNIZED = null;
    private static final androidx.glance.appwidget.protobuf.C2902z.b<p049c3.j> internalValueMap = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.glance.appwidget.protobuf.C2902z.b<p049c3.j> {
    }

    static {
            c3.j r0 = new c3.j
            java.lang.String r1 = "DEFAULT_IDENTITY"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p049c3.j.DEFAULT_IDENTITY = r0
            c3.j r1 = new c3.j
            java.lang.String r2 = "BACKGROUND_NODE"
            r3 = 1
            r1.<init>(r2, r3, r3)
            p049c3.j.BACKGROUND_NODE = r1
            c3.j r2 = new c3.j
            r3 = -1
            java.lang.String r4 = "UNRECOGNIZED"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p049c3.j.UNRECOGNIZED = r2
            c3.j[] r0 = new p049c3.j[]{r0, r1, r2}
            p049c3.j.$VALUES = r0
            c3.j$a r0 = new c3.j$a
            r0.<init>()
            p049c3.j.internalValueMap = r0
            return
    }

    public j(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p049c3.j valueOf(java.lang.String r1) {
            java.lang.Class<c3.j> r0 = p049c3.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            c3.j r1 = (p049c3.j) r1
            return r1
    }

    public static p049c3.j[] values() {
            c3.j[] r0 = p049c3.j.$VALUES
            java.lang.Object r0 = r0.clone()
            c3.j[] r0 = (p049c3.j[]) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.a
    public final int getNumber() {
            r1 = this;
            c3.j r0 = p049c3.j.UNRECOGNIZED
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
