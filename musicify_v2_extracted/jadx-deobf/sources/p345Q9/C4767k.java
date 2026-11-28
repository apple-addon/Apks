package p345Q9;

import ci.C10366i;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p129G.C1477b;
import p149Gj.C1710a;
import p253M0.C3584q;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p569bk.C10097i;
import p660gk.C18812g;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Q9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4767k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15962a;

    public /* synthetic */ C4767k(int i10) {
        this.f15962a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f15962a) {
            case 0:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j10 = C7017y.f23605b;
                InterfaceC7568e.m10037J1(drawWithContent, AbstractC7014v.a.m9465h(new Pair[]{new Pair(fValueOf, new C7017y(j10)), new Pair(Float.valueOf(0.85f), new C7017y(j10)), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.f23611h))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                InterfaceC21052c statement = (InterfaceC21052c) obj;
                C19981l.m26525g(statement, "statement");
                C10366i c10366i = new C10366i();
                while (statement.mo13839H0()) {
                    c10366i.add(Integer.valueOf((int) statement.mo13845n0(0)));
                }
                return C1477b.m2531e(c10366i);
            case 3:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 4:
                List it = (List) obj;
                C19981l.m26525g(it, "it");
                C3584q c3584q = new C3584q();
                c3584q.addAll(it);
                return c3584q;
            case 5:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 6:
                return MLIViewModel.parseJson$lambda$14((C18812g) obj);
            case 7:
                return AMSKit._get_accountProvider_$lambda$13((Session) obj);
            case 8:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81896h;
                Unit unit = Unit.f64582a;
                semantics.mo11527d(c24252k, unit);
                return unit;
            default:
                String str = (String) obj;
                if (C19981l.m26521c(str, String.valueOf(OperationType.ADD.ordinal()))) {
                    return AddOperation.INSTANCE.serializer();
                }
                if (C19981l.m26521c(str, String.valueOf(OperationType.MOVE.ordinal()))) {
                    return MoveOperation.INSTANCE.serializer();
                }
                if (C19981l.m26521c(str, String.valueOf(OperationType.REMOVE.ordinal()))) {
                    return RemoveOperation.INSTANCE.serializer();
                }
                if (C19981l.m26521c(str, String.valueOf(OperationType.RENAME_UPDATE.ordinal()))) {
                    return UpdateOperation.INSTANCE.serializer();
                }
                if (C19981l.m26521c(str, String.valueOf(OperationType.REMOVE_ALL.ordinal()))) {
                    return RemoveAllOperation.INSTANCE.serializer();
                }
                throw new C10097i(C0001b.m5e("Anthem Unknown type: ", str));
        }
    }
}
