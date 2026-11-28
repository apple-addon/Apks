package p283ne;

import O2.j;
import Ve.l;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;
import p221k8.V;
import p227ke.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f65899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f65900b;

    public C(BasePendingResult basePendingResult, l lVar, V v9) {
        this.f65899a = basePendingResult;
        this.f65900b = lVar;
    }

    @Override // ke.h.a
    public final void a(Status status) {
        if (!status.a0()) {
            this.f65900b.a(j.g(status));
            return;
        }
        BasePendingResult basePendingResult = this.f65899a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C5538m.j("Result has already been consumed.", !basePendingResult.f52840i);
        try {
            if (!basePendingResult.f52834c.await(0L, timeUnit)) {
                basePendingResult.e(Status.f52825h);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f52823f);
        }
        C5538m.j("Result is not ready.", basePendingResult.f());
        basePendingResult.i();
        this.f65900b.b(null);
    }
}
