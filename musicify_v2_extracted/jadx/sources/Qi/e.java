package Qi;

import Ui.InterfaceC2500a;
import Vi.C2611h;
import Vi.Q;
import Vi.Z;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15898b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f15897a = i10;
        this.f15898b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f15898b;
        switch (this.f15897a) {
            case 0:
                InterfaceC2500a annotation = (InterfaceC2500a) obj;
                kotlin.jvm.internal.l.g(annotation, "annotation");
                p087dj.f fVar = Oi.d.f15170a;
                f fVar2 = (f) obj2;
                return Oi.d.b(fVar2.f15899a, annotation, fVar2.f15901c);
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Q.f24269b;
                String str = (String) obj2;
                function.a(str, c2611h);
                function.a(str, c2611h);
                function.b(str, Q.f24268a);
                return Unit.f62964a;
        }
    }
}
