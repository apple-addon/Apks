package Wb;

/* JADX INFO: renamed from: Wb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2667a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H0.h f24860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.player.C3939j f24861c;

    public C2667a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C2667a(long r1, H0.h r3, com.apple.android.music.player.C3939j r4) {
            r0 = this;
            r0.<init>()
            r0.f24859a = r1
            r0.f24860b = r3
            r0.f24861c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L2c
        L3:
            boolean r0 = r5 instanceof Wb.C2667a
            if (r0 != 0) goto L8
            goto L2a
        L8:
            Wb.a r5 = (Wb.C2667a) r5
            long r0 = r5.f24859a
            long r2 = r4.f24859a
            boolean r0 = V0.C2558y.c(r2, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            H0.h r0 = r4.f24860b
            H0.h r1 = r5.f24860b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            com.apple.android.music.player.j r4 = r4.f24861c
            com.apple.android.music.player.j r5 = r5.f24861c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2c
        L2a:
            r4 = 0
            return r4
        L2c:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f24859a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            H0.h r1 = r2.f24860b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            com.apple.android.music.player.j r2 = r2.f24861c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            long r0 = r3.f24859a
            java.lang.String r0 = V0.C2558y.i(r0)
            java.lang.String r1 = "SwipeAction(background="
            java.lang.String r2 = ", icon="
            java.lang.StringBuilder r0 = H.C1151a.h(r1, r0, r2)
            H0.h r1 = r3.f24860b
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            com.apple.android.music.player.j r3 = r3.f24861c
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
