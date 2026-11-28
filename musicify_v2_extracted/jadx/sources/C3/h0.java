package C3;

import K3.C1614q;
import android.os.PowerManager;
import android.view.View;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1756c;

    public /* synthetic */ h0(Object obj, int i10, Object obj2) {
        this.f1754a = i10;
        this.f1755b = obj;
        this.f1756c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        View viewE;
        switch (this.f1754a) {
            case 0:
                i0.a aVar = (i0.a) this.f1755b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1756c;
                synchronized (aVar) {
                    if (atomicBoolean.get() && (wakeLock = aVar.f1767b) != null) {
                        wakeLock.release();
                    }
                    break;
                }
                return;
            case 1:
                C1614q c1614q = (C1614q) this.f1755b;
                c1614q.getClass();
                int i10 = d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.p((C4.f) this.f1756c);
                return;
            default:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f1755b;
                NewPlayerQueueViewFragment.AnonymousClass3 anonymousClass3 = newPlayerQueueViewFragment.f46504w0;
                if (anonymousClass3 != null) {
                    int iE1 = anonymousClass3.e1();
                    p100ea.a aVar2 = newPlayerQueueViewFragment.f46501t0;
                    if (aVar2 == null) {
                        kotlin.jvm.internal.l.m("adapter");
                        throw null;
                    }
                    if (iE1 <= aVar2.f57197n) {
                        int iF1 = anonymousClass3.f1();
                        p100ea.a aVar3 = newPlayerQueueViewFragment.f46501t0;
                        if (aVar3 == null) {
                            kotlin.jvm.internal.l.m("adapter");
                            throw null;
                        }
                        int i11 = aVar3.f57197n;
                        if (iF1 >= i11 && (viewE = anonymousClass3.E(i11)) != null) {
                            viewE.getTop();
                        }
                    }
                    ArrayList arrayList = (ArrayList) this.f1756c;
                    ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new p121fa.d((CollectionItemView) it.next()));
                    }
                    newPlayerQueueViewFragment.f46816a.f46413h0 = !arrayList2.isEmpty();
                    newPlayerQueueViewFragment.f2().updateHistory(arrayList2);
                    return;
                }
                return;
        }
    }
}
