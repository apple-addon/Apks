package Q9;

import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.models.anthem.MoveOperation;
import com.apple.android.music.mediaapi.models.anthem.OperationType;
import com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation;
import com.apple.android.music.mediaapi.models.anthem.RemoveOperation;
import com.apple.android.music.mediaapi.models.anthem.UpdateOperation;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15766a;

    public /* synthetic */ k(int i10) {
        this.f15766a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f15766a) {
            case 0:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j10 = C2558y.f23304b;
                X0.e.J1(drawWithContent, AbstractC2555v.a.h(new Pair[]{new Pair(fValueOf, new C2558y(j10)), new Pair(Float.valueOf(0.85f), new C2558y(j10)), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.f23310h))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                p295o5.c statement = (p295o5.c) obj;
                kotlin.jvm.internal.l.g(statement, "statement");
                p064ci.i iVar = new p064ci.i();
                while (statement.H0()) {
                    iVar.add(Integer.valueOf((int) statement.n0(0)));
                }
                return G.b.e(iVar);
            case 3:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 4:
                List it = (List) obj;
                kotlin.jvm.internal.l.g(it, "it");
                M0.q qVar = new M0.q();
                qVar.addAll(it);
                return qVar;
            case 5:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
            case 6:
                return MLIViewModel.parseJson$lambda$14((gk.g) obj);
            case 7:
                return AMSKit._get_accountProvider_$lambda$13((Session) obj);
            case 8:
                L semantics = (L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p445vi.l<Object>[] lVarArr = H.f80111a;
                K<Unit> k10 = D.f80073h;
                Unit unit = Unit.f62964a;
                semantics.d(k10, unit);
                return unit;
            default:
                String str = (String) obj;
                if (kotlin.jvm.internal.l.c(str, String.valueOf(OperationType.ADD.ordinal()))) {
                    return AddOperation.INSTANCE.serializer();
                }
                if (kotlin.jvm.internal.l.c(str, String.valueOf(OperationType.MOVE.ordinal()))) {
                    return MoveOperation.INSTANCE.serializer();
                }
                if (kotlin.jvm.internal.l.c(str, String.valueOf(OperationType.REMOVE.ordinal()))) {
                    return RemoveOperation.INSTANCE.serializer();
                }
                if (kotlin.jvm.internal.l.c(str, String.valueOf(OperationType.RENAME_UPDATE.ordinal()))) {
                    return UpdateOperation.INSTANCE.serializer();
                }
                if (kotlin.jvm.internal.l.c(str, String.valueOf(OperationType.REMOVE_ALL.ordinal()))) {
                    return RemoveAllOperation.INSTANCE.serializer();
                }
                throw new p044bk.i(A.b.e("Anthem Unknown type: ", str));
        }
    }
}
