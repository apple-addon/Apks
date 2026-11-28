package Ei;

import Nj.C1709l;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3416b;

    public /* synthetic */ L(Object obj, int i10) {
        this.f3415a = i10;
        this.f3416b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f3416b;
        switch (this.f3415a) {
            case 0:
                p087dj.c it = (p087dj.c) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Boolean.valueOf(!it.f56897a.c() && it.b().equals((p087dj.c) obj2));
            case 1:
                Vi.Z.a.C0253a function = (Vi.Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) obj2, Vi.Q.f24269b, Vi.Q.f24270c);
                return Unit.f62964a;
            case 2:
                ((C1709l) obj2).q(new RuntimeException("The request was cancelled"));
                return Unit.f62964a;
            default:
                Yi.p it2 = (Yi.p) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return p021aj.f.a(it2, ((p348qj.N) obj2).f74411a.f74464d);
        }
    }
}
