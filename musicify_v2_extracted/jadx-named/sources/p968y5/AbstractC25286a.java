package p968y5;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: renamed from: y5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25286a {

    /* JADX INFO: renamed from: a */
    public final DataSetObservable f86760a = new DataSetObservable();

    /* JADX INFO: renamed from: b */
    public DataSetObserver f86761b;

    /* JADX INFO: renamed from: a */
    public abstract void mo12235a(int i10, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo12236b();

    /* JADX INFO: renamed from: c */
    public abstract int mo16520c();

    /* JADX INFO: renamed from: d */
    public int mo24072d(Object obj) {
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo16521e(int i10);

    /* JADX INFO: renamed from: f */
    public abstract ComponentCallbacksC9028o mo12237f(ViewPager viewPager, int i10);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo12238g(View view, Object obj);

    /* JADX INFO: renamed from: h */
    public abstract void mo12239h(Parcelable parcelable, ClassLoader classLoader);

    /* JADX INFO: renamed from: i */
    public abstract Parcelable mo12240i();

    /* JADX INFO: renamed from: j */
    public abstract void mo12241j(Object obj);

    /* JADX INFO: renamed from: k */
    public abstract void mo12242k(ViewPager viewPager);
}
