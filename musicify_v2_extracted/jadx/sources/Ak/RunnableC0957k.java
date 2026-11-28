package Ak;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ak.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC0957k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f661d;

    public /* synthetic */ RunnableC0957k(Object obj, Object obj2, Object obj3, int i10) {
        this.f658a = i10;
        this.f659b = obj;
        this.f660c = obj2;
        this.f661d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f658a) {
            case 0:
                ((InterfaceC0952f) this.f660c).c(l.a.this, (Throwable) this.f661d);
                return;
            case 1:
                ((MediaSourceEventListener.EventDispatcher) this.f659b).lambda$mediaPeriodReleased$1((MediaSourceEventListener) this.f660c, (MediaSource.MediaPeriodId) this.f661d);
                return;
            default:
                p296o6.e this$0 = (p296o6.e) this.f659b;
                List list = (List) this.f660c;
                ArrayList arrayList = (ArrayList) this.f661d;
                kotlin.jvm.internal.l.g(this$0, "this$0");
                synchronized (this$0) {
                    if (this$0.f66867g.a() == list) {
                        this$0.f66864d.clear();
                        this$0.f66864d.addAll(arrayList);
                    }
                    break;
                }
                return;
        }
    }
}
