package O;

import com.apple.android.music.mli.MLIViewModel;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;
import kotlin.Unit;

/* JADX INFO: renamed from: O.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1785y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14318d;

    public /* synthetic */ C1785y(Object obj, Object obj2, Object obj3, int i10) {
        this.f14315a = i10;
        this.f14316b = obj;
        this.f14317c = obj2;
        this.f14318d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f14315a) {
            case 0:
                C1781w c1781w = (C1781w) this.f14316b;
                C1773s c1773s = c1781w.f14281V;
                while (true) {
                    B0.c<C1781w.a> cVar = c1773s.f14231a;
                    int i10 = cVar.f757c;
                    if (i10 != 0) {
                        if (i10 == 0) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        U0.d dVar = (U0.d) cVar.f755a[i10 - 1].f14285a.invoke();
                        if (dVar == null ? true : C1781w.s2(c1781w, dVar, 0L, 0L, 3)) {
                            B0.c<C1781w.a> cVar2 = c1773s.f14231a;
                            cVar2.t(cVar2.f757c - 1).f14286b.resumeWith(Unit.f62964a);
                        }
                    }
                }
                if (c1781w.f14282W) {
                    U0.d dVar2 = (U0.d) c1781w.f14280U.invoke();
                    if (dVar2 != null && C1781w.s2(c1781w, dVar2, 0L, 0L, 3)) {
                        c1781w.f14282W = false;
                    }
                }
                ((B1) this.f14317c).f13711e = C1781w.r2(c1781w, (InterfaceC1775t) this.f14318d, 0L);
                return Unit.f62964a;
            default:
                return MLIViewModel.startProgressBanner$lambda$12((WeakReference) this.f14316b, (String) this.f14317c, (MLIViewModel) this.f14318d);
        }
    }
}
