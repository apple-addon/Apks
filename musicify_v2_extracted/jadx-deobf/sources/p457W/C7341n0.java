package p457W;

/* JADX INFO: renamed from: W.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7341n0 {

    /* JADX INFO: renamed from: a */
    public static final float f24873a = 2500;

    /* JADX INFO: renamed from: b */
    public static final float f24874b = 1500;

    /* JADX INFO: renamed from: c */
    public static final float f24875c = 50;

    /* JADX WARN: Code duplicated, block: B:35:0x00c0 A[Catch: h -> 0x0192, TRY_LEAVE, TryCatch #5 {h -> 0x0192, blocks: (B:33:0x00bc, B:35:0x00c0, B:38:0x00ca, B:51:0x00ec, B:53:0x0104, B:57:0x0119, B:61:0x0121), top: B:110:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [I.n, T] */
    /* JADX WARN: Type inference failed for: r13v5, types: [I.n, T] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x016a -> B:108:0x0174). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m9786a(p457W.InterfaceC7333j0 r27, int r28, int r29, p295O1.InterfaceC4289c r30, gi.AbstractC18775c r31) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p457W.C7341n0.m9786a(W.j0, int, int, O1.c, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m9787b(boolean z10, InterfaceC7333j0 interfaceC7333j0, int i10) {
        if (z10) {
            if (interfaceC7333j0.mo8753u() > i10) {
                return true;
            }
            return interfaceC7333j0.mo8753u() == i10 && interfaceC7333j0.mo8752t() > 0;
        }
        if (interfaceC7333j0.mo8753u() < i10) {
            return true;
        }
        return interfaceC7333j0.mo8753u() == i10 && interfaceC7333j0.mo8752t() < 0;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9788c(InterfaceC7333j0 interfaceC7333j0, int i10) {
        return i10 <= interfaceC7333j0.mo8749a() && interfaceC7333j0.mo8753u() <= i10;
    }
}
