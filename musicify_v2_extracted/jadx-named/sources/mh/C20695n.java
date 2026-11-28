package mh;

import ai.C8540q;
import ai.C8541r;
import android.os.Build;
import kotlin.jvm.internal.C19981l;
import p438V0.C6984c;
import p478X0.InterfaceC7566c;

/* JADX INFO: renamed from: mh.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20695n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, mh.k] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v7, types: [mh.a] */
    /* JADX INFO: renamed from: a */
    public static final void m27264a(C20692k c20692k, InterfaceC7566c interfaceC7566c) {
        Object objM11033a;
        C19981l.m26525g(c20692k, "<this>");
        boolean z10 = Build.VERSION.SDK_INT >= 31 && C6984c.m9427b(interfaceC7566c.mo10004E1().m10019a()).isHardwareAccelerated();
        boolean zM27259e = C20694m.m27259e(c20692k);
        if (zM27259e && z10) {
            InterfaceC20682a c20665f = c20692k.f67242m0;
            if (!(c20665f instanceof C20665F)) {
                c20665f = new C20665F(c20692k);
            }
            c20692k.m27250v2(c20665f);
            return;
        }
        if (zM27259e) {
            InterfaceC20682a interfaceC20682a = c20692k.f67242m0;
            boolean z11 = interfaceC20682a instanceof C20672M;
            ?? r10 = interfaceC20682a;
            if (!z11) {
                C20672M.f67160h.getClass();
                Object obj = null;
                if (C20672M.f67161i) {
                    try {
                        objM11033a = new C20672M(c20692k);
                    } catch (Throwable th2) {
                        objM11033a = C8541r.m11033a(th2);
                    }
                    if (C8540q.m11032a(objM11033a) != null) {
                        C20672M.f67161i = false;
                    }
                    obj = (C20672M) (objM11033a instanceof C8540q.a ? null : objM11033a);
                }
                r10 = obj;
            }
            if (r10 != 0) {
                c20692k.m27250v2(r10);
                return;
            }
        }
        if (c20692k.f67242m0 instanceof C20680V) {
            return;
        }
        c20692k.m27250v2(new C20680V(c20692k));
    }
}
