package p808p1;

import android.view.View;
import android.view.ViewParent;
import com.apple.android.music.R;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1467p;
import p943x2.C24869M;

/* JADX INFO: renamed from: p1.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC21463l1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC21428a f69632a;

    public ViewOnAttachStateChangeListenerC21463l1(AbstractC21428a abstractC21428a) {
        this.f69632a = abstractC21428a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z10;
        AbstractC21428a abstractC21428a = this.f69632a;
        Iterator it = C1467p.m2508x(C24869M.f84649a, abstractC21428a.getParent()).iterator();
        while (true) {
            z10 = false;
            if (!it.hasNext()) {
                break;
            }
            Object obj = (ViewParent) it.next();
            if (obj instanceof View) {
                View view2 = (View) obj;
                C19981l.m26525g(view2, "<this>");
                Object tag = view2.getTag(R.id.is_pooling_container_tag);
                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                if (bool != null ? bool.booleanValue() : false) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            return;
        }
        abstractC21428a.m28173d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
