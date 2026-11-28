package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.isUsedInSwipingLists, BR.itemChecked}, m = "getVolume")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f68261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f68262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68263d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar, c cVar) {
        super(cVar);
        this.f68262c = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68261b = obj;
        this.f68263d |= Integer.MIN_VALUE;
        return this.f68262c.f(this);
    }
}
