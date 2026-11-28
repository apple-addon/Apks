package p320pa;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {134}, m = "getQueue")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f68257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f68258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar, c cVar) {
        super(cVar);
        this.f68258c = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68257b = obj;
        this.f68259d |= Integer.MIN_VALUE;
        return this.f68258c.e(0, this);
    }
}
