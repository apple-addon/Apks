package p929w9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: w9.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1239, 1240, 1253, 1255, 1262}, m24906m = "shouldRetryApiCall")
public final class C24444P1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24445Q f82769a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f82770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24445Q f82771c;

    /* JADX INFO: renamed from: d */
    public int f82772d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24444P1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82771c = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82770b = obj;
        this.f82772d |= Integer.MIN_VALUE;
        return this.f82771c.m30584M0(0, this);
    }
}
