package Ri;

import Ei.EnumC1073f;
import Ei.InterfaceC1078k;
import Vi.Z;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18334b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f18333a = i10;
        this.f18334b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18334b;
        switch (this.f18333a) {
            case 0:
                p087dj.f name = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(name, "name");
                ArrayList arrayList = new ArrayList();
                L l = (L) obj2;
                B3.h.e(arrayList, l.f18342g.invoke(name));
                l.n(name, arrayList);
                InterfaceC1078k interfaceC1078kQ = l.q();
                int i10 = p151gj.h.f58874a;
                if (p151gj.h.n(interfaceC1078kQ, EnumC1073f.ANNOTATION_CLASS)) {
                    return p042bi.v.M0(arrayList);
                }
                Qi.i iVar = l.f18337b;
                return p042bi.v.M0(iVar.f15907a.f15890r.c(iVar, arrayList));
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) obj2, Vi.Q.f24269b);
                return Unit.f62964a;
        }
    }
}
