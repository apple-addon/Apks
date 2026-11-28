package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: ob.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {C13449BR.hideTitle}, m24906m = "getCert")
public final class C21175h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21172e f68955a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f68956b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21172e f68957c;

    /* JADX INFO: renamed from: d */
    public int f68958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21175h(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68957c = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68956b = obj;
        this.f68958d |= Integer.MIN_VALUE;
        C8348c c8348c = C21172e.f68938d;
        return this.f68957c.m27869c(null, this);
    }
}
