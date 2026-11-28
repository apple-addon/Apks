package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.isInitialized, BR.isItemSelected}, m = "seekToPosition")
public final class t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(e eVar, c cVar) {
        super(cVar);
        this.f68309d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68308c = obj;
        this.f68310e |= Integer.MIN_VALUE;
        return this.f68309d.q(0.0d, this);
    }
}
