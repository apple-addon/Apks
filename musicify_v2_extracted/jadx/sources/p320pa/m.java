package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.menuItem, BR.message}, m = "moveFromQueue")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(e eVar, c cVar) {
        super(cVar);
        this.f68273d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68272c = obj;
        this.f68274e |= Integer.MIN_VALUE;
        return this.f68273d.i(null, null, this);
    }
}
