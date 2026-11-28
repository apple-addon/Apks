package Z2;

import K2.C1574b;
import android.content.Context;
import androidx.glance.appwidget.protobuf.C2902z;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2792z0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f27935g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f27937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f27940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<Integer> f27941f;

    /* JADX INFO: renamed from: Z2.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(Context context, int i10, p150gi.c cVar) {
            C2790y0 c2790y0;
            p049c3.f fVarU;
            if (cVar instanceof C2790y0) {
                c2790y0 = (C2790y0) cVar;
                int i11 = c2790y0.f27934e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c2790y0.f27934e = i11 - Integer.MIN_VALUE;
                } else {
                    c2790y0 = new C2790y0(this, cVar);
                }
            } else {
                c2790y0 = new C2790y0(this, cVar);
            }
            Object objA = c2790y0.f27932c;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i12 = c2790y0.f27934e;
            try {
                if (i12 == 0) {
                    p020ai.r.b(objA);
                    p216k3.f fVar = p216k3.f.f61860a;
                    F0 f10 = F0.f27644a;
                    String strB = q1.b(i10);
                    c2790y0.f27930a = context;
                    c2790y0.f27931b = i10;
                    c2790y0.f27934e = 1;
                    objA = fVar.a(context, f10, strB, c2790y0);
                    if (objA == aVar) {
                        return aVar;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c2790y0.f27931b;
                    context = c2790y0.f27930a;
                    p020ai.r.b(objA);
                }
                fVarU = (p049c3.f) objA;
            } catch (C1574b unused) {
                fVarU = p049c3.f.u();
            } catch (IOException unused2) {
                fVarU = p049c3.f.u();
            }
            Context context2 = context;
            int i13 = i10;
            C2902z.e<p049c3.g> eVarV = fVarU.v();
            int iN = p042bi.G.n(p042bi.p.A(eVarV, 10));
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            for (p049c3.g gVar : eVarV) {
                Pair pair = new Pair(gVar.t(), new Integer(gVar.u()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            LinkedHashMap linkedHashMapB = p042bi.H.B(linkedHashMap);
            return new C2792z0(context2, linkedHashMapB, fVarU.w(), i13, p042bi.v.Q0(linkedHashMapB.values()));
        }
    }

    public C2792z0() {
        throw null;
    }

    public C2792z0(Context context, LinkedHashMap linkedHashMap, int i10, int i11, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f27936a = context;
        this.f27937b = linkedHashMap;
        this.f27938c = i10;
        this.f27939d = i11;
        this.f27940e = linkedHashSet;
        this.f27941f = set;
    }

    public final int a(X2.k kVar) {
        p049c3.h hVarA = q1.a(this.f27936a, kVar);
        synchronized (this) {
            Integer num = (Integer) this.f27937b.get(hVarA);
            if (num != null) {
                int iIntValue = num.intValue();
                this.f27940e.add(Integer.valueOf(iIntValue));
                return iIntValue;
            }
            int i10 = this.f27938c;
            while (this.f27941f.contains(Integer.valueOf(i10))) {
                i10 = (i10 + 1) % D0.f27629c;
                if (i10 == this.f27938c) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.f27938c = (i10 + 1) % D0.f27629c;
            this.f27940e.add(Integer.valueOf(i10));
            this.f27941f.add(Integer.valueOf(i10));
            this.f27937b.put(hVarA, Integer.valueOf(i10));
            return i10;
        }
    }

    public final Object b(C2766m c2766m) {
        Object objD = p216k3.f.f61860a.d(this.f27936a, F0.f27644a, q1.b(this.f27939d), new A0(this, null), c2766m);
        return objD == p129fi.a.COROUTINE_SUSPENDED ? objD : Unit.f62964a;
    }
}
