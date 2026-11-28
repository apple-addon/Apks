package p301ob;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {BR.showDescription}, m = "resetSession")
public final class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f67293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.c f67294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f67296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67297e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar, c cVar) {
        super(cVar);
        this.f67296d = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67295c = obj;
        this.f67297e |= Integer.MIN_VALUE;
        Zj.c cVar = e.f67263d;
        return this.f67296d.f(this);
    }
}
