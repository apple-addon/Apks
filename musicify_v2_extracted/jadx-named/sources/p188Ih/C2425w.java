package p188Ih;

import java.util.ArrayList;
import java.util.Collection;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25920f;
import p1000zh.InterfaceC25929o;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1102c;
import p147Gh.InterfaceC1701a;
import p353Qh.EnumC4810g;
import p374Rh.C5434f;
import p374Rh.EnumC5430b;

/* JADX INFO: renamed from: Ih.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2425w<T, U extends Collection<? super T>> extends AbstractC25927m<U> implements InterfaceC1701a<U> {

    /* JADX INFO: renamed from: a */
    public final C2406d f7910a;

    /* JADX INFO: renamed from: b */
    public final EnumC5430b f7911b;

    /* JADX INFO: renamed from: Ih.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC25920f<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super U> f7912a;

        /* JADX INFO: renamed from: b */
        public InterfaceC25951c f7913b;

        /* JADX INFO: renamed from: c */
        public U f7914c;

        public a(InterfaceC25929o<? super U> interfaceC25929o, U u9) {
            this.f7912a = interfaceC25929o;
            this.f7914c = u9;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            this.f7913b = EnumC4810g.CANCELLED;
            this.f7912a.onSuccess(this.f7914c);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            this.f7914c.add(t9);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7913b, interfaceC25951c)) {
                this.f7913b = interfaceC25951c;
                this.f7912a.mo1545a(this);
                interfaceC25951c.mo3783s(Long.MAX_VALUE);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f7913b.cancel();
            this.f7913b = EnumC4810g.CANCELLED;
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f7913b == EnumC4810g.CANCELLED;
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            this.f7914c = null;
            this.f7913b = EnumC4810g.CANCELLED;
            this.f7912a.onError(th2);
        }
    }

    public C2425w(C2406d c2406d) {
        EnumC5430b enumC5430b = EnumC5430b.INSTANCE;
        this.f7910a = c2406d;
        this.f7911b = enumC5430b;
    }

    @Override // p147Gh.InterfaceC1701a
    /* JADX INFO: renamed from: c */
    public final C2424v mo2846c() {
        return new C2424v(this.f7910a, this.f7911b);
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super U> interfaceC25929o) {
        try {
            this.f7911b.getClass();
            ArrayList arrayList = new ArrayList();
            C5434f.a aVar = C5434f.f18538a;
            this.f7910a.m32270g(new a(interfaceC25929o, arrayList));
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            interfaceC25929o.mo1545a(EnumC1102c.INSTANCE);
            interfaceC25929o.onError(th2);
        }
    }
}
