package p929w9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p660gk.C18823r;

/* JADX INFO: renamed from: w9.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiImpl", m24904f = "MediaApiImpl.kt", m24905l = {1218, 1219}, m24906m = "onAuthError")
public final class C24408D1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24445Q f82493a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f82494b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24445Q f82495c;

    /* JADX INFO: renamed from: d */
    public int f82496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24408D1(C24445Q c24445q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f82495c = c24445q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f82494b = obj;
        this.f82496d |= Integer.MIN_VALUE;
        C18823r c18823r = C24445Q.f82773x;
        return this.f82495c.m30576I0(this);
    }
}
