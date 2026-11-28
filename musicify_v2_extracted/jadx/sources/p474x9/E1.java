package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", f = "MediaApiSocialImpl.kt", l = {BR.networkBadgeVisible, 317, 320, 320}, m = "createLightSocialProfile")
public final class E1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z1 f83083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E1(Z1 z10, c cVar) {
        super(cVar);
        this.f83083e = z10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83082d = obj;
        this.f83084f |= Integer.MIN_VALUE;
        return this.f83083e.h(null, null, null, null, null, null, this);
    }
}
