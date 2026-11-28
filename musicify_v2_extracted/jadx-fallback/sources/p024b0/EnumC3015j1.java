package p024b0;

/* JADX INFO: renamed from: b0.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC3015j1 extends java.lang.Enum<p024b0.EnumC3015j1> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p024b0.EnumC3015j1[] $VALUES = null;
    public static final p024b0.EnumC3015j1 Autofill = null;
    public static final p024b0.EnumC3015j1 Copy = null;
    public static final p024b0.EnumC3015j1 Cut = null;
    public static final p024b0.EnumC3015j1 Paste = null;
    public static final p024b0.EnumC3015j1 SelectAll = null;
    private final int drawableId;
    private final java.lang.Object key;
    private final int stringId;

    static {
            b0.j1 r0 = new b0.j1
            java.lang.Object r3 = p090e0.e.f57070a
            java.lang.String r1 = "Cut"
            r2 = 0
            r4 = 17039363(0x1040003, float:2.424458E-38)
            r5 = 16843537(0x1010311, float:2.3695758E-38)
            r0.<init>(r1, r2, r3, r4, r5)
            p024b0.EnumC3015j1.Cut = r0
            b0.j1 r1 = new b0.j1
            java.lang.Object r4 = p090e0.e.f57071b
            java.lang.String r2 = "Copy"
            r3 = 1
            r5 = 17039361(0x1040001, float:2.4244574E-38)
            r6 = 16843538(0x1010312, float:2.369576E-38)
            r1.<init>(r2, r3, r4, r5, r6)
            p024b0.EnumC3015j1.Copy = r1
            b0.j1 r2 = new b0.j1
            java.lang.Object r5 = p090e0.e.f57072c
            java.lang.String r3 = "Paste"
            r4 = 2
            r6 = 17039371(0x104000b, float:2.4244602E-38)
            r7 = 16843539(0x1010313, float:2.3695764E-38)
            r2.<init>(r3, r4, r5, r6, r7)
            p024b0.EnumC3015j1.Paste = r2
            b0.j1 r3 = new b0.j1
            java.lang.Object r6 = p090e0.e.f57073d
            java.lang.String r4 = "SelectAll"
            r5 = 3
            r7 = 17039373(0x104000d, float:2.4244607E-38)
            r8 = 16843646(0x101037e, float:2.3696064E-38)
            r3.<init>(r4, r5, r6, r7, r8)
            p024b0.EnumC3015j1.SelectAll = r3
            b0.j1 r4 = new b0.j1
            java.lang.Object r7 = p090e0.e.f57074e
            java.lang.String r5 = "Autofill"
            r6 = 4
            r8 = 17039386(0x104001a, float:2.4244644E-38)
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            p024b0.EnumC3015j1.Autofill = r4
            b0.j1[] r0 = new p024b0.EnumC3015j1[]{r0, r1, r2, r3, r4}
            p024b0.EnumC3015j1.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p024b0.EnumC3015j1.$ENTRIES = r0
            return
    }

    public EnumC3015j1(java.lang.String r1, int r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.key = r3
            r0.stringId = r4
            r0.drawableId = r5
            return
    }

    public static p024b0.EnumC3015j1 valueOf(java.lang.String r1) {
            java.lang.Class<b0.j1> r0 = p024b0.EnumC3015j1.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            b0.j1 r1 = (p024b0.EnumC3015j1) r1
            return r1
    }

    public static p024b0.EnumC3015j1[] values() {
            b0.j1[] r0 = p024b0.EnumC3015j1.$VALUES
            java.lang.Object r0 = r0.clone()
            b0.j1[] r0 = (p024b0.EnumC3015j1[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.drawableId
            return r0
    }

    public final java.lang.Object e() {
            r0 = this;
            java.lang.Object r0 = r0.key
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.stringId
            return r0
    }
}
