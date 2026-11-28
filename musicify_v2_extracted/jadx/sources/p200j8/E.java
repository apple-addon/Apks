package p200j8;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.LocationOptionUtil", f = "LocationOptionUtil.kt", l = {121}, m = "fetchReverseGeocode")
public final class E extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J f60253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f60254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J f60256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(J j10, c cVar) {
        super(cVar);
        this.f60256d = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60255c = obj;
        this.f60257e |= Integer.MIN_VALUE;
        return this.f60256d.c(null, this);
    }
}
