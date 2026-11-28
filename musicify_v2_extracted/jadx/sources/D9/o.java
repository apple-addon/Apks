package D9;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.C1441o1;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import J4.v4;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.model.BaseContentItem;
import com.google.android.exoplayer2.C;
import p509z3.C7043f;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Dh.e, C1004w.a, i4.f, SearchView.l, InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2823b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f2822a = i10;
        this.f2823b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f2822a) {
            case 0:
                p pVar = (p) this.f2823b;
                BaseContentItem baseContentItem = pVar.f2829h;
                baseContentItem.getTitle();
                baseContentItem.getId();
                pVar.c();
                break;
            case 5:
                com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f2823b;
                eVar.f49185g.t((com.apple.android.medialibrary.results.l) obj, 2);
                eVar.u1();
                break;
            default:
                p450w4.c cVar = (p450w4.c) obj;
                p450w4.k kVar = (p450w4.k) this.f2823b;
                kVar.getClass();
                w4.k.a aVar = new w4.k.a(cVar.f80211b, p450w4.b.a(cVar.f80210a, cVar.f80212c));
                kVar.f80220c.add(aVar);
                long j10 = kVar.f80227j;
                if (j10 == C.TIME_UNSET || cVar.f80213d >= j10) {
                    kVar.f(aVar);
                }
                break;
        }
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        Zf.o oVar = Zf.o.f28426b;
        if (!g10.p()) {
            ((i4.b) this.f2823b).a(g10.f8095t, eVar);
            i4.Q3(g10, eVar, i10, new v4(0));
        }
        return Zf.o.f28426b;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f2822a) {
            case 1:
                cVar.onAudioAttributesChanged((C7043f) this.f2823b);
                break;
            default:
                cVar.onAudioAttributesChanged(((C1441o1.c) this.f2823b).f8863a.f8812q);
                break;
        }
    }
}
