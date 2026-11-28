package N7;

import android.animation.Animator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Q2.b.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f13207a;

    public a(b bVar) {
        this.f13207a = bVar;
    }

    @Override // Q2.b.i
    public final void b() {
        b bVar = this.f13207a;
        ArrayList<Q2.b.i> arrayList = bVar.f13208a.f15638k;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        if (bVar.getListeners() != null) {
            Object objClone = bVar.getListeners().clone();
            ArrayList arrayList2 = objClone instanceof ArrayList ? (ArrayList) objClone : null;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                l.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    l.f(next, "next(...)");
                    ((Animator.AnimatorListener) next).onAnimationEnd(bVar);
                }
            }
        }
    }
}
