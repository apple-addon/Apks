package p024b0;

import E1.C1049h;
import Fi.i;
import G1.b;
import I.C1257p;
import V0.AbstractC2555v;
import V0.C2558y;
import X0.e;
import androidx.emoji2.text.c;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import gk.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p311p0.X;
import p311p0.g0;
import p507z1.H;
import p507z1.W;

/* JADX INFO: renamed from: b0.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3056x1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34756a;

    public /* synthetic */ C3056x1(int i10) {
        this.f34756a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0101  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int iOffsetByCodePoints;
        switch (this.f34756a) {
            case 0:
                g0 g0Var = (g0) obj;
                String str = g0Var.f67633g.f86347b;
                long j10 = g0Var.f67632f;
                int i10 = W.f86328c;
                int i11 = (int) (j10 & 4294967295L);
                if (i11 > 0) {
                    c cVarI = i.i();
                    if (cVarI != null) {
                        int iB = cVarI.b(i11 - 1, str);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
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
                return new C1049h(((int) (4294967295L & g0Var.f67632f)) - iOffsetByCodePoints, 0);
            case 1:
                return MLIViewModel.replyJson$lambda$15((g) obj);
            case 2:
                return AMSKit._get_metricsIdentifierProvider_$lambda$20((Session) obj);
            case 3:
                U0.c cVar = (U0.c) obj;
                long j11 = cVar.f21743a;
                return (9223372034707292159L & j11) != 9205357640488583168L ? new C1257p(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (4294967295L & cVar.f21743a))) : X.f67568a;
            case 4:
                X0.c onDrawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                onDrawWithContent.Z1();
                Float fValueOf = Float.valueOf(0.0f);
                long j12 = C2558y.f23307e;
                e.J1(onDrawWithContent, AbstractC2555v.a.d(new Pair[]{new Pair(fValueOf, new C2558y(j12)), new Pair(Float.valueOf(0.5f), new C2558y(C2558y.b(j12, 0.9f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(j12, 0.6f)))}, 0L, 0L, 14), 0L, 0L, 0.0f, null, null, 6, 62);
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i12 = 0; i12 < size; i12++) {
                    Object obj2 = list.get(i12);
                    b bVar = (kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) || obj2 == null) ? null : (b) ((l) H.f86242B.f11357b).invoke(obj2);
                    kotlin.jvm.internal.l.d(bVar);
                    arrayList.add(bVar);
                }
                return new G1.c(arrayList);
        }
    }
}
