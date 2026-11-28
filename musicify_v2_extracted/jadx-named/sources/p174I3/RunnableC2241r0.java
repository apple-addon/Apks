package p174I3;

import android.util.Pair;
import androidx.media3.exoplayer.C9231h;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.io.IOException;
import p195J3.InterfaceC2487a;
import p360R3.C4994q;
import p360R3.C4997t;
import p360R3.InterfaceC4999v;

/* JADX INFO: renamed from: I3.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2241r0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IOException f7203b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f7204c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7205d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f7206e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f7207f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f7208g;

    public /* synthetic */ RunnableC2241r0(Object obj, Object obj2, Object obj3, Object obj4, IOException iOException, boolean z10, int i10) {
        this.f7202a = i10;
        this.f7205d = obj;
        this.f7206e = obj2;
        this.f7207f = obj3;
        this.f7208g = obj4;
        this.f7203b = iOException;
        this.f7204c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7202a) {
            case 0:
                InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                Pair pair = (Pair) this.f7206e;
                interfaceC2487a.mo3911u(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, (C4994q) this.f7207f, (C4997t) this.f7208g, this.f7203b, this.f7204c);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f7205d).lambda$loadError$5((MediaSourceEventListener) this.f7206e, (MediaSourceEventListener.LoadEventInfo) this.f7207f, (MediaSourceEventListener.MediaLoadData) this.f7208g, this.f7203b, this.f7204c);
                break;
        }
    }
}
