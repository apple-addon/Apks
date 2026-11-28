package Ei;

import Hi.C1221u;
import Vi.C2611h;
import kotlin.Unit;
import p348qj.C6249l;
import p348qj.C6251n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3402b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f3401a = i10;
        this.f3402b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f3401a) {
            case 0:
                p087dj.c fqName = (p087dj.c) obj;
                kotlin.jvm.internal.l.g(fqName, "fqName");
                return new C1221u(((H) this.f3402b).f3406b, fqName);
            case 1:
                Vi.Z.a.C0253a function = (Vi.Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Vi.Q.f24269b;
                String str = (String) this.f3402b;
                function.a(str, c2611h);
                function.a(str, c2611h);
                function.b(str, Vi.Q.f24268a);
                return Unit.f62964a;
            default:
                int iIntValue = ((Number) obj).intValue();
                C6251n c6251n = ((p348qj.N) this.f3402b).f74411a;
                p087dj.b bVarA = p348qj.F.a(c6251n.f74462b, iIntValue);
                boolean z10 = bVarA.f56895c;
                C6249l c6249l = c6251n.f74461a;
                return z10 ? c6249l.b(bVarA) : C1087u.b(c6249l.f74442b, bVarA);
        }
    }
}
