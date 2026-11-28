package J4;

import Ve.InterfaceC2599b;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.trackselection.FixedTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import java.util.List;
import p443vg.CallableC6361p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P2 implements C1373a3.g, i4.f, Dh.c, TrackSelectionUtil.AdaptiveTrackSelectionFactory, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8225a;

    public /* synthetic */ P2(Object obj) {
        this.f8225a = obj;
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        return ((LibraryPrimaryViewModel) this.f8225a).lambda$loadEntirePageContent$6((com.apple.android.medialibrary.results.l) obj, (List) obj2);
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        return ((CallableC6361p) this.f8225a).call();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public TrackSelection createAdaptiveTrackSelection(TrackSelection.Definition definition) {
        return ((FixedTrackSelection.Factory) this.f8225a).lambda$createTrackSelections$0(definition);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f8225a).f8389f.m(eVar, true);
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        C1377b2 c1377b2 = (C1377b2) g10;
        Zf.o oVarO = c1377b2.f8440H.o(c1377b2.f8439G, c1377b2.z(eVar), (String) this.f8225a);
        oVarO.o(new W1(c1377b2, oVarO, eVar, 0), new U1(c1377b2));
        return oVarO;
    }
}
