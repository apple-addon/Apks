package p177I6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p072D6.AbstractC0794a;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;

/* JADX INFO: renamed from: I6.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2287V<T> extends AbstractC0794a<T> {

    /* JADX INFO: renamed from: e */
    public static final ExecutorService f7345e = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: c */
    public final InterfaceC1568g f7346c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0136b f7347d;

    public AbstractC2287V(int i10, String str, InterfaceC1568g interfaceC1568g) {
        super(i10, str);
        this.f7346c = interfaceC1568g;
        this.f7347d = null;
        System.currentTimeMillis();
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) f7345e;
        threadPoolExecutor.getActiveCount();
        threadPoolExecutor.getTaskCount();
        threadPoolExecutor.getCompletedTaskCount();
        threadPoolExecutor.getQueue().stream().filter(new C2286U()).count();
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        if (mo3636t()) {
            mo3634u(interfaceC25929o);
            return;
        }
        m1453p();
        InterfaceC0136b interfaceC0136b = this.f7347d;
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            return;
        }
        interfaceC25929o.onError(new C0076b("ERROR Not Ready to Write state: " + this.f7346c.state()));
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: o */
    public final boolean mo1452o() {
        System.currentTimeMillis();
        return this.f7346c.mo2671J();
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: q */
    public final InterfaceC0136b mo1454q() {
        return this.f7347d;
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: s */
    public final void mo1456s(InterfaceC0136b interfaceC0136b) {
        this.f7347d = interfaceC0136b;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo3636t() {
        System.currentTimeMillis();
        return this.f7346c.mo2671J();
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo3634u(InterfaceC25929o<? super T> interfaceC25929o);
}
