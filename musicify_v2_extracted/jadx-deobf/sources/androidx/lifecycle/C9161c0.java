package androidx.lifecycle;

import ai.C8538o;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.C4087Y;
import p296O2.C4315j;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p890u3.C23408a;

/* JADX INFO: renamed from: androidx.lifecycle.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9161c0 {

    /* JADX INFO: renamed from: a */
    public static final C4315j f32001a = new C4315j();

    /* JADX INFO: renamed from: a */
    public static final C23408a m12808a(AbstractC9159b0 abstractC9159b0) {
        C23408a c23408a;
        C19981l.m26525g(abstractC9159b0, "<this>");
        synchronized (f32001a) {
            c23408a = (C23408a) abstractC9159b0.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c23408a == null) {
                InterfaceC18310e interfaceC18310eMo6852z0 = C18311f.f58862a;
                try {
                    C7858c c7858c = C4087Y.f13770a;
                    interfaceC18310eMo6852z0 = C6890q.f23247a.mo6852z0();
                } catch (C8538o | IllegalStateException unused) {
                }
                C23408a c23408a2 = new C23408a(interfaceC18310eMo6852z0.plus(C1725p.m2943c()));
                abstractC9159b0.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c23408a2);
                c23408a = c23408a2;
            }
        }
        return c23408a;
    }
}
