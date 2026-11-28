package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55346a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f55347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f55348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p325pf.a f55349c;

        public a(View view, int i10, p325pf.a aVar) {
            this.f55347a = view;
            this.f55348b = i10;
            this.f55349c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.f55347a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f55346a == this.f55348b) {
                p325pf.a aVar = this.f55349c;
                expandableBehavior.x((View) aVar, view, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f55346a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean g(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        p325pf.a aVar = (p325pf.a) view2;
        if (aVar.a()) {
            int i10 = this.f55346a;
            if (i10 != 0 && i10 != 2) {
                return false;
            }
        } else if (this.f55346a != 1) {
            return false;
        }
        this.f55346a = aVar.a() ? 1 : 2;
        x((View) aVar, view, aVar.a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10) {
        p325pf.a aVar;
        int i11;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        if (!view.isLaidOut()) {
            List<View> listE = coordinatorLayout.e(view);
            int size = listE.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = listE.get(i12);
                if (g(coordinatorLayout, view, view2)) {
                    aVar = (p325pf.a) view2;
                    break;
                }
                i12++;
            }
            if (aVar != null && (!aVar.a() ? this.f55346a == 1 : !((i11 = this.f55346a) != 0 && i11 != 2))) {
                int i13 = aVar.a() ? 1 : 2;
                this.f55346a = i13;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i13, aVar));
            }
        }
        return false;
    }

    public abstract void x(View view, View view2, boolean z10, boolean z11);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55346a = 0;
    }
}
