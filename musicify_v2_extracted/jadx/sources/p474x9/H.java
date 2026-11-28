package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "changeStation")
public final class H extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83117f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(P0 p8, c cVar) {
        super(cVar);
        this.f83116e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83115d = obj;
        this.f83117f |= Integer.MIN_VALUE;
        return this.f83116e.h(null, null, null, null, null, null, this);
    }
}
