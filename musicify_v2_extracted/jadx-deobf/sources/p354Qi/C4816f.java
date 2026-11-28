package p354Qi;

import bi.C10083v;
import dj.C18164c;
import dj.C18167f;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p128Fj.C1456e;
import p128Fj.C1468q;
import p128Fj.C1471t;
import p128Fj.C1475x;
import p312Oi.C4523d;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;
import tj.InterfaceC23365h;

/* JADX INFO: renamed from: Qi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4816f implements InterfaceC1441g {

    /* JADX INFO: renamed from: a */
    public final C4819i f16098a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6843d f16099b;

    /* JADX INFO: renamed from: c */
    public final boolean f16100c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23365h<InterfaceC6840a, InterfaceC1436b> f16101d;

    public C4816f(C4819i c10, InterfaceC6843d annotationOwner, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(annotationOwner, "annotationOwner");
        this.f16098a = c10;
        this.f16099b = annotationOwner;
        this.f16100c = z10;
        this.f16101d = c10.f16106a.f16071a.m29659f(new C4815e(this, 0));
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: c0 */
    public final boolean mo2478c0(C18164c c18164c) {
        return InterfaceC1441g.b.m2481b(this, c18164c);
    }

    @Override // p127Fi.InterfaceC1441g
    public final boolean isEmpty() {
        return this.f16099b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC1436b> iterator() {
        InterfaceC6843d interfaceC6843d = this.f16099b;
        C1475x c1475xM2516H = C1471t.m2516H(C10083v.m14430Q(interfaceC6843d.getAnnotations()), this.f16101d);
        C18167f c18167f = C4523d.f15359a;
        return new C1456e.a(C1471t.m2511C(C1471t.m2519K(c1475xM2516H, C4523d.m6847a(C0428s.a.f1524m, interfaceC6843d, this.f16098a)), new C1468q(0)));
    }

    @Override // p127Fi.InterfaceC1441g
    /* JADX INFO: renamed from: x */
    public final InterfaceC1436b mo2479x(C18164c fqName) {
        InterfaceC1436b interfaceC1436bInvoke;
        C19981l.m26525g(fqName, "fqName");
        InterfaceC6843d interfaceC6843d = this.f16099b;
        InterfaceC6840a interfaceC6840aMo5224x = interfaceC6843d.mo5224x(fqName);
        if (interfaceC6840aMo5224x != null && (interfaceC1436bInvoke = this.f16101d.invoke(interfaceC6840aMo5224x)) != null) {
            return interfaceC1436bInvoke;
        }
        C18167f c18167f = C4523d.f15359a;
        return C4523d.m6847a(fqName, interfaceC6843d, this.f16098a);
    }
}
