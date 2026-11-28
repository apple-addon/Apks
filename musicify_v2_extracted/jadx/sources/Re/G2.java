package Re;

import com.google.android.gms.internal.cast.C4353a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17284b;

    public /* synthetic */ G2(Object obj, int i10) {
        this.f17283a = i10;
        this.f17284b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17283a) {
            case 0:
                F2 f10 = (F2) this.f17284b;
                f10.f17249e = f10.f17254k;
                break;
            default:
                com.google.android.gms.internal.cast.U u9 = (com.google.android.gms.internal.cast.U) this.f17284b;
                C4353a0 c4353a0 = u9.f53005e;
                if (c4353a0.f53057b == null) {
                    c4353a0.f53057b = N4.m.d(c4353a0.f53056a);
                }
                N4.m mVar = c4353a0.f53057b;
                if (mVar != null) {
                    mVar.j(u9);
                }
                break;
        }
    }
}
