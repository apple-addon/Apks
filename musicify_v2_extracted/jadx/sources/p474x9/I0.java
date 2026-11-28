package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getTopCharts")
public final class I0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83132f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(P0 p8, c cVar) {
        super(cVar);
        this.f83131e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83130d = obj;
        this.f83132f |= Integer.MIN_VALUE;
        return this.f83131e.D(null, null, null, null, null, this);
    }
}
