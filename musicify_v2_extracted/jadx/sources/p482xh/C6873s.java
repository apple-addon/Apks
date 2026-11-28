package p482xh;

import O.D0;
import O1.s;
import kotlin.coroutines.Continuation;
import p154h1.a;

/* JADX INFO: renamed from: xh.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6873s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6870o<Object> f84091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f84092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D0 f84093c;

    public C6873s(C6870o c6870o, J j10, D0 d10) {
        this.f84091a = c6870o;
        this.f84092b = j10;
        this.f84093c = d10;
    }

    @Override // p154h1.a
    public final Object F1(long j10, Continuation<? super s> continuation) {
        float fB = this.f84093c == D0.Horizontal ? s.b(j10) : s.c(j10);
        C6870o<Object> c6870o = this.f84091a;
        float fG = c6870o.g();
        float fD = c6870o.e().d();
        if (fB >= 0.0f || fG <= fD) {
            j10 = 0;
        } else {
            this.f84092b.invoke(new Float(fB));
        }
        return new s(j10);
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        D0 d10 = this.f84093c;
        D0 d11 = D0.Horizontal;
        float fIntBitsToFloat = d10 == d11 ? Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i10 != 1) {
            return 0L;
        }
        float fD = this.f84091a.d(fIntBitsToFloat);
        return (((long) Float.floatToRawIntBits(d10 == d11 ? fD : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(d10 == D0.Vertical ? fD : 0.0f)) & 4294967295L);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (i10 != 1) {
            return 0L;
        }
        D0 d10 = this.f84093c;
        D0 d11 = D0.Horizontal;
        float fD = this.f84091a.d(d10 == d11 ? Float.intBitsToFloat((int) (j11 >> 32)) : Float.intBitsToFloat((int) (j11 & 4294967295L)));
        float f10 = d10 == d11 ? fD : 0.0f;
        if (d10 != D0.Vertical) {
            fD = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L);
    }

    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super s> continuation) {
        this.f84092b.invoke(new Float(this.f84093c == D0.Horizontal ? s.b(j11) : s.c(j11)));
        return new s(j11);
    }
}
