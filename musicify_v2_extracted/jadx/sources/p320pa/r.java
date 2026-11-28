package p320pa;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.RemoteClient", f = "RemoteClient.kt", l = {BR.maskCornerRadiusTop, BR.maskResource}, m = "removeFromQueue")
public final class r extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f68295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f68296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f68298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(e eVar, c cVar) {
        super(cVar);
        this.f68298d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68297c = obj;
        this.f68299e |= Integer.MIN_VALUE;
        return this.f68298d.o(null, this);
    }
}
