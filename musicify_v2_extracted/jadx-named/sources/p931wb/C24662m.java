package p931wb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: wb.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.GoToButtonAction", m24904f = "GoToButtonAction.kt", m24905l = {29}, m24906m = "execute")
public final class C24662m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24663n f84112a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24663n f84114c;

    /* JADX INFO: renamed from: d */
    public int f84115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24662m(C24663n c24663n, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84114c = c24663n;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84113b = obj;
        this.f84115d |= Integer.MIN_VALUE;
        return this.f84114c.mo19214a(null, this);
    }
}
