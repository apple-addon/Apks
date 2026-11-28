package p306Oc;

import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2361f;
import p225Kc.C3276q;
import p315P0.C4569o;
import p642fd.C18455a;

/* JADX INFO: renamed from: Oc.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4464u<Model, Data> implements InterfaceC4461r<Model, Data> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f15169a;

    /* JADX INFO: renamed from: b */
    public final C18455a.c f15170b;

    /* JADX INFO: renamed from: Oc.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements InterfaceC16285d<Data>, InterfaceC16285d.a<Data> {

        /* JADX INFO: renamed from: a */
        public final ArrayList f15171a;

        /* JADX INFO: renamed from: b */
        public final C18455a.c f15172b;

        /* JADX INFO: renamed from: c */
        public int f15173c;

        /* JADX INFO: renamed from: d */
        public EnumC16271g f15174d;

        /* JADX INFO: renamed from: e */
        public InterfaceC16285d.a<? super Data> f15175e;

        /* JADX INFO: renamed from: f */
        public List<Throwable> f15176f;

        /* JADX INFO: renamed from: g */
        public boolean f15177g;

        public a(ArrayList arrayList, C18455a.c cVar) {
            this.f15172b = cVar;
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f15171a = arrayList;
            this.f15173c = 0;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<Data> mo3227a() {
            return ((InterfaceC16285d) this.f15171a.get(0)).mo3227a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
            List<Throwable> list = this.f15176f;
            if (list != null) {
                this.f15172b.m24595b(list);
            }
            this.f15176f = null;
            Iterator it = this.f15171a.iterator();
            while (it.hasNext()) {
                ((InterfaceC16285d) it.next()).mo3228b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
        /* JADX INFO: renamed from: c */
        public final void mo5120c(Exception exc) {
            List<Throwable> list = this.f15176f;
            C4569o.m6867h(list, "Argument must not be null");
            list.add(exc);
            m6790g();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
            this.f15177g = true;
            Iterator it = this.f15171a.iterator();
            while (it.hasNext()) {
                ((InterfaceC16285d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return ((InterfaceC16285d) this.f15171a.get(0)).mo3229d();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super Data> aVar) {
            this.f15174d = enumC16271g;
            this.f15175e = aVar;
            this.f15176f = (List) this.f15172b.m24594a();
            ((InterfaceC16285d) this.f15171a.get(this.f15173c)).mo3230e(enumC16271g, this);
            if (this.f15177g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
        /* JADX INFO: renamed from: f */
        public final void mo5121f(Data data) {
            if (data != null) {
                this.f15175e.mo5121f(data);
            } else {
                m6790g();
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m6790g() {
            if (this.f15177g) {
                return;
            }
            if (this.f15173c < this.f15171a.size() - 1) {
                this.f15173c++;
                mo3230e(this.f15174d, this.f15175e);
            } else {
                C4569o.m6866g(this.f15176f);
                this.f15175e.mo5120c(new C3276q("Fetch failed", new ArrayList(this.f15176f)));
            }
        }
    }

    public C4464u(ArrayList arrayList, C18455a.c cVar) {
        this.f15169a = arrayList;
        this.f15170b = cVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Model model) {
        Iterator it = this.f15169a.iterator();
        while (it.hasNext()) {
            if (((InterfaceC4461r) it.next()).mo6759a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<Data> mo6760b(Model model, int i10, int i11, C2364i c2364i) {
        InterfaceC4461r.a<Data> aVarMo6760b;
        ArrayList arrayList = this.f15169a;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        InterfaceC2361f interfaceC2361f = null;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC4461r interfaceC4461r = (InterfaceC4461r) arrayList.get(i12);
            if (interfaceC4461r.mo6759a(model) && (aVarMo6760b = interfaceC4461r.mo6760b(model, i10, i11, c2364i)) != null) {
                arrayList2.add(aVarMo6760b.f15164c);
                interfaceC2361f = aVarMo6760b.f15162a;
            }
        }
        if (arrayList2.isEmpty() || interfaceC2361f == null) {
            return null;
        }
        return new InterfaceC4461r.a<>(interfaceC2361f, new a(arrayList2, this.f15170b));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f15169a.toArray()) + '}';
    }
}
