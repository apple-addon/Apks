package J4;

import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;

/* JADX INFO: renamed from: J4.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1430m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8744b;

    public /* synthetic */ RunnableC1430m0(Object obj, int i10) {
        this.f8743a = i10;
        this.f8744b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        String reference;
        switch (this.f8743a) {
            case 0:
                ((B) this.f8744b).release();
                return;
            case 1:
                ((R3.F) this.f8744b).f16542n0 = true;
                return;
            case 2:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f8744b;
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass3 = newPlayerQueueViewFragment.f46504w0;
                if (anonymousClass3 != null) {
                    p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
                    if (aVar == null) {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                    anonymousClass3.H0(aVar.f57197n + 1);
                }
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass4 = newPlayerQueueViewFragment.f46504w0;
                if (anonymousClass4 != null) {
                    p100ea.a aVar2 = newPlayerQueueViewFragment.f46501t0;
                    if (aVar2 == null) {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                    anonymousClass4.u1(aVar2.f57197n + 1, 0);
                }
                Boolean bool = newPlayerQueueViewFragment.f46496o0;
                if (bool == null || !bool.booleanValue()) {
                    return;
                }
                newPlayerQueueViewFragment.f46496o0 = null;
                return;
            default:
                p481xg.o oVar = (p481xg.o) this.f8744b;
                synchronized (oVar.f83904g) {
                    try {
                        z10 = false;
                        if (oVar.f83904g.isMarked()) {
                            reference = oVar.f83904g.getReference();
                            oVar.f83904g.set(reference, false);
                            z10 = true;
                        } else {
                            reference = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z10) {
                    oVar.f83898a.h(oVar.f83900c, reference);
                    return;
                }
                return;
        }
    }
}
