package R2;

import androidx.emoji2.text.EmojiCompatInitializer;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16441d;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i10) {
        this.f16438a = i10;
        this.f16439b = obj;
        this.f16440c = obj2;
        this.f16441d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16438a) {
            case 0:
                EmojiCompatInitializer.b bVar = (EmojiCompatInitializer.b) this.f16439b;
                androidx.emoji2.text.c.h hVar = (androidx.emoji2.text.c.h) this.f16440c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f16441d;
                bVar.getClass();
                try {
                    androidx.emoji2.text.e eVarA = androidx.emoji2.text.a.a(bVar.f30816a);
                    if (eVarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    androidx.emoji2.text.e.b bVar2 = (androidx.emoji2.text.e.b) eVarA.f30832a;
                    synchronized (bVar2.f30843d) {
                        bVar2.f30845f = threadPoolExecutor;
                        break;
                    }
                    eVarA.f30832a.a(new androidx.emoji2.text.d(hVar, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    hVar.a(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                p345qg.i iVar = (p345qg.i) this.f16439b;
                final qg.j.a aVar = (qg.j.a) this.f16441d;
                final Runnable runnable = (Runnable) this.f16440c;
                iVar.f74358a.execute(new Runnable() { // from class: qg.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        Runnable runnable2 = runnable;
                        j jVar = j.this;
                        try {
                            runnable2.run();
                            jVar.u(null);
                        } catch (Exception e10) {
                            jVar.v(e10);
                        }
                    }
                });
                return;
        }
    }
}
