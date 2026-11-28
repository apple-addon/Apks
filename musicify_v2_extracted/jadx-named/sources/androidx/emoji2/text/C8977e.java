package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p195J3.C2519q;
import p359R2.RunnableC4950j;
import p359R2.ThreadFactoryC4941a;
import p649g1.C18623c;
import p875t2.C23252e;
import p875t2.C23253f;
import p875t2.C23259l;
import p875t2.C23260m;

/* JADX INFO: renamed from: androidx.emoji2.text.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8977e extends C8975c.c {

    /* JADX INFO: renamed from: d */
    public static final a f31296d = new a();

    /* JADX INFO: renamed from: androidx.emoji2.text.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements C8975c.g {

        /* JADX INFO: renamed from: a */
        public final Context f31297a;

        /* JADX INFO: renamed from: b */
        public final C23253f f31298b;

        /* JADX INFO: renamed from: c */
        public final a f31299c;

        /* JADX INFO: renamed from: d */
        public final Object f31300d;

        /* JADX INFO: renamed from: e */
        public Handler f31301e;

        /* JADX INFO: renamed from: f */
        public ThreadPoolExecutor f31302f;

        /* JADX INFO: renamed from: g */
        public ThreadPoolExecutor f31303g;

        /* JADX INFO: renamed from: h */
        public C8975c.h f31304h;

        public b(Context context, C23253f c23253f) {
            a aVar = C8977e.f31296d;
            this.f31300d = new Object();
            C18623c.m24751f(context, "Context cannot be null");
            this.f31297a = context.getApplicationContext();
            this.f31298b = c23253f;
            this.f31299c = aVar;
        }

        @Override // androidx.emoji2.text.C8975c.g
        /* JADX INFO: renamed from: a */
        public final void mo12117a(C8975c.h hVar) {
            synchronized (this.f31300d) {
                this.f31304h = hVar;
            }
            synchronized (this.f31300d) {
                try {
                    if (this.f31304h == null) {
                        return;
                    }
                    if (this.f31302f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC4941a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f31303g = threadPoolExecutor;
                        this.f31302f = threadPoolExecutor;
                    }
                    this.f31302f.execute(new RunnableC4950j(this, 0));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m12130b() {
            synchronized (this.f31300d) {
                try {
                    this.f31304h = null;
                    Handler handler = this.f31301e;
                    if (handler != null) {
                        handler.removeCallbacks(null);
                    }
                    this.f31301e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f31303g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f31302f = null;
                    this.f31303g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final C23260m m12131c() {
            try {
                a aVar = this.f31299c;
                Context context = this.f31297a;
                C23253f c23253f = this.f31298b;
                aVar.getClass();
                C23259l c23259lM29550a = C23252e.m29550a(context, List.of(c23253f));
                int i10 = c23259lM29550a.f77593a;
                if (i10 != 0) {
                    throw new RuntimeException(C2519q.m4021d(i10, "fetchFonts failed (", ")"));
                }
                C23260m[] c23260mArr = c23259lM29550a.f77594b.get(0);
                if (c23260mArr == null || c23260mArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return c23260mArr[0];
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }
    }
}
