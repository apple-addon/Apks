package p075D9;

import androidx.appcompat.widget.SearchView;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.settings.fragment.C14798e;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2754o1;
import p196J4.C2767q2;
import p196J4.C2799v4;
import p533Zf.C8295o;
import p924w4.C24296b;
import p924w4.C24297c;
import p924w4.C24305k;
import p987z3.C25727f;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: D9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0838o implements InterfaceC0873e, C0549w.a, BinderC2721i4.f, SearchView.InterfaceC8640l, InterfaceC0540o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2825b;

    public /* synthetic */ C0838o(Object obj, int i10) {
        this.f2824a = i10;
        this.f2825b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f2824a) {
            case 0:
                C0839p c0839p = (C0839p) this.f2825b;
                BaseContentItem baseContentItem = c0839p.f2831h;
                baseContentItem.getTitle();
                baseContentItem.getId();
                c0839p.mo1479c();
                break;
            case 5:
                C14798e c14798e = (C14798e) this.f2825b;
                c14798e.f50552g.m5112t((AbstractC10525l) obj, 2);
                c14798e.m18973u1();
                break;
            default:
                C24297c c24297c = (C24297c) obj;
                C24305k c24305k = (C24305k) this.f2825b;
                c24305k.getClass();
                C24305k.a aVar = new C24305k.a(c24297c.f82038b, C24296b.m30515a(c24297c.f82037a, c24297c.f82039c));
                c24305k.f82047c.add(aVar);
                long j10 = c24305k.f82054j;
                if (j10 == C16311C.TIME_UNSET || c24297c.f82040d >= j10) {
                    c24305k.m30521f(aVar);
                }
                break;
        }
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C8295o c8295o = C8295o.f28833b;
        if (!c2572g2.m4226p()) {
            ((BinderC2721i4.b) this.f2825b).mo4206a(c2572g2.f8187t, eVar);
            BinderC2721i4.m4384Q3(c2572g2, eVar, i10, new C2799v4(0));
        }
        return C8295o.f28833b;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f2824a) {
            case 1:
                cVar.onAudioAttributesChanged((C25727f) this.f2825b);
                break;
            default:
                cVar.onAudioAttributesChanged(((C2754o1.c) this.f2825b).f8969a.f8915q);
                break;
        }
    }
}
