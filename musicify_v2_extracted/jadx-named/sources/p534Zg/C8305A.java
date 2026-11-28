package p534Zg;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Zg.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", m24904f = "SessionFirelogPublisher.kt", m24905l = {94}, m24906m = "shouldLogSession")
public final class C8305A extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8342z f28850a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28851b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8342z f28852c;

    /* JADX INFO: renamed from: d */
    public int f28853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8305A(C8342z c8342z, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28852c = c8342z;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28851b = obj;
        this.f28853d |= Integer.MIN_VALUE;
        return C8342z.m10870b(this.f28852c, this);
    }
}
