package p258M5;

import android.os.Trace;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.utils.C9569m;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p399T1.C6265c;
import p443V5.InterfaceExecutorC7044a;
import p803oi.InterfaceC21222a;
import p892u5.C23421a;

/* JADX INFO: renamed from: M5.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3647z {
    /* JADX INFO: renamed from: a */
    public static final C3644w m5645a(final C3624c tracer, final String label, final InterfaceExecutorC7044a executor, final InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(tracer, "tracer");
        C19981l.m26525g(label, "label");
        C19981l.m26525g(executor, "executor");
        final MutableLiveData mutableLiveData = new MutableLiveData(InterfaceC3643v.f12437b);
        return new C3644w(mutableLiveData, C6265c.m8604a(new C6265c.c() { // from class: M5.x
            @Override // p399T1.C6265c.c
            /* JADX INFO: renamed from: g */
            public final Object mo833g(final C6265c.a aVar) {
                final InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                final MutableLiveData mutableLiveData2 = mutableLiveData;
                final C3624c c3624c = tracer;
                final String str = label;
                ((C9569m) executor).execute(new Runnable() { // from class: M5.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        String label2 = str;
                        InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                        MutableLiveData mutableLiveData3 = mutableLiveData2;
                        C6265c.a aVar2 = aVar;
                        C3624c c3624c2 = c3624c;
                        c3624c2.getClass();
                        boolean zIsEnabled = Trace.isEnabled();
                        if (zIsEnabled) {
                            try {
                                c3624c2.getClass();
                                C19981l.m26525g(label2, "label");
                                C23421a.m29714b(label2);
                            } catch (Throwable th2) {
                                if (zIsEnabled) {
                                    Trace.endSection();
                                }
                                throw th2;
                            }
                        }
                        try {
                            interfaceC21222a3.invoke();
                            InterfaceC3643v.a.c cVar = InterfaceC3643v.f12436a;
                            mutableLiveData3.postValue(cVar);
                            aVar2.m8605a(cVar);
                        } catch (Throwable th3) {
                            mutableLiveData3.postValue(new InterfaceC3643v.a.C25984a(th3));
                            aVar2.m8607c(th3);
                        }
                        Unit unit = Unit.f64582a;
                        if (zIsEnabled) {
                            Trace.endSection();
                        }
                    }
                });
                return Unit.f64582a;
            }
        }));
    }
}
