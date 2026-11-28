package p057cb;

import A.c;
import E1.Z;
import H0.h;
import H0.i;
import Q.k;
import S.T0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p446w0.B5;
import p446w0.C6510u5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3195x implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f37165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f37166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f37167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37168e;

    /* JADX WARN: Multi-variable type inference failed */
    public C3195x(String str, k kVar, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, C6510u5 c6510u5, String str2) {
        this.f37164a = str;
        this.f37165b = kVar;
        this.f37166c = pVar;
        this.f37167d = c6510u5;
        this.f37168e = str2;
    }

    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> innerTextField = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(innerTextField, "innerTextField");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(innerTextField) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            B5 b10 = B5.f78004a;
            c cVar = Z.a.f3106a;
            h hVarC = i.c(998269331, true, new C3193w(this.f37168e, 0), interfaceC6988n2);
            float f10 = C3199z.f37192d;
            b10.b(this.f37164a, innerTextField, true, true, cVar, this.f37165b, false, hVarC, null, null, null, this.f37166c, null, this.f37167d, new T0(f10, C3199z.f37193e, f10, C3199z.f37194f), null, interfaceC6988n2, ((iIntValue << 3) & 112) | 12807552, 100663296, 161600);
        }
        return Unit.f62964a;
    }
}
