package sa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: sa.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoSession", m24904f = "ProtoSession.kt", m24905l = {97, 109}, m24906m = "negotiateSession")
public final class C23139g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23138f f77249a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f77250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23138f f77251c;

    /* JADX INFO: renamed from: d */
    public int f77252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23139g(C23138f c23138f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77251c = c23138f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77250b = obj;
        this.f77252d |= Integer.MIN_VALUE;
        return C23138f.m29456a(this.f77251c, null, null, null, this);
    }
}
