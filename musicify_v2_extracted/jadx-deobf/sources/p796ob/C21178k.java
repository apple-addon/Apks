package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: ob.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {C13449BR.showDescription}, m24906m = "resetSession")
public final class C21178k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21172e f68968a;

    /* JADX INFO: renamed from: b */
    public C8348c f68969b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f68970c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21172e f68971d;

    /* JADX INFO: renamed from: e */
    public int f68972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21178k(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68971d = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68970c = obj;
        this.f68972e |= Integer.MIN_VALUE;
        C8348c c8348c = C21172e.f68938d;
        return this.f68971d.m27872f(this);
    }
}
