package p360R3;

import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import p957xg.C25124e;
import p957xg.C25134o;

/* JADX INFO: renamed from: R3.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4959C implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16703a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16704b;

    public /* synthetic */ RunnableC4959C(Object obj, int i10) {
        this.f16703a = i10;
        this.f16704b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f16703a) {
            case 0:
                ((C4962F) this.f16704b).m7211p();
                return;
            case 1:
                NewPlayerQueueViewFragment.C136983 c136983 = ((NewPlayerQueueViewFragment) this.f16704b).f47775w0;
                if (c136983 != null) {
                    c136983.mo13419v0(NewPlayerQueueViewFragment.f47754K0);
                }
                NewPlayerQueueViewFragment.f47754K0 = null;
                return;
            default:
                C25134o.a aVar = (C25134o.a) this.f16704b;
                Map<String, String> mapUnmodifiableMap = null;
                aVar.f85763b.set(null);
                synchronized (aVar) {
                    if (aVar.f85762a.isMarked()) {
                        C25124e reference = aVar.f85762a.getReference();
                        synchronized (reference) {
                            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f85718a));
                        }
                        AtomicMarkableReference<C25124e> atomicMarkableReference = aVar.f85762a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    }
                }
                if (mapUnmodifiableMap != null) {
                    C25134o c25134o = aVar.f85765d;
                    c25134o.f85755a.m31264g(c25134o.f85757c, mapUnmodifiableMap, aVar.f85764c);
                    return;
                }
                return;
        }
    }
}
