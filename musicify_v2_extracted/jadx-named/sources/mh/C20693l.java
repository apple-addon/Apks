package mh;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: mh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lmh/l;", "Lo1/Y;", "Lmh/k;", "haze_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final /* data */ class C20693l extends AbstractC20986Y<C20692k> {

    /* JADX INFO: renamed from: a */
    public final C20704w f67245a;

    /* JADX INFO: renamed from: b */
    public final C20705x f67246b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<InterfaceC20696o, Unit> f67247c;

    /* JADX WARN: Multi-variable type inference failed */
    public C20693l(C20704w c20704w, C20705x style, InterfaceC21233l<? super InterfaceC20696o, Unit> interfaceC21233l) {
        C19981l.m26525g(style, "style");
        this.f67245a = c20704w;
        this.f67246b = style;
        this.f67247c = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20692k(this.f67245a, this.f67246b, this.f67247c);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C20692k node = (C20692k) cVar;
        C19981l.m26525g(node, "node");
        node.f67220L = this.f67245a;
        C20705x value = this.f67246b;
        C19981l.m26525g(value, "value");
        if (!C19981l.m26521c(node.f67225V, value)) {
            node.m27248t2(node.f67225V, value);
            node.f67225V = value;
        }
        node.f67221M = this.f67247c;
        node.mo4796u0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20693l)) {
            return false;
        }
        C20693l c20693l = (C20693l) obj;
        return C19981l.m26521c(this.f67245a, c20693l.f67245a) && C19981l.m26521c(this.f67246b, c20693l.f67246b) && C19981l.m26521c(this.f67247c, c20693l.f67247c);
    }

    public final int hashCode() {
        C20704w c20704w = this.f67245a;
        int iHashCode = (this.f67246b.hashCode() + ((c20704w == null ? 0 : c20704w.hashCode()) * 31)) * 31;
        InterfaceC21233l<InterfaceC20696o, Unit> interfaceC21233l = this.f67247c;
        return iHashCode + (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0);
    }

    public final String toString() {
        return "HazeEffectNodeElement(state=" + this.f67245a + ", style=" + this.f67246b + ", block=" + this.f67247c + ")";
    }
}
