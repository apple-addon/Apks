package p332Ph;

import java.util.concurrent.atomic.AtomicReference;
import p039Bh.C0405c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p188Ih.C2406d;
import p353Qh.EnumC4810g;
import p374Rh.EnumC5433e;
import p415Th.C6492h;
import p415Th.C6493i;
import p415Th.InterfaceC6488d;
import p415Th.InterfaceC6491g;

/* JADX INFO: renamed from: Ph.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4665c<T> extends AtomicReference<InterfaceC25951c> implements InterfaceC25920f<T>, InterfaceC25951c {
    private static final long serialVersionUID = 22876611072430776L;

    /* JADX INFO: renamed from: a */
    public final C2406d.a f15661a;

    /* JADX INFO: renamed from: b */
    public final int f15662b;

    /* JADX INFO: renamed from: c */
    public final int f15663c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC6491g<T> f15664d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f15665e;

    /* JADX INFO: renamed from: f */
    public long f15666f;

    /* JADX INFO: renamed from: g */
    public int f15667g;

    public C4665c(C2406d.a aVar, int i10) {
        this.f15661a = aVar;
        this.f15662b = i10;
        this.f15663c = i10;
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
        C2406d.a aVar = this.f15661a;
        aVar.getClass();
        this.f15665e = true;
        aVar.m3788e();
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: c */
    public final void mo3785c(T t9) {
        if (this.f15667g != 0) {
            this.f15661a.m3788e();
            return;
        }
        C2406d.a aVar = this.f15661a;
        aVar.getClass();
        if (this.f15664d.offer(t9)) {
            aVar.m3788e();
            return;
        }
        EnumC4810g.m7088a(this);
        if (aVar.f7763f.m8056c(new C0405c("Could not emit value due to lack of requests"))) {
            this.f15665e = true;
            if (aVar.f7762e != EnumC5433e.END) {
                aVar.f7766j.cancel();
            }
            aVar.m3788e();
        }
    }

    @Override // p1003zk.InterfaceC25951c
    public final void cancel() {
        EnumC4810g.m7088a(this);
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        if (EnumC4810g.m7089e(this, interfaceC25951c)) {
            if (interfaceC25951c instanceof InterfaceC6488d) {
                InterfaceC6488d interfaceC6488d = (InterfaceC6488d) interfaceC25951c;
                int iMo1814g = interfaceC6488d.mo1814g(3);
                if (iMo1814g == 1) {
                    this.f15667g = iMo1814g;
                    this.f15664d = interfaceC6488d;
                    this.f15665e = true;
                    C2406d.a aVar = this.f15661a;
                    aVar.getClass();
                    this.f15665e = true;
                    aVar.m3788e();
                    return;
                }
                if (iMo1814g == 2) {
                    this.f15667g = iMo1814g;
                    this.f15664d = interfaceC6488d;
                    int i10 = this.f15662b;
                    interfaceC25951c.mo3783s(i10 >= 0 ? i10 : Long.MAX_VALUE);
                    return;
                }
            }
            int i11 = this.f15662b;
            this.f15664d = i11 < 0 ? new C6493i<>(-i11) : new C6492h<>(i11);
            int i12 = this.f15662b;
            interfaceC25951c.mo3783s(i12 >= 0 ? i12 : Long.MAX_VALUE);
        }
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
        C2406d.a aVar = this.f15661a;
        if (aVar.f7763f.m8056c(th2)) {
            this.f15665e = true;
            if (aVar.f7762e != EnumC5433e.END) {
                aVar.f7766j.cancel();
            }
            aVar.m3788e();
        }
    }

    @Override // p1003zk.InterfaceC25951c
    /* JADX INFO: renamed from: s */
    public final void mo3783s(long j10) {
        if (this.f15667g != 1) {
            long j11 = this.f15666f + j10;
            if (j11 < this.f15663c) {
                this.f15666f = j11;
            } else {
                this.f15666f = 0L;
                get().mo3783s(j11);
            }
        }
    }
}
