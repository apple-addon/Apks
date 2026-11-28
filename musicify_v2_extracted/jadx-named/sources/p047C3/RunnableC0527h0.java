package p047C3;

import android.os.PowerManager;
import android.view.View;
import androidx.media3.exoplayer.C9200c;
import bi.C10077p;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p216K3.C3192q;
import p620ea.C18261a;
import p639fa.C18434d;

/* JADX INFO: renamed from: C3.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0527h0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1748a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1749b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1750c;

    public /* synthetic */ RunnableC0527h0(Object obj, int i10, Object obj2) {
        this.f1748a = i10;
        this.f1749b = obj;
        this.f1750c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        View viewMo13383E;
        switch (this.f1748a) {
            case 0:
                C0529i0.a aVar = (C0529i0.a) this.f1749b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1750c;
                synchronized (aVar) {
                    if (atomicBoolean.get() && (wakeLock = aVar.f1761b) != null) {
                        wakeLock.release();
                    }
                    break;
                }
                return;
            case 1:
                C3192q c3192q = (C3192q) this.f1749b;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3906p((C0558f) this.f1750c);
                return;
            default:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f1749b;
                NewPlayerQueueViewFragment.C136983 c136983 = newPlayerQueueViewFragment.f47775w0;
                if (c136983 != null) {
                    int iM13398e1 = c136983.m13398e1();
                    C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a == null) {
                        C19981l.m26531m("adapter");
                        throw null;
                    }
                    if (iM13398e1 <= c18261a.f58713n) {
                        int iM13400f1 = c136983.m13400f1();
                        C18261a c18261a2 = newPlayerQueueViewFragment.f47772t0;
                        if (c18261a2 == null) {
                            C19981l.m26531m("adapter");
                            throw null;
                        }
                        int i11 = c18261a2.f58713n;
                        if (iM13400f1 >= i11 && (viewMo13383E = c136983.mo13383E(i11)) != null) {
                            viewMo13383E.getTop();
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.f1750c;
                    ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new C18434d((CollectionItemView) it.next()));
                    }
                    newPlayerQueueViewFragment.f48088a.f47684h0 = !arrayList2.isEmpty();
                    newPlayerQueueViewFragment.m17342f2().updateHistory(arrayList2);
                    return;
                }
                return;
        }
    }
}
