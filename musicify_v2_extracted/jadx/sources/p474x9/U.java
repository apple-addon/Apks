package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getAutoPlay")
public final class U extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(P0 p8, c cVar) {
        super(cVar);
        this.f83282e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83281d = obj;
        this.f83283f |= Integer.MIN_VALUE;
        return this.f83282e.A(null, null, null, null, null, this);
    }
}
