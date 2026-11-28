package p082de;

import J3.C1334e;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.TimerTask;
import p146ge.C4992a;
import p227ke.k;
import p227ke.l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4925d f56759a;

    public O(C4925d c4925d) {
        Objects.requireNonNull(c4925d);
        this.f56759a = c4925d;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResultA;
        final C4925d c4925d = this.f56759a;
        ArrayDeque arrayDeque = c4925d.f56786h;
        if (arrayDeque.isEmpty() || c4925d.l != null || c4925d.f56780b == 0) {
            return;
        }
        int[] iArrE = C4992a.e(arrayDeque);
        C4929h c4929h = c4925d.f56781c;
        c4929h.getClass();
        C5538m.d("Must be called from the main thread.");
        if (c4929h.B()) {
            C4938q c4938q = new C4938q(c4929h, iArrE);
            C4929h.D(c4938q);
            basePendingResultA = c4938q;
        } else {
            basePendingResultA = C4929h.A();
        }
        c4925d.l = basePendingResultA;
        basePendingResultA.h(new l() { // from class: de.Q
            @Override // p227ke.l
            public final void a(k kVar) {
                C4925d c4925d2 = c4925d;
                c4925d2.getClass();
                Status statusD = ((C4929h.c) kVar).d();
                int i10 = statusD.f52827a;
                if (i10 != 0) {
                    StringBuilder sbC = C1334e.c(i10, "Error fetching queue items, statusCode=", ", statusMessage=");
                    sbC.append(statusD.f52828b);
                    c4925d2.f56779a.c(sbC.toString(), new Object[0]);
                }
                c4925d2.l = null;
                if (c4925d2.f56786h.isEmpty()) {
                    return;
                }
                HandlerC4496s0 handlerC4496s0 = c4925d2.f56788j;
                O o10 = c4925d2.f56789k;
                handlerC4496s0.removeCallbacks(o10);
                handlerC4496s0.postDelayed(o10, 500L);
            }
        });
        arrayDeque.clear();
    }
}
