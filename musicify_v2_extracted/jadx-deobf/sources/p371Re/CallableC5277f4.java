package p371Re;

import java.util.concurrent.Callable;
import ne.C20856m;

/* JADX INFO: renamed from: Re.f4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC5277f4 implements Callable<String> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18066a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5259c4 f18067b;

    public CallableC5277f4(C5259c4 c5259c4, C5307k4 c5307k4) {
        this.f18066a = c5307k4;
        this.f18067b = c5259c4;
    }

    @Override // java.util.concurrent.Callable
    public final String call() throws Exception {
        C5307k4 c5307k4 = this.f18066a;
        String str = c5307k4.f18174a;
        C20856m.m27427h(str);
        C5259c4 c5259c4 = this.f18067b;
        C5387y1 c5387y1M7671M = c5259c4.m7671M(str);
        C5387y1.a aVar = C5387y1.a.ANALYTICS_STORAGE;
        if (c5387y1M7671M.m8009i(aVar) && C5387y1.m8003c(100, c5307k4.f18170W).m8009i(aVar)) {
            return c5259c4.m7690e(c5307k4).m7557g();
        }
        c5259c4.mo7589j().f18220H.m7868b("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
