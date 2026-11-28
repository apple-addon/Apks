package p371Re;

import com.google.android.gms.internal.cast.C16650U;
import com.google.android.gms.internal.cast.C16699a0;
import p278N4.C3832m;

/* JADX INFO: renamed from: Re.G2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5146G2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17505b;

    public /* synthetic */ RunnableC5146G2(Object obj, int i10) {
        this.f17504a = i10;
        this.f17505b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17504a) {
            case 0:
                C5141F2 c5141f2 = (C5141F2) this.f17505b;
                c5141f2.f17468e = c5141f2.f17473k;
                break;
            default:
                C16650U c16650u = (C16650U) this.f17505b;
                C16699a0 c16699a0 = c16650u.f54441e;
                if (c16699a0.f54494b == null) {
                    c16699a0.f54494b = C3832m.m5880d(c16699a0.f54493a);
                }
                C3832m c3832m = c16699a0.f54494b;
                if (c3832m != null) {
                    c3832m.m5890j(c16650u);
                }
                break;
        }
    }
}
