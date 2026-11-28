package R3;

import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16502b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f16501a = i10;
        this.f16502b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f16501a) {
            case 0:
                ((F) this.f16502b).p();
                return;
            case 1:
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass3 = ((NewPlayerQueueViewFragment) this.f16502b).f46504w0;
                if (anonymousClass3 != null) {
                    anonymousClass3.v0(NewPlayerQueueViewFragment.f46483K0);
                }
                NewPlayerQueueViewFragment.f46483K0 = null;
                return;
            default:
                xg.o.a aVar = (xg.o.a) this.f16502b;
                Map<String, String> mapUnmodifiableMap = null;
                aVar.f83906b.set(null);
                synchronized (aVar) {
                    if (aVar.f83905a.isMarked()) {
                        p481xg.e reference = aVar.f83905a.getReference();
                        synchronized (reference) {
                            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f83861a));
                        }
                        AtomicMarkableReference<p481xg.e> atomicMarkableReference = aVar.f83905a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    }
                }
                if (mapUnmodifiableMap != null) {
                    p481xg.o oVar = aVar.f83908d;
                    oVar.f83898a.g(oVar.f83900c, mapUnmodifiableMap, aVar.f83907c);
                    return;
                }
                return;
        }
    }
}
