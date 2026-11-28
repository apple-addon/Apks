package ne;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;
import ke.AbstractC19927h;
import p296O2.C4315j;
import p452Ve.C7202l;
import p731k8.C19754V;

/* JADX INFO: renamed from: ne.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20809C implements AbstractC19927h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasePendingResult f67555a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7202l f67556b;

    public C20809C(BasePendingResult basePendingResult, C7202l c7202l, C19754V c19754v) {
        this.f67555a = basePendingResult;
        this.f67556b = c7202l;
    }

    @Override // ke.AbstractC19927h.a
    /* JADX INFO: renamed from: a */
    public final void mo26405a(Status status) {
        if (!status.m20342a0()) {
            this.f67556b.m9685a(C4315j.m6552g(status));
            return;
        }
        BasePendingResult basePendingResult = this.f67555a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C20856m.m27429j("Result has already been consumed.", !basePendingResult.f54274i);
        try {
            if (!basePendingResult.f54268c.await(0L, timeUnit)) {
                basePendingResult.m20347e(Status.f54259h);
            }
        } catch (InterruptedException unused) {
            basePendingResult.m20347e(Status.f54257f);
        }
        C20856m.m27429j("Result is not ready.", basePendingResult.m20348f());
        basePendingResult.m20351i();
        this.f67556b.m9686b(null);
    }
}
