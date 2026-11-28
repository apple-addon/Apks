package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.InterfaceC6555I;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6158v0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f20767a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.a f20768b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6565j.a f20769c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f20770d;

    public C6158v0(AbstractC6565j.b bVar, AbstractC6565j.a aVar, AbstractC6565j.a aVar2, boolean z10) {
        this.f20767a = bVar;
        this.f20768b = aVar;
        this.f20769c = aVar2;
        this.f20770d = z10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        InterfaceC6555I.m8849a(constrainAs.f22062d, this.f20767a, 0.0f, 6);
        C6561f.m8853b(constrainAs, this.f20768b, this.f20769c, 0.0f, 0.0f, this.f20770d ? 0.0f : 0.5f, 60);
        return Unit.f64582a;
    }
}
