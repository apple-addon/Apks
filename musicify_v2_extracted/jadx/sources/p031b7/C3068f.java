package p031b7;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {BR.isEnabled}, m = "fetchListenNowModuleTypes")
public final class C3068f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3071i f35273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3071i f35275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3068f(C3071i c3071i, c cVar) {
        super(cVar);
        this.f35275c = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35274b = obj;
        this.f35276d |= Integer.MIN_VALUE;
        return this.f35275c.d(this);
    }
}
