package p791o6;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.paging.C9306a;
import androidx.recyclerview.widget.C9434c;
import androidx.recyclerview.widget.C9444m;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: o6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21057e<T> {

    /* JADX INFO: renamed from: a */
    public final PagedListEpoxyController.C10444c f68535a;

    /* JADX INFO: renamed from: b */
    public final PagedListEpoxyController.C10445d f68536b;

    /* JADX INFO: renamed from: c */
    public final Handler f68537c;

    /* JADX INFO: renamed from: d */
    public final ArrayList<AbstractC10469w<?>> f68538d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public Integer f68539e;

    /* JADX INFO: renamed from: f */
    public boolean f68540f;

    /* JADX INFO: renamed from: g */
    @SuppressLint({"RestrictedApi"})
    public final C21055c f68541g;

    /* JADX WARN: Type inference failed for: r4v1, types: [o6.a] */
    public C21057e(PagedListEpoxyController.C10444c c10444c, PagedListEpoxyController.C10445d c10445d, C9444m.e eVar, Handler handler) {
        this.f68535a = c10444c;
        this.f68536b = c10445d;
        this.f68537c = handler;
        C21056d c21056d = new C21056d(this);
        ?? r10 = new Executor() { // from class: o6.a
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C21057e this$0 = this.f68520a;
                C19981l.m26525g(this$0, "this$0");
                C19981l.m26525g(runnable, "runnable");
                this$0.f68537c.post(runnable);
            }
        };
        synchronized (C9434c.a.f33892a) {
            try {
                if (C9434c.a.f33893b == null) {
                    C9434c.a.f33893b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C21055c c21055c = new C21055c(c21056d, new C9434c(r10, C9434c.a.f33893b, eVar));
        if (!handler.equals(AbstractC10449r.defaultModelBuildingHandler)) {
            try {
                Field declaredField = C9306a.class.getDeclaredField("mMainThreadExecutor");
                declaredField.setAccessible(true);
                declaredField.set(c21055c, new Executor() { // from class: o6.b
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        C21057e this$0 = this.f68521a;
                        C19981l.m26525g(this$0, "this$0");
                        this$0.f68537c.post(runnable);
                    }
                });
            } catch (Throwable th3) {
                throw new IllegalStateException("Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread", th3);
            }
        }
        this.f68541g = c21055c;
    }

    /* JADX INFO: renamed from: a */
    public static final void m27810a(C21057e c21057e) {
        if (!c21057e.f68540f && !C19981l.m26521c(Looper.myLooper(), c21057e.f68537c.getLooper())) {
            throw new IllegalArgumentException("The notify executor for your PagedList must use the same thread as the model building handler set in PagedListEpoxyController.modelBuildingHandler");
        }
    }
}
