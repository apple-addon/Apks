package p436Uj;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p313Oj.AbstractC4538e;
import p313Oj.C4534a;

/* JADX INFO: renamed from: Uj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6890q {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4538e f23247a;

    static {
        String property;
        int i10 = C6899z.f23257a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = C1471t.m2521M(C1467p.m2504t(Arrays.asList(new C4534a()).iterator())).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    ((InterfaceC6889p) next).getClass();
                    do {
                        ((InterfaceC6889p) it.next()).getClass();
                    } while (it.hasNext());
                }
            }
            InterfaceC6889p interfaceC6889p = (InterfaceC6889p) next;
            if (interfaceC6889p == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            f23247a = interfaceC6889p.mo6850a();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
