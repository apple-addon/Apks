package Y9;

import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController", f = "WranglerPlayerController.kt", l = {BR.stationProviderName, BR.topTitle, BR.transportButtonColorStates, BR.useWidePointer}, m = "fetchRemoteQueueAndResolveDependencies")
public final class m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f26895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PlaybackQueueProtobuf f26896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlayerClientParticipantsUpdateMessageProtobuf f26897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f26898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f26899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f26900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f26901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f26902h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26903j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f fVar, p150gi.c cVar) {
        super(cVar);
        this.f26902h = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f26901g = obj;
        this.f26903j |= Integer.MIN_VALUE;
        return this.f26902h.d(0, this);
    }
}
