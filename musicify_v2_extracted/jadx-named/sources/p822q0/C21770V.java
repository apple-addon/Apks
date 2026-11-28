package p822q0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p335Q.InterfaceC4708j;

/* JADX INFO: renamed from: q0.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", m24904f = "FloatingActionButton.kt", m24905l = {C13449BR.showDescription}, m24906m = "animateElevation", m24907v = 1)
public final class C21770V extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC4708j f70727a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f70728b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21774X f70729c;

    /* JADX INFO: renamed from: d */
    public int f70730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21770V(C21774X c21774x, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70729c = c21774x;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70728b = obj;
        this.f70730d |= Integer.MIN_VALUE;
        return this.f70729c.m28478a(null, this);
    }
}
