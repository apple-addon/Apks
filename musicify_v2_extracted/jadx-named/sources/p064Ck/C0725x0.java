package p064Ck;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ck.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.Scroller", m24904f = "Scroller.kt", m24905l = {C13449BR.isCloudIdUniversal, C13449BR.isCollaborative}, m24906m = "stop$reordable_debug")
public final class C0725x0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0719u0 f2445a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f2446b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0719u0 f2447c;

    /* JADX INFO: renamed from: d */
    public int f2448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0725x0(C0719u0 c0719u0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2447c = c0719u0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2446b = obj;
        this.f2448d |= Integer.MIN_VALUE;
        return this.f2447c.m1297d(this);
    }
}
