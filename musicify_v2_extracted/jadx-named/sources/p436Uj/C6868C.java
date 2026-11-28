package p436Uj;

import kotlin.jvm.internal.C19981l;
import p116F7.C1325h;
import p292Nj.InterfaceC4065M0;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6868C {

    /* JADX INFO: renamed from: a */
    public static final C6898y f23197a = new C6898y("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    public static final C6866A f23198b = new C6866A(0, (byte) 0);

    /* JADX INFO: renamed from: c */
    public static final C1325h f23199c = new C1325h(1);

    /* JADX INFO: renamed from: d */
    public static final C6867B f23200d = new C6867B(0);

    /* JADX INFO: renamed from: a */
    public static final void m9237a(InterfaceC18310e interfaceC18310e, Object obj) {
        if (obj == f23197a) {
            return;
        }
        if (!(obj instanceof C6873H)) {
            Object objFold = interfaceC18310e.fold(null, f23199c);
            C19981l.m26523e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((InterfaceC4065M0) objFold).mo6169v(obj);
            return;
        }
        C6873H c6873h = (C6873H) obj;
        InterfaceC4065M0<Object>[] interfaceC4065M0Arr = c6873h.f23209c;
        int length = interfaceC4065M0Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            InterfaceC4065M0<Object> interfaceC4065M0 = interfaceC4065M0Arr[length];
            C19981l.m26522d(interfaceC4065M0);
            interfaceC4065M0.mo6169v(c6873h.f23208b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m9238b(InterfaceC18310e interfaceC18310e) {
        Object objFold = interfaceC18310e.fold(0, f23198b);
        C19981l.m26522d(objFold);
        return objFold;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m9239c(InterfaceC18310e interfaceC18310e, Object obj) {
        if (obj == null) {
            obj = m9238b(interfaceC18310e);
        }
        if (obj == 0) {
            return f23197a;
        }
        return obj instanceof Integer ? interfaceC18310e.fold(new C6873H(((Number) obj).intValue(), interfaceC18310e), f23200d) : ((InterfaceC4065M0) obj).mo6168f0(interfaceC18310e);
    }
}
