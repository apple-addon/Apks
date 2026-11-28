package p931wb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p952xb.C25081a;

/* JADX INFO: renamed from: wb.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.ReAuthOn403ProtocolAction", m24904f = "ReAuthOn403ProtocolAction.kt", m24905l = {51}, m24906m = "execute")
public final class C24673x extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C25081a f84135a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84136b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24671v f84137c;

    /* JADX INFO: renamed from: d */
    public int f84138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24673x(C24671v c24671v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84137c = c24671v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84136b = obj;
        this.f84138d |= Integer.MIN_VALUE;
        return this.f84137c.mo19214a(null, this);
    }
}
