package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/L;", "Lo1/Y;", "Li1/T;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class L extends p291o1.Y<p173i1.T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f59440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f59441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f59442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.PointerInputEventHandler f59443d;

    public L(java.lang.Object r3, java.lang.Object r4, java.lang.Object[] r5, androidx.compose.ui.input.pointer.PointerInputEventHandler r6, int r7) {
            r2 = this;
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r7 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r7 = r7 & 4
            if (r7 == 0) goto L10
            r5 = r1
        L10:
            r2.<init>()
            r2.f59440a = r3
            r2.f59441b = r4
            r2.f59442c = r5
            r2.f59443d = r6
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r4 = this;
            i1.T r0 = new i1.T
            java.lang.Object[] r1 = r4.f59442c
            androidx.compose.ui.input.pointer.PointerInputEventHandler r2 = r4.f59443d
            java.lang.Object r3 = r4.f59440a
            java.lang.Object r4 = r4.f59441b
            r0.<init>(r3, r4, r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r5) {
            r4 = this;
            i1.T r5 = (p173i1.T) r5
            java.lang.Object r0 = r5.f59456L
            java.lang.Object r1 = r4.f59440a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            r2 = 1
            r0 = r0 ^ r2
            r5.f59456L = r1
            java.lang.Object r1 = r5.f59457M
            java.lang.Object r3 = r4.f59441b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L19
            r0 = r2
        L19:
            r5.f59457M = r3
            java.lang.Object[] r1 = r5.f59458Q
            java.lang.Object[] r3 = r4.f59442c
            if (r1 == 0) goto L24
            if (r3 != 0) goto L24
            r0 = r2
        L24:
            if (r1 != 0) goto L29
            if (r3 == 0) goto L29
            r0 = r2
        L29:
            if (r1 == 0) goto L34
            if (r3 == 0) goto L34
            boolean r1 = java.util.Arrays.equals(r3, r1)
            if (r1 != 0) goto L34
            r0 = r2
        L34:
            r5.f59458Q = r3
            androidx.compose.ui.input.pointer.PointerInputEventHandler r1 = r5.f59459T
            java.lang.Class r1 = r1.getClass()
            androidx.compose.ui.input.pointer.PointerInputEventHandler r4 = r4.f59443d
            java.lang.Class r3 = r4.getClass()
            if (r1 == r3) goto L45
            goto L46
        L45:
            r2 = r0
        L46:
            if (r2 == 0) goto L4b
            r5.M0()
        L4b:
            r5.f59459T = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p173i1.L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            i1.L r5 = (p173i1.L) r5
            java.lang.Object r1 = r5.f59440a
            java.lang.Object r3 = r4.f59440a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r1 = r4.f59441b
            java.lang.Object r3 = r5.f59441b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Object[] r1 = r4.f59442c
            if (r1 == 0) goto L32
            java.lang.Object[] r3 = r5.f59442c
            if (r3 != 0) goto L2b
            return r2
        L2b:
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L32:
            java.lang.Object[] r1 = r5.f59442c
            if (r1 == 0) goto L37
            return r2
        L37:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r4 = r4.f59443d
            androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = r5.f59443d
            if (r4 != r5) goto L3e
            return r0
        L3e:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f59440a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f59441b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Object[] r2 = r3.f59442c
            if (r2 == 0) goto L22
            int r0 = java.util.Arrays.hashCode(r2)
        L22:
            int r1 = r1 + r0
            int r1 = r1 * 31
            androidx.compose.ui.input.pointer.PointerInputEventHandler r3 = r3.f59443d
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }
}
