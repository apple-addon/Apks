package M5;

import android.os.Trace;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    public static final w a(final C1643c tracer, final String label, final V5.a executor, final p308oi.a aVar) {
        kotlin.jvm.internal.l.g(tracer, "tracer");
        kotlin.jvm.internal.l.g(label, "label");
        kotlin.jvm.internal.l.g(executor, "executor");
        final MutableLiveData mutableLiveData = new MutableLiveData(v.f12285b);
        return new w(mutableLiveData, T1.c.a(new T1.c.InterfaceC0208c() { // from class: M5.x
            @Override // T1.c.InterfaceC0208c
            public final Object g(final T1.c.a aVar2) {
                final p308oi.a aVar3 = aVar;
                final MutableLiveData mutableLiveData2 = mutableLiveData;
                final C1643c c1643c = tracer;
                final String str = label;
                ((androidx.work.impl.utils.m) executor).execute(new Runnable() { // from class: M5.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        String label2 = str;
                        p308oi.a aVar4 = aVar3;
                        MutableLiveData mutableLiveData3 = mutableLiveData2;
                        T1.c.a aVar5 = aVar2;
                        C1643c c1643c2 = c1643c;
                        c1643c2.getClass();
                        boolean zIsEnabled = Trace.isEnabled();
                        if (zIsEnabled) {
                            try {
                                c1643c2.getClass();
                                kotlin.jvm.internal.l.g(label2, "label");
                                p415u5.a.b(label2);
                            } catch (Throwable th2) {
                                if (zIsEnabled) {
                                    Trace.endSection();
                                }
                                throw th2;
                            }
                        }
                        try {
                            aVar4.invoke();
                            v.a.c cVar = v.f12284a;
                            mutableLiveData3.postValue(cVar);
                            aVar5.a(cVar);
                        } catch (Throwable th3) {
                            mutableLiveData3.postValue(new v.a.C0114a(th3));
                            aVar5.c(th3);
                        }
                        Unit unit = Unit.f62964a;
                        if (zIsEnabled) {
                            Trace.endSection();
                        }
                    }
                });
                return Unit.f62964a;
            }
        }));
    }
}
