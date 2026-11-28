package p332Ph;

import p1003zk.InterfaceC25951c;
import p353Qh.EnumC4810g;
import p415Th.InterfaceC6485a;
import p415Th.InterfaceC6488d;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ph.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4663a<T, R> implements InterfaceC6485a<T>, InterfaceC6488d<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6485a<? super R> f15651a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25951c f15652b;

    /* JADX INFO: renamed from: c */
    public InterfaceC6488d<T> f15653c;

    /* JADX INFO: renamed from: d */
    public boolean f15654d;

    /* JADX INFO: renamed from: e */
    public int f15655e;

    public AbstractC4663a(InterfaceC6485a<? super R> interfaceC6485a) {
        this.f15651a = interfaceC6485a;
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        if (this.f15654d) {
            return;
        }
        this.f15654d = true;
        this.f15651a.mo3780b();
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        this.f15652b.cancel();
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        this.f15653c.clear();
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        if (EnumC4810g.m7091n(this.f15652b, interfaceC25951c)) {
            this.f15652b = interfaceC25951c;
            if (interfaceC25951c instanceof InterfaceC6488d) {
                this.f15653c = (InterfaceC6488d) interfaceC25951c;
            }
            this.f15651a.mo3781d(this);
        }
    }

    @Override // p415Th.InterfaceC6487c
    /* JADX INFO: renamed from: g */
    public int mo1814g(int i10) {
        InterfaceC6488d<T> interfaceC6488d = this.f15653c;
        if (interfaceC6488d == null || (i10 & 4) != 0) {
            return 0;
        }
        int iMo1814g = interfaceC6488d.mo1814g(i10);
        if (iMo1814g == 0) {
            return iMo1814g;
        }
        this.f15655e = iMo1814g;
        return iMo1814g;
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return this.f15653c.isEmpty();
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
        if (this.f15654d) {
            C7220a.m9702a(th2);
        } else {
            this.f15654d = true;
            this.f15651a.onError(th2);
        }
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        this.f15652b.mo3783s(j10);
    }
}
