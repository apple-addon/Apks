package Ua;

/* JADX INFO: renamed from: Ua.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2452c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<java.lang.String> f22419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<V0.C2558y> f22420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<android.graphics.Bitmap> f22421c;

    public C2452c() {
            r2 = this;
            r0 = 7
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public /* synthetic */ C2452c(Ua.Q r3, int r4) {
            r2 = this;
            Ua.X$a r0 = Ua.X.a.f22388a
            r1 = r4 & 1
            if (r1 == 0) goto Lc
            Sa.U r3 = new Sa.U
            r1 = 1
            r3.<init>(r1)
        Lc:
            r4 = r4 & 2
            if (r4 == 0) goto L12
            Ua.a r0 = Ua.C2450a.f22410a
        L12:
            Ua.b r4 = Ua.C2451b.f22412a
            r2.<init>(r3, r0, r4)
            return
    }

    public C2452c(p308oi.a<java.lang.String> r2, p308oi.a<V0.C2558y> r3, p308oi.a<android.graphics.Bitmap> r4) {
            r1 = this;
            java.lang.String r0 = "artworkUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "firstColor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f22419a = r2
            r1.f22420b = r3
            r1.f22421c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ua.C2452c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ua.c r5 = (Ua.C2452c) r5
            oi.a<java.lang.String> r1 = r5.f22419a
            oi.a<java.lang.String> r3 = r4.f22419a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            oi.a<V0.y> r1 = r4.f22420b
            oi.a<V0.y> r3 = r5.f22420b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            oi.a<android.graphics.Bitmap> r4 = r4.f22421c
            oi.a<android.graphics.Bitmap> r5 = r5.f22421c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            oi.a<java.lang.String> r0 = r2.f22419a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.a<V0.y> r1 = r2.f22420b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            oi.a<android.graphics.Bitmap> r2 = r2.f22421c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtworkInfo(artworkUrl="
            r0.<init>(r1)
            oi.a<java.lang.String> r1 = r2.f22419a
            r0.append(r1)
            java.lang.String r1 = ", firstColor="
            r0.append(r1)
            oi.a<V0.y> r1 = r2.f22420b
            r0.append(r1)
            java.lang.String r1 = ", bitmap="
            r0.append(r1)
            oi.a<android.graphics.Bitmap> r2 = r2.f22421c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
