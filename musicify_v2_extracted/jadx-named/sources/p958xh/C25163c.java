package p958xh;

import com.apple.android.music.p586ui.modal.EnumC15469u0;
import kotlin.jvm.internal.AbstractC19983n;
import p170I.InterfaceC2125l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25163c extends AbstractC19983n implements InterfaceC21222a<C25175o<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC15469u0 f85853a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Float, Float> f85854b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Float> f85855c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2125l<Float> f85856d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Object, Boolean> f85857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25163c(EnumC15469u0 enumC15469u0, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, InterfaceC2125l interfaceC2125l, InterfaceC21233l interfaceC21233l2) {
        super(0);
        this.f85853a = enumC15469u0;
        this.f85854b = interfaceC21233l;
        this.f85855c = interfaceC21222a;
        this.f85856d = interfaceC2125l;
        this.f85857e = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21222a
    public final C25175o<Object> invoke() {
        return new C25175o<>(this.f85853a, this.f85854b, this.f85855c, this.f85856d, this.f85857e);
    }
}
