package p916vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import p925w5.AbstractC24314c;

/* JADX INFO: renamed from: vf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23750e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC23752g f79453a;

    public C23750e(AbstractC23752g abstractC23752g) {
        this.f79453a = abstractC23752g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        AbstractC23752g abstractC23752g = this.f79453a;
        ArrayList arrayList = abstractC23752g.f79461f;
        if (arrayList == null || abstractC23752g.f79462g) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC24314c) it.next()).mo25151b(abstractC23752g);
        }
    }
}
