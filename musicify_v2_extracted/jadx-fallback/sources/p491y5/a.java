package p491y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.database.DataSetObservable f84874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.database.DataSetObserver f84875b;

    public a() {
            r1 = this;
            r1.<init>()
            android.database.DataSetObservable r0 = new android.database.DataSetObservable
            r0.<init>()
            r1.f84874a = r0
            return
    }

    public abstract void a(int r1, java.lang.Object r2);

    public abstract void b();

    public abstract int c();

    public int d(java.lang.Object r1) {
            r0 = this;
            r0 = -1
            return r0
    }

    public abstract java.lang.String e(int r1);

    public abstract androidx.fragment.app.ComponentCallbacksC2867o f(androidx.viewpager.widget.ViewPager r1, int r2);

    public abstract boolean g(android.view.View r1, java.lang.Object r2);

    public abstract void h(android.os.Parcelable r1, java.lang.ClassLoader r2);

    public abstract android.os.Parcelable i();

    public abstract void j(java.lang.Object r1);

    public abstract void k(androidx.viewpager.widget.ViewPager r1);
}
