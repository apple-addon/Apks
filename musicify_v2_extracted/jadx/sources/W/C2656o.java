package W;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5445g;
import p252m1.InterfaceC5449i;
import p291o1.C5571k;

/* JADX INFO: renamed from: W.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2656o extends O0.i.c implements p291o1.B, InterfaceC5449i, InterfaceC5445g {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final a f24555T = new a();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public InterfaceC2657p f24556L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C2649k f24557M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f24558Q;

    /* JADX INFO: renamed from: W.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5445g.a {
        @Override // p252m1.InterfaceC5445g.a
        public final boolean a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: W.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24559a;

        static {
            int[] iArr = new int[O1.n.values().length];
            try {
                iArr[O1.n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24559a = iArr;
        }
    }

    /* JADX INFO: renamed from: W.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5445g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<C2649k.a> f24561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f24562c;

        public c(kotlin.jvm.internal.F<C2649k.a> f10, int i10) {
            this.f24561b = f10;
            this.f24562c = i10;
        }

        @Override // p252m1.InterfaceC5445g.a
        public final boolean a() {
            return C2656o.this.r2(this.f24561b.f62969a, this.f24562c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, W.k$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, W.k$a, java.lang.Object] */
    @Override // p252m1.InterfaceC5445g
    public final Object X0(p308oi.l lVar, int i10) {
        if (this.f24556L.getItemCount() <= 0 || !this.f24556L.b() || !this.f14366H) {
            return lVar.invoke(f24555T);
        }
        int iD = s2(i10) ? this.f24556L.d() : this.f24556L.c();
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        C2649k c2649k = this.f24557M;
        c2649k.getClass();
        ?? aVar = new C2649k.a(iD, iD);
        c2649k.f24520a.e(aVar);
        f10.f62969a = aVar;
        int iA = this.f24556L.a() * 2;
        int itemCount = this.f24556L.getItemCount();
        if (iA > itemCount) {
            iA = itemCount;
        }
        Object objInvoke = null;
        int i11 = 0;
        while (objInvoke == null && r2((C2649k.a) f10.f62969a, i10) && i11 < iA) {
            C2649k.a aVar2 = (C2649k.a) f10.f62969a;
            int i12 = aVar2.f24521a;
            boolean zS2 = s2(i10);
            int i13 = aVar2.f24522b;
            if (zS2) {
                i13++;
            } else {
                i12--;
            }
            C2649k c2649k2 = this.f24557M;
            c2649k2.getClass();
            ?? aVar3 = new C2649k.a(i12, i13);
            c2649k2.f24520a.e(aVar3);
            this.f24557M.f24520a.s((C2649k.a) f10.f62969a);
            f10.f62969a = aVar3;
            i11++;
            C5571k.g(this).f();
            objInvoke = lVar.invoke(new c(f10, i10));
        }
        this.f24557M.f24520a.s((C2649k.a) f10.f62969a);
        C5571k.g(this).f();
        return objInvoke;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        p252m1.y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new C2655n(y0VarZ, 0));
    }

    public final boolean r2(C2649k.a aVar, int i10) {
        if (i10 == 5 || i10 == 6) {
            if (this.f24558Q == O.D0.Horizontal) {
                return false;
            }
        } else if (i10 == 3 || i10 == 4) {
            if (this.f24558Q == O.D0.Vertical) {
                return false;
            }
        } else if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (s2(i10)) {
            if (aVar.f24522b >= this.f24556L.getItemCount() - 1) {
                return false;
            }
        } else if (aVar.f24521a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean s2(int i10) {
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 5) {
            return false;
        }
        if (i10 == 6) {
            return true;
        }
        if (i10 == 3) {
            int i11 = b.f24559a[C5571k.g(this).f66483c0.ordinal()];
            if (i11 == 1) {
                return false;
            }
            if (i11 == 2) {
                return true;
            }
            throw new p020ai.n();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        int i12 = b.f24559a[C5571k.g(this).f66483c0.ordinal()];
        if (i12 == 1) {
            return true;
        }
        if (i12 == 2) {
            return false;
        }
        throw new p020ai.n();
    }

    @Override // p252m1.InterfaceC5449i
    public final C2656o I1() {
        return this;
    }
}
