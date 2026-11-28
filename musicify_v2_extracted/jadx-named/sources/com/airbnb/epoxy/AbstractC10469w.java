package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p122Fd.C1417d;

/* JADX INFO: renamed from: com.airbnb.epoxy.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10469w<T> {

    /* JADX INFO: renamed from: j */
    public static long f38180j = -1;

    /* JADX INFO: renamed from: a */
    public long f38181a;

    /* JADX INFO: renamed from: b */
    public int f38182b;

    /* JADX INFO: renamed from: c */
    public AbstractC10449r f38183c;

    /* JADX INFO: renamed from: d */
    public AbstractC10449r f38184d;

    /* JADX INFO: renamed from: e */
    public boolean f38185e;

    /* JADX INFO: renamed from: f */
    public int f38186f;

    /* JADX INFO: renamed from: g */
    public boolean f38187g;

    /* JADX INFO: renamed from: h */
    public b f38188h;

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements AbstractC10449r.f {
        public a() {
        }

        @Override // com.airbnb.epoxy.AbstractC10449r.f
        /* JADX INFO: renamed from: a */
        public final void mo14968a() {
            AbstractC10469w abstractC10469w = AbstractC10469w.this;
            abstractC10469w.f38186f = abstractC10469w.hashCode();
            abstractC10469w.f38185e = false;
        }

        @Override // com.airbnb.epoxy.AbstractC10449r.f
        /* JADX INFO: renamed from: b */
        public final void mo14969b() {
            AbstractC10469w.this.f38185e = true;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: b */
        int mo13b(int i10, int i11, int i12);
    }

    public AbstractC10469w() {
        long j10 = f38180j;
        f38180j = j10 - 1;
        mo2346o(j10);
        this.f38187g = true;
    }

    /* JADX INFO: renamed from: B */
    public final void m14986B(int i10, String str) {
        if (this.f38183c != null && !this.f38185e && this.f38186f != hashCode()) {
            throw new C10401T(this, str, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo2344d(AbstractC10449r abstractC10449r) {
        abstractC10449r.addInternal(this);
    }

    /* JADX INFO: renamed from: e */
    public final void m14987e(AbstractC10449r abstractC10449r) {
        if (abstractC10449r == null) {
            throw new IllegalArgumentException("Controller cannot be null");
        }
        if (abstractC10449r.isModelAddedMultipleTimes(this)) {
            throw new C10400S("This model was already added to the controller at position " + abstractC10449r.getFirstIndexOfModelInBuildingList(this));
        }
        if (this.f38183c == null) {
            this.f38183c = abstractC10449r;
            this.f38186f = hashCode();
            abstractC10449r.addAfterInterceptorCallback(new a());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC10469w)) {
            return false;
        }
        AbstractC10469w abstractC10469w = (AbstractC10469w) obj;
        return this.f38181a == abstractC10469w.f38181a && mo14694n() == abstractC10469w.mo14694n();
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Lcom/airbnb/epoxy/w<*>;)V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public void mo14875f(AbstractC10467u abstractC10467u, AbstractC10469w abstractC10469w) {
        mo2334i(abstractC10467u);
    }

    /* JADX WARN: Incorrect types in method signature: (TT;Ljava/util/List<Ljava/lang/Object;>;)V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public void mo2375g(AbstractC10467u abstractC10467u, List list) {
        mo2334i(abstractC10467u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public void mo14691h(AbstractC10469w abstractC10469w, Object obj) {
        mo2334i(obj);
    }

    public int hashCode() {
        long j10 = this.f38181a;
        return ((mo14694n() + (((int) (j10 ^ (j10 >>> 32))) * 31)) * 31) + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public void mo2376j(List list, Object obj) {
        mo2334i(obj);
    }

    /* JADX INFO: renamed from: k */
    public View mo14692k(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int iMo2345l = this.f38182b;
        if (iMo2345l == 0) {
            iMo2345l = mo2345l();
        }
        return layoutInflaterFrom.inflate(iMo2345l, viewGroup, false);
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo2345l();

    /* JADX INFO: renamed from: m */
    public int mo14693m(int i10, int i11, int i12) {
        return 1;
    }

    /* JADX INFO: renamed from: n */
    public int mo14694n() {
        int i10 = this.f38182b;
        return i10 == 0 ? mo2345l() : i10;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC10469w<T> mo2346o(long j10) {
        if (this.f38183c != null && j10 != this.f38181a) {
            throw new C10400S("Cannot change a model's id after it has been added to the adapter.");
        }
        this.f38187g = false;
        this.f38181a = j10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final void m14988p(CharSequence charSequence) {
        mo2346o(C1417d.m2446k(charSequence));
    }

    /* JADX INFO: renamed from: q */
    public final void m14989q(CharSequence charSequence, CharSequence... charSequenceArr) {
        long jM2446k = C1417d.m2446k(charSequence);
        if (charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                jM2446k = (jM2446k * 31) + C1417d.m2446k(charSequence2);
            }
        }
        mo2346o(jM2446k);
    }

    /* JADX INFO: renamed from: r */
    public final void m14990r(Number... numberArr) {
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
        mo2346o(j10);
    }

    /* JADX INFO: renamed from: t */
    public final void m14991t() {
        if (this.f38183c != null && !this.f38185e) {
            AbstractC10449r abstractC10449r = this.f38183c;
            throw new C10401T(this, "", abstractC10449r.isBuildingModels() ? abstractC10449r.getFirstIndexOfModelInBuildingList(this) : abstractC10449r.getAdapter().m14971I(this));
        }
        AbstractC10449r abstractC10449r2 = this.f38184d;
        if (abstractC10449r2 != null) {
            abstractC10449r2.setStagedModel(this);
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "{id=" + this.f38181a + ", viewType=" + mo14694n() + ", shown=true, addedToAdapter=false}";
    }

    /* JADX INFO: renamed from: y */
    public boolean mo14695y() {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final int m14992z(int i10, int i11, int i12) {
        b bVar = this.f38188h;
        return bVar != null ? bVar.mo13b(i10, i11, i12) : mo14693m(i10, i11, i12);
    }

    /* JADX INFO: renamed from: A */
    public void mo2337A(T t9) {
    }

    /* JADX INFO: renamed from: i */
    public void mo2334i(T t9) {
    }

    /* JADX INFO: renamed from: s */
    public void mo14884s(Object obj) {
    }

    /* JADX INFO: renamed from: u */
    public void mo2366u(T t9) {
    }

    /* JADX INFO: renamed from: v */
    public void mo10216v(T t9) {
    }

    /* JADX INFO: renamed from: x */
    public void mo2348x(int i10, T t9) {
    }

    /* JADX INFO: renamed from: w */
    public void mo2347w(float f10, float f11, int i10, int i11, T t9) {
    }
}
