package p196J4;

import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import p047C3.InterfaceC0540o;

/* JADX INFO: renamed from: J4.C3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2553C3 implements InterfaceC0540o, Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f8115a;

    public /* synthetic */ C2553C3(boolean z10) {
        this.f8115a = z10;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4073D(this.f8115a);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getAacAdaptiveVariants$5(this.f8115a, (Format) obj);
    }
}
