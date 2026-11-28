package p200j8;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.LocationOptionUtil", f = "LocationOptionUtil.kt", l = {31, 33}, m = "getRecentLocationOptions")
public final class H extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J f60268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f60270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60271d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(J j10, c cVar) {
        super(cVar);
        this.f60270c = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60269b = obj;
        this.f60271d |= Integer.MIN_VALUE;
        return this.f60270c.g(this);
    }
}
