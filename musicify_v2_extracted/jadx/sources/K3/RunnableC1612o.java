package K3;

import C3.d0;
import java.util.Map;

/* JADX INFO: renamed from: K3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1612o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10415c;

    public /* synthetic */ RunnableC1612o(Object obj, int i10, Object obj2) {
        this.f10413a = i10;
        this.f10414b = obj;
        this.f10415c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10415c;
        Object obj2 = this.f10414b;
        switch (this.f10413a) {
            case 0:
                C1614q c1614q = (C1614q) obj2;
                c1614q.getClass();
                int i10 = d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.n((Exception) obj);
                break;
            default:
                ((Mg.b) ((Map.Entry) obj2).getKey()).a((Mg.a) obj);
                break;
        }
    }
}
