package androidx.room;

/* JADX INFO: renamed from: androidx.room.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2968b implements p295o5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p295o5.c f33724a;

    public C2968b(p295o5.c delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f33724a = delegate;
    }

    @Override // p295o5.c
    public final void A(int i10, byte[] bArr) {
        this.f33724a.A(i10, bArr);
    }

    @Override // p295o5.c
    public final void B(int i10) {
        this.f33724a.B(i10);
    }

    @Override // p295o5.c
    public final boolean H0() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final void J(int i10, String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.f33724a.J(i10, value);
    }

    @Override // p295o5.c
    public final boolean N(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final int R() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final void f(int i10, double d10) {
        this.f33724a.f(i10, d10);
    }

    @Override // p295o5.c
    public final byte[] i0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final long n0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final boolean p0() {
        return this.f33724a.p0();
    }

    @Override // p295o5.c
    public final void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final String s0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p295o5.c
    public final void y(int i10, long j10) {
        this.f33724a.y(i10, j10);
    }

    @Override // p295o5.c
    public final String y0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
