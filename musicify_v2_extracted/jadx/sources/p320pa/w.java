package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.initials, BR.invitee_first_name}, m = "stop")
public final class w extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(e eVar, c cVar) {
        super(cVar);
        this.f68324d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68323c = obj;
        this.f68325e |= Integer.MIN_VALUE;
        return this.f68324d.t(this);
    }
}
