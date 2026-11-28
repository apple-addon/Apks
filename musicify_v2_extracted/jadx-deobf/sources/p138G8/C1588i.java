package p138G8;

import android.widget.CompoundButton;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10415d0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.utils.C15555f;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0549w;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p188Ih.C2412j;
import p196J4.C2745m4;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p603dc.C18088c;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1588i implements InterfaceC0873e, C0549w.a, InterfaceC7374i, InterfaceC0875g, InterfaceC10415d0, Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5140b;

    public /* synthetic */ C1588i(Object obj, int i10) {
        this.f5139a = i10;
        this.f5140b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f5139a) {
            case 0:
                C19981l.m26525g(it, "it");
                ((C1603x) this.f5140b).m2688k("addDownloadableItem query operation resulted in ERROR ");
                break;
            default:
                if (((C15555f) this.f5140b).f52639a != null) {
                    String country = (Locale.getDefault() == null || Locale.getDefault().getCountry() == null) ? "" : Locale.getDefault().getCountry();
                    if (C0001b.m7g()) {
                        country = C0767v.m1394e().m26799k();
                    }
                    C18088c.m24075b("Error when checking for app update with locale " + country);
                }
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        List listSubList = (List) obj;
        ((EnumC11551N) this.f5140b).getClass();
        listSubList.size();
        if (listSubList.size() > 200) {
            listSubList = listSubList.subList(listSubList.size() - 200, listSubList.size());
        }
        Collections.reverse(listSubList);
        listSubList.size();
        return new C2412j(listSubList);
    }

    @Override // com.airbnb.epoxy.InterfaceC10415d0
    /* JADX INFO: renamed from: d */
    public void mo832d(AbstractC10469w abstractC10469w, Object obj, CompoundButton compoundButton, boolean z10, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$8((LibraryMainContentEpoxyController) this.f5140b, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, compoundButton, z10, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f5140b).isDolbyAtmosStream((Format) obj);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7381p c7381p = (C7381p) this.f5140b;
        return d10 >= c7381p.f25049e ? Math.pow((c7381p.f25046b * d10) + c7381p.f25047c, c7381p.f25045a) : c7381p.f25048d * d10;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onVideoSizeChanged(((C2745m4) this.f5140b).f8910l);
    }
}
