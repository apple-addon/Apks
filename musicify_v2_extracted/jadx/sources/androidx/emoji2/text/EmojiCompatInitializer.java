package androidx.emoji2.text;

import android.content.Context;
import android.os.Trace;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements p376s5.b<Boolean> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.emoji2.text.c.AbstractC0355c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements androidx.emoji2.text.c.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f30816a;

        public b(Context context) {
            this.f30816a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(androidx.emoji2.text.c.h hVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new R2.a("EmojiCompatInitializer"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new R2.e(this, hVar, threadPoolExecutor, 0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.c.d()) {
                    androidx.emoji2.text.c.a().e();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // p376s5.b
    public final List<Class<? extends p376s5.b<?>>> a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p376s5.b
    public final Boolean b(Context context) {
        Object objB;
        a aVar = new a(new b(context));
        aVar.f30833b = 1;
        if (androidx.emoji2.text.c.f30819k == null) {
            synchronized (androidx.emoji2.text.c.f30818j) {
                try {
                    if (androidx.emoji2.text.c.f30819k == null) {
                        androidx.emoji2.text.c.f30819k = new androidx.emoji2.text.c(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        p376s5.a aVarC = p376s5.a.c(context);
        aVarC.getClass();
        synchronized (p376s5.a.f75228e) {
            try {
                objB = aVarC.f75229a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        AbstractC2922u lifecycle = ((C) objB).getLifecycle();
        lifecycle.a(new R2.d(this, lifecycle));
        return Boolean.TRUE;
    }
}
