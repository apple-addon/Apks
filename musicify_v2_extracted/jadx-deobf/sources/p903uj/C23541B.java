package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1144h;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: uj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23541B implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23563Y f78750a;

    /* JADX INFO: renamed from: b */
    public final List f78751b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20897l f78752c;

    public C23541B(List list, InterfaceC20897l interfaceC20897l, C23561W c23561w, InterfaceC23563Y interfaceC23563Y, boolean z10) {
        this.f78750a = interfaceC23563Y;
        this.f78751b = list;
        this.f78752c = interfaceC20897l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        AbstractC23843g kotlinTypeRefiner = (AbstractC23843g) obj;
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC1144h interfaceC1144hMo1235d = this.f78750a.mo1235d();
        if (interfaceC1144hMo1235d != null) {
            kotlinTypeRefiner.mo30240f(interfaceC1144hMo1235d);
        }
        return null;
    }
}
