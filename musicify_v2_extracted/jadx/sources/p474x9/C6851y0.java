package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getSocialBadgingMap")
public final class C6851y0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6851y0(P0 p8, c cVar) {
        super(cVar);
        this.f83669e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83668d = obj;
        this.f83670f |= Integer.MIN_VALUE;
        return this.f83669e.z(null, null, null, null, this);
    }
}
