package p446w0;

import O.D0;
import O1.s;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p154h1.a;
import p308oi.l;

/* JADX INFO: renamed from: w0.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6419h4 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f79210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Float, Unit> f79211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D0 f79212c;

    /* JADX WARN: Multi-variable type inference failed */
    public C6419h4(C6461n4 c6461n4, l<? super Float, Unit> lVar, D0 d10) {
        this.f79210a = c6461n4;
        this.f79211b = lVar;
        this.f79212c = d10;
    }

    @Override // p154h1.a
    public final Object F1(long j10, Continuation<? super s> continuation) {
        float fB = this.f79212c == D0.Horizontal ? s.b(j10) : s.c(j10);
        C6461n4 c6461n4 = this.f79210a;
        float fG = c6461n4.f79432d.g();
        float fD = c6461n4.f79432d.e().d();
        if (fB >= 0.0f || fG <= fD) {
            j10 = 0;
        } else {
            this.f79211b.invoke(new Float(fB));
        }
        return new s(j10);
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f79212c == D0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i10 != 1) {
            return 0L;
        }
        return a(this.f79210a.f79432d.d(fIntBitsToFloat));
    }

    public final long a(float f10) {
        D0 d10 = D0.Horizontal;
        D0 d11 = this.f79212c;
        float f11 = d11 == d10 ? f10 : 0.0f;
        if (d11 != D0.Vertical) {
            f10 = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (i10 == 1) {
            return a(this.f79210a.f79432d.d(Float.intBitsToFloat((int) (this.f79212c == D0.Horizontal ? j11 >> 32 : 4294967295L & j11))));
        }
        return 0L;
    }

    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super s> continuation) {
        this.f79211b.invoke(new Float(this.f79212c == D0.Horizontal ? s.b(j11) : s.c(j11)));
        return new s(j11);
    }
}
