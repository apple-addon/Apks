package p088E0;

import bi.AbstractC10066e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p109F0.C1232a;

/* JADX INFO: renamed from: E0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0918d<K, V> extends AbstractC10066e<K, V> {

    /* JADX INFO: renamed from: c */
    public static final C0918d f3015c = new C0918d(C0934t.f3039e, 0);

    /* JADX INFO: renamed from: a */
    public final C0934t<K, V> f3016a;

    /* JADX INFO: renamed from: b */
    public final int f3017b;

    public C0918d(C0934t<K, V> c0934t, int i10) {
        this.f3016a = c0934t;
        this.f3017b = i10;
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: b */
    public final Set<Map.Entry<K, V>> mo1591b() {
        return new C0928n(this);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: c */
    public final Set mo1592c() {
        return new C0930p(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3016a.m1612d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: d */
    public final int mo1593d() {
        return this.f3017b;
    }

    @Override // bi.AbstractC10066e
    /* JADX INFO: renamed from: f */
    public final Collection mo1594f() {
        return new C0932r(this);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return (V) this.f3016a.m1615g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: h */
    public final C0918d m1595h(Object obj, C1232a c1232a) {
        C0934t.a aVarM1628u = this.f3016a.m1628u(obj != null ? obj.hashCode() : 0, 0, obj, c1232a);
        if (aVarM1628u == null) {
            return this;
        }
        return new C0918d(aVarM1628u.f3044a, this.f3017b + aVarM1628u.f3045b);
    }
}
