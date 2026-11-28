package p314P;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: P.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m24904f = "SnapFlingBehavior.kt", m24905l = {C13449BR.hideSeparator}, m24906m = "tryApproach", m24907v = 1)
public final class C4547h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15406a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4548i f15407b;

    /* JADX INFO: renamed from: c */
    public int f15408c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4547h(C4548i c4548i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15407b = c4548i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15406a = obj;
        this.f15408c |= Integer.MIN_VALUE;
        return C4548i.m6854c(this.f15407b, null, 0.0f, 0.0f, null, this);
    }
}
