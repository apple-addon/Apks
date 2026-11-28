package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6165w0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f20782a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6562g f20783b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f20784c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f20785d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f20786e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC6565j.a f20787f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC6565j.a f20788g;

    public C6165w0(AbstractC6565j.b bVar, C6562g c6562g, float f10, boolean z10, float f11, AbstractC6565j.a aVar, AbstractC6565j.a aVar2) {
        this.f20782a = bVar;
        this.f20783b = c6562g;
        this.f20784c = f10;
        this.f20785d = z10;
        this.f20786e = f11;
        this.f20787f = aVar;
        this.f20788g = aVar2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f20782a, this.f20783b.f22070d, this.f20784c, this.f20785d ? this.f20786e : 0, 112);
        C6561f.m8853b(constrainAs, this.f20787f, this.f20788g, 0.0f, 0.0f, 0.0f, 60);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
