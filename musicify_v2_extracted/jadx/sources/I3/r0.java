package I3;

import J3.InterfaceC1326a;
import R3.C1867q;
import R3.C1869t;
import R3.InterfaceC1871v;
import android.util.Pair;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOException f7131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f7136g;

    public /* synthetic */ r0(Object obj, Object obj2, Object obj3, Object obj4, IOException iOException, boolean z10, int i10) {
        this.f7130a = i10;
        this.f7133d = obj;
        this.f7134e = obj2;
        this.f7135f = obj3;
        this.f7136g = obj4;
        this.f7131b = iOException;
        this.f7132c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7130a) {
            case 0:
                InterfaceC1326a interfaceC1326a = androidx.media3.exoplayer.h.this.f32015h;
                Pair pair = (Pair) this.f7134e;
                interfaceC1326a.u(((Integer) pair.first).intValue(), (InterfaceC1871v.b) pair.second, (C1867q) this.f7135f, (C1869t) this.f7136g, this.f7131b, this.f7132c);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f7133d).lambda$loadError$5((MediaSourceEventListener) this.f7134e, (MediaSourceEventListener.LoadEventInfo) this.f7135f, (MediaSourceEventListener.MediaLoadData) this.f7136g, this.f7131b, this.f7132c);
                break;
        }
    }
}
