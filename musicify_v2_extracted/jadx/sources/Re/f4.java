package Re;

import java.util.concurrent.Callable;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f4 implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f17835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c4 f17836b;

    public f4(c4 c4Var, k4 k4Var) {
        this.f17835a = k4Var;
        this.f17836b = c4Var;
    }

    @Override // java.util.concurrent.Callable
    public final String call() throws Exception {
        k4 k4Var = this.f17835a;
        String str = k4Var.f17942a;
        C5538m.h(str);
        c4 c4Var = this.f17836b;
        C2007y1 c2007y1M = c4Var.M(str);
        C2007y1.a aVar = C2007y1.a.ANALYTICS_STORAGE;
        if (c2007y1M.i(aVar) && C2007y1.c(100, k4Var.f17938W).i(aVar)) {
            return c4Var.e(k4Var).g();
        }
        c4Var.j().f17987H.b("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
