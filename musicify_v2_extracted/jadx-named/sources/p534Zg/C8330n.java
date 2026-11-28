package p534Zg;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Zg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.InstallationId$Companion", m24904f = "InstallationId.kt", m24905l = {32, 40}, m24906m = "create")
public final class C8330n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f28936a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28937b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8331o.a f28938c;

    /* JADX INFO: renamed from: d */
    public int f28939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8330n(C8331o.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28938c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28937b = obj;
        this.f28939d |= Integer.MIN_VALUE;
        return this.f28938c.m10864a(null, this);
    }
}
