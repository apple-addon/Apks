package p830q9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: q9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", m24904f = "CollaborationImpl.kt", m24905l = {C13449BR.topBody}, m24906m = "changeInviteType")
public final class C22766d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22774l f75827a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f75828b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C22774l f75829c;

    /* JADX INFO: renamed from: d */
    public int f75830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22766d(C22774l c22774l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f75829c = c22774l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f75828b = obj;
        this.f75830d |= Integer.MIN_VALUE;
        return this.f75829c.m29106c(0L, false, this);
    }
}
