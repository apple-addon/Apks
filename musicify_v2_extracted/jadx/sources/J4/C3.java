package J4;

import C3.InterfaceC0997o;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3 implements InterfaceC0997o, Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8024a;

    public /* synthetic */ C3(boolean z10) {
        this.f8024a = z10;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).D(this.f8024a);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getAacAdaptiveVariants$5(this.f8024a, (Format) obj);
    }
}
