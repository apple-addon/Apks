package p292Nj;

import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p436Uj.C6899z;
import p496Xj.C7858c;

/* JADX INFO: renamed from: Nj.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4064M {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4070P f13747a;

    static {
        String property;
        AbstractC4538e abstractC4538e;
        int i10 = C6899z.f23257a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e2 = C6890q.f23247a;
            abstractC4538e2.getClass();
            abstractC4538e = !(abstractC4538e2 instanceof InterfaceC4070P) ? RunnableC4062L.f13745j : abstractC4538e2;
        } else {
            abstractC4538e = RunnableC4062L.f13745j;
        }
        f13747a = abstractC4538e;
    }
}
