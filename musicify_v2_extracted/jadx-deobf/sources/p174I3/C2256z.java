package p174I3;

import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import p047C3.C0549w;
import p212K.C3065y0;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p452Ve.InterfaceC7192b;
import p452Ve.InterfaceC7197g;
import p987z3.C25715P;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2256z implements C0549w.a, InterfaceC7197g, TrackSelectionUtil.AdaptiveTrackSelectionFactory, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7263a;

    public /* synthetic */ C2256z(Object obj) {
        this.f7263a = obj;
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        ((Runnable) this.f7263a).run();
        return C7204n.m9693e(null);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public TrackSelection createAdaptiveTrackSelection(TrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f7263a).lambda$createTrackSelections$0(definition);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onTrackSelectionParametersChanged((C25715P) this.f7263a);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C3065y0) this.f7263a).invoke(obj);
    }
}
