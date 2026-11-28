package p188Ih;

import java.util.ArrayList;
import java.util.Collection;
import p039Bh.C0404b;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p353Qh.C4806c;
import p353Qh.EnumC4807d;
import p353Qh.EnumC4810g;
import p374Rh.C5434f;
import p374Rh.EnumC5430b;

/* JADX INFO: renamed from: Ih.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2424v<T, U extends Collection<? super T>> extends AbstractC2404b<T, U> {

    /* JADX INFO: renamed from: c */
    public final EnumC5430b f7908c;

    /* JADX INFO: renamed from: Ih.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U extends Collection<? super T>> extends C4806c<U> implements InterfaceC25920f<T> {
        private static final long serialVersionUID = -8134157938864266736L;

        /* JADX INFO: renamed from: c */
        public InterfaceC25951c f7909c;

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            m7084e(this.f16056b);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            Collection collection = (Collection) this.f16056b;
            if (collection != null) {
                collection.add(t9);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            set(4);
            this.f16056b = null;
            this.f7909c.cancel();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7909c, interfaceC25951c)) {
                this.f7909c = interfaceC25951c;
                this.f16055a.mo3781d(this);
                interfaceC25951c.mo3783s(Long.MAX_VALUE);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            this.f16056b = null;
            this.f16055a.onError(th2);
        }
    }

    public C2424v(C2406d c2406d, EnumC5430b enumC5430b) {
        super(c2406d);
        this.f7908c = enumC5430b;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        try {
            this.f7908c.getClass();
            T t9 = (T) new ArrayList();
            C5434f.a aVar = C5434f.f18538a;
            a aVar2 = new a(interfaceC25920f);
            aVar2.f16056b = t9;
            this.f7721b.m32270g(aVar2);
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            EnumC4807d.m7085a(th2, interfaceC25920f);
        }
    }
}
