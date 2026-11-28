package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getArtistDefaultPlayableContent")
public final class S extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83256f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(P0 p8, c cVar) {
        super(cVar);
        this.f83255e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83254d = obj;
        this.f83256f |= Integer.MIN_VALUE;
        return this.f83255e.f(null, null, null, null, null, this);
    }
}
