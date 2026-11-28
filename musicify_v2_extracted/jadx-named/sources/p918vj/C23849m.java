package p918vj;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10085x;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p680hj.InterfaceC18965b;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: vj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23849m implements InterfaceC18965b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23572d0 f79682a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21222a<? extends List<? extends AbstractC23594o0>> f79683b;

    /* JADX INFO: renamed from: c */
    public final C23849m f79684c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1143g0 f79685d;

    /* JADX INFO: renamed from: e */
    public final Object f79686e;

    public C23849m() {
        throw null;
    }

    public C23849m(InterfaceC23572d0 projection, InterfaceC21222a<? extends List<? extends AbstractC23594o0>> interfaceC21222a, C23849m c23849m, InterfaceC1143g0 interfaceC1143g0) {
        C19981l.m26525g(projection, "projection");
        this.f79682a = projection;
        this.f79683b = interfaceC21222a;
        this.f79684c = c23849m;
        this.f79685d = interfaceC1143g0;
        this.f79686e = C8535l.m11030a(EnumC8536m.PUBLICATION, new C23846j(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection mo3337b() {
        Collection collection = (List) this.f79686e.getValue();
        if (collection == null) {
            collection = C10085x.f36819a;
        }
        return collection;
    }

    @Override // p680hj.InterfaceC18965b
    /* JADX INFO: renamed from: c */
    public final InterfaceC23572d0 mo25159c() {
        return this.f79682a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final InterfaceC1144h mo1235d() {
        return null;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C23849m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        C23849m c23849m = (C23849m) obj;
        C23849m c23849m2 = this.f79684c;
        if (c23849m2 != null) {
            this = c23849m2;
        }
        C23849m c23849m3 = c23849m.f79684c;
        if (c23849m3 != null) {
            obj = c23849m3;
        }
        return this == obj;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return C10085x.f36819a;
    }

    public final int hashCode() {
        C23849m c23849m = this.f79684c;
        return c23849m != null ? c23849m.hashCode() : super.hashCode();
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        AbstractC23607z type = this.f79682a.getType();
        C19981l.m26524f(type, "getType(...)");
        return C0748c.m1372m(type);
    }

    public final String toString() {
        return "CapturedType(" + this.f79682a + ')';
    }

    public /* synthetic */ C23849m(InterfaceC23572d0 interfaceC23572d0, C23847k c23847k, InterfaceC1143g0 interfaceC1143g0, int i10) {
        this(interfaceC23572d0, (i10 & 2) != 0 ? null : c23847k, (C23849m) null, (i10 & 8) != 0 ? null : interfaceC1143g0);
    }
}
