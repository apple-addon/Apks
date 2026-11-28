package p301ob;

import Zj.a;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {BR.showDescription, 88}, m = "ensureEstablishedSession")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f67267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f67268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f67270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67271e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, c cVar) {
        super(cVar);
        this.f67270d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67269c = obj;
        this.f67271e |= Integer.MIN_VALUE;
        Zj.c cVar = e.f67263d;
        return this.f67270d.a(this);
    }
}
