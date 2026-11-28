package p301ob;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {BR.hideTitle}, m = "getCert")
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f67280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f67282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e eVar, c cVar) {
        super(cVar);
        this.f67282c = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67281b = obj;
        this.f67283d |= Integer.MIN_VALUE;
        Zj.c cVar = e.f67263d;
        return this.f67282c.c(null, this);
    }
}
