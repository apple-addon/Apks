package androidx.emoji2.text;

import android.content.Context;
import android.os.Trace;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p359R2.C4944d;
import p359R2.RunnableC4945e;
import p359R2.ThreadFactoryC4941a;
import p867s5.C23028a;
import p867s5.InterfaceC23029b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC23029b<Boolean> {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8970a extends C8975c.c {
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8971b implements C8975c.g {

        /* JADX INFO: renamed from: a */
        public final Context f31273a;

        public C8971b(Context context) {
            this.f31273a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C8975c.g
        /* JADX INFO: renamed from: a */
        public final void mo12117a(C8975c.h hVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC4941a("EmojiCompatInitializer"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new RunnableC4945e(this, hVar, threadPoolExecutor, 0));
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class RunnableC8972c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                if (C8975c.m12122d()) {
                    C8975c.m12121a().m12125e();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: a */
    public final List<Class<? extends InterfaceC23029b<?>>> mo12115a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p867s5.InterfaceC23029b
    /* JADX INFO: renamed from: b */
    public final Boolean mo12116b(Context context) {
        Object objM29359b;
        C8970a c8970a = new C8970a(new C8971b(context));
        c8970a.f31290b = 1;
        if (C8975c.f31276k == null) {
            synchronized (C8975c.f31275j) {
                try {
                    if (C8975c.f31276k == null) {
                        C8975c.f31276k = new C8975c(c8970a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C23028a c23028aM29357c = C23028a.m29357c(context);
        c23028aM29357c.getClass();
        synchronized (C23028a.f76956e) {
            try {
                objM29359b = c23028aM29357c.f76957a.get(ProcessLifecycleInitializer.class);
                if (objM29359b == null) {
                    objM29359b = c23028aM29357c.m29359b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        AbstractC9187u lifecycle = ((InterfaceC9131C) objM29359b).getLifecycle();
        lifecycle.mo12769a(new C4944d(this, lifecycle));
        return Boolean.TRUE;
    }
}
