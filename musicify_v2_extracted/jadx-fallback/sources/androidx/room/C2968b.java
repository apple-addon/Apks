package androidx.room;

/* JADX INFO: renamed from: androidx.room.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2968b implements p295o5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p295o5.c f33724a;

    public C2968b(p295o5.c r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f33724a = r2
            return
    }

    @Override // p295o5.c
    public final void A(int r1, byte[] r2) {
            r0 = this;
            o5.c r0 = r0.f33724a
            r0.A(r1, r2)
            return
    }

    @Override // p295o5.c
    public final void B(int r1) {
            r0 = this;
            o5.c r0 = r0.f33724a
            r0.B(r1)
            return
    }

    @Override // p295o5.c
    public final boolean H0() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r1.<init>(r0)
            throw r1
    }

    @Override // p295o5.c
    public final void J(int r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            o5.c r1 = r1.f33724a
            r1.J(r2, r3)
            return
    }

    @Override // p295o5.c
    public final boolean N(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r0.<init>(r1)
            throw r0
    }

    @Override // p295o5.c
    public final int R() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r1.<init>(r0)
            throw r1
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r1.<init>(r0)
            throw r1
    }

    @Override // p295o5.c
    public final void f(int r1, double r2) {
            r0 = this;
            o5.c r0 = r0.f33724a
            r0.f(r1, r2)
            return
    }

    @Override // p295o5.c
    public final byte[] i0(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r0.<init>(r1)
            throw r0
    }

    @Override // p295o5.c
    public final long n0(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r0.<init>(r1)
            throw r0
    }

    @Override // p295o5.c
    public final boolean p0() {
            r0 = this;
            o5.c r0 = r0.f33724a
            boolean r0 = r0.p0()
            return r0
    }

    @Override // p295o5.c
    public final void reset() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r1.<init>(r0)
            throw r1
    }

    @Override // p295o5.c
    public final java.lang.String s0(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r0.<init>(r1)
            throw r0
    }

    @Override // p295o5.c
    public final void y(int r1, long r2) {
            r0 = this;
            o5.c r0 = r0.f33724a
            r0.y(r1, r2)
            return
    }

    @Override // p295o5.c
    public final java.lang.String y0(int r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Only bind*() calls are allowed on the RoomRawQuery received statement."
            r0.<init>(r1)
            throw r0
    }
}
