package p106Ei;

import dj.C18167f;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p127Fi.InterfaceC1441g;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: Ei.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1134c implements InterfaceC1143g0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 f3440a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1146i f3441b;

    /* JADX INFO: renamed from: c */
    public final int f3442c;

    public C1134c(InterfaceC1143g0 interfaceC1143g0, InterfaceC1146i declarationDescriptor, int i10) {
        C19981l.m26525g(declarationDescriptor, "declarationDescriptor");
        this.f3440a = interfaceC1143g0;
        this.f3441b = declarationDescriptor;
        this.f3442c = i10;
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: B */
    public final EnumC23596p0 mo1861B() {
        EnumC23596p0 enumC23596p0Mo1861B = this.f3440a.mo1861B();
        C19981l.m26524f(enumC23596p0Mo1861B, "getVariance(...)");
        return enumC23596p0Mo1861B;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) this.f3440a.mo1862D0(interfaceC1154m, d10);
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: M */
    public final InterfaceC23369l mo1863M() {
        InterfaceC23369l interfaceC23369lMo1863M = this.f3440a.mo1863M();
        C19981l.m26524f(interfaceC23369lMo1863M, "getStorageManager(...)");
        return interfaceC23369lMo1863M;
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: Q */
    public final boolean mo1864Q() {
        return true;
    }

    @Override // p106Ei.InterfaceC1144h, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1144h mo1846a() {
        return this.f3440a.mo1846a();
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        return this.f3441b;
    }

    @Override // p127Fi.InterfaceC1435a
    public final InterfaceC1441g getAnnotations() {
        return this.f3440a.getAnnotations();
    }

    @Override // p106Ei.InterfaceC1143g0
    public final int getIndex() {
        return this.f3440a.getIndex() + this.f3442c;
    }

    @Override // p106Ei.InterfaceC1150k
    public final C18167f getName() {
        C18167f name = this.f3440a.getName();
        C19981l.m26524f(name, "getName(...)");
        return name;
    }

    @Override // p106Ei.InterfaceC1143g0
    public final List<AbstractC23607z> getUpperBounds() {
        List<AbstractC23607z> upperBounds = this.f3440a.getUpperBounds();
        C19981l.m26524f(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public final InterfaceC1133b0 mo1225h() {
        InterfaceC1133b0 interfaceC1133b0Mo1225h = this.f3440a.mo1225h();
        C19981l.m26524f(interfaceC1133b0Mo1225h, "getSource(...)");
        return interfaceC1133b0Mo1225h;
    }

    @Override // p106Ei.InterfaceC1143g0, p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        InterfaceC23563Y interfaceC23563YMo1227i = this.f3440a.mo1227i();
        C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
        return interfaceC23563YMo1227i;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: m */
    public final AbstractC23547H mo1865m() {
        AbstractC23547H abstractC23547HMo1865m = this.f3440a.mo1865m();
        C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
        return abstractC23547HMo1865m;
    }

    public final String toString() {
        return this.f3440a + "[inner-copy]";
    }

    @Override // p106Ei.InterfaceC1143g0
    /* JADX INFO: renamed from: x */
    public final boolean mo1866x() {
        return this.f3440a.mo1866x();
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this.f3440a.mo1846a();
    }

    @Override // p106Ei.InterfaceC1143g0, p106Ei.InterfaceC1144h, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1143g0 mo1846a() {
        return this.f3440a.mo1846a();
    }
}
