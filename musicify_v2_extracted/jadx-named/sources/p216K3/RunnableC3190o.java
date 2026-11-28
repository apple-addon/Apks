package p216K3;

import androidx.media3.exoplayer.C9200c;
import java.util.Map;
import p047C3.C0519d0;
import p269Mg.C3743a;
import p269Mg.InterfaceC3744b;

/* JADX INFO: renamed from: K3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3190o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10533b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10534c;

    public /* synthetic */ RunnableC3190o(Object obj, int i10, Object obj2) {
        this.f10532a = i10;
        this.f10533b = obj;
        this.f10534c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10534c;
        Object obj2 = this.f10533b;
        switch (this.f10532a) {
            case 0:
                C3192q c3192q = (C3192q) obj2;
                c3192q.getClass();
                int i10 = C0519d0.f1713a;
                C9200c.this.f32213s.mo3904n((Exception) obj);
                break;
            default:
                ((InterfaceC3744b) ((Map.Entry) obj2).getKey()).mo5754a((C3743a) obj);
                break;
        }
    }
}
