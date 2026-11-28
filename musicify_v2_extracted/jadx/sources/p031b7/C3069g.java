package p031b7;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {BR.memoryUsageString}, m = "getRecommendations")
public final class C3069g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3071i f35278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3069g(C3071i c3071i, c cVar) {
        super(cVar);
        this.f35278b = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35277a = obj;
        this.f35279c |= Integer.MIN_VALUE;
        return this.f35278b.e(null, null, this);
    }
}
