package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9435d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f33894a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f33895b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f33896c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9436e f33897d;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C9444m.b {
        public a() {
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: a */
        public final boolean mo8634a(int i10, int i11) {
            RunnableC9435d runnableC9435d = RunnableC9435d.this;
            Object obj = runnableC9435d.f33894a.get(i10);
            Object obj2 = runnableC9435d.f33895b.get(i11);
            if (obj != null && obj2 != null) {
                return runnableC9435d.f33897d.f33903b.f33891c.mo13735a((T) obj, (T) obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
            throw new AssertionError();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: b */
        public final boolean mo8635b(int i10, int i11) {
            RunnableC9435d runnableC9435d = RunnableC9435d.this;
            Object obj = runnableC9435d.f33894a.get(i10);
            Object obj2 = runnableC9435d.f33895b.get(i11);
            if (obj == null || obj2 == null) {
                return obj == null && obj2 == null;
            }
            return runnableC9435d.f33897d.f33903b.f33891c.mo13736b((T) obj, (T) obj2);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: c */
        public final Object mo8636c(int i10, int i11) {
            RunnableC9435d runnableC9435d = RunnableC9435d.this;
            Object obj = runnableC9435d.f33894a.get(i10);
            Object obj2 = runnableC9435d.f33895b.get(i11);
            if (obj == null || obj2 == null) {
                throw new AssertionError();
            }
            return runnableC9435d.f33897d.f33903b.f33891c.mo13737c((T) obj, (T) obj2);
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: d */
        public final int mo8637d() {
            return RunnableC9435d.this.f33895b.size();
        }

        @Override // androidx.recyclerview.widget.C9444m.b
        /* JADX INFO: renamed from: e */
        public final int mo8638e() {
            return RunnableC9435d.this.f33894a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9444m.d f33899a;

        public b(C9444m.d dVar) {
            this.f33899a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RunnableC9435d runnableC9435d = RunnableC9435d.this;
            C9436e c9436e = runnableC9435d.f33897d;
            if (c9436e.f33908g == runnableC9435d.f33896c) {
                List list = c9436e.f33907f;
                List<T> list2 = runnableC9435d.f33895b;
                c9436e.f33906e = list2;
                c9436e.f33907f = Collections.unmodifiableList(list2);
                this.f33899a.m13734b(c9436e.f33902a);
                c9436e.m13704a(list);
            }
        }
    }

    public RunnableC9435d(C9436e c9436e, List list, List list2, int i10) {
        this.f33897d = c9436e;
        this.f33894a = list;
        this.f33895b = list2;
        this.f33896c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33897d.f33904c.execute(new b(C9444m.m13731a(new a())));
    }
}
