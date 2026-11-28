package androidx.room;

import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: androidx.room.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9483b implements InterfaceC21052c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21052c f34238a;

    public C9483b(InterfaceC21052c delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f34238a = delegate;
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: A */
    public final void mo13837A(int i10, byte[] bArr) {
        this.f34238a.mo13837A(i10, bArr);
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: B */
    public final void mo13838B(int i10) {
        this.f34238a.mo13838B(i10);
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: H0 */
    public final boolean mo13839H0() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: J */
    public final void mo13840J(int i10, String value) {
        C19981l.m26525g(value, "value");
        this.f34238a.mo13840J(i10, value);
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: N */
    public final boolean mo13841N(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: R */
    public final int mo13842R() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: f */
    public final void mo13843f(int i10, double d10) {
        this.f34238a.mo13843f(i10, d10);
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: i0 */
    public final byte[] mo13844i0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: n0 */
    public final long mo13845n0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: p0 */
    public final boolean mo13846p0() {
        return this.f34238a.mo13846p0();
    }

    @Override // p790o5.InterfaceC21052c
    public final void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: s0 */
    public final String mo13847s0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: y */
    public final void mo13848y(int i10, long j10) {
        this.f34238a.mo13848y(i10, j10);
    }

    @Override // p790o5.InterfaceC21052c
    /* JADX INFO: renamed from: y0 */
    public final String mo13849y0(int i10) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
