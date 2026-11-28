package C3;

import com.apple.android.music.AppleMusicApplication;
import com.google.android.exoplayer2.BasePlayer;
import com.google.android.exoplayer2.Player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements Dh.e, BasePlayer.ListenerInvocation, Dh.g {
    public static String a(int i10, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return new com.apple.android.mediaservices.utils.b((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // com.google.android.exoplayer2.BasePlayer.ListenerInvocation
    public void invokeListener(Player.EventListener eventListener) {
        eventListener.onSeekProcessed();
    }
}
