package p830q9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: q9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl", m24904f = "CollaborationImpl.kt", m24905l = {81}, m24906m = "canJoinCollaboration")
public final class C22765c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22774l f75823a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f75824b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C22774l f75825c;

    /* JADX INFO: renamed from: d */
    public int f75826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22765c(C22774l c22774l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f75825c = c22774l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f75824b = obj;
        this.f75826d |= Integer.MIN_VALUE;
        return this.f75825c.m29105b(null, null, this);
    }
}
