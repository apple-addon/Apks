package p558b0;

import androidx.emoji2.text.C8975c;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0973h;
import p127Fi.C1443i;
import p131G1.C1482b;
import p131G1.C1483c;
import p170I.C2137p;
import p419U0.C6543c;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p660gk.C18812g;
import p803oi.InterfaceC21233l;
import p807p0.C21319X;
import p807p0.C21335g0;
import p985z1.C25650H;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9733x1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35292a;

    public /* synthetic */ C9733x1(int i10) {
        this.f35292a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0101  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int iOffsetByCodePoints;
        switch (this.f35292a) {
            case 0:
                C21335g0 c21335g0 = (C21335g0) obj;
                String str = c21335g0.f69313g.f88265b;
                long j10 = c21335g0.f69312f;
                int i10 = C25664W.f88246c;
                int i11 = (int) (j10 & 4294967295L);
                if (i11 > 0) {
                    C8975c c8975cM2489i = C1443i.m2489i();
                    if (c8975cM2489i != null) {
                        int iM12123b = c8975cM2489i.m12123b(i11 - 1, str);
                        if (iM12123b >= 0) {
                            iOffsetByCodePoints = iM12123b;
                        } else if (i11 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i11, -1);
                        }
                    } else if (i11 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i11, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new C0973h(((int) (4294967295L & c21335g0.f69312f)) - iOffsetByCodePoints, 0);
            case 1:
                return MLIViewModel.replyJson$lambda$15((C18812g) obj);
            case 2:
                return AMSKit._get_metricsIdentifierProvider_$lambda$20((Session) obj);
            case 3:
                C6543c c6543c = (C6543c) obj;
                long j11 = c6543c.f22019a;
                return (9223372034707292159L & j11) != 9205357640488583168L ? new C2137p(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (4294967295L & c6543c.f22019a))) : C21319X.f69248a;
            case 4:
                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                onDrawWithContent.mo10035Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j12 = C7017y.f23608e;
                InterfaceC7568e.m10037J1(onDrawWithContent, AbstractC7014v.a.m9461d(new Pair[]{new Pair(fValueOf, new C7017y(j12)), new Pair(Float.valueOf(0.5f), new C7017y(C7017y.m9469b(j12, 0.9f))), new Pair(Float.valueOf(1.0f), new C7017y(C7017y.m9469b(j12, 0.6f)))}, 0L, 0L, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i12 = 0; i12 < size; i12++) {
                    Object obj2 = list.get(i12);
                    C1482b c1482b = (C19981l.m26521c(obj2, Boolean.FALSE) || obj2 == null) ? null : (C1482b) ((InterfaceC21233l) C25650H.f88157B.f11483b).invoke(obj2);
                    C19981l.m26522d(c1482b);
                    arrayList.add(c1482b);
                }
                return new C1483c(arrayList);
        }
    }
}
