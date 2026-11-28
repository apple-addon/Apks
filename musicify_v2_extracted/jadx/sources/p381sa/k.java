package p381sa;

import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.transport.ProtoSession", f = "ProtoSession.kt", l = {BR.hideTitle, BR.hometown}, m = "sendWithReplyAsync")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f75530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaRemoteMessageProtobuf f75531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f75532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f75533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75534e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar, c cVar) {
        super(cVar);
        this.f75533d = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f75532c = obj;
        this.f75534e |= Integer.MIN_VALUE;
        return this.f75533d.e(null, this);
    }
}
