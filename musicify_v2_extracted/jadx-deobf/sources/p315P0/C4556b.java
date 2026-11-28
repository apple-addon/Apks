package p315P0;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.C19981l;
import p108F.C1176C;
import p108F.C1184K;
import p195J3.C2497f;
import p398T0.C6228J;
import p398T0.InterfaceC6227I;
import p398T0.InterfaceC6250n;
import p786o1.C20956E;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;
import p921w1.C24243B;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.InterfaceC24279t;
import p942x1.C24854d;
import p964y1.EnumC25271a;
import p985z1.C25672c;

/* JADX INFO: renamed from: P0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4556b extends AbstractC4564j implements InterfaceC24279t, InterfaceC6250n {

    /* JADX INFO: renamed from: a */
    public final C4571q f15438a;

    /* JADX INFO: renamed from: b */
    public final C24243B f15439b;

    /* JADX INFO: renamed from: c */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f15440c;

    /* JADX INFO: renamed from: d */
    public final C24854d f15441d;

    /* JADX INFO: renamed from: e */
    public final String f15442e;

    /* JADX INFO: renamed from: f */
    public final Rect f15443f = new Rect();

    /* JADX INFO: renamed from: g */
    public final AutofillId f15444g;

    /* JADX INFO: renamed from: h */
    public final C1176C f15445h;

    /* JADX INFO: renamed from: j */
    public boolean f15446j;

    /* JADX INFO: renamed from: P0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15447a;

        static {
            int[] iArr = new int[EnumC25271a.values().length];
            try {
                iArr[EnumC25271a.f86678On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25271a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15447a = iArr;
        }
    }

    public C4556b(C4571q c4571q, C24243B c24243b, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C24854d c24854d, String str) {
        this.f15438a = c4571q;
        this.f15439b = c24243b;
        this.f15440c = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f15441d = c24854d;
        this.f15442e = str;
        viewTreeObserverOnGlobalLayoutListenerC8824a.setImportantForAutofill(1);
        AutofillId autofillId = viewTreeObserverOnGlobalLayoutListenerC8824a.getAutofillId();
        if (autofillId == null) {
            throw C2497f.m3983a("Required value was null.");
        }
        this.f15444g = autofillId;
        this.f15445h = new C1176C((Object) null);
    }

    @Override // p398T0.InterfaceC6250n
    /* JADX INFO: renamed from: a */
    public final void mo6860a(InterfaceC6227I interfaceC6227I, C6228J c6228j) {
        C20956E c20956eM27770g;
        C24276q c24276qMo27604u;
        C20956E c20956eM27770g2;
        C24276q c24276qMo27604u2;
        if (interfaceC6227I != null && (c20956eM27770g2 = C21008k.m27770g(interfaceC6227I)) != null && (c24276qMo27604u2 = c20956eM27770g2.mo27604u()) != null) {
            C24252K<C24260a<InterfaceC21233l<C25672c, Boolean>>> c24252k = C24275p.f81984g;
            C1184K<C24252K<?>, Object> c1184k = c24276qMo27604u2.f82005a;
            if (c1184k.m2069a(c24252k) || c1184k.m2069a(C24275p.f81985h)) {
                this.f15438a.f15465a.notifyViewExited(this.f15440c, c20956eM27770g2.f68149b);
            }
        }
        if (c6228j == null || (c20956eM27770g = C21008k.m27770g(c6228j)) == null || (c24276qMo27604u = c20956eM27770g.mo27604u()) == null) {
            return;
        }
        C24252K<C24260a<InterfaceC21233l<C25672c, Boolean>>> c24252k2 = C24275p.f81984g;
        C1184K<C24252K<?>, Object> c1184k2 = c24276qMo27604u.f82005a;
        if (c1184k2.m2069a(c24252k2) || c1184k2.m2069a(C24275p.f81985h)) {
            int i10 = c20956eM27770g.f68149b;
            this.f15441d.f84598a.m30900e(i10, new C4557c(this, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00e6  */
    @Override // p921w1.InterfaceC24279t
    /* JADX INFO: renamed from: b */
    public final void mo6861b(C20956E c20956e, C24276q c24276q) {
        boolean z10;
        Boolean bool;
        C25672c c25672c;
        C25672c c25672c2;
        C24276q c24276qMo27604u = c20956e.mo27604u();
        int i10 = c20956e.f68149b;
        String str = (c24276q == null || (c25672c2 = (C25672c) C24277r.m30491a(c24276q, C24245D.f81877E)) == null) ? null : c25672c2.f88265b;
        String str2 = (c24276qMo27604u == null || (c25672c = (C25672c) C24277r.m30491a(c24276qMo27604u, C24245D.f81877E)) == null) ? null : c25672c.f88265b;
        C4571q c4571q = this.f15438a;
        boolean z11 = false;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f15440c;
        if (str != str2) {
            if (str == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, true);
            } else if (str2 == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, false);
            } else if (C19981l.m26521c((InterfaceC4567m) C24277r.m30491a(c24276qMo27604u, C24245D.f81906r), InterfaceC4567m.a.f15457a)) {
                c4571q.m6879a(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, AutofillValue.forText(str2));
            }
        }
        EnumC25271a enumC25271a = c24276q != null ? (EnumC25271a) C24277r.m30491a(c24276q, C24245D.f81882J) : null;
        EnumC25271a enumC25271a2 = c24276qMo27604u != null ? (EnumC25271a) C24277r.m30491a(c24276qMo27604u, C24245D.f81882J) : null;
        if (enumC25271a != enumC25271a2) {
            if (enumC25271a == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, true);
            } else if (enumC25271a2 == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, false);
            } else if (C19981l.m26521c((InterfaceC4567m) C24277r.m30491a(c24276qMo27604u, C24245D.f81906r), InterfaceC4567m.a.f15458b)) {
                int i11 = a.f15447a[enumC25271a2.ordinal()];
                if (i11 != 1) {
                    bool = i11 != 2 ? null : Boolean.FALSE;
                } else {
                    bool = Boolean.TRUE;
                }
                if (bool != null) {
                    c4571q.m6879a(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, AutofillValue.forToggle(bool.booleanValue()));
                }
            }
        }
        InterfaceC4570p interfaceC4570p = c24276q != null ? (InterfaceC4570p) C24277r.m30491a(c24276q, C24245D.f81907s) : null;
        InterfaceC4570p interfaceC4570p2 = c24276qMo27604u != null ? (InterfaceC4570p) C24277r.m30491a(c24276qMo27604u, C24245D.f81907s) : null;
        if (!C19981l.m26521c(interfaceC4570p, interfaceC4570p2)) {
            if (interfaceC4570p == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, true);
            } else if (interfaceC4570p2 == null) {
                c4571q.m6880b(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, false);
            } else {
                c4571q.m6879a(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, ((C4561g) interfaceC4570p2).f15454a);
            }
        }
        if (c24276q == null) {
            z10 = false;
        } else if (c24276q.f82005a.m2069a(C24245D.f81905q)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c24276qMo27604u != null) {
            if (c24276qMo27604u.f82005a.m2069a(C24245D.f81905q)) {
                z11 = true;
            }
        }
        if (z10 != z11) {
            C1176C c1176c = this.f15445h;
            if (z11) {
                c1176c.m2003b(i10);
            } else {
                c1176c.m2006e(i10);
            }
        }
    }
}
