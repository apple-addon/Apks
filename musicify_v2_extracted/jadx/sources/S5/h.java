package S5;

import C3.d0;
import X3.I;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import java.util.Iterator;
import java.util.List;
import p338q8.Me;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19127c;

    public /* synthetic */ h(Object obj, int i10, Object obj2) {
        this.f19125a = i10;
        this.f19126b = obj;
        this.f19127c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f19126b;
        Object obj2 = this.f19127c;
        switch (this.f19125a) {
            case 0:
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    ((Q5.a) it.next()).a(((i) obj2).f19132e);
                }
                break;
            case 1:
                I i10 = (I) obj;
                i10.getClass();
                int i11 = d0.f1720a;
                androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                W w = (W) obj2;
                cVar.f31728j0 = w;
                cVar.f31732m.f(25, new C2.c(w, 2));
                break;
            default:
                Me me2 = (Me) obj2;
                ListenNowEpoxyController.C3737m c3737m = (ListenNowEpoxyController.C3737m) obj;
                c3737m.f45015a = Integer.valueOf(me2.f70587d0.getLineCount());
                if (c3737m.f45016b != null) {
                    c3737m.a(me2);
                }
                break;
        }
    }
}
