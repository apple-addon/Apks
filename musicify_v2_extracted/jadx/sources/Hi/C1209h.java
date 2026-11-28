package Hi;

import Vi.C2611h;
import kotlin.Unit;

/* JADX INFO: renamed from: Hi.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1209h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6502b;

    public /* synthetic */ C1209h(Object obj, int i10) {
        this.f6501a = i10;
        this.f6502b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6501a) {
            case 0:
                ((vj.g) obj).f((p388sj.w) this.f6502b);
                return null;
            default:
                Vi.Z.a.C0253a function = (Vi.Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Vi.Q.f24269b;
                String str = (String) this.f6502b;
                function.a(str, c2611h);
                function.a(str, c2611h);
                function.b(str, Vi.Q.f24268a);
                return Unit.f62964a;
        }
    }
}
