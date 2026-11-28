package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import p943x2.C24879a;
import p965y2.C25281j;
import p965y2.C25282k;

/* JADX INFO: renamed from: androidx.recyclerview.widget.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9382D extends C24879a {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f33548d;

    /* JADX INFO: renamed from: e */
    public final a f33549e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C24879a {

        /* JADX INFO: renamed from: d */
        public final C9382D f33550d;

        /* JADX INFO: renamed from: e */
        public final WeakHashMap f33551e = new WeakHashMap();

        public a(C9382D c9382d) {
            this.f33550d = c9382d;
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: a */
        public final boolean mo12110a(View view, AccessibilityEvent accessibilityEvent) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            return c24879a != null ? c24879a.mo12110a(view, accessibilityEvent) : this.f84688a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: b */
        public final C25282k mo3129b(View view) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            return c24879a != null ? c24879a.mo3129b(view) : super.mo3129b(view);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: c */
        public final void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            if (c24879a != null) {
                c24879a.mo11664c(view, accessibilityEvent);
            } else {
                super.mo11664c(view, accessibilityEvent);
            }
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) C25281j c25281j) {
            C9382D c9382d = this.f33550d;
            boolean zM13456R = c9382d.f33548d.m13456R();
            View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
            AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
            if (!zM13456R) {
                RecyclerView recyclerView = c9382d.f33548d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().m13596l0(view, c25281j);
                    C24879a c24879a = (C24879a) this.f33551e.get(view);
                    if (c24879a != null) {
                        c24879a.mo1513d(view, c25281j);
                        return;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        return;
                    }
                }
            }
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: e */
        public final void mo13303e(View view, AccessibilityEvent accessibilityEvent) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            if (c24879a != null) {
                c24879a.mo13303e(view, accessibilityEvent);
            } else {
                super.mo13303e(view, accessibilityEvent);
            }
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: f */
        public final boolean mo12111f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C24879a c24879a = (C24879a) this.f33551e.get(viewGroup);
            return c24879a != null ? c24879a.mo12111f(viewGroup, view, accessibilityEvent) : this.f84688a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: g */
        public final boolean mo1514g(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            C9382D c9382d = this.f33550d;
            if (!c9382d.f33548d.m13456R()) {
                RecyclerView recyclerView = c9382d.f33548d;
                if (recyclerView.getLayoutManager() != null) {
                    C24879a c24879a = (C24879a) this.f33551e.get(view);
                    if (c24879a != null) {
                        if (c24879a.mo1514g(view, i10, bundle)) {
                            return true;
                        }
                    } else if (super.mo1514g(view, i10, bundle)) {
                        return true;
                    }
                    RecyclerView.C9420u c9420u = recyclerView.getLayoutManager().f33756b.f33674c;
                    return false;
                }
            }
            return super.mo1514g(view, i10, bundle);
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: h */
        public final void mo13304h(View view, int i10) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            if (c24879a != null) {
                c24879a.mo13304h(view, i10);
            } else {
                super.mo13304h(view, i10);
            }
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: i */
        public final void mo13305i(View view, AccessibilityEvent accessibilityEvent) {
            C24879a c24879a = (C24879a) this.f33551e.get(view);
            if (c24879a != null) {
                c24879a.mo13305i(view, accessibilityEvent);
            } else {
                super.mo13305i(view, accessibilityEvent);
            }
        }
    }

    public C9382D(RecyclerView recyclerView) {
        this.f33548d = recyclerView;
        C24879a c24879aMo9856j = mo9856j();
        if (c24879aMo9856j == null || !(c24879aMo9856j instanceof a)) {
            this.f33549e = new a(this);
        } else {
            this.f33549e = (a) c24879aMo9856j;
        }
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: c */
    public final void mo11664c(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.mo11664c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f33548d.m13456R()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo13404j0(accessibilityEvent);
        }
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public void mo1513d(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) C25281j c25281j) {
        this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
        RecyclerView recyclerView = this.f33548d;
        if (recyclerView.m13456R() || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f33756b;
        layoutManager.mo13347k0(recyclerView2.f33674c, recyclerView2.f33645K0, c25281j);
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: g */
    public final boolean mo1514g(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.mo1514g(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f33548d;
        if (recyclerView.m13456R() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f33756b;
        return layoutManager.mo13603y0(recyclerView2.f33674c, recyclerView2.f33645K0, i10, bundle);
    }

    /* JADX INFO: renamed from: j */
    public C24879a mo9856j() {
        return this.f33549e;
    }
}
