package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2839l implements androidx.datastore.preferences.protobuf.s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.AbstractC2838k f30725a;

    public C2839l(androidx.datastore.preferences.protobuf.AbstractC2838k r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "output"
            androidx.datastore.preferences.protobuf.C2851y.a(r2, r0)
            r1.f30725a = r2
            r2.f30717a = r1
            return
    }

    public final void a(int r1, androidx.datastore.preferences.protobuf.AbstractC2835h r2) throws java.io.IOException {
            r0 = this;
            androidx.datastore.preferences.protobuf.k r0 = r0.f30725a
            r0.o(r1, r2)
            return
    }

    public final void b(int r2, java.lang.Object r3, androidx.datastore.preferences.protobuf.f0 r4) throws java.io.IOException {
            r1 = this;
            androidx.datastore.preferences.protobuf.Q r3 = (androidx.datastore.preferences.protobuf.Q) r3
            androidx.datastore.preferences.protobuf.k r1 = r1.f30725a
            r0 = 3
            r1.C(r2, r0)
            androidx.datastore.preferences.protobuf.l r0 = r1.f30717a
            r4.h(r3, r0)
            r3 = 4
            r1.C(r2, r3)
            return
    }

    public final void c(int r2, java.lang.Object r3) throws java.io.IOException {
            r1 = this;
            boolean r0 = r3 instanceof androidx.datastore.preferences.protobuf.AbstractC2835h
            androidx.datastore.preferences.protobuf.k r1 = r1.f30725a
            if (r0 == 0) goto Lc
            androidx.datastore.preferences.protobuf.h r3 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r3
            r1.z(r2, r3)
            return
        Lc:
            androidx.datastore.preferences.protobuf.Q r3 = (androidx.datastore.preferences.protobuf.Q) r3
            r1.y(r2, r3)
            return
    }
}
