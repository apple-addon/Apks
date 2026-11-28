package p507Y9;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Y9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.stationProviderName, C13449BR.topTitle, C13449BR.transportButtonColorStates, C13449BR.useWidePointer}, m24906m = "fetchRemoteQueueAndResolveDependencies")
public final class C7962m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C7955f f27261a;

    /* JADX INFO: renamed from: b */
    public PlaybackQueueProtobuf f27262b;

    /* JADX INFO: renamed from: c */
    public PlayerClientParticipantsUpdateMessageProtobuf f27263c;

    /* JADX INFO: renamed from: d */
    public List f27264d;

    /* JADX INFO: renamed from: e */
    public Map f27265e;

    /* JADX INFO: renamed from: f */
    public Map f27266f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f27267g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C7955f f27268h;

    /* JADX INFO: renamed from: j */
    public int f27269j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7962m(C7955f c7955f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f27268h = c7955f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f27267g = obj;
        this.f27269j |= Integer.MIN_VALUE;
        return this.f27268h.m10414d(0, this);
    }
}
