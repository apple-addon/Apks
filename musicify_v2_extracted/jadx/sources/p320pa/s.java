package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.nrPlayShareParticipants, BR.nrPlayShareParticipantsText, BR.onClickListener, BR.onHeaderClickListener}, m = "replaceQueue")
public final class s extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f68302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f68303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f68304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68305f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(e eVar, c cVar) {
        super(cVar);
        this.f68304e = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68303d = obj;
        this.f68305f |= Integer.MIN_VALUE;
        return this.f68304e.p(null, null, null, null, this);
    }
}
