package p447w1;

import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: w1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6546a<T extends p020ai.InterfaceC2826f<? extends java.lang.Boolean>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f80127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f80128b;

    public C6546a(java.lang.String r1, T r2) {
            r0 = this;
            r0.<init>()
            r0.f80127a = r1
            r0.f80128b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p447w1.C6546a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w1.a r5 = (p447w1.C6546a) r5
            java.lang.String r1 = r5.f80127a
            java.lang.String r3 = r4.f80127a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            T extends ai.f<? extends java.lang.Boolean> r4 = r4.f80128b
            T extends ai.f<? extends java.lang.Boolean> r5 = r5.f80128b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            java.lang.String r1 = r2.f80127a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccessibilityAction(label="
            r0.<init>(r1)
            java.lang.String r1 = r2.f80127a
            r0.append(r1)
            java.lang.String r1 = ", action="
            r0.append(r1)
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
