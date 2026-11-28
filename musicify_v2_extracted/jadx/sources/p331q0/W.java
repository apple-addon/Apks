package p331q0;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", l = {BR.secondarySubTitle}, m = "snapElevation", v = 1)
public final class W extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f69035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f69036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x10, c cVar) {
        super(cVar);
        this.f69036b = x10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f69035a = obj;
        this.f69037c |= Integer.MIN_VALUE;
        return this.f69036b.b(this);
    }
}
