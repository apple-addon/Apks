package p200j8;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.LocationOptionUtil", f = "LocationOptionUtil.kt", l = {45}, m = "getCachedSelectedLocationOption")
public final class G extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f60263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f60264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J f60266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(J j10, c cVar) {
        super(cVar);
        this.f60266d = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60265c = obj;
        this.f60267e |= Integer.MIN_VALUE;
        J j10 = J.f60277a;
        return this.f60266d.e(null, this);
    }
}
