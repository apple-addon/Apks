package p381sa;

import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport", f = "ProtoTransport.kt", l = {256}, m = "sendWithReply-8Mi8wO0")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f75551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaRemoteMessageProtobuf f75552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f75553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f75554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f75555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75556f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(l lVar, c cVar) {
        super(cVar);
        this.f75555e = lVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f75554d = obj;
        this.f75556f |= Integer.MIN_VALUE;
        return this.f75555e.b(null, 0L, this);
    }
}
