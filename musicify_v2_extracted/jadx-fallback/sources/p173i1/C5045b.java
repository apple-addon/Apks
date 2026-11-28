package p173i1;

/* JADX INFO: renamed from: i1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5045b implements p173i1.InterfaceC5062t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59477b;

    public C5045b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f59477b = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L23
        L3:
            if (r3 == 0) goto La
            java.lang.Class r0 = r3.getClass()
            goto Lb
        La:
            r0 = 0
        Lb:
            java.lang.Class<i1.b> r1 = p173i1.C5045b.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L14
            goto L21
        L14:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType"
            kotlin.jvm.internal.l.e(r3, r0)
            i1.b r3 = (p173i1.C5045b) r3
            int r2 = r2.f59477b
            int r3 = r3.f59477b
            if (r2 == r3) goto L23
        L21:
            r2 = 0
            return r2
        L23:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f59477b
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidPointerIcon(type="
            r0.<init>(r1)
            int r2 = r2.f59477b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
