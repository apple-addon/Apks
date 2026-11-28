package p320pa;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.highlighted, BR.hometown}, m = LookupType.PLAYBACK)
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68289e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(e eVar, c cVar) {
        super(cVar);
        this.f68288d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68287c = obj;
        this.f68289e |= Integer.MIN_VALUE;
        return this.f68288d.m(this);
    }
}
