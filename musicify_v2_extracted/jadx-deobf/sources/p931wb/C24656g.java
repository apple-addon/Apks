package p931wb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: wb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.AuthProtocolAction", m24904f = "AuthProtocolAction.kt", m24905l = {28}, m24906m = "execute")
public final class C24656g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f84099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24657h f84100b;

    /* JADX INFO: renamed from: c */
    public int f84101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24656g(C24657h c24657h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84100b = c24657h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84099a = obj;
        this.f84101c |= Integer.MIN_VALUE;
        return this.f84100b.mo19214a(null, this);
    }
}
