package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends p082de.C4929h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p060ce.C3205e f37215a;

    public U(p060ce.C3205e r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f37215a = r1
            r0.<init>()
            return
    }

    @Override // p082de.C4929h.a
    public final void onStatusUpdated() {
            r3 = this;
            ce.e r3 = r3.f37215a
            de.h r0 = r3.f37265j
            if (r0 == 0) goto Lb
            be.p r0 = r0.g()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.google.android.gms.internal.cast.n5 r3 = r3.f37267m
            if (r3 == 0) goto L33
            if (r0 != 0) goto L13
            goto L33
        L13:
            com.google.android.gms.internal.cast.G6 r3 = r3.f53215a
            com.google.android.gms.internal.cast.b r3 = r3.b()
            com.google.android.gms.internal.cast.R3 r1 = new com.google.android.gms.internal.cast.R3
            r1.<init>(r0)
            com.google.android.gms.internal.cast.o4 r0 = new com.google.android.gms.internal.cast.o4
            r0.<init>(r1)
            com.google.android.gms.internal.cast.o4 r1 = r3.f53076m
            if (r1 == 0) goto L2d
            int r1 = r1.f53228a
            r2 = 2
            if (r1 != r2) goto L2d
            goto L33
        L2d:
            long r1 = r3.f53072h
            r0.f53230c = r1
            r3.f53076m = r0
        L33:
            return
    }

    @Override // p082de.C4929h.a
    public final void zza(java.lang.String r2, long r3, int r5, long r6, long r8) {
            r1 = this;
            ce.e r1 = r1.f37215a
            com.google.android.gms.internal.cast.n5 r1 = r1.f37267m
            if (r1 == 0) goto L27
            com.google.android.gms.internal.cast.G6 r1 = r1.f53215a
            com.google.android.gms.internal.cast.b r1 = r1.b()
            com.google.android.gms.internal.cast.j0 r0 = new com.google.android.gms.internal.cast.j0
            r0.<init>(r2)
            r0.f53165b = r3
            r0.f53166c = r5
            r0.f53167d = r6
            r0.f53168e = r8
            com.google.android.gms.internal.cast.k0 r2 = new com.google.android.gms.internal.cast.k0
            r2.<init>(r0)
            long r3 = r1.f53072h
            r2.f53179f = r3
            java.util.List r1 = r1.f53068d
            r1.add(r2)
        L27:
            return
    }
}
