package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import pf.InterfaceC21637a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC8844c<View> {

    /* JADX INFO: renamed from: a */
    public int f56819a;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC17700a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f56820a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f56821b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21637a f56822c;

        public ViewTreeObserverOnPreDrawListenerC17700a(View view, int i10, InterfaceC21637a interfaceC21637a) {
            this.f56820a = view;
            this.f56821b = i10;
            this.f56822c = interfaceC21637a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.f56820a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f56819a == this.f56821b) {
                InterfaceC21637a interfaceC21637a = this.f56822c;
                expandableBehavior.mo22588x((View) interfaceC21637a, view, interfaceC21637a.mo22409a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f56819a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public abstract boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: i */
    public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC21637a interfaceC21637a = (InterfaceC21637a) view2;
        if (interfaceC21637a.mo22409a()) {
            int i10 = this.f56819a;
            if (i10 != 0 && i10 != 2) {
                return false;
            }
        } else if (this.f56819a != 1) {
            return false;
        }
        this.f56819a = interfaceC21637a.mo22409a() ? 1 : 2;
        mo22588x((View) interfaceC21637a, view, interfaceC21637a.mo22409a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public final boolean mo10441m(CoordinatorLayout coordinatorLayout, View view, int i10) {
        InterfaceC21637a interfaceC21637a;
        int i11;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (!view.isLaidOut()) {
            List<View> listM11601e = coordinatorLayout.m11601e(view);
            int size = listM11601e.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    interfaceC21637a = null;
                    break;
                }
                View view2 = listM11601e.get(i12);
                if (mo11614g(coordinatorLayout, view, view2)) {
                    interfaceC21637a = (InterfaceC21637a) view2;
                    break;
                }
                i12++;
            }
            if (interfaceC21637a != null && (!interfaceC21637a.mo22409a() ? this.f56819a == 1 : !((i11 = this.f56819a) != 0 && i11 != 2))) {
                int i13 = interfaceC21637a.mo22409a() ? 1 : 2;
                this.f56819a = i13;
                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC17700a(view, i13, interfaceC21637a));
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo22588x(View view, View view2, boolean z10, boolean z11);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56819a = 0;
    }
}
