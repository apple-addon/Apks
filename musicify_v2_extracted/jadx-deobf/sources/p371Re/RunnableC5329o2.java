package p371Re;

import be.BinderC9968P;
import be.C9969Q;
import ge.C18731a;
import ge.C18733c;
import p582ce.C10306W;

/* JADX INFO: renamed from: Re.o2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5329o2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18271a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18272b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18273c;

    public /* synthetic */ RunnableC5329o2(BinderC9968P binderC9968P, C18733c c18733c) {
        this.f18272b = binderC9968P;
        this.f18273c = c18733c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f18271a) {
            case 0:
                ((C5155I1) this.f18273c).m7477x((Boolean) this.f18272b, true);
                break;
            default:
                C9969Q c9969q = ((BinderC9968P) this.f18272b).f36484f;
                c9969q.getClass();
                String str = ((C18733c) this.f18273c).f60331a;
                if (C18731a.m24853d(str, c9969q.f36504v)) {
                    z10 = false;
                } else {
                    c9969q.f36504v = str;
                    z10 = true;
                }
                C9969Q.f36485H.m24856a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z10), Boolean.valueOf(c9969q.f36497o));
                C10306W c10306w = c9969q.f36491E;
                if (c10306w != null && (z10 || c9969q.f36497o)) {
                    c10306w.onApplicationStatusChanged();
                }
                c9969q.f36497o = false;
                break;
        }
    }

    public RunnableC5329o2(C5155I1 c5155i1, Boolean bool) {
        this.f18272b = bool;
        this.f18273c = c5155i1;
    }
}
