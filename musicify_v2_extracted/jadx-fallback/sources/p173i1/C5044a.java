package p173i1;

/* JADX INFO: renamed from: i1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5044a implements p173i1.InterfaceC5062t {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            if (r3 == 0) goto Lb
            java.lang.Class r2 = r3.getClass()
            goto Lc
        Lb:
            r2 = 0
        Lc:
            java.lang.Class<i1.a> r1 = p173i1.C5044a.class
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L16
            r2 = 0
            return r2
        L16:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIcon"
            kotlin.jvm.internal.l.e(r3, r2)
            i1.a r3 = (p173i1.C5044a) r3
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "AndroidPointerIcon(pointerIcon=null)"
            return r0
    }
}
