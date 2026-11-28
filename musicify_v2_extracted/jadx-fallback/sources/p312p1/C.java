package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p312p1.C f67778a = null;

    static {
            p1.C r0 = new p1.C
            r0.<init>()
            p312p1.C.f67778a = r0
            return
    }

    public final void a(android.view.View r2, p173i1.InterfaceC5062t r3) {
            r1 = this;
            android.content.Context r1 = r2.getContext()
            boolean r0 = r3 instanceof p173i1.C5044a
            if (r0 == 0) goto Lf
            i1.a r3 = (p173i1.C5044a) r3
            r3.getClass()
            r1 = 0
            goto L22
        Lf:
            boolean r0 = r3 instanceof p173i1.C5045b
            if (r0 == 0) goto L1c
            i1.b r3 = (p173i1.C5045b) r3
            int r3 = r3.f59477b
            android.view.PointerIcon r1 = android.view.PointerIcon.getSystemIcon(r1, r3)
            goto L22
        L1c:
            r3 = 1000(0x3e8, float:1.401E-42)
            android.view.PointerIcon r1 = android.view.PointerIcon.getSystemIcon(r1, r3)
        L22:
            android.view.PointerIcon r3 = r2.getPointerIcon()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 != 0) goto L2f
            r2.setPointerIcon(r1)
        L2f:
            return
    }
}
