package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2876y<E> extends androidx.fragment.app.AbstractC2873v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.ActivityC2871t f31159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.fragment.app.ActivityC2871t f31160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f31161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.fragment.app.H f31162d;

    public AbstractC2876y(androidx.fragment.app.ActivityC2871t r3) {
            r2 = this;
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r2.<init>()
            androidx.fragment.app.H r1 = new androidx.fragment.app.H
            r1.<init>()
            r2.f31162d = r1
            r2.f31159a = r3
            r2.f31160b = r3
            r2.f31161c = r0
            return
    }

    public abstract void g(java.io.PrintWriter r1, java.lang.String[] r2);

    public abstract androidx.fragment.app.ActivityC2871t i();

    public abstract android.view.LayoutInflater j();

    public abstract boolean k(java.lang.String r1);

    public abstract void l();
}
