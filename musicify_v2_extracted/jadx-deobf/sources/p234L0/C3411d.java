package p234L0;

import ai.InterfaceC8527d;
import com.apple.android.music.playback.C13449BR;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: L0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3411d {
    /* JADX INFO: renamed from: a */
    public static final String m5320a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* JADX INFO: renamed from: b */
    public static final Object m5321b(Object[] objArr, C3428u c3428u, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        return m5322c(Arrays.copyOf(objArr, objArr.length), c3428u, interfaceC21222a, interfaceC25604n, 384 | ((i10 << 3) & 7168), 0);
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: c */
    public static final Object m5322c(Object[] objArr, C3428u c3428u, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        Object[] objArr2;
        final Object obj;
        Object objMo5330d;
        if ((i11 & 2) != 0) {
            c3428u = C3429v.f11484a;
        }
        final C3428u c3428u2 = c3428u;
        long jMo31823m = interfaceC25604n.mo31823m();
        C1710a.m2894h(36);
        final String string = Long.toString(jMo31823m, 36);
        C19981l.m26524f(string, "toString(...)");
        C19981l.m26523e(c3428u2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final InterfaceC3421n interfaceC3421n = (InterfaceC3421n) interfaceC25604n.mo31835y(C3424q.f11477a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj2) {
            Object objInvoke = (interfaceC3421n == null || (objMo5330d = interfaceC3421n.mo5330d(string)) == null) ? null : ((InterfaceC21233l) c3428u2.f11483b).invoke(objMo5330d);
            if (objInvoke == null) {
                objInvoke = interfaceC21222a.invoke();
            }
            objArr2 = objArr;
            Object c3412e = new C3412e(c3428u2, interfaceC3421n, string, objInvoke, objArr2);
            interfaceC25604n.mo31830t(c3412e);
            objMo31795A = c3412e;
        } else {
            objArr2 = objArr;
        }
        final C3412e c3412e2 = (C3412e) objMo31795A;
        Object objInvoke2 = Arrays.equals(objArr2, c3412e2.f11447e) ? c3412e2.f11446d : null;
        if (objInvoke2 == null) {
            objInvoke2 = interfaceC21222a.invoke();
        }
        boolean zMo31797C = interfaceC25604n.mo31797C(c3412e2) | ((((i10 & 112) ^ 48) > 32 && interfaceC25604n.mo31797C(c3428u2)) || (i10 & 48) == 32) | interfaceC25604n.mo31797C(interfaceC3421n) | interfaceC25604n.mo31809O(string) | interfaceC25604n.mo31797C(objInvoke2) | interfaceC25604n.mo31797C(objArr2);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj2) {
            Object obj3 = objInvoke2;
            final Object[] objArr3 = objArr2;
            obj = obj3;
            Object obj4 = new InterfaceC21222a() { // from class: L0.b
                /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    boolean z10;
                    C3412e c3412e3 = c3412e2;
                    InterfaceC3421n interfaceC3421n2 = c3412e3.f11444b;
                    InterfaceC3421n interfaceC3421n3 = interfaceC3421n;
                    boolean z11 = true;
                    if (interfaceC3421n2 != interfaceC3421n3) {
                        c3412e3.f11444b = interfaceC3421n3;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    String str = c3412e3.f11445c;
                    String str2 = string;
                    if (C19981l.m26521c(str, str2)) {
                        z11 = z10;
                    } else {
                        c3412e3.f11445c = str2;
                    }
                    c3412e3.f11443a = c3428u2;
                    c3412e3.f11446d = obj;
                    c3412e3.f11447e = objArr3;
                    InterfaceC3421n.a aVar = c3412e3.f11448f;
                    if (aVar != null && z11) {
                        aVar.mo5331a();
                        c3412e3.f11448f = null;
                        c3412e3.m5325b();
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj4);
            objMo31795A2 = obj4;
        } else {
            obj = objInvoke2;
        }
        C25549S c25549s = C25555V.f87862a;
        interfaceC25604n.mo31798D((InterfaceC21222a) objMo31795A2);
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m5323d(Object[] objArr, InterfaceC21222a<? extends T> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        return (T) m5322c(Arrays.copyOf(objArr, objArr.length), C3429v.f11484a, interfaceC21222a, interfaceC25604n, ((i10 << 6) & 7168) | C13449BR.showDescription, 0);
    }
}
