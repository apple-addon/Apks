package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.loaderMessage, BR.loading}, m = "setVolume")
public final class u extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(e eVar, c cVar) {
        super(cVar);
        this.f68314d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68313c = obj;
        this.f68315e |= Integer.MIN_VALUE;
        return this.f68314d.r(0.0f, this);
    }
}
