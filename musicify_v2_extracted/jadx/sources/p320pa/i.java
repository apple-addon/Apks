package p320pa;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {327}, m = "didNegotiateSession")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f68253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f68254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar, c cVar) {
        super(cVar);
        this.f68254c = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68253b = obj;
        this.f68255d |= Integer.MIN_VALUE;
        return e.a(this.f68254c, this);
    }
}
