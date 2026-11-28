package P;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", l = {BR.hideSeparator}, m = "tryApproach", v = 1)
public final class h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f15218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15219c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, p150gi.c cVar) {
        super(cVar);
        this.f15218b = iVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15217a = obj;
        this.f15219c |= Integer.MIN_VALUE;
        return i.c(this.f15218b, null, 0.0f, 0.0f, null, this);
    }
}
