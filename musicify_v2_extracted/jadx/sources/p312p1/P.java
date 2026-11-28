package p312p1;

import E1.N;
import Nj.G;
import Nj.H;
import O0.l;
import O0.m;
import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import p020ai.h;
import p020ai.r;
import p108ei.e;
import p129fi.a;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements V0, G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f67829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f67830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f67831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<l<F0>> f67832d = new AtomicReference<>(null);

    public P(View view, N n10, G g10) {
        this.f67829a = view;
        this.f67830b = n10;
        this.f67831c = g10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p312p1.U0
    public final a a(P0 p8, c cVar) {
        M m10;
        if (cVar instanceof M) {
            m10 = (M) cVar;
            int i10 = m10.f67818c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                m10.f67818c = i10 - Integer.MIN_VALUE;
            } else {
                m10 = new M(this, cVar);
            }
        } else {
            m10 = new M(this, cVar);
        }
        Object obj = m10.f67816a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = m10.f67818c;
        if (i11 == 0) {
            r.b(obj);
            AtomicReference<l<F0>> atomicReference = this.f67832d;
            N n10 = new N(p8, this);
            O o10 = new O(this, null);
            m10.f67818c = 1;
            if (H.e(new m(n10, atomicReference, o10, null), m10) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }

    @Override // Nj.G
    public final e getCoroutineContext() {
        return this.f67831c.getCoroutineContext();
    }

    @Override // p312p1.U0
    public final View getView() {
        return this.f67829a;
    }
}
