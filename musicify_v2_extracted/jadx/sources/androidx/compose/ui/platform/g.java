package androidx.compose.ui.platform;

import N0.m;
import android.view.View;
import com.apple.android.music.R;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f30164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f30165b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(h hVar, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        super(2);
        this.f30164a = hVar;
        this.f30165b = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            h hVar = this.f30164a;
            Object tag = hVar.f30166a.getTag(R.id.inspection_slot_table_set);
            Set set = J.g(tag) ? (Set) tag : null;
            a aVar = hVar.f30166a;
            if (set == null) {
                Object parent = aVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                set = J.g(tag2) ? (Set) tag2 : null;
            }
            if (set != null) {
                set.add(interfaceC6988n2.B());
                interfaceC6988n2.v();
            }
            boolean zC = interfaceC6988n2.C(hVar);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new d(hVar, null);
                interfaceC6988n2.t(objA);
            }
            V.g(aVar, (p) objA, interfaceC6988n2);
            boolean zC2 = interfaceC6988n2.C(hVar);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new e(hVar, null);
                interfaceC6988n2.t(objA2);
            }
            V.g(aVar, (p) objA2, interfaceC6988n2);
            F.a(m.f12656a.b(set), H0.i.c(-280240369, true, new f(hVar, this.f30165b), interfaceC6988n2), interfaceC6988n2, 56);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
