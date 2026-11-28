package Ri;

import Vi.Z;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f18356b;

    public /* synthetic */ O(Comparable comparable, int i10) {
        this.f18355a = i10;
        this.f18356b = comparable;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18355a) {
            case 0:
                p288nj.l it = (p288nj.l) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.b((p087dj.f) this.f18356b, Mi.c.WHEN_GET_SUPER_MEMBERS);
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) this.f18356b, Vi.Q.f24269b);
                return Unit.f62964a;
        }
    }
}
