package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import p468x2.C6757a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f33047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f33048e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final D f33049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap f33050e = new WeakHashMap();

        public a(D d10) {
            this.f33049d = d10;
        }

        @Override // p468x2.C6757a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            return c6757a != null ? c6757a.a(view, accessibilityEvent) : this.f82839a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // p468x2.C6757a
        public final p488y2.k b(View view) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            return c6757a != null ? c6757a.b(view) : super.b(view);
        }

        @Override // p468x2.C6757a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            if (c6757a != null) {
                c6757a.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // p468x2.C6757a
        public final void d(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p488y2.j jVar) {
            D d10 = this.f33049d;
            boolean zR = d10.f33047d.R();
            View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
            AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
            if (!zR) {
                RecyclerView recyclerView = d10.f33047d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().l0(view, jVar);
                    C6757a c6757a = (C6757a) this.f33050e.get(view);
                    if (c6757a != null) {
                        c6757a.d(view, jVar);
                        return;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        return;
                    }
                }
            }
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }

        @Override // p468x2.C6757a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            if (c6757a != null) {
                c6757a.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // p468x2.C6757a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C6757a c6757a = (C6757a) this.f33050e.get(viewGroup);
            return c6757a != null ? c6757a.f(viewGroup, view, accessibilityEvent) : this.f82839a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // p468x2.C6757a
        public final boolean g(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            D d10 = this.f33049d;
            if (!d10.f33047d.R()) {
                RecyclerView recyclerView = d10.f33047d;
                if (recyclerView.getLayoutManager() != null) {
                    C6757a c6757a = (C6757a) this.f33050e.get(view);
                    if (c6757a != null) {
                        if (c6757a.g(view, i10, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i10, bundle)) {
                        return true;
                    }
                    RecyclerView.u uVar = recyclerView.getLayoutManager().f33252b.f33172c;
                    return false;
                }
            }
            return super.g(view, i10, bundle);
        }

        @Override // p468x2.C6757a
        public final void h(View view, int i10) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            if (c6757a != null) {
                c6757a.h(view, i10);
            } else {
                super.h(view, i10);
            }
        }

        @Override // p468x2.C6757a
        public final void i(View view, AccessibilityEvent accessibilityEvent) {
            C6757a c6757a = (C6757a) this.f33050e.get(view);
            if (c6757a != null) {
                c6757a.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public D(RecyclerView recyclerView) {
        this.f33047d = recyclerView;
        C6757a c6757aJ = j();
        if (c6757aJ == null || !(c6757aJ instanceof a)) {
            this.f33048e = new a(this);
        } else {
            this.f33048e = (a) c6757aJ;
        }
    }

    @Override // p468x2.C6757a
    public final void c(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f33047d.R()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().j0(accessibilityEvent);
        }
    }

    @Override // p468x2.C6757a
    public void d(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p488y2.j jVar) {
        this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
        RecyclerView recyclerView = this.f33047d;
        if (recyclerView.R() || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f33252b;
        layoutManager.k0(recyclerView2.f33172c, recyclerView2.f33143K0, jVar);
    }

    @Override // p468x2.C6757a
    public final boolean g(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.g(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f33047d;
        if (recyclerView.R() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f33252b;
        return layoutManager.y0(recyclerView2.f33172c, recyclerView2.f33143K0, i10, bundle);
    }

    public C6757a j() {
        return this.f33048e;
    }
}
