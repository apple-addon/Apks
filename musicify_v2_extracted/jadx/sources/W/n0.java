package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24552a = 2500;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24553b = 1500;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24554c = 50;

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
    public static final java.lang.Object a(W.InterfaceC2648j0 r27, int r28, int r29, O1.c r30, p150gi.c r31) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W.n0.a(W.j0, int, int, O1.c, gi.c):java.lang.Object");
    }

    public static final boolean b(boolean z10, InterfaceC2648j0 interfaceC2648j0, int i10) {
        if (z10) {
            if (interfaceC2648j0.u() > i10) {
                return true;
            }
            return interfaceC2648j0.u() == i10 && interfaceC2648j0.t() > 0;
        }
        if (interfaceC2648j0.u() < i10) {
            return true;
        }
        return interfaceC2648j0.u() == i10 && interfaceC2648j0.t() < 0;
    }

    public static final boolean c(InterfaceC2648j0 interfaceC2648j0, int i10) {
        return i10 <= interfaceC2648j0.a() && interfaceC2648j0.u() <= i10;
    }
}
