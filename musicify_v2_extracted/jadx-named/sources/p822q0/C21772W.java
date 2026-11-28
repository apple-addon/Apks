package p822q0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: q0.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m24904f = "FloatingActionButton.kt", m24905l = {C13449BR.secondarySubTitle}, m24906m = "snapElevation", m24907v = 1)
public final class C21772W extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f70732a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21774X f70733b;

    /* JADX INFO: renamed from: c */
    public int f70734c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21772W(C21774X c21774x, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70733b = c21774x;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70732a = obj;
        this.f70734c |= Integer.MIN_VALUE;
        return this.f70733b.m28479b(this);
    }
}
