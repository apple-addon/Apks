package p649g1;

import ai.C8541r;
import android.view.KeyEvent;
import com.google.android.gms.internal.measurement.C16984H4;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC16977G4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p295O1.C4290d;
import p355Qj.C4834H;
import p355Qj.InterfaceC4866h;
import p371Re.InterfaceC5193Q;
import p376Rj.C5486a;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p786o1.C20962H;
import p786o1.C21004i;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p938wj.C24721i;

/* JADX INFO: renamed from: g1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18623c implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60039a;

    public /* synthetic */ C18623c(int i10) {
        this.f60039a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static C4290d m24747b() {
        return new C4290d(1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final EnumC18475a m24748c(InterfaceC4866h interfaceC4866h, Object obj, Object obj2, AbstractC18775c abstractC18775c) {
        C4834H c4834h;
        if (abstractC18775c instanceof C4834H) {
            c4834h = (C4834H) abstractC18775c;
            int i10 = c4834h.f16168c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4834h.f16168c = i10 - Integer.MIN_VALUE;
            } else {
                c4834h = new C4834H(abstractC18775c);
            }
        } else {
            c4834h = new C4834H(abstractC18775c);
        }
        Object obj3 = c4834h.f16167b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4834h.f16168c;
        if (i11 == 0) {
            C8541r.m11034b(obj3);
            c4834h.f16166a = obj2;
            c4834h.f16168c = 1;
            if (interfaceC4866h.emit(obj, c4834h) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = c4834h.f16166a;
            C8541r.m11034b(obj3);
        }
        throw new C5486a(obj2);
    }

    /* JADX INFO: renamed from: d */
    public static void m24749d(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m24750e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m24751f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m24752g(String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m24753h(C20962H c20962h) throws Exception {
        try {
            c20962h.mo10035Z1();
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            if (!C1708A.m2849F(message, "mViewFlags", false) && !C1708A.m2849F(message, "LayoutNode", false)) {
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m24754i(KeyEvent keyEvent) {
        return C0953M.m1661b(keyEvent.getKeyCode());
    }

    /* JADX INFO: renamed from: j */
    public static final int m24755j(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m24756k() {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m24757l(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof C24721i) {
            return true;
        }
        return (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) && (((AbstractC23601t) abstractC23594o0Mo29958K0).mo8496O0() instanceof C24721i);
    }

    /* JADX INFO: renamed from: m */
    public static final void m24758m(InterfaceC21002h interfaceC21002h, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(interfaceC21002h, "<this>");
        InterfaceC6963I interfaceC6963I = (InterfaceC6963I) C21004i.m27763a(interfaceC21002h, C21471o0.f69650g);
        C7880e c7880eMo8266c = interfaceC6963I.mo8266c();
        try {
            interfaceC21233l.invoke(c7880eMo8266c);
        } finally {
            interfaceC6963I.mo8264a(c7880eMo8266c);
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f60039a) {
            case 3:
                return Boolean.valueOf(((InterfaceC16977G4) C16984H4.f54891b.get()).mo20822b());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20944p0());
        }
    }
}
