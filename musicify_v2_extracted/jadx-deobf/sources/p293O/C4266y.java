package p293O;

import com.apple.android.music.mli.MLIViewModel;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;
import kotlin.Unit;
import p022B0.C0212c;
import p419U0.C6544d;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: O.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4266y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14496a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14498c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f14499d;

    public /* synthetic */ C4266y(Object obj, Object obj2, Object obj3, int i10) {
        this.f14496a = i10;
        this.f14497b = obj;
        this.f14498c = obj2;
        this.f14499d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f14496a) {
            case 0:
                C4260w c4260w = (C4260w) this.f14497b;
                C4248s c4248s = c4260w.f14462V;
                while (true) {
                    C0212c<C4260w.a> c0212c = c4248s.f14411a;
                    int i10 = c0212c.f734c;
                    if (i10 != 0) {
                        if (i10 == 0) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        C6544d c6544d = (C6544d) c0212c.f732a[i10 - 1].f14466a.invoke();
                        if (c6544d == null ? true : C4260w.m6422s2(c4260w, c6544d, 0L, 0L, 3)) {
                            C0212c<C4260w.a> c0212c2 = c4248s.f14411a;
                            c0212c2.m412t(c0212c2.f734c - 1).f14467b.resumeWith(Unit.f64582a);
                        }
                    }
                }
                if (c4260w.f14463W) {
                    C6544d c6544d2 = (C6544d) c4260w.f14461U.invoke();
                    if (c6544d2 != null && C4260w.m6422s2(c4260w, c6544d2, 0L, 0L, 3)) {
                        c4260w.f14463W = false;
                    }
                }
                ((C4146B1) this.f14498c).f13885e = C4260w.m6421r2(c4260w, (InterfaceC4251t) this.f14499d, 0L);
                return Unit.f64582a;
            default:
                return MLIViewModel.startProgressBanner$lambda$12((WeakReference) this.f14497b, (String) this.f14498c, (MLIViewModel) this.f14499d);
        }
    }
}
