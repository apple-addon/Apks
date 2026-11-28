package p899ue;

import ai.C8541r;
import android.content.Context;
import androidx.room.AbstractC9504w;
import ci.C10359b;
import com.apple.android.music.commerce.fragments.C11375Z;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.google.android.gms.internal.measurement.AbstractC17201m;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17159g;
import com.google.android.gms.internal.measurement.C17180j;
import com.google.android.gms.internal.measurement.C17187k;
import com.google.android.gms.internal.measurement.C17204m2;
import com.google.android.gms.internal.measurement.C17236r;
import com.google.android.gms.internal.measurement.C17294z1;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17229q;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p035Bd.C0354c;
import p129G.C1477b;
import p149Gj.C1732w;
import p152H1.C1865a;
import p170I.C2042A0;
import p195J3.C2521r;
import p279N5.C3874b0;
import p282N8.C3932d;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p371Re.InterfaceC5193Q;
import p389Sb.C6072i5;
import p389Sb.C6121p5;
import p449Vb.C7110O;
import p625ei.InterfaceC18310e;
import p634f5.C18406o;
import p707j5.C19302a;
import p707j5.C19303b;
import p707j5.C19304c;
import p707j5.C19305d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: ue.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23512a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static Context f78628b;

    /* JADX INFO: renamed from: c */
    public static Boolean f78629c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f78630a;

    public /* synthetic */ C23512a(int i10) {
        this.f78630a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m29822b(C3932d c3932d, InterfaceC25604n interfaceC25604n, int i10) {
        C3932d c3932d2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(133446276);
        int i11 = (c25613qMo31819i.mo31797C(c3932d) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c3932d2 = c3932d;
        } else {
            c25613qMo31819i.mo31810P(407573934);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C7110O(6);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(407575797);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c3932d);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C2042A0(c3932d, 15);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            c3932d2 = c3932d;
            C1477b.m2528b(c3932d2, "OpenInAppleClassical", null, interfaceC21222a, (InterfaceC21222a) objMo31795A2, null, c25613qMo31819i, (i11 & 14) | 3504, 32);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11375Z(i10, 3, c3932d2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29823c(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m29824d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m29825e(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m29826f(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder sbM31d = C0004e.m31d("fromIndex: ", i10, ", toIndex: ", i11, ", size: ");
            sbM31d.append(i12);
            throw new IndexOutOfBoundsException(sbM31d.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "fromIndex: ", " > toIndex: "));
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m29827g(InterfaceC21050a interfaceC21050a) throws Exception {
        C10359b c10359bM565i = C0354c.m565i();
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC21052cMo24558J0.mo13839H0()) {
            try {
                c10359bM565i.add(interfaceC21052cMo24558J0.mo13849y0(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.f64582a;
        interfaceC21052cMo24558J0.close();
        ListIterator listIterator = C0354c.m560d(c10359bM565i).listIterator(0);
        while (true) {
            C10359b.b bVar = (C10359b.b) listIterator;
            if (!bVar.hasNext()) {
                return;
            }
            String str = (String) bVar.next();
            if (C1732w.m2973E(str, "room_fts_content_sync_", false)) {
                C1865a.m3094j("DROP TRIGGER IF EXISTS ".concat(str), interfaceC21050a);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC18310e m29828h(AbstractC9504w abstractC9504w, boolean z10, AbstractC18775c abstractC18775c) {
        if (!abstractC9504w.inCompatibilityMode$room_runtime_release()) {
            return abstractC9504w.getCoroutineScope().getCoroutineContext();
        }
        return z10 ? abstractC9504w.getTransactionContext$room_runtime_release() : abstractC9504w.getQueryContext();
    }

    /* JADX INFO: renamed from: i */
    public static synchronized boolean m29829i(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f78628b;
        if (context2 != null && (bool = f78629c) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f78629c = null;
        Boolean boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f78629c = boolValueOf;
        f78628b = applicationContext;
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: renamed from: j */
    public static final Object m29830j(AbstractC9504w db2, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(db2, "db");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        return C18406o.m24568a(new C19302a(db2, null, interfaceC21233l, z10, z11));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: k */
    public static final Object m29831k(AbstractC9504w abstractC9504w, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) throws Throwable {
        C19304c c19304c;
        AbstractC9504w abstractC9504w2;
        InterfaceC21233l interfaceC21233l2;
        boolean z12;
        boolean z13;
        if (continuation instanceof C19304c) {
            c19304c = (C19304c) continuation;
            int i10 = c19304c.f61752f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19304c.f61752f = i10 - Integer.MIN_VALUE;
            } else {
                c19304c = new C19304c(continuation);
            }
        } else {
            c19304c = new C19304c(continuation);
        }
        C19304c c19304c2 = c19304c;
        Object obj = c19304c2.f61751e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19304c2.f61752f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (abstractC9504w.inCompatibilityMode$room_runtime_release() && abstractC9504w.isOpenInternal() && abstractC9504w.inTransaction()) {
                C19305d c19305d = new C19305d(abstractC9504w, null, interfaceC21233l, z11, z10);
                c19304c2.f61752f = 1;
                Object objUseConnection$room_runtime_release = abstractC9504w.useConnection$room_runtime_release(z10, c19305d, c19304c2);
                if (objUseConnection$room_runtime_release != enumC18475a) {
                    return objUseConnection$room_runtime_release;
                }
            } else {
                c19304c2.f61747a = abstractC9504w;
                c19304c2.f61748b = interfaceC21233l;
                c19304c2.f61749c = z10;
                c19304c2.f61750d = z11;
                c19304c2.f61752f = 2;
                InterfaceC18310e interfaceC18310eM29828h = m29828h(abstractC9504w, z11, c19304c2);
                if (interfaceC18310eM29828h != enumC18475a) {
                    abstractC9504w2 = abstractC9504w;
                    interfaceC21233l2 = interfaceC21233l;
                    obj = interfaceC18310eM29828h;
                    z12 = z11;
                    z13 = z10;
                }
            }
        }
        if (i11 == 1) {
            C8541r.m11034b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        boolean z14 = c19304c2.f61750d;
        boolean z15 = c19304c2.f61749c;
        InterfaceC21233l interfaceC21233l3 = c19304c2.f61748b;
        AbstractC9504w abstractC9504w3 = c19304c2.f61747a;
        C8541r.m11034b(obj);
        z12 = z14;
        z13 = z15;
        interfaceC21233l2 = interfaceC21233l3;
        abstractC9504w2 = abstractC9504w3;
        C19303b c19303b = new C19303b(abstractC9504w2, null, interfaceC21233l2, z13, z12);
        c19304c2.f61747a = null;
        c19304c2.f61748b = null;
        c19304c2.f61752f = 3;
        Object objM6224f = C4101g.m6224f((InterfaceC18310e) obj, c19303b, c19304c2);
        return objM6224f == enumC18475a ? enumC18475a : objM6224f;
    }

    /* JADX INFO: renamed from: l */
    public static final C6072i5 m29832l(final MediaEntity mediaEntity, int i10, InterfaceC25604n interfaceC25604n, int i11, int i12) {
        interfaceC25604n.mo31810P(615523627);
        boolean z10 = true;
        final boolean z11 = (i12 & 2) == 0;
        if ((i12 & 4) != 0) {
            i10 = 100;
        }
        interfaceC25604n.mo31810P(-544968758);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        Object obj2 = objMo31795A;
        if (objMo31795A == obj) {
            C6072i5 c6072i5 = new C6072i5();
            if (i10 != 100) {
                c6072i5.m8421l(i10, false);
            }
            interfaceC25604n.mo31830t(c6072i5);
            obj2 = c6072i5;
        }
        final C6072i5 c6072i6 = (C6072i5) obj2;
        interfaceC25604n.mo31804J();
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-544964862);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C6121p5(c6072i6, 0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        Boolean boolValueOf = Boolean.valueOf(z11);
        interfaceC25604n.mo31810P(-544960612);
        boolean zMo31797C = interfaceC25604n.mo31797C(mediaEntity);
        if ((((i11 & 112) ^ 48) <= 32 || !interfaceC25604n.mo31813c(z11)) && (i11 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = zMo31797C | z10;
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (z12 || objMo31795A3 == obj) {
            objMo31795A3 = new InterfaceC21233l() { // from class: Sb.q5
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj3) {
                    C6072i5 c6072i7 = c6072i6;
                    MediaEntity mediaEntity2 = mediaEntity;
                    boolean z13 = z11;
                    C25549S DisposableEffect = (C25549S) obj3;
                    C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                    MediaEntity mediaEntityM8415f = c6072i7.m8415f();
                    c6072i7.f20479e.setValue(mediaEntity2);
                    c6072i7.f20488n = z13;
                    Long persistentId = mediaEntity2.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    c6072i7.f20478d.setValue(Long.valueOf(jLongValue));
                    c6072i7.f20482h = jLongValue;
                    c6072i7.m8422m(-1.0f);
                    c6072i7.m8414d(mediaEntity2);
                    mediaEntity2.getId();
                    LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                    if (libraryAttributes != null) {
                        libraryAttributes.getInMyLibrary();
                    }
                    LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.getIsDownloaded();
                    }
                    c6072i7.f20475a.mo31950p();
                    if (mediaEntity2 != mediaEntityM8415f) {
                        C4059J0 c4059j0 = c6072i7.f20486l;
                        if (c4059j0 != null) {
                            c4059j0.mo6132a(null);
                        }
                        c6072i7.m8419j();
                    }
                    return new C6142s5();
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31748a(mediaEntity, boolValueOf, (InterfaceC21233l) objMo31795A3, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return c6072i6;
    }

    /* JADX INFO: renamed from: m */
    public static C17159g m29833m(C17159g c17159g, C17204m2 c17204m2, C17236r c17236r, Boolean bool, Boolean bool2) {
        C17159g c17159g2 = new C17159g();
        Iterator<Integer> itM21452H = c17159g.m21452H();
        while (itM21452H.hasNext()) {
            int iIntValue = itM21452H.next().intValue();
            if (c17159g.m21451F(iIntValue)) {
                InterfaceC17229q interfaceC17229qMo21220a = c17236r.mo21220a(c17204m2, Arrays.asList(c17159g.m21463u(iIntValue), new C17180j(Double.valueOf(iIntValue)), c17159g));
                if (interfaceC17229qMo21220a.mo21457f().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC17229qMo21220a.mo21457f().equals(bool2)) {
                    c17159g2.m21450E(iIntValue, interfaceC17229qMo21220a);
                }
            }
        }
        return c17159g2;
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC17229q m29834n(C17159g c17159g, C17204m2 c17204m2, ArrayList arrayList, boolean z10) {
        InterfaceC17229q interfaceC17229qMo21220a;
        C17294z1.m21764j(1, "reduce", arrayList);
        C17294z1.m21767m(2, "reduce", arrayList);
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
        if (!(interfaceC17229qM20744a instanceof AbstractC17201m)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            interfaceC17229qMo21220a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
            if (interfaceC17229qMo21220a instanceof C17187k) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c17159g.m21447A() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC17229qMo21220a = null;
        }
        AbstractC17201m abstractC17201m = (AbstractC17201m) interfaceC17229qM20744a;
        int iM21447A = c17159g.m21447A();
        int i10 = z10 ? 0 : iM21447A - 1;
        int i11 = z10 ? iM21447A - 1 : 0;
        int i12 = z10 ? 1 : -1;
        if (interfaceC17229qMo21220a == null) {
            interfaceC17229qMo21220a = c17159g.m21463u(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (c17159g.m21451F(i10)) {
                interfaceC17229qMo21220a = abstractC17201m.mo21220a(c17204m2, Arrays.asList(interfaceC17229qMo21220a, c17159g.m21463u(i10), new C17180j(Double.valueOf(i10)), c17159g));
                if (interfaceC17229qMo21220a instanceof C17187k) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return interfaceC17229qMo21220a;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f78630a) {
            case 2:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20899M();
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20905S());
        }
    }
}
