package Ba;

import android.content.Context;
import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import p446w0.C1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f1046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f1047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1048c;

    public T(List<C.d> list, Context context, boolean z10) {
        this.f1046a = list;
        this.f1047b = context;
        this.f1048c = z10;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 0;
        S.A AppleMaterialDropdownMenu = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AppleMaterialDropdownMenu, "$this$AppleMaterialDropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(765983375);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            List<C.d> list = this.f1046a;
            if (list != null) {
                for (C.d dVar : list) {
                    H0.h hVarC = H0.i.c(450574494, true, new Q(dVar), interfaceC6988n2);
                    interfaceC6988n2.P(-1988613764);
                    boolean zO = interfaceC6988n2.O(dVar);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == c0912a) {
                        objA = new M(dVar, 0);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    p446w0.r.b(hVarC, (p308oi.a) objA, null, H0.i.c(1643226209, true, new S(dVar), interfaceC6988n2), false, null, null, interfaceC6988n2, 3078, 500);
                }
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(766008236);
            List<C.d> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                C1.a(null, (float) 0.5d, 0L, interfaceC6988n2, 48, 5);
            }
            interfaceC6988n2.J();
            H0.h hVar = V.f1050a;
            interfaceC6988n2.P(766023514);
            Context context = this.f1047b;
            boolean zC = interfaceC6988n2.C(context);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new N(context, 0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            p446w0.r.b(hVar, (p308oi.a) objA2, null, null, false, null, null, interfaceC6988n2, 6, 508);
            interfaceC6988n2.P(766031895);
            if (this.f1048c) {
                H0.h hVar2 = V.f1051b;
                interfaceC6988n2.P(766045162);
                boolean zC2 = interfaceC6988n2.C(context);
                Object objA3 = interfaceC6988n2.A();
                if (zC2 || objA3 == c0912a) {
                    objA3 = new O(context, 0);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                p446w0.r.b(hVar2, (p308oi.a) objA3, null, null, false, null, null, interfaceC6988n2, 6, 508);
            }
            interfaceC6988n2.J();
            if (E1.M.e(interfaceC6988n2, R.bool.debugInternal)) {
                H0.h hVar3 = V.f1052c;
                interfaceC6988n2.P(766065041);
                boolean zC3 = interfaceC6988n2.C(context);
                Object objA4 = interfaceC6988n2.A();
                if (zC3 || objA4 == c0912a) {
                    objA4 = new P(context, i10);
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                p446w0.r.b(hVar3, (p308oi.a) objA4, null, null, false, null, null, interfaceC6988n2, 6, 508);
            }
        }
        return Unit.f62964a;
    }
}
