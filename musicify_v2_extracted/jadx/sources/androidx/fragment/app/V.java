package androidx.fragment.app;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f31010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f31013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U f31014e;

    public V(U u9, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f31014e = u9;
        this.f31010a = obj;
        this.f31011b = arrayList;
        this.f31012c = obj2;
        this.f31013d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        U u9 = this.f31014e;
        Object obj = this.f31010a;
        if (obj != null) {
            u9.t(obj, this.f31011b, null);
        }
        Object obj2 = this.f31012c;
        if (obj2 != null) {
            u9.t(obj2, this.f31013d, null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }
}
