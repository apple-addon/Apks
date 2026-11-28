package androidx.fragment.app;

import android.os.Handler;
import android.view.LayoutInflater;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2876y<E> extends AbstractC2873v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityC2871t f31159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityC2871t f31160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f31161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f31162d;

    public AbstractC2876y(ActivityC2871t activityC2871t) {
        Handler handler = new Handler();
        this.f31162d = new H();
        this.f31159a = activityC2871t;
        this.f31160b = activityC2871t;
        this.f31161c = handler;
    }

    public abstract void g(PrintWriter printWriter, String[] strArr);

    public abstract ActivityC2871t i();

    public abstract LayoutInflater j();

    public abstract boolean k(String str);

    public abstract void l();
}
