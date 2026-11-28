package p196J4;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.trackselection.FixedTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import java.util.List;
import p083Dh.InterfaceC0871c;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p533Zf.C8295o;
import vg.CallableC23797p;

/* JADX INFO: renamed from: J4.P2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2617P2 implements C2672a3.g, BinderC2721i4.f, InterfaceC0871c, TrackSelectionUtil.AdaptiveTrackSelectionFactory, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8318a;

    public /* synthetic */ C2617P2(Object obj) {
        this.f8318a = obj;
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        return ((LibraryPrimaryViewModel) this.f8318a).lambda$loadEntirePageContent$6((AbstractC10525l) obj, (List) obj2);
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        return ((CallableC23797p) this.f8318a).call();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public TrackSelection createAdaptiveTrackSelection(TrackSelection.Definition definition) {
        return ((FixedTrackSelection.Factory) this.f8318a).lambda$createTrackSelections$0(definition);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f8318a).f8482f.m4223m(eVar, true);
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C2677b2 c2677b2 = (C2677b2) c2572g2;
        C8295o c8295oMo4066o = c2677b2.f8535H.mo4066o(c2677b2.f8534G, c2677b2.m4235z(eVar), (String) this.f8318a);
        c8295oMo4066o.mo8594o(new RunnableC2650W1(c2677b2, c8295oMo4066o, eVar, 0), new ExecutorC2640U1(c2677b2));
        return c8295oMo4066o;
    }
}
