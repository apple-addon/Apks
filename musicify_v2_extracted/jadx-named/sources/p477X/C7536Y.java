package p477X;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: X.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", m24904f = "LazyLayoutPager.kt", m24905l = {C13449BR.showDescription}, m24906m = "performFling", m24907v = 1)
public final class C7536Y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f25610a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7537Z f25611b;

    /* JADX INFO: renamed from: c */
    public int f25612c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7536Y(C7537Z c7537z, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f25611b = c7537z;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f25610a = obj;
        this.f25612c |= Integer.MIN_VALUE;
        return this.f25611b.mo6309a(null, 0.0f, this);
    }
}
