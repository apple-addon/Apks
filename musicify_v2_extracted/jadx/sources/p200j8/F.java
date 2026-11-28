package p200j8;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.LocationOptionUtil", f = "LocationOptionUtil.kt", l = {60, 63}, m = "getCachedNearbyLocationOption")
public final class F extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f60258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f60259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J f60261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(J j10, c cVar) {
        super(cVar);
        this.f60261d = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60260c = obj;
        this.f60262e |= Integer.MIN_VALUE;
        return this.f60261d.d(null, this);
    }
}
