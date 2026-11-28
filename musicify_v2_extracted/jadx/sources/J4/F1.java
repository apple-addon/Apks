package J4;

import C3.C1005x;
import android.graphics.Bitmap;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8055d;

    public /* synthetic */ F1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8052a = i10;
        this.f8053b = obj;
        this.f8054c = obj2;
        this.f8055d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.f8052a) {
            case 0:
                try {
                    bitmap = (Bitmap) Zf.m.i1((Zf.q) this.f8053b);
                } catch (CancellationException | ExecutionException e10) {
                    C1005x.c("failed to get bitmap", e10);
                    bitmap = null;
                }
                ((Zf.v) this.f8054c).l(C1463t.a((C7059w) this.f8055d, bitmap));
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f8053b).lambda$downstreamFormatChanged$8((MediaSourceEventListener) this.f8054c, (MediaSourceEventListener.MediaLoadData) this.f8055d);
                break;
        }
    }
}
