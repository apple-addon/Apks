package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2960d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f33388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f33389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2961e f33391d;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends m.b {
        public a() {
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.m.b
        public final boolean a(int i10, int i11) {
            RunnableC2960d runnableC2960d = RunnableC2960d.this;
            Object obj = runnableC2960d.f33388a.get(i10);
            Object obj2 = runnableC2960d.f33389b.get(i11);
            if (obj != null && obj2 != null) {
                return runnableC2960d.f33391d.f33397b.f33385c.a((T) obj, (T) obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
            throw new AssertionError();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.m.b
        public final boolean b(int i10, int i11) {
            RunnableC2960d runnableC2960d = RunnableC2960d.this;
            Object obj = runnableC2960d.f33388a.get(i10);
            Object obj2 = runnableC2960d.f33389b.get(i11);
            if (obj == null || obj2 == null) {
                return obj == null && obj2 == null;
            }
            return runnableC2960d.f33391d.f33397b.f33385c.b((T) obj, (T) obj2);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.m.b
        public final Object c(int i10, int i11) {
            RunnableC2960d runnableC2960d = RunnableC2960d.this;
            Object obj = runnableC2960d.f33388a.get(i10);
            Object obj2 = runnableC2960d.f33389b.get(i11);
            if (obj == null || obj2 == null) {
                throw new AssertionError();
            }
            return runnableC2960d.f33391d.f33397b.f33385c.c((T) obj, (T) obj2);
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int d() {
            return RunnableC2960d.this.f33389b.size();
        }

        @Override // androidx.recyclerview.widget.m.b
        public final int e() {
            return RunnableC2960d.this.f33388a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m.d f33393a;

        public b(m.d dVar) {
            this.f33393a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RunnableC2960d runnableC2960d = RunnableC2960d.this;
            C2961e c2961e = runnableC2960d.f33391d;
            if (c2961e.f33402g == runnableC2960d.f33390c) {
                List list = c2961e.f33401f;
                List<T> list2 = runnableC2960d.f33389b;
                c2961e.f33400e = list2;
                c2961e.f33401f = Collections.unmodifiableList(list2);
                this.f33393a.b(c2961e.f33396a);
                c2961e.a(list);
            }
        }
    }

    public RunnableC2960d(C2961e c2961e, List list, List list2, int i10) {
        this.f33391d = c2961e;
        this.f33388a = list;
        this.f33389b = list2;
        this.f33390c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33391d.f33398c.execute(new b(m.a(new a())));
    }
}
