package Vi;

import Nj.C1709l;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24250b;

    public /* synthetic */ E(Object obj, int i10) {
        this.f24249a = i10;
        this.f24250b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24250b;
        switch (this.f24249a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) obj2, Q.f24270c);
                break;
            case 1:
                p496yb.d response = (p496yb.d) obj;
                kotlin.jvm.internal.l.g(response, "response");
                C1709l c1709l = (C1709l) obj2;
                if (!c1709l.w()) {
                    c1709l.resumeWith(response);
                }
                break;
            default:
                Objects.toString((Throwable) obj);
                ((nk.e) obj2).cancel();
                break;
        }
        return Unit.f62964a;
    }
}
