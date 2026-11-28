package p491y5;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataSetObservable f84874a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DataSetObserver f84875b;

    public abstract void a(int i10, Object obj);

    public abstract void b();

    public abstract int c();

    public int d(Object obj) {
        return -1;
    }

    public abstract String e(int i10);

    public abstract ComponentCallbacksC2867o f(ViewPager viewPager, int i10);

    public abstract boolean g(View view, Object obj);

    public abstract void h(Parcelable parcelable, ClassLoader classLoader);

    public abstract Parcelable i();

    public abstract void j(Object obj);

    public abstract void k(ViewPager viewPager);
}
