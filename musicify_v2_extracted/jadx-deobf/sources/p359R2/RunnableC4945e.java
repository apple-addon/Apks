package p359R2;

import androidx.emoji2.text.C8973a;
import androidx.emoji2.text.C8975c;
import androidx.emoji2.text.C8976d;
import androidx.emoji2.text.C8977e;
import androidx.emoji2.text.EmojiCompatInitializer;
import java.util.concurrent.ThreadPoolExecutor;
import p835qg.ScheduledExecutorServiceC22820i;
import p835qg.ScheduledFutureC22821j;

/* JADX INFO: renamed from: R2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4945e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16640b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16641c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f16642d;

    public /* synthetic */ RunnableC4945e(Object obj, Object obj2, Object obj3, int i10) {
        this.f16639a = i10;
        this.f16640b = obj;
        this.f16641c = obj2;
        this.f16642d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16639a) {
            case 0:
                EmojiCompatInitializer.C8971b c8971b = (EmojiCompatInitializer.C8971b) this.f16640b;
                C8975c.h hVar = (C8975c.h) this.f16641c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f16642d;
                c8971b.getClass();
                try {
                    C8977e c8977eM12118a = C8973a.m12118a(c8971b.f31273a);
                    if (c8977eM12118a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C8977e.b bVar = (C8977e.b) c8977eM12118a.f31289a;
                    synchronized (bVar.f31300d) {
                        bVar.f31302f = threadPoolExecutor;
                        break;
                    }
                    c8977eM12118a.f31289a.mo12117a(new C8976d(hVar, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    hVar.mo12119a(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                ScheduledExecutorServiceC22820i scheduledExecutorServiceC22820i = (ScheduledExecutorServiceC22820i) this.f16640b;
                final ScheduledFutureC22821j.a aVar = (ScheduledFutureC22821j.a) this.f16642d;
                final Runnable runnable = (Runnable) this.f16641c;
                scheduledExecutorServiceC22820i.f76072a.execute(new Runnable() { // from class: qg.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        Runnable runnable2 = runnable;
                        ScheduledFutureC22821j scheduledFutureC22821j = ScheduledFutureC22821j.this;
                        try {
                            runnable2.run();
                            scheduledFutureC22821j.m8597u(null);
                        } catch (Exception e10) {
                            scheduledFutureC22821j.mo8598v(e10);
                        }
                    }
                });
                return;
        }
    }
}
