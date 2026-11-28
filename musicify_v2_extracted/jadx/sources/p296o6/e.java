package p296o6;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.paging.C2928a;
import androidx.recyclerview.widget.C2959c;
import androidx.recyclerview.widget.m;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.airbnb.epoxy.r;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PagedListEpoxyController.c f66861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PagedListEpoxyController.d f66862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f66863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<AbstractC3245w<?>> f66864d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f66865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"RestrictedApi"})
    public final c f66867g;

    /* JADX WARN: Type inference failed for: r4v1, types: [o6.a] */
    public e(PagedListEpoxyController.c cVar, PagedListEpoxyController.d dVar, m.e eVar, Handler handler) {
        this.f66861a = cVar;
        this.f66862b = dVar;
        this.f66863c = handler;
        d dVar2 = new d(this);
        ?? r10 = new Executor() { // from class: o6.a
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                e this$0 = this.f66846a;
                l.g(this$0, "this$0");
                l.g(runnable, "runnable");
                this$0.f66863c.post(runnable);
            }
        };
        synchronized (C2959c.a.f33386a) {
            try {
                if (C2959c.a.f33387b == null) {
                    C2959c.a.f33387b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c cVar2 = new c(dVar2, new C2959c(r10, C2959c.a.f33387b, eVar));
        if (!handler.equals(r.defaultModelBuildingHandler)) {
            try {
                Field declaredField = C2928a.class.getDeclaredField("mMainThreadExecutor");
                declaredField.setAccessible(true);
                declaredField.set(cVar2, new Executor() { // from class: o6.b
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        e this$0 = this.f66847a;
                        l.g(this$0, "this$0");
                        this$0.f66863c.post(runnable);
                    }
                });
            } catch (Throwable th3) {
                throw new IllegalStateException("Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread", th3);
            }
        }
        this.f66867g = cVar2;
    }

    public static final void a(e eVar) {
        if (!eVar.f66866f && !l.c(Looper.myLooper(), eVar.f66863c.getLooper())) {
            throw new IllegalArgumentException("The notify executor for your PagedList must use the same thread as the model building handler set in PagedListEpoxyController.modelBuildingHandler");
        }
    }
}
