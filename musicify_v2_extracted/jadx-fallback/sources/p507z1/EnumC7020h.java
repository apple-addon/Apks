package p507z1;

/* JADX INFO: renamed from: z1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC7020h extends java.lang.Enum<p507z1.EnumC7020h> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p507z1.EnumC7020h[] $VALUES = null;
    public static final p507z1.EnumC7020h Clickable = null;
    public static final p507z1.EnumC7020h Link = null;
    public static final p507z1.EnumC7020h Paragraph = null;
    public static final p507z1.EnumC7020h Span = null;
    public static final p507z1.EnumC7020h String = null;
    public static final p507z1.EnumC7020h Url = null;
    public static final p507z1.EnumC7020h VerbatimTts = null;

    static {
            z1.h r0 = new z1.h
            java.lang.String r1 = "Paragraph"
            r2 = 0
            r0.<init>(r1, r2)
            p507z1.EnumC7020h.Paragraph = r0
            z1.h r1 = new z1.h
            java.lang.String r2 = "Span"
            r3 = 1
            r1.<init>(r2, r3)
            p507z1.EnumC7020h.Span = r1
            z1.h r2 = new z1.h
            java.lang.String r3 = "VerbatimTts"
            r4 = 2
            r2.<init>(r3, r4)
            p507z1.EnumC7020h.VerbatimTts = r2
            z1.h r3 = new z1.h
            java.lang.String r4 = "Url"
            r5 = 3
            r3.<init>(r4, r5)
            p507z1.EnumC7020h.Url = r3
            z1.h r4 = new z1.h
            java.lang.String r5 = "Link"
            r6 = 4
            r4.<init>(r5, r6)
            p507z1.EnumC7020h.Link = r4
            z1.h r5 = new z1.h
            java.lang.String r6 = "Clickable"
            r7 = 5
            r5.<init>(r6, r7)
            p507z1.EnumC7020h.Clickable = r5
            z1.h r6 = new z1.h
            java.lang.String r7 = "String"
            r8 = 6
            r6.<init>(r7, r8)
            p507z1.EnumC7020h.String = r6
            z1.h[] r0 = new p507z1.EnumC7020h[]{r0, r1, r2, r3, r4, r5, r6}
            p507z1.EnumC7020h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p507z1.EnumC7020h.$ENTRIES = r0
            return
    }

    public EnumC7020h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p507z1.EnumC7020h valueOf(java.lang.String r1) {
            java.lang.Class<z1.h> r0 = p507z1.EnumC7020h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            z1.h r1 = (p507z1.EnumC7020h) r1
            return r1
    }

    public static p507z1.EnumC7020h[] values() {
            z1.h[] r0 = p507z1.EnumC7020h.$VALUES
            java.lang.Object r0 = r0.clone()
            z1.h[] r0 = (p507z1.EnumC7020h[]) r0
            return r0
    }
}
