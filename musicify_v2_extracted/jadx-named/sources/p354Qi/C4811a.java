package p354Qi;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1142g;
import p127Fi.InterfaceC1441g;
import p291Ni.C4037x;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Qi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4811a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C4819i f16066a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1142g f16067b;

    public C4811a(C4819i c4819i, InterfaceC1142g interfaceC1142g) {
        this.f16066a = c4819i;
        this.f16067b = interfaceC1142g;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC1441g additionalAnnotations = this.f16067b.getAnnotations();
        C4819i c4819i = this.f16066a;
        C19981l.m26525g(c4819i, "<this>");
        C19981l.m26525g(additionalAnnotations, "additionalAnnotations");
        C4813c c4813c = c4819i.f16106a;
        return c4813c.f16087q.m6094b((C4037x) c4819i.f16108c.getValue(), additionalAnnotations);
    }
}
