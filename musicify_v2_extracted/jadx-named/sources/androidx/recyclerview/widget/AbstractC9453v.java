package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.AbstractC9399D;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: androidx.recyclerview.widget.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9453v<T, VH extends RecyclerView.AbstractC9399D> extends RecyclerView.AbstractC9405f<VH> {

    /* JADX INFO: renamed from: d */
    public final C9436e<T> f34113d;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9436e.a<T> {
        public a() {
        }

        @Override // androidx.recyclerview.widget.C9436e.a
        /* JADX INFO: renamed from: a */
        public final void mo13705a() {
            AbstractC9453v.this.getClass();
        }
    }

    public AbstractC9453v(C9444m.e<T> eVar) {
        a aVar = new a();
        C9433b c9433b = new C9433b(this);
        synchronized (C9434c.a.f33892a) {
            try {
                if (C9434c.a.f33893b == null) {
                    C9434c.a.f33893b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C9436e<T> c9436e = new C9436e<>(c9433b, new C9434c(null, C9434c.a.f33893b, eVar));
        this.f34113d = c9436e;
        c9436e.f33905d.add(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f34113d.f33907f.size();
    }

    /* JADX INFO: renamed from: w */
    public final T m13786w(int i10) {
        return this.f34113d.f33907f.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public void mo13787x(List<T> list) {
        C9436e<T> c9436e = this.f34113d;
        int i10 = c9436e.f33908g + 1;
        c9436e.f33908g = i10;
        List<T> list2 = c9436e.f33906e;
        if (list == list2) {
            return;
        }
        List<T> list3 = c9436e.f33907f;
        C9433b c9433b = c9436e.f33902a;
        if (list == null) {
            int size = list2.size();
            c9436e.f33906e = null;
            c9436e.f33907f = Collections.EMPTY_LIST;
            c9433b.mo8624b(0, size);
            c9436e.m13704a(list3);
            return;
        }
        if (list2 != null) {
            c9436e.f33903b.f33890b.execute(new RunnableC9435d(c9436e, list2, list, i10));
            return;
        }
        c9436e.f33906e = list;
        c9436e.f33907f = Collections.unmodifiableList(list);
        c9433b.mo8623a(0, list.size());
        c9436e.m13704a(list3);
    }
}
