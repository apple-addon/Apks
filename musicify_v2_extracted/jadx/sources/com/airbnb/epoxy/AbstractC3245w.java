package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3245w<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f37591j = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f37592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f37594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f37595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f37599h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements r.f {
        public a() {
        }

        @Override // com.airbnb.epoxy.r.f
        public final void a() {
            AbstractC3245w abstractC3245w = AbstractC3245w.this;
            abstractC3245w.f37597f = abstractC3245w.hashCode();
            abstractC3245w.f37596e = false;
        }

        @Override // com.airbnb.epoxy.r.f
        public final void b() {
            AbstractC3245w.this.f37596e = true;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        int b(int i10, int i11, int i12);
    }

    public AbstractC3245w() {
        long j10 = f37591j;
        f37591j = j10 - 1;
        o(j10);
        this.f37598g = true;
    }

    public final void B(int i10, String str) {
        if (this.f37594c != null && !this.f37596e && this.f37597f != hashCode()) {
            throw new T(this, str, i10);
        }
    }

    public void d(r rVar) {
        rVar.addInternal(this);
    }

    public final void e(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("Controller cannot be null");
        }
        if (rVar.isModelAddedMultipleTimes(this)) {
            throw new S("This model was already added to the controller at position " + rVar.getFirstIndexOfModelInBuildingList(this));
        }
        if (this.f37594c == null) {
            this.f37594c = rVar;
            this.f37597f = hashCode();
            rVar.addAfterInterceptorCallback(new a());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3245w)) {
            return false;
        }
        AbstractC3245w abstractC3245w = (AbstractC3245w) obj;
        return this.f37592a == abstractC3245w.f37592a && n() == abstractC3245w.n();
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Lcom/airbnb/epoxy/w<*>;)V */
    /* JADX WARN: Multi-variable type inference failed */
    public void f(AbstractC3243u abstractC3243u, AbstractC3245w abstractC3245w) {
        i(abstractC3243u);
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Ljava/util/List<Ljava/lang/Object;>;)V */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(AbstractC3243u abstractC3243u, List list) {
        i(abstractC3243u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(AbstractC3245w abstractC3245w, Object obj) {
        i(obj);
    }

    public int hashCode() {
        long j10 = this.f37592a;
        return ((n() + (((int) (j10 ^ (j10 >>> 32))) * 31)) * 31) + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(List list, Object obj) {
        i(obj);
    }

    public View k(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int iL = this.f37593b;
        if (iL == 0) {
            iL = l();
        }
        return layoutInflaterFrom.inflate(iL, viewGroup, false);
    }

    public abstract int l();

    public int m(int i10, int i11, int i12) {
        return 1;
    }

    public int n() {
        int i10 = this.f37593b;
        return i10 == 0 ? l() : i10;
    }

    public AbstractC3245w<T> o(long j10) {
        if (this.f37594c != null && j10 != this.f37592a) {
            throw new S("Cannot change a model's id after it has been added to the adapter.");
        }
        this.f37598g = false;
        this.f37592a = j10;
        return this;
    }

    public final void p(CharSequence charSequence) {
        o(Fd.d.k(charSequence));
    }

    public final void q(CharSequence charSequence, CharSequence... charSequenceArr) {
        long jK = Fd.d.k(charSequence);
        if (charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                jK = (jK * 31) + Fd.d.k(charSequence2);
            }
        }
        o(jK);
    }

    public final void r(Number... numberArr) {
        long j10 = 0;
        if (numberArr != null) {
            int length = numberArr.length;
            long j11 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                Number number = numberArr[i10];
                long j12 = j11 * 31;
                long jHashCode = number == null ? 0L : number.hashCode();
                long j13 = jHashCode ^ (jHashCode << 21);
                long j14 = j13 ^ (j13 >>> 35);
                j11 = j12 + (j14 ^ (j14 << 4));
            }
            j10 = j11;
        }
        o(j10);
    }

    public final void t() {
        if (this.f37594c != null && !this.f37596e) {
            r rVar = this.f37594c;
            throw new T(this, "", rVar.isBuildingModels() ? rVar.getFirstIndexOfModelInBuildingList(this) : rVar.getAdapter().I(this));
        }
        r rVar2 = this.f37595d;
        if (rVar2 != null) {
            rVar2.setStagedModel(this);
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "{id=" + this.f37592a + ", viewType=" + n() + ", shown=true, addedToAdapter=false}";
    }

    public boolean y() {
        return false;
    }

    public final int z(int i10, int i11, int i12) {
        b bVar = this.f37599h;
        return bVar != null ? bVar.b(i10, i11, i12) : m(i10, i11, i12);
    }

    public void A(T t9) {
    }

    public void i(T t9) {
    }

    public void s(Object obj) {
    }

    public void u(T t9) {
    }

    public void v(T t9) {
    }

    public void x(int i10, T t9) {
    }

    public void w(float f10, float f11, int i10, int i11, T t9) {
    }
}
