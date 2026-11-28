package p383S5;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import java.util.Iterator;
import java.util.List;
import p046C2.C0477c;
import p047C3.C0519d0;
import p341Q5.InterfaceC4728a;
import p481X3.C7632I;
import p829q8.AbstractC22088Me;
import p987z3.C25721W;

/* JADX INFO: renamed from: S5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5741h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19371b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19372c;

    public /* synthetic */ RunnableC5741h(Object obj, int i10, Object obj2) {
        this.f19370a = i10;
        this.f19371b = obj;
        this.f19372c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f19371b;
        Object obj2 = this.f19372c;
        switch (this.f19370a) {
            case 0:
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    ((InterfaceC4728a) it.next()).mo7023a(((AbstractC5742i) obj2).f19377e);
                }
                break;
            case 1:
                C7632I c7632i = (C7632I) obj;
                c7632i.getClass();
                int i10 = C0519d0.f1713a;
                C9200c c9200c = C9200c.this;
                C25721W c25721w = (C25721W) obj2;
                c9200c.f32197j0 = c25721w;
                c9200c.f32202m.m1055f(25, new C0477c(c25721w, 2));
                break;
            default:
                AbstractC22088Me abstractC22088Me = (AbstractC22088Me) obj2;
                ListenNowEpoxyController.C13108m c13108m = (ListenNowEpoxyController.C13108m) obj;
                c13108m.f46247a = Integer.valueOf(abstractC22088Me.f72295d0.getLineCount());
                if (c13108m.f46248b != null) {
                    c13108m.m16818a(abstractC22088Me);
                }
                break;
        }
    }
}
