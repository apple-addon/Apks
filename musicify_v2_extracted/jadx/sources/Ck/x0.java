package Ck;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.Scroller", f = "Scroller.kt", l = {BR.isCloudIdUniversal, BR.isCollaborative}, m = "stop$reordable_debug")
public final class x0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f2446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f2448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(u0 u0Var, p150gi.c cVar) {
        super(cVar);
        this.f2448c = u0Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f2447b = obj;
        this.f2449d |= Integer.MIN_VALUE;
        return this.f2448c.d(this);
    }
}
