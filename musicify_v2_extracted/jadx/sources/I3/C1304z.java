package I3;

import C3.C1004w;
import K.C1570y0;
import Ve.InterfaceC2599b;
import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;

/* JADX INFO: renamed from: I3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1304z implements C1004w.a, Ve.g, TrackSelectionUtil.AdaptiveTrackSelectionFactory, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7189a;

    public /* synthetic */ C1304z(Object obj) {
        this.f7189a = obj;
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        ((Runnable) this.f7189a).run();
        return Ve.n.e(null);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public TrackSelection createAdaptiveTrackSelection(TrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f7189a).lambda$createTrackSelections$0(definition);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onTrackSelectionParametersChanged((p509z3.P) this.f7189a);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((C1570y0) this.f7189a).invoke(obj);
    }
}
