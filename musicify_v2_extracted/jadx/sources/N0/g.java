package N0;

import androidx.lifecycle.C;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p042bi.v;
import p042bi.x;
import p506z0.C6964d1;
import p506z0.C6994q;
import p506z0.k1;
import p506z0.l1;
import p506z0.n1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12649c;

    public /* synthetic */ g(Object obj, int i10, Object obj2) {
        this.f12647a = i10;
        this.f12648b = obj;
        this.f12649c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    @Override // p308oi.a
    public final Object invoke() {
        List listU0;
        k1 k1VarF;
        Object obj = this.f12649c;
        Object obj2 = this.f12648b;
        switch (this.f12647a) {
            case 0:
                C6994q c6994q = ((h) obj2).f12651a;
                l1 l1Var = c6994q.f86144c;
                k1 k1VarF2 = l1Var.f();
                int i10 = 0;
                while (true) {
                    try {
                        o oVar = null;
                        if (i10 < l1Var.f86068b) {
                            if (k1VarF2.l(i10)) {
                                Object objN = k1VarF2.n(i10);
                                if (objN != obj) {
                                    C6964d1 c6964d1 = objN instanceof C6964d1 ? (C6964d1) objN : null;
                                    if ((c6964d1 != null ? c6964d1.f86007a : null) == obj) {
                                    }
                                }
                                o oVar2 = new o(i10, null);
                                k1VarF2.c();
                                oVar = oVar2;
                                if (oVar != null) {
                                    int i11 = oVar.f12657a;
                                    Integer num = oVar.f12658b;
                                    k1VarF = l1Var.f();
                                    try {
                                        ArrayList arrayListC = c.c(k1VarF, i11, num);
                                        k1VarF.c();
                                        listU0 = v.u0(c6994q.l0(), arrayListC);
                                    } catch (Throwable th2) {
                                        k1VarF.c();
                                        throw th2;
                                    }
                                } else {
                                    listU0 = x.f36258a;
                                }
                                return new a(listU0);
                            }
                            int[] iArr = k1VarF2.f86050b;
                            int i12 = i10 + 1;
                            int iC = (i12 < k1VarF2.f86051c ? iArr[(i12 * 5) + 4] : k1VarF2.f86053e) - n1.c(i10, iArr);
                            int i13 = 0;
                            while (true) {
                                if (i13 >= iC) {
                                    i10 = i12;
                                } else {
                                    Object objH = k1VarF2.h(i10, i13);
                                    if (objH != obj) {
                                        C6964d1 c6964d2 = objH instanceof C6964d1 ? (C6964d1) objH : null;
                                        if ((c6964d2 != null ? c6964d2.f86007a : null) != obj) {
                                            i13++;
                                        }
                                    }
                                    oVar = new o(i10, Integer.valueOf(i13));
                                }
                            }
                        } else {
                            Unit unit = Unit.f62964a;
                        }
                        k1VarF2.c();
                        if (oVar != null) {
                            int i14 = oVar.f12657a;
                            Integer num2 = oVar.f12658b;
                            k1VarF = l1Var.f();
                            ArrayList arrayListC2 = c.c(k1VarF, i14, num2);
                            k1VarF.c();
                            listU0 = v.u0(c6994q.l0(), arrayListC2);
                        } else {
                            listU0 = x.f36258a;
                        }
                        return new a(listU0);
                    } catch (Throwable th3) {
                        k1VarF2.c();
                        throw th3;
                    }
                }
            case 1:
                ((p069d1.a) obj2).a(0);
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            default:
                return ListenNowEpoxyController.countDownToLiveEvent_delegate$lambda$2((C) obj2, (ListenNowEpoxyController) obj);
        }
    }
}
