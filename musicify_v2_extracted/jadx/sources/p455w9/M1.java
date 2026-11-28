package p455w9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {BR.outOfSync}, m = "reset")
public final class M1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f80870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f80871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q f80872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(Q q2, c cVar) {
        super(cVar);
        this.f80872c = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f80871b = obj;
        this.f80873d |= Integer.MIN_VALUE;
        return this.f80872c.j0(this);
    }
}
