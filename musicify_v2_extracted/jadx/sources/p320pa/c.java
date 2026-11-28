package p320pa;

import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import java.util.List;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.QueueCoordinator", f = "QueueCoordinator.kt", l = {BR.initials, BR.invitee_first_name}, m = "getQueue")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f68210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f68211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlaybackQueueProtobuf.Builder f68212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68217h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f68218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f68219k;
    public final /* synthetic */ d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f68220x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p150gi.c cVar) {
        super(cVar);
        this.l = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68219k = obj;
        this.f68220x |= Integer.MIN_VALUE;
        return this.l.c(0, false, false, null, this);
    }
}
