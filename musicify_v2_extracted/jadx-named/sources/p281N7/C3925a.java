package p281N7;

import android.animation.Animator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p338Q2.AbstractC4721b;

/* JADX INFO: renamed from: N7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3925a implements AbstractC4721b.i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3926b f13374a;

    public C3925a(C3926b c3926b) {
        this.f13374a = c3926b;
    }

    @Override // p338Q2.AbstractC4721b.i
    /* JADX INFO: renamed from: b */
    public final void mo6020b() {
        C3926b c3926b = this.f13374a;
        ArrayList<AbstractC4721b.i> arrayList = c3926b.f13375a.f15833k;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        if (c3926b.getListeners() != null) {
            Object objClone = c3926b.getListeners().clone();
            ArrayList arrayList2 = objClone instanceof ArrayList ? (ArrayList) objClone : null;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                C19981l.m26524f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    C19981l.m26524f(next, "next(...)");
                    ((Animator.AnimatorListener) next).onAnimationEnd(c3926b);
                }
            }
        }
    }
}
