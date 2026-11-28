package p476Wi;

import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Wi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7487a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final AbstractC7491e f25419a;

    public C7487a(AbstractC7491e abstractC7491e) {
        this.f25419a = abstractC7491e;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC7507u kotlinClass = (InterfaceC7507u) obj;
        C19981l.m26525g(kotlinClass, "kotlinClass");
        AbstractC7491e abstractC7491e = this.f25419a;
        abstractC7491e.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinClass.mo4767c(new C7490d(abstractC7491e, map, kotlinClass, map2));
        return new C7495i(map, map2, map3);
    }
}
