package p723k0;

import bi.C10080s;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p048C4.C0558f;
import p253M0.AbstractC3574g;
import p253M0.C3584q;
import p769n0.C20717d;
import p769n0.C20718e;
import p769n0.EnumC20714a;
import p769n0.EnumC20715b;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;

/* JADX INFO: renamed from: k0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19638h {

    /* JADX INFO: renamed from: a */
    public final C20718e<C20717d> f63358a = new C20718e<>(0);

    /* JADX INFO: renamed from: b */
    public final C25512C0 f63359b = C0558f.m1093h(null);

    public C19638h(int i10) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m26207a() {
        C3584q<C20717d> c3584q;
        C25512C0 c25512c0 = this.f63359b;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C20717d c20717d = (C20717d) c25512c0.getValue();
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            if (c20717d != null) {
                C20718e<C20717d> c20718e = this.f63358a;
                C3584q<C20717d> c3584q2 = c20718e.f67313c;
                c3584q2.clear();
                while (true) {
                    c3584q = c20718e.f67312b;
                    if (c3584q2.size() + c3584q.size() <= c20718e.f67311a - 1) {
                        break;
                    } else {
                        C10080s.m14408L(c3584q);
                    }
                }
                c3584q.add(c20717d);
            }
            c25512c0.setValue(null);
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m26208b(C20717d c20717d) {
        C20717d c20717d2;
        C25512C0 c25512c0 = this.f63359b;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        C20717d c20717d3 = null;
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C20717d c20717d4 = (C20717d) c25512c0.getValue();
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            if (c20717d4 == null) {
                c25512c0.setValue(c20717d);
                return;
            }
            if (c20717d4.f67309g && c20717d.f67309g) {
                long j10 = c20717d.f67308f;
                long j11 = c20717d4.f67308f;
                if (j10 >= j11 && j10 - j11 < 5000) {
                    String str = c20717d4.f67305c;
                    if (!C19981l.m26521c(str, "\n") && !C19981l.m26521c(str, "\r\n")) {
                        String str2 = c20717d.f67305c;
                        if (!C19981l.m26521c(str2, "\n") && !C19981l.m26521c(str2, "\r\n")) {
                            EnumC20715b enumC20715b = c20717d.f67310h;
                            EnumC20715b enumC20715b2 = c20717d4.f67310h;
                            if (enumC20715b2 == enumC20715b) {
                                EnumC20715b enumC20715b3 = EnumC20715b.Insert;
                                int i10 = c20717d4.f67303a;
                                int i11 = c20717d.f67303a;
                                if (enumC20715b2 == enumC20715b3 && str.length() + i10 == i11) {
                                    c20717d2 = new C20717d(c20717d4.f67303a, "", C0002c.m10d(str, str2), c20717d4.f67306d, c20717d.f67307e, c20717d4.f67308f, false, 64);
                                } else if (enumC20715b2 == EnumC20715b.Delete && c20717d4.m27279a() == c20717d.m27279a() && (c20717d4.m27279a() == EnumC20714a.Start || c20717d4.m27279a() == EnumC20714a.End)) {
                                    String str3 = c20717d.f67304b;
                                    int length = str3.length() + i11;
                                    String str4 = c20717d4.f67304b;
                                    if (i10 == length) {
                                        c20717d2 = new C20717d(c20717d.f67303a, C0002c.m10d(str3, str4), "", c20717d4.f67306d, c20717d.f67307e, c20717d4.f67308f, false, 64);
                                    } else {
                                        int i12 = c20717d4.f67303a;
                                        if (i12 == i11) {
                                            c20717d3 = new C20717d(i12, C0002c.m10d(str4, str3), "", c20717d4.f67306d, c20717d.f67307e, c20717d4.f67308f, false, 64);
                                        }
                                    }
                                }
                                c20717d3 = c20717d2;
                            }
                        }
                    }
                }
            }
            if (c20717d3 != null) {
                c25512c0.setValue(c20717d3);
            } else {
                m26207a();
                c25512c0.setValue(c20717d);
            }
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }
}
