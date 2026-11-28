package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.isMadeForYou, 240}, m = "changeRepeatMode")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar, c cVar) {
        super(cVar);
        this.f68245d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68244c = obj;
        this.f68246e |= Integer.MIN_VALUE;
        return this.f68245d.c(null, this);
    }
}
