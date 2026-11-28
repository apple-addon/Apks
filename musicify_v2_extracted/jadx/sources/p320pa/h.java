package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.isPointerOnTop, BR.isPreviewPlaying}, m = "changeShuffleMode")
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e eVar, c cVar) {
        super(cVar);
        this.f68250d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68249c = obj;
        this.f68251e |= Integer.MIN_VALUE;
        return this.f68250d.d(null, this);
    }
}
