package p625ei;

import com.apple.android.music.player2.C13942O;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p480X2.C7621x;
import p480X2.C7622y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ei.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18308c implements InterfaceC18310e, Serializable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f58858a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e.a f58859b;

    /* JADX INFO: renamed from: ei.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final InterfaceC18310e[] f58860a;

        public a(InterfaceC18310e[] interfaceC18310eArr) {
            this.f58860a = interfaceC18310eArr;
        }

        private final Object readResolve() {
            InterfaceC18310e interfaceC18310ePlus = C18311f.f58862a;
            for (InterfaceC18310e interfaceC18310e : this.f58860a) {
                interfaceC18310ePlus = interfaceC18310ePlus.plus(interfaceC18310e);
            }
            return interfaceC18310ePlus;
        }
    }

    public C18308c(InterfaceC18310e.a element, InterfaceC18310e left) {
        C19981l.m26525g(left, "left");
        C19981l.m26525g(element, "element");
        this.f58858a = left;
        this.f58859b = element;
    }

    private final Object writeReplace() {
        int iM24329d = m24329d();
        InterfaceC18310e[] interfaceC18310eArr = new InterfaceC18310e[iM24329d];
        C19962D c19962d = new C19962D();
        fold(Unit.f64582a, new C13942O(interfaceC18310eArr, c19962d));
        if (c19962d.f64585a == iM24329d) {
            return new a(interfaceC18310eArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: d */
    public final int m24329d() {
        int i10 = 2;
        while (true) {
            InterfaceC18310e interfaceC18310e = this.f58858a;
            this = interfaceC18310e instanceof C18308c ? (C18308c) interfaceC18310e : null;
            if (this == null) {
                return i10;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zM26521c;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18308c) {
            C18308c c18308c = (C18308c) obj;
            if (c18308c.m24329d() == m24329d()) {
                while (true) {
                    InterfaceC18310e.a aVar = this.f58859b;
                    if (!C19981l.m26521c(c18308c.get(aVar.getKey()), aVar)) {
                        zM26521c = false;
                        break;
                    }
                    InterfaceC18310e interfaceC18310e = this.f58858a;
                    if (!(interfaceC18310e instanceof C18308c)) {
                        C19981l.m26523e(interfaceC18310e, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC18310e.a aVar2 = (InterfaceC18310e.a) interfaceC18310e;
                        zM26521c = C19981l.m26521c(c18308c.get(aVar2.getKey()), aVar2);
                        break;
                    }
                    this = (C18308c) interfaceC18310e;
                }
                if (zM26521c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke((Object) this.f58858a.fold(r10, interfaceC21237p), this.f58859b);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> key) {
        C19981l.m26525g(key, "key");
        while (true) {
            E e10 = (E) this.f58859b.get(key);
            if (e10 != null) {
                return e10;
            }
            InterfaceC18310e interfaceC18310e = this.f58858a;
            if (!(interfaceC18310e instanceof C18308c)) {
                return (E) interfaceC18310e.get(key);
            }
            this = (C18308c) interfaceC18310e;
        }
    }

    public final int hashCode() {
        return this.f58859b.hashCode() + this.f58858a.hashCode();
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> key) {
        C19981l.m26525g(key, "key");
        InterfaceC18310e.a aVar = this.f58859b;
        InterfaceC18310e.a aVar2 = aVar.get(key);
        InterfaceC18310e interfaceC18310e = this.f58858a;
        if (aVar2 != null) {
            return interfaceC18310e;
        }
        InterfaceC18310e interfaceC18310eMinusKey = interfaceC18310e.minusKey(key);
        if (interfaceC18310eMinusKey == interfaceC18310e) {
            return this;
        }
        return interfaceC18310eMinusKey == C18311f.f58862a ? aVar : new C18308c(aVar, interfaceC18310eMinusKey);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e context) {
        C19981l.m26525g(context, "context");
        return context == C18311f.f58862a ? this : (InterfaceC18310e) context.fold(this, new C7622y(2));
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("["), (String) fold("", new C7621x(1, (byte) 0)), ']');
    }
}
