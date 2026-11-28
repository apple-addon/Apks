package p108ei;

import H.C1151a;
import X2.x;
import X2.y;
import com.apple.android.music.player2.O;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements e, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f57337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.a f57338b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e[] f57339a;

        public a(e[] eVarArr) {
            this.f57339a = eVarArr;
        }

        private final Object readResolve() {
            e eVarPlus = f.f57341a;
            for (e eVar : this.f57339a) {
                eVarPlus = eVarPlus.plus(eVar);
            }
            return eVarPlus;
        }
    }

    public c(e.a element, e left) {
        l.g(left, "left");
        l.g(element, "element");
        this.f57337a = left;
        this.f57338b = element;
    }

    private final Object writeReplace() {
        int iD = d();
        e[] eVarArr = new e[iD];
        D d10 = new D();
        fold(Unit.f62964a, new O(eVarArr, d10));
        if (d10.f62967a == iD) {
            return new a(eVarArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int d() {
        int i10 = 2;
        while (true) {
            e eVar = this.f57337a;
            this = eVar instanceof c ? (c) eVar : null;
            if (this == null) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zC;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.d() == d()) {
                while (true) {
                    e.a aVar = this.f57338b;
                    if (!l.c(cVar.get(aVar.getKey()), aVar)) {
                        zC = false;
                        break;
                    }
                    e eVar = this.f57337a;
                    if (!(eVar instanceof c)) {
                        l.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        e.a aVar2 = (e.a) eVar;
                        zC = l.c(cVar.get(aVar2.getKey()), aVar2);
                        break;
                    }
                    this = (c) eVar;
                }
                if (zC) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke((Object) this.f57337a.fold(r10, pVar), this.f57338b);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> key) {
        l.g(key, "key");
        while (true) {
            E e10 = (E) this.f57338b.get(key);
            if (e10 != null) {
                return e10;
            }
            e eVar = this.f57337a;
            if (!(eVar instanceof c)) {
                return (E) eVar.get(key);
            }
            this = (c) eVar;
        }
    }

    public final int hashCode() {
        return this.f57338b.hashCode() + this.f57337a.hashCode();
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> key) {
        l.g(key, "key");
        e.a aVar = this.f57338b;
        e.a aVar2 = aVar.get(key);
        e eVar = this.f57337a;
        if (aVar2 != null) {
            return eVar;
        }
        e eVarMinusKey = eVar.minusKey(key);
        if (eVarMinusKey == eVar) {
            return this;
        }
        return eVarMinusKey == f.f57341a ? aVar : new c(aVar, eVarMinusKey);
    }

    @Override // p108ei.e
    public final e plus(e context) {
        l.g(context, "context");
        return context == f.f57341a ? this : (e) context.fold(this, new y(2));
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("["), (String) fold("", new x(1, (byte) 0)), ']');
    }
}
