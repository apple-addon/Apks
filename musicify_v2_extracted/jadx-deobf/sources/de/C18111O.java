package de;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import ge.C18731a;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.TimerTask;
import ke.InterfaceC19930k;
import ke.InterfaceC19931l;
import ne.C20856m;
import p195J3.C2495e;

/* JADX INFO: renamed from: de.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18111O extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18123d f58265a;

    public C18111O(C18123d c18123d) {
        Objects.requireNonNull(c18123d);
        this.f58265a = c18123d;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResultM24122A;
        final C18123d c18123d = this.f58265a;
        ArrayDeque arrayDeque = c18123d.f58292h;
        if (arrayDeque.isEmpty() || c18123d.f58296l != null || c18123d.f58286b == 0) {
            return;
        }
        int[] iArrM24854e = C18731a.m24854e(arrayDeque);
        C18127h c18127h = c18123d.f58287c;
        c18127h.getClass();
        C20856m.m27423d("Must be called from the main thread.");
        if (c18127h.m24124B()) {
            C18136q c18136q = new C18136q(c18127h, iArrM24854e);
            C18127h.m24123D(c18136q);
            basePendingResultM24122A = c18136q;
        } else {
            basePendingResultM24122A = C18127h.m24122A();
        }
        c18123d.f58296l = basePendingResultM24122A;
        basePendingResultM24122A.m20350h(new InterfaceC19931l() { // from class: de.Q
            @Override // ke.InterfaceC19931l
            /* JADX INFO: renamed from: a */
            public final void mo17520a(InterfaceC19930k interfaceC19930k) {
                C18123d c18123d2 = c18123d;
                c18123d2.getClass();
                Status statusMo5443d = ((C18127h.c) interfaceC19930k).mo5443d();
                int i10 = statusMo5443d.f54261a;
                if (i10 != 0) {
                    StringBuilder sbM3981c = C2495e.m3981c(i10, "Error fetching queue items, statusCode=", ", statusMessage=");
                    sbM3981c.append(statusMo5443d.f54262b);
                    c18123d2.f58285a.m24858c(sbM3981c.toString(), new Object[0]);
                }
                c18123d2.f58296l = null;
                if (c18123d2.f58292h.isEmpty()) {
                    return;
                }
                HandlerC16861s0 handlerC16861s0 = c18123d2.f58294j;
                C18111O c18111o = c18123d2.f58295k;
                handlerC16861s0.removeCallbacks(c18111o);
                handlerC16861s0.postDelayed(c18111o, 500L);
            }
        });
        arrayDeque.clear();
    }
}
