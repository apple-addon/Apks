package p047C3;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.AppleMusicApplication;
import com.google.android.exoplayer2.BasePlayer;
import com.google.android.exoplayer2.Player;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: C3.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0517c0 implements InterfaceC0873e, BasePlayer.ListenerInvocation, InterfaceC0875g {
    /* JADX INFO: renamed from: a */
    public static String m955a(int i10, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return new C10530b((AbstractC10525l) obj);
    }

    @Override // com.google.android.exoplayer2.BasePlayer.ListenerInvocation
    public void invokeListener(Player.EventListener eventListener) {
        eventListener.onSeekProcessed();
    }
}
