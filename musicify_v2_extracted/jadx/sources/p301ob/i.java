package p301ob;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {BR.isDarkBG}, m = "postExchangeData")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f67285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar, c cVar) {
        super(cVar);
        this.f67285b = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67284a = obj;
        this.f67286c |= Integer.MIN_VALUE;
        Zj.c cVar = e.f67263d;
        return this.f67285b.d(this, null, null);
    }
}
