package X;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", l = {BR.showDescription}, m = "performFling", v = 1)
public final class Y extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f25271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25272c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z10, p150gi.c cVar) {
        super(cVar);
        this.f25271b = z10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f25270a = obj;
        this.f25272c |= Integer.MIN_VALUE;
        return this.f25271b.a(null, 0.0f, this);
    }
}
