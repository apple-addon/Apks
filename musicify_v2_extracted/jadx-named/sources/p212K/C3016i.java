package p212K;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", m24904f = "AndroidOverscroll.android.kt", m24905l = {688, 720}, m24906m = "applyToFling-BMRW4eQ", m24907v = 1)
public final class C3016i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public long f9808a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9809b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3022k f9810c;

    /* JADX INFO: renamed from: d */
    public int f9811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3016i(C3022k c3022k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f9810c = c3022k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f9809b = obj;
        this.f9811d |= Integer.MIN_VALUE;
        return this.f9810c.mo4813j(0L, null, this);
    }
}
