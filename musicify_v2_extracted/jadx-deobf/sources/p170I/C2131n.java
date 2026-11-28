package p170I;

import p048C4.C0558f;
import p149Gj.C1727r;
import p170I.AbstractC2146s;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: I.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2131n<T, V extends AbstractC2146s> implements InterfaceC25516D1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2077S0<T, V> f6867a;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f6868b;

    /* JADX INFO: renamed from: c */
    public V f6869c;

    /* JADX INFO: renamed from: d */
    public long f6870d;

    /* JADX INFO: renamed from: e */
    public long f6871e;

    /* JADX INFO: renamed from: f */
    public boolean f6872f;

    public /* synthetic */ C2131n(InterfaceC2077S0 interfaceC2077S0, Object obj, AbstractC2146s abstractC2146s, int i10) {
        this(interfaceC2077S0, obj, (i10 & 4) != 0 ? null : abstractC2146s, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: d */
    public final T m3511d() {
        return this.f6867a.mo3466b().invoke(this.f6869c);
    }

    @Override // p984z0.InterfaceC25516D1
    public final T getValue() {
        return this.f6868b.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f6868b.getValue() + ", velocity=" + m3511d() + ", isRunning=" + this.f6872f + ", lastFrameTimeNanos=" + this.f6870d + ", finishedTimeNanos=" + this.f6871e + ')';
    }

    public C2131n(InterfaceC2077S0<T, V> interfaceC2077S0, T t9, V v9, long j10, long j11, boolean z10) {
        V vInvoke;
        this.f6867a = interfaceC2077S0;
        this.f6868b = C0558f.m1093h(t9);
        if (v9 != null) {
            vInvoke = (V) C1727r.m2955e(v9);
        } else {
            vInvoke = interfaceC2077S0.mo3465a().invoke(t9);
            vInvoke.mo3517d();
        }
        this.f6869c = vInvoke;
        this.f6870d = j10;
        this.f6871e = j11;
        this.f6872f = z10;
    }
}
