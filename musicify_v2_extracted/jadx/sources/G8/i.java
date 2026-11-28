package G8;

import C3.C1004w;
import J4.m4;
import android.widget.CompoundButton;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.d0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.common.N;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.utils.C4147f;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Dh.e, C1004w.a, W0.i, Dh.g, d0, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5102b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f5101a = i10;
        this.f5102b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f5101a) {
            case 0:
                kotlin.jvm.internal.l.g(it, "it");
                ((x) this.f5102b).k("addDownloadableItem query operation resulted in ERROR ");
                break;
            default:
                if (((C4147f) this.f5102b).f51258a != null) {
                    String country = (Locale.getDefault() == null || Locale.getDefault().getCountry() == null) ? "" : Locale.getDefault().getCountry();
                    if (A.b.g()) {
                        country = D1.v.e().k();
                    }
                    p080dc.c.b("Error when checking for app update with locale " + country);
                }
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        List listSubList = (List) obj;
        ((N) this.f5102b).getClass();
        listSubList.size();
        if (listSubList.size() > 200) {
            listSubList = listSubList.subList(listSubList.size() - 200, listSubList.size());
        }
        Collections.reverse(listSubList);
        listSubList.size();
        return new Ih.j(listSubList);
    }

    @Override // com.airbnb.epoxy.d0
    public void d(AbstractC3245w abstractC3245w, Object obj, CompoundButton compoundButton, boolean z10, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$8((LibraryMainContentEpoxyController) this.f5102b, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, compoundButton, z10, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return ((PlayerTrackSelector) this.f5102b).isDolbyAtmosStream((Format) obj);
    }

    @Override // W0.i
    public double h(double d10) {
        W0.p pVar = (W0.p) this.f5102b;
        return d10 >= pVar.f24724e ? Math.pow((pVar.f24721b * d10) + pVar.f24722c, pVar.f24720a) : pVar.f24723d * d10;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onVideoSizeChanged(((m4) this.f5102b).l);
    }
}
