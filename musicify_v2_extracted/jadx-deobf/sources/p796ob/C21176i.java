package p796ob;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: ob.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.foothill.MescalUtils", m24904f = "MescalUtils.kt", m24905l = {C13449BR.isDarkBG}, m24906m = "postExchangeData")
public final class C21176i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f68959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21172e f68960b;

    /* JADX INFO: renamed from: c */
    public int f68961c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21176i(C21172e c21172e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f68960b = c21172e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f68959a = obj;
        this.f68961c |= Integer.MIN_VALUE;
        C8348c c8348c = C21172e.f68938d;
        return this.f68960b.m27870d(this, null, null);
    }
}
