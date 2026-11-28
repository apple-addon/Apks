package p196J4;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p047C3.C0550x;
import p533Zf.C8293m;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2566F1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8144b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8145c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8146d;

    public /* synthetic */ RunnableC2566F1(Object obj, Object obj2, Object obj3, int i10) {
        this.f8143a = i10;
        this.f8144b = obj;
        this.f8145c = obj2;
        this.f8146d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.f8143a) {
            case 0:
                try {
                    bitmap = (Bitmap) C8293m.m10848i1((InterfaceFutureC8297q) this.f8144b);
                } catch (CancellationException | ExecutionException e10) {
                    C0550x.m1058c("failed to get bitmap", e10);
                    bitmap = null;
                }
                ((C8302v) this.f8145c).m10833l(C2782t.m4618a((C25744w) this.f8146d, bitmap));
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.f8144b).lambda$downstreamFormatChanged$8((MediaSourceEventListener) this.f8145c, (MediaSourceEventListener.MediaLoadData) this.f8146d);
                break;
        }
    }
}
