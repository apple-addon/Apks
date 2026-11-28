package p423ue;

import A.e;
import Bd.c;
import G.b;
import Gj.w;
import I.A0;
import J3.r;
import N5.b0;
import N8.d;
import Nj.C1699g;
import Re.Q;
import Sb.C2214i5;
import Sb.C2263p5;
import Vb.O;
import android.content.Context;
import com.apple.android.music.commerce.fragments.Z;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.google.android.gms.internal.measurement.AbstractC4643m;
import com.google.android.gms.internal.measurement.C4601g;
import com.google.android.gms.internal.measurement.C4622j;
import com.google.android.gms.internal.measurement.C4629k;
import com.google.android.gms.internal.measurement.C4646m2;
import com.google.android.gms.internal.measurement.C4735z1;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4671q;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116f5.o;
import p308oi.l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f76874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f76875c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76876a;

    public /* synthetic */ a(int i10) {
        this.f76876a = i10;
    }

    public static final void b(d dVar, InterfaceC6988n interfaceC6988n, int i10) {
        d dVar2;
        C6994q c6994qI = interfaceC6988n.i(133446276);
        int i11 = (c6994qI.C(dVar) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            dVar2 = dVar;
        } else {
            c6994qI.P(407573934);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new O(6);
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(407575797);
            boolean zC = c6994qI.C(dVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new A0(dVar, 15);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            dVar2 = dVar;
            b.b(dVar2, "OpenInAppleClassical", null, aVar, (p308oi.a) objA2, null, c6994qI, (i11 & 14) | 3504, 32);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Z(i10, 3, dVar2);
        }
    }

    public static final void c(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void e(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
    }

    public static final void f(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder sbD = e.d("fromIndex: ", i10, ", toIndex: ", i11, ", size: ");
            sbD.append(i12);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(r.d(i10, i11, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final void g(p295o5.a aVar) throws Exception {
        p064ci.b bVarI = c.i();
        p295o5.c cVarJ0 = aVar.J0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cVarJ0.H0()) {
            try {
                bVarI.add(cVarJ0.y0(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(cVarJ0, th2);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.f62964a;
        cVarJ0.close();
        ListIterator listIterator = c.d(bVarI).listIterator(0);
        while (true) {
            p064ci.b.C0454b c0454b = (p064ci.b.C0454b) listIterator;
            if (!c0454b.hasNext()) {
                return;
            }
            String str = (String) c0454b.next();
            if (w.E(str, "room_fts_content_sync_", false)) {
                H1.a.j("DROP TRIGGER IF EXISTS ".concat(str), aVar);
            }
        }
    }

    public static final p108ei.e h(androidx.room.w wVar, boolean z10, p150gi.c cVar) {
        if (!wVar.inCompatibilityMode$room_runtime_release()) {
            return wVar.getCoroutineScope().getCoroutineContext();
        }
        return z10 ? wVar.getTransactionContext$room_runtime_release() : wVar.getQueryContext();
    }

    public static synchronized boolean i(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f76874b;
        if (context2 != null && (bool = f76875c) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f76875c = null;
        Boolean boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f76875c = boolValueOf;
        f76874b = applicationContext;
        return boolValueOf.booleanValue();
    }

    public static final Object j(androidx.room.w db2, boolean z10, boolean z11, l lVar) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        return o.a(new p197j5.a(db2, null, lVar, z10, z11));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object k(androidx.room.w wVar, Continuation continuation, l lVar, boolean z10, boolean z11) throws Throwable {
        p197j5.c cVar;
        androidx.room.w wVar2;
        l lVar2;
        boolean z12;
        boolean z13;
        if (continuation instanceof p197j5.c) {
            cVar = (p197j5.c) continuation;
            int i10 = cVar.f60181f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f60181f = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new p197j5.c(continuation);
            }
        } else {
            cVar = new p197j5.c(continuation);
        }
        p197j5.c cVar2 = cVar;
        Object obj = cVar2.f60180e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f60181f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (wVar.inCompatibilityMode$room_runtime_release() && wVar.isOpenInternal() && wVar.inTransaction()) {
                p197j5.d dVar = new p197j5.d(wVar, null, lVar, z11, z10);
                cVar2.f60181f = 1;
                Object objUseConnection$room_runtime_release = wVar.useConnection$room_runtime_release(z10, dVar, cVar2);
                if (objUseConnection$room_runtime_release != aVar) {
                    return objUseConnection$room_runtime_release;
                }
            } else {
                cVar2.f60176a = wVar;
                cVar2.f60177b = lVar;
                cVar2.f60178c = z10;
                cVar2.f60179d = z11;
                cVar2.f60181f = 2;
                p108ei.e eVarH = h(wVar, z11, cVar2);
                if (eVarH != aVar) {
                    wVar2 = wVar;
                    lVar2 = lVar;
                    obj = eVarH;
                    z12 = z11;
                    z13 = z10;
                }
            }
        }
        if (i11 == 1) {
            p020ai.r.b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        boolean z14 = cVar2.f60179d;
        boolean z15 = cVar2.f60178c;
        l lVar3 = cVar2.f60177b;
        androidx.room.w wVar3 = cVar2.f60176a;
        p020ai.r.b(obj);
        z12 = z14;
        z13 = z15;
        lVar2 = lVar3;
        wVar2 = wVar3;
        p197j5.b bVar = new p197j5.b(wVar2, null, lVar2, z13, z12);
        cVar2.f60176a = null;
        cVar2.f60177b = null;
        cVar2.f60181f = 3;
        Object objF = C1699g.f((p108ei.e) obj, bVar, cVar2);
        return objF == aVar ? aVar : objF;
    }

    public static final C2214i5 l(final MediaEntity mediaEntity, int i10, InterfaceC6988n interfaceC6988n, int i11, int i12) {
        interfaceC6988n.P(615523627);
        boolean z10 = true;
        final boolean z11 = (i12 & 2) == 0;
        if ((i12 & 4) != 0) {
            i10 = 100;
        }
        interfaceC6988n.P(-544968758);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        Object obj2 = objA;
        if (objA == obj) {
            C2214i5 c2214i5 = new C2214i5();
            if (i10 != 100) {
                c2214i5.l(i10, false);
            }
            interfaceC6988n.t(c2214i5);
            obj2 = c2214i5;
        }
        final C2214i5 c2214i6 = (C2214i5) obj2;
        interfaceC6988n.J();
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(-544964862);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = new C2263p5(c2214i6, 0);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.c(unit, (l) objA2, interfaceC6988n);
        Boolean boolValueOf = Boolean.valueOf(z11);
        interfaceC6988n.P(-544960612);
        boolean zC = interfaceC6988n.C(mediaEntity);
        if ((((i11 & 112) ^ 48) <= 32 || !interfaceC6988n.c(z11)) && (i11 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = zC | z10;
        Object objA3 = interfaceC6988n.A();
        if (z12 || objA3 == obj) {
            objA3 = new l() { // from class: Sb.q5
                @Override // p308oi.l
                public final Object invoke(Object obj3) {
                    C2214i5 c2214i7 = c2214i6;
                    MediaEntity mediaEntity2 = mediaEntity;
                    boolean z13 = z11;
                    p506z0.S DisposableEffect = (p506z0.S) obj3;
                    kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                    MediaEntity mediaEntityF = c2214i7.f();
                    c2214i7.f20220e.setValue(mediaEntity2);
                    c2214i7.f20228n = z13;
                    Long persistentId = mediaEntity2.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    c2214i7.f20219d.setValue(Long.valueOf(jLongValue));
                    c2214i7.f20223h = jLongValue;
                    c2214i7.m(-1.0f);
                    c2214i7.d(mediaEntity2);
                    mediaEntity2.getId();
                    LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                    if (libraryAttributes != null) {
                        libraryAttributes.getInMyLibrary();
                    }
                    LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.getIsDownloaded();
                    }
                    c2214i7.f20216a.p();
                    if (mediaEntity2 != mediaEntityF) {
                        Nj.J0 j10 = c2214i7.l;
                        if (j10 != null) {
                            j10.a(null);
                        }
                        c2214i7.j();
                    }
                    return new C2283s5();
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        V.a(mediaEntity, boolValueOf, (l) objA3, interfaceC6988n);
        interfaceC6988n.J();
        return c2214i6;
    }

    public static C4601g m(C4601g c4601g, C4646m2 c4646m2, com.google.android.gms.internal.measurement.r rVar, Boolean bool, Boolean bool2) {
        C4601g c4601g2 = new C4601g();
        Iterator<Integer> itH = c4601g.H();
        while (itH.hasNext()) {
            int iIntValue = itH.next().intValue();
            if (c4601g.F(iIntValue)) {
                InterfaceC4671q interfaceC4671qA = rVar.a(c4646m2, Arrays.asList(c4601g.u(iIntValue), new C4622j(Double.valueOf(iIntValue)), c4601g));
                if (interfaceC4671qA.f().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC4671qA.f().equals(bool2)) {
                    c4601g2.E(iIntValue, interfaceC4671qA);
                }
            }
        }
        return c4601g2;
    }

    public static InterfaceC4671q n(C4601g c4601g, C4646m2 c4646m2, ArrayList arrayList, boolean z10) {
        InterfaceC4671q interfaceC4671qA;
        C4735z1.j(1, "reduce", arrayList);
        C4735z1.m(2, "reduce", arrayList);
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
        if (!(interfaceC4671qA2 instanceof AbstractC4643m)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
            if (interfaceC4671qA instanceof C4629k) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c4601g.A() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC4671qA = null;
        }
        AbstractC4643m abstractC4643m = (AbstractC4643m) interfaceC4671qA2;
        int iA = c4601g.A();
        int i10 = z10 ? 0 : iA - 1;
        int i11 = z10 ? iA - 1 : 0;
        int i12 = z10 ? 1 : -1;
        if (interfaceC4671qA == null) {
            interfaceC4671qA = c4601g.u(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (c4601g.F(i10)) {
                interfaceC4671qA = abstractC4643m.a(c4646m2, Arrays.asList(interfaceC4671qA, c4601g.u(i10), new C4622j(Double.valueOf(i10)), c4601g));
                if (interfaceC4671qA instanceof C4629k) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return interfaceC4671qA;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f76876a) {
            case 2:
                return ((L4) I4.f53457b.get()).M();
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).S());
        }
    }
}
