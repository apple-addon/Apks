package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.D;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class v<T, VH extends RecyclerView.D> extends RecyclerView.f<VH> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2961e<T> f33600d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements C2961e.a<T> {
        public a() {
        }

        @Override // androidx.recyclerview.widget.C2961e.a
        public final void a() {
            v.this.getClass();
        }
    }

    public v(m.e<T> eVar) {
        a aVar = new a();
        C2958b c2958b = new C2958b(this);
        synchronized (C2959c.a.f33386a) {
            try {
                if (C2959c.a.f33387b == null) {
                    C2959c.a.f33387b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2961e<T> c2961e = new C2961e<>(c2958b, new C2959c(null, C2959c.a.f33387b, eVar));
        this.f33600d = c2961e;
        c2961e.f33399d.add(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.f33600d.f33401f.size();
    }

    public final T w(int i10) {
        return this.f33600d.f33401f.get(i10);
    }

    public void x(List<T> list) {
        C2961e<T> c2961e = this.f33600d;
        int i10 = c2961e.f33402g + 1;
        c2961e.f33402g = i10;
        List<T> list2 = c2961e.f33400e;
        if (list == list2) {
            return;
        }
        List<T> list3 = c2961e.f33401f;
        C2958b c2958b = c2961e.f33396a;
        if (list == null) {
            int size = list2.size();
            c2961e.f33400e = null;
            c2961e.f33401f = Collections.EMPTY_LIST;
            c2958b.b(0, size);
            c2961e.a(list3);
            return;
        }
        if (list2 != null) {
            c2961e.f33397b.f33384b.execute(new RunnableC2960d(c2961e, list2, list, i10));
            return;
        }
        c2961e.f33400e = list;
        c2961e.f33401f = Collections.unmodifiableList(list);
        c2958b.a(0, list.size());
        c2961e.a(list3);
    }
}
