package p377S;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p786o1.C21010l;
import p803oi.InterfaceC21233l;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: S.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5601j1 extends C5606l0 {

    /* JADX INFO: renamed from: T */
    public InterfaceC21233l<? super C5640w1, ? extends InterfaceC5631t1> f19031T;

    /* JADX INFO: renamed from: U */
    public C5640w1 f19032U;

    public C5601j1() {
        throw null;
    }

    @Override // p377S.AbstractC5594h0, p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        View viewM27772a = C21010l.m27772a(this);
        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
        C5640w1 c5640w1M8243d = C5640w1.a.m8243d(viewM27772a);
        c5640w1M8243d.m8239a(viewM27772a);
        InterfaceC5631t1 interfaceC5631t1Invoke = this.f19031T.invoke(c5640w1M8243d);
        if (!C19981l.m26521c(interfaceC5631t1Invoke, this.f19044Q)) {
            this.f19044Q = interfaceC5631t1Invoke;
            mo8219s2();
        }
        this.f19032U = c5640w1M8243d;
        super.mo2987j2();
    }

    @Override // p377S.AbstractC5594h0, p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        View viewM27772a = C21010l.m27772a(this);
        C5640w1 c5640w1 = this.f19032U;
        if (c5640w1 != null) {
            int i10 = c5640w1.f19129v - 1;
            c5640w1.f19129v = i10;
            if (i10 == 0) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.d.m30944m(viewM27772a, null);
                viewM27772a.setWindowInsetsAnimationCallback(null);
                viewM27772a.removeOnAttachStateChangeListener(c5640w1.f19130w);
            }
        }
        super.mo4791k2();
    }
}
