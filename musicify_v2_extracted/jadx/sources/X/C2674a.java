package X;

import O.D0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: X.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2674a implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2677d f25275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0 f25276b;

    public C2674a(C2677d c2677d, D0 d10) {
        this.f25275a = c2677d;
        this.f25276b = d10;
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        if (i10 != 1) {
            return 0L;
        }
        C2677d c2677d = this.f25275a;
        if (Math.abs(c2677d.m()) <= 1.0E-6d) {
            return 0L;
        }
        D0 d10 = D0.Horizontal;
        D0 d11 = this.f25276b;
        if (Math.abs(Float.intBitsToFloat((int) (d11 == d10 ? j10 >> 32 : j10 & 4294967295L))) <= 0.0f) {
            return 0L;
        }
        float fM = c2677d.m() * c2677d.p();
        float fK = ((c2677d.n().k() + c2677d.n().h()) * (-Math.signum(c2677d.m()))) + fM;
        if (c2677d.m() > 0.0f) {
            fK = fM;
            fM = fK;
        }
        float fIntBitsToFloat = -c2677d.f25242k.e(-p425ui.j.g(Float.intBitsToFloat((int) (d11 == d10 ? j10 >> 32 : j10 & 4294967295L)), fM, fK));
        float fIntBitsToFloat2 = d11 == d10 ? fIntBitsToFloat : Float.intBitsToFloat((int) (j10 >> 32));
        if (d11 != D0.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (i10 != 2) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.f25276b == D0.Horizontal ? j11 >> 32 : 4294967295L & j11)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super O1.s> continuation) {
        return new O1.s(this.f25276b == D0.Vertical ? O1.s.a(0.0f, 0.0f, 2, j11) : O1.s.a(0.0f, 0.0f, 1, j11));
    }
}
