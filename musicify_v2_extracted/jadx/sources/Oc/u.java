package Oc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<Model, Data> implements r<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.a.c f14981b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f14982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.a.c f14983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.bumptech.glide.g f14985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.bumptech.glide.load.data.d.a<? super Data> f14986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<Throwable> f14987f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f14988g;

        public a(ArrayList arrayList, fd.a.c cVar) {
            this.f14983b = cVar;
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f14982a = arrayList;
            this.f14984c = 0;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return ((com.bumptech.glide.load.data.d) this.f14982a.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            List<Throwable> list = this.f14987f;
            if (list != null) {
                this.f14983b.b(list);
            }
            this.f14987f = null;
            Iterator it = this.f14982a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void c(Exception exc) {
            List<Throwable> list = this.f14987f;
            P0.o.h(list, "Argument must not be null");
            list.add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
            this.f14988g = true;
            Iterator it = this.f14982a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return ((com.bumptech.glide.load.data.d) this.f14982a.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.f14985d = gVar;
            this.f14986e = aVar;
            this.f14987f = (List) this.f14983b.a();
            ((com.bumptech.glide.load.data.d) this.f14982a.get(this.f14984c)).e(gVar, this);
            if (this.f14988g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void f(Data data) {
            if (data != null) {
                this.f14986e.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.f14988g) {
                return;
            }
            if (this.f14984c < this.f14982a.size() - 1) {
                this.f14984c++;
                e(this.f14985d, this.f14986e);
            } else {
                P0.o.g(this.f14987f);
                this.f14986e.c(new Kc.q("Fetch failed", new ArrayList(this.f14987f)));
            }
        }
    }

    public u(ArrayList arrayList, fd.a.c cVar) {
        this.f14980a = arrayList;
        this.f14981b = cVar;
    }

    @Override // Oc.r
    public final boolean a(Model model) {
        Iterator it = this.f14980a.iterator();
        while (it.hasNext()) {
            if (((r) it.next()).a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // Oc.r
    public final r.a<Data> b(Model model, int i10, int i11, Ic.i iVar) {
        r.a<Data> aVarB;
        ArrayList arrayList = this.f14980a;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        Ic.f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            r rVar = (r) arrayList.get(i12);
            if (rVar.a(model) && (aVarB = rVar.b(model, i10, i11, iVar)) != null) {
                arrayList2.add(aVarB.f14975c);
                fVar = aVarB.f14973a;
            }
        }
        if (arrayList2.isEmpty() || fVar == null) {
            return null;
        }
        return new r.a<>(fVar, new a(arrayList2, this.f14981b));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f14980a.toArray()) + '}';
    }
}
