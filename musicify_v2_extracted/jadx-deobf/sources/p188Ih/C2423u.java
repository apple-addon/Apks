package p188Ih;

import java.util.Objects;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25949a;
import p353Qh.C4808e;
import p353Qh.EnumC4807d;

/* JADX INFO: renamed from: Ih.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2423u<T, R> extends AbstractC25917c<R> {

    /* JADX INFO: renamed from: b */
    public final T f7906b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends R>> f7907c;

    public C2423u(T t9, InterfaceC0875g<? super T, ? extends InterfaceC25949a<? extends R>> interfaceC0875g) {
        this.f7906b = t9;
        this.f7907c = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        try {
            InterfaceC25949a<? extends R> interfaceC25949aMo32311apply = this.f7907c.mo32311apply(this.f7906b);
            Objects.requireNonNull(interfaceC25949aMo32311apply, "The mapper returned a null Publisher");
            InterfaceC25949a<? extends R> interfaceC25949a = interfaceC25949aMo32311apply;
            if (!(interfaceC25949a instanceof InterfaceC0877i)) {
                interfaceC25949a.mo32265a(interfaceC25920f);
                return;
            }
            try {
                Object obj = ((InterfaceC0877i) interfaceC25949a).get();
                if (obj != null) {
                    interfaceC25920f.mo3781d(new C4808e(interfaceC25920f, obj));
                } else {
                    interfaceC25920f.mo3781d(EnumC4807d.INSTANCE);
                    interfaceC25920f.mo3780b();
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                EnumC4807d.m7085a(th2, interfaceC25920f);
            }
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            EnumC4807d.m7085a(th3, interfaceC25920f);
        }
    }
}
