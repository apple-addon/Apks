package p481X3;

import androidx.media3.exoplayer.C9200c;
import p047C3.C0519d0;
import p118F9.C1356b;
import vg.C23766D;
import vg.C23802u;
import vg.C23807z;

/* JADX INFO: renamed from: X3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7624A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25894a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f25895b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25896c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25897d;

    public /* synthetic */ RunnableC7624A(C7632I c7632i, Object obj, long j10) {
        this.f25896c = c7632i;
        this.f25897d = obj;
        this.f25895b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f25897d;
        long j10 = this.f25895b;
        Object obj2 = this.f25896c;
        switch (this.f25894a) {
            case 0:
                C7632I c7632i = (C7632I) obj2;
                c7632i.getClass();
                int i10 = C0519d0.f1713a;
                C9200c c9200c = C9200c.this;
                c9200c.f32213s.mo3909s(j10, obj);
                if (c9200c.f32172T == obj) {
                    c9200c.f32202m.m1055f(26, new C1356b(1));
                }
                break;
            default:
                C23802u c23802u = ((C23807z) obj2).f79635h;
                C23766D c23766d = c23802u.f79613n;
                if (c23766d == null || !c23766d.f79518e.get()) {
                    c23802u.f79608i.f85723b.mo31254e(j10, (String) obj);
                }
                break;
        }
    }

    public /* synthetic */ RunnableC7624A(C23807z c23807z, long j10, String str) {
        this.f25896c = c23807z;
        this.f25895b = j10;
        this.f25897d = str;
    }
}
