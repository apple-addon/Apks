package p830q9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: q9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", m24904f = "CollaborationImpl.kt", m24905l = {48}, m24906m = "startCollaboration")
public final class C22773k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22774l f75861a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f75862b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C22774l f75863c;

    /* JADX INFO: renamed from: d */
    public int f75864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22773k(C22774l c22774l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f75863c = c22774l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f75862b = obj;
        this.f75864d |= Integer.MIN_VALUE;
        return this.f75863c.m29113k(0L, false, this);
    }
}
