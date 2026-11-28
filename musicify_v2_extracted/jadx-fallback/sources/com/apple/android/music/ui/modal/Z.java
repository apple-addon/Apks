package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f50831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.X f50832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.C4091c0 f50833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f50834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50835e;

    public Z(java.lang.String r1, com.apple.android.music.ui.modal.X r2, com.apple.android.music.ui.modal.C4091c0 r3, p308oi.a<kotlin.Unit> r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f50831a = r1
            r0.f50832b = r2
            r0.f50833c = r3
            r0.f50834d = r4
            r0.f50835e = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3e
        L3:
            boolean r0 = r3 instanceof com.apple.android.music.ui.modal.Z
            if (r0 != 0) goto L8
            goto L3c
        L8:
            com.apple.android.music.ui.modal.Z r3 = (com.apple.android.music.ui.modal.Z) r3
            java.lang.String r0 = r3.f50831a
            java.lang.String r1 = r2.f50831a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L3c
        L15:
            com.apple.android.music.ui.modal.X r0 = r2.f50832b
            com.apple.android.music.ui.modal.X r1 = r3.f50832b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L3c
        L20:
            com.apple.android.music.ui.modal.c0 r0 = r2.f50833c
            com.apple.android.music.ui.modal.c0 r1 = r3.f50833c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L3c
        L2b:
            oi.a<kotlin.Unit> r0 = r2.f50834d
            oi.a<kotlin.Unit> r1 = r3.f50834d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L3c
        L36:
            int r2 = r2.f50835e
            int r3 = r3.f50835e
            if (r2 == r3) goto L3e
        L3c:
            r2 = 0
            return r2
        L3e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f50831a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r1 = 0
            com.apple.android.music.ui.modal.X r2 = r3.f50832b
            if (r2 != 0) goto Lf
            r2 = r1
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.ui.modal.c0 r2 = r3.f50833c
            if (r2 != 0) goto L1c
            r2 = r1
            goto L20
        L1c:
            int r2 = r2.hashCode()
        L20:
            int r0 = r0 + r2
            int r0 = r0 * 31
            oi.a<kotlin.Unit> r2 = r3.f50834d
            if (r2 != 0) goto L28
            goto L2c
        L28:
            int r1 = r2.hashCode()
        L2c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r3 = r3.f50835e
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextMenuItem(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f50831a
            r0.append(r1)
            java.lang.String r1 = ", icon="
            r0.append(r1)
            com.apple.android.music.ui.modal.X r1 = r2.f50832b
            r0.append(r1)
            java.lang.String r1 = ", text="
            r0.append(r1)
            com.apple.android.music.ui.modal.c0 r1 = r2.f50833c
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f50834d
            r0.append(r1)
            java.lang.String r1 = ", pinAction="
            r0.append(r1)
            int r2 = r2.f50835e
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
