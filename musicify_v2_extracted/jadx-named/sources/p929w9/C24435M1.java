package p929w9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: w9.M1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {C13449BR.outOfSync}, m24906m = "reset")
public final class C24435M1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24445Q f82706a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f82707b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24445Q f82708c;

    /* JADX INFO: renamed from: d */
    public int f82709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24435M1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82708c = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82707b = obj;
        this.f82709d |= Integer.MIN_VALUE;
        return this.f82708c.mo30617j0(this);
    }
}
