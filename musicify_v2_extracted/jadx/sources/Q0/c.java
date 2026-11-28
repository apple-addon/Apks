package Q0;

import Pj.j;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", f = "AndroidContentCaptureManager.android.kt", l = {BR.imageHeight, BR.includedLayoutMargins}, m = "boundsUpdatesEventLoop$ui", v = 1)
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f15603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f15605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, p150gi.c cVar) {
        super(cVar);
        this.f15605c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15604b = obj;
        this.f15606d |= Integer.MIN_VALUE;
        return this.f15605c.a(this);
    }
}
