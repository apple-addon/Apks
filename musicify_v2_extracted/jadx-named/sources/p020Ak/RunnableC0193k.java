package p020Ak;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p791o6.C21057e;

/* JADX INFO: renamed from: Ak.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC0193k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f636b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f637c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f638d;

    public /* synthetic */ RunnableC0193k(Object obj, Object obj2, Object obj3, int i10) {
        this.f635a = i10;
        this.f636b = obj;
        this.f637c = obj2;
        this.f638d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f635a) {
            case 0:
                ((InterfaceC0188f) this.f637c).mo231c(C0194l.a.this, (Throwable) this.f638d);
                return;
            case 1:
                ((MediaSourceEventListener.EventDispatcher) this.f636b).lambda$mediaPeriodReleased$1((MediaSourceEventListener) this.f637c, (MediaSource.MediaPeriodId) this.f638d);
                return;
            default:
                C21057e this$0 = (C21057e) this.f636b;
                List list = (List) this.f637c;
                ArrayList arrayList = (ArrayList) this.f638d;
                C19981l.m26525g(this$0, "this$0");
                synchronized (this$0) {
                    if (this$0.f68541g.m13188a() == list) {
                        this$0.f68538d.clear();
                        this$0.f68538d.addAll(arrayList);
                    }
                    break;
                }
                return;
        }
    }
}
