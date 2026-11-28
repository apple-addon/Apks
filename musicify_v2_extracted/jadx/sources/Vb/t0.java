package Vb;

import S.InterfaceC2095v;
import Sb.C2301v2;
import Sb.C2305w;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24060c;

    public /* synthetic */ t0(Object obj, int i10, Object obj2) {
        this.f24058a = i10;
        this.f24059b = obj;
        this.f24060c = obj2;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f24058a) {
            case 0:
                InterfaceC2095v BoxWithConstraints = (InterfaceC2095v) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC6988n.O(BoxWithConstraints) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    C2301v2.a((String) this.f24059b, (String) this.f24060c, BoxWithConstraints.d(), null, interfaceC6988n, 0);
                }
                return Unit.f62964a;
            default:
                S.A GroupedSection = (S.A) obj;
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(GroupedSection, "$this$GroupedSection");
                if ((iIntValue2 & 17) == 16 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    Sa.d0 d0Var = (Sa.d0) this.f24059b;
                    int i10 = 0;
                    for (Object obj4 : (Iterable) d0Var.f19279g) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        Sa.O o10 = (Sa.O) obj4;
                        ?? r10 = d0Var.f19279g;
                        boolean z10 = r10.size() > 1;
                        interfaceC6988n2.P(-1711866194);
                        boolean zO = interfaceC6988n2.O(o10);
                        C2305w c2305w = (C2305w) this.f24060c;
                        boolean zO2 = zO | interfaceC6988n2.O(c2305w);
                        Object objA = interfaceC6988n2.A();
                        if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                            objA = new F7.z(o10, 2, c2305w);
                            interfaceC6988n2.t(objA);
                        }
                        interfaceC6988n2.J();
                        AccountSettingsSubscriptionFragmentKt.c(o10, z10, (p308oi.a) objA, interfaceC6988n2, 0);
                        interfaceC6988n2.P(2066961222);
                        if (i10 != p042bi.o.s(r10)) {
                            AccountSettingsSubscriptionFragmentKt.d(interfaceC6988n2, 0);
                        }
                        interfaceC6988n2.J();
                        i10 = i11;
                    }
                }
                return Unit.f62964a;
        }
    }
}
