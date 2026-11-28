package p139g7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p496yb.c f58651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p496yb.d, kotlin.Unit> f58652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g7.b.a f58653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f58654d;

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public a(p496yb.c r2, p308oi.l r3, g7.b.a r4, android.os.Bundle r5, int r6) {
            r1 = this;
            r0 = r6 & 4
            if (r0 == 0) goto L6
            g7.b$a r4 = g7.b.a.ORGANIC
        L6:
            r6 = r6 & 16
            if (r6 == 0) goto Lb
            r5 = 0
        Lb:
            r1.<init>()
            r1.f58651a = r2
            r1.f58652b = r3
            r1.f58653c = r4
            r1.f58654d = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L33
        L3:
            boolean r0 = r3 instanceof p139g7.a
            if (r0 != 0) goto L8
            goto L31
        L8:
            g7.a r3 = (p139g7.a) r3
            yb.c r0 = r3.f58651a
            yb.c r1 = r2.f58651a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L31
        L15:
            oi.l<yb.d, kotlin.Unit> r0 = r2.f58652b
            oi.l<yb.d, kotlin.Unit> r1 = r3.f58652b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L31
        L20:
            g7.b$a r0 = r2.f58653c
            g7.b$a r1 = r3.f58653c
            if (r0 == r1) goto L27
            goto L31
        L27:
            android.os.Bundle r2 = r2.f58654d
            android.os.Bundle r3 = r3.f58654d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L33
        L31:
            r2 = 0
            return r2
        L33:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            yb.c r0 = r3.f58651a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.l<yb.d, kotlin.Unit> r1 = r3.f58652b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 0
            g7.b$a r2 = r3.f58653c
            if (r2 != 0) goto L18
            r2 = r0
            goto L1c
        L18:
            int r2 = r2.hashCode()
        L1c:
            int r1 = r1 + r2
            int r1 = r1 * 961
            android.os.Bundle r3 = r3.f58654d
            if (r3 != 0) goto L24
            goto L28
        L24:
            int r0 = r3.hashCode()
        L28:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProtocolDialogState(dialogToShow="
            r0.<init>(r1)
            yb.c r1 = r2.f58651a
            r0.append(r1)
            java.lang.String r1 = ", dialogActionCallback="
            r0.append(r1)
            oi.l<yb.d, kotlin.Unit> r1 = r2.f58652b
            r0.append(r1)
            java.lang.String r1 = ", dialogContext="
            r0.append(r1)
            g7.b$a r1 = r2.f58653c
            r0.append(r1)
            java.lang.String r1 = ", commerceUiActionCallback=null, signInBundle="
            r0.append(r1)
            android.os.Bundle r2 = r2.f58654d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
