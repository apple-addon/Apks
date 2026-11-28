package androidx.emoji2.text;

import J3.C1358q;
import R2.j;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p392t2.f;
import p392t2.l;
import p392t2.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c.AbstractC0355c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f30839d = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements c.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f30840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f30841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f30842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f30843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Handler f30844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ThreadPoolExecutor f30845f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ThreadPoolExecutor f30846g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c.h f30847h;

        public b(Context context, f fVar) {
            a aVar = e.f30839d;
            this.f30843d = new Object();
            p133g1.c.f(context, "Context cannot be null");
            this.f30840a = context.getApplicationContext();
            this.f30841b = fVar;
            this.f30842c = aVar;
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(c.h hVar) {
            synchronized (this.f30843d) {
                this.f30847h = hVar;
            }
            synchronized (this.f30843d) {
                try {
                    if (this.f30847h == null) {
                        return;
                    }
                    if (this.f30845f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new R2.a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f30846g = threadPoolExecutor;
                        this.f30845f = threadPoolExecutor;
                    }
                    this.f30845f.execute(new j(this, 0));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void b() {
            synchronized (this.f30843d) {
                try {
                    this.f30847h = null;
                    Handler handler = this.f30844e;
                    if (handler != null) {
                        handler.removeCallbacks(null);
                    }
                    this.f30844e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f30846g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f30845f = null;
                    this.f30846g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final m c() {
            try {
                a aVar = this.f30842c;
                Context context = this.f30840a;
                f fVar = this.f30841b;
                aVar.getClass();
                l lVarA = p392t2.e.a(context, List.of(fVar));
                int i10 = lVarA.f75856a;
                if (i10 != 0) {
                    throw new RuntimeException(C1358q.d(i10, "fetchFonts failed (", ")"));
                }
                m[] mVarArr = lVarA.f75857b.get(0);
                if (mVarArr == null || mVarArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return mVarArr[0];
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }
    }
}
