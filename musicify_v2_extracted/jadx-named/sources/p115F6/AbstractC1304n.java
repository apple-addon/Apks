package p115F6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p072D6.AbstractC0794a;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;

/* JADX INFO: renamed from: F6.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1304n<T> extends AbstractC0794a<T> {

    /* JADX INFO: renamed from: e */
    public static final ExecutorService f3952e = Executors.newFixedThreadPool(13);

    /* JADX INFO: renamed from: c */
    public final InterfaceC1568g f3953c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0136b f3954d;

    public AbstractC1304n(int i10, String str, InterfaceC1568g interfaceC1568g) {
        super(i10, str);
        this.f3953c = interfaceC1568g;
        this.f3954d = null;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super T> interfaceC25929o) {
        InterfaceC1568g interfaceC1568g = this.f3953c;
        if (interfaceC1568g.mo2672l()) {
            mo2247t(interfaceC25929o);
            return;
        }
        m1453p();
        InterfaceC0136b interfaceC0136b = this.f3954d;
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            return;
        }
        interfaceC25929o.onError(new C0076b("ERROR Not Ready to Read state: " + interfaceC1568g.state()));
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: o */
    public final boolean mo1452o() {
        return this.f3953c.mo2672l();
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: q */
    public final InterfaceC0136b mo1454q() {
        return this.f3954d;
    }

    @Override // p072D6.AbstractC0794a
    /* JADX INFO: renamed from: s */
    public final void mo1456s(InterfaceC0136b interfaceC0136b) {
        this.f3954d = interfaceC0136b;
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo2247t(InterfaceC25929o<? super T> interfaceC25929o);
}
