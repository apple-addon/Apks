package p331q0;

import Q.j;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", l = {BR.showDescription}, m = "animateElevation", v = 1)
public final class V extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f69030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f69031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f69032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(X x10, c cVar) {
        super(cVar);
        this.f69032c = x10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f69031b = obj;
        this.f69033d |= Integer.MIN_VALUE;
        return this.f69032c.a(null, this);
    }
}
