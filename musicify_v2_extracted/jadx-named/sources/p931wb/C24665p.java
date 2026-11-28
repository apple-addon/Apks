package p931wb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: wb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction", m24904f = "OpenCommerceUrlAction.kt", m24905l = {63}, m24906m = "execute")
public final class C24665p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24667r f84119a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84120b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24667r f84121c;

    /* JADX INFO: renamed from: d */
    public int f84122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24665p(C24667r c24667r, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84121c = c24667r;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84120b = obj;
        this.f84122d |= Integer.MIN_VALUE;
        return this.f84121c.mo19214a(null, this);
    }
}
