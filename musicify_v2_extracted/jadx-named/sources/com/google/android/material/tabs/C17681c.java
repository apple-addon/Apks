package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.material.tabs.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17681c {

    /* JADX INFO: renamed from: a */
    public final TabLayout f56644a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f56645b;

    /* JADX INFO: renamed from: c */
    public final boolean f56646c = true;

    /* JADX INFO: renamed from: d */
    public final boolean f56647d;

    /* JADX INFO: renamed from: e */
    public final b f56648e;

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC9405f<?> f56649f;

    /* JADX INFO: renamed from: g */
    public boolean f56650g;

    /* JADX INFO: renamed from: h */
    public c f56651h;

    /* JADX INFO: renamed from: i */
    public d f56652i;

    /* JADX INFO: renamed from: j */
    public a f56653j;

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.AbstractC9407h {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            C17681c.this.m22536c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: b */
        public final void mo207b(int i10, int i11) {
            C17681c.this.m22536c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: c */
        public final void mo208c(int i10, int i11, Object obj) {
            C17681c.this.m22536c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            C17681c.this.m22536c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            C17681c.this.m22536c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            C17681c.this.m22536c();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo221b(TabLayout.C17675g c17675g, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends ViewPager2.AbstractC9533g {

        /* JADX INFO: renamed from: a */
        public final WeakReference<TabLayout> f56655a;

        /* JADX INFO: renamed from: c */
        public int f56657c = 0;

        /* JADX INFO: renamed from: b */
        public int f56656b = 0;

        public c(TabLayout tabLayout) {
            this.f56655a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: a */
        public final void mo215a(int i10) {
            this.f56656b = this.f56657c;
            this.f56657c = i10;
            TabLayout tabLayout = this.f56655a.get();
            if (tabLayout != null) {
                tabLayout.f56608z0 = this.f56657c;
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: b */
        public final void mo13909b(float f10, int i10, int i11) {
            TabLayout tabLayout = this.f56655a.get();
            if (tabLayout != null) {
                int i12 = this.f56657c;
                boolean z10 = true;
                if (i12 == 2 && this.f56656b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f56656b == 0) {
                    z10 = false;
                }
                tabLayout.m22517n(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: c */
        public final void mo216c(int i10) {
            TabLayout tabLayout = this.f56655a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f56657c;
            tabLayout.m22515l(tabLayout.m22511h(i10), i11 == 0 || (i11 == 2 && this.f56656b == 0));
        }
    }

    public C17681c(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, b bVar) {
        this.f56644a = tabLayout;
        this.f56645b = viewPager2;
        this.f56647d = z10;
        this.f56648e = bVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m22534a() {
        if (this.f56650g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager2 = this.f56645b;
        RecyclerView.AbstractC9405f adapter = viewPager2.getAdapter();
        this.f56649f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f56650g = true;
        TabLayout tabLayout = this.f56644a;
        c cVar = new c(tabLayout);
        this.f56651h = cVar;
        viewPager2.m13904b(cVar);
        d dVar = new d(viewPager2, this.f56647d);
        this.f56652i = dVar;
        tabLayout.m22504a(dVar);
        if (this.f56646c) {
            a aVar = new a();
            this.f56653j = aVar;
            this.f56649f.m13538t(aVar);
        }
        m22536c();
        tabLayout.m22517n(viewPager2.getCurrentItem(), 0.0f, true, true, true);
    }

    /* JADX INFO: renamed from: b */
    public final void m22535b() {
        RecyclerView.AbstractC9405f<?> abstractC9405f;
        if (this.f56646c && (abstractC9405f = this.f56649f) != null) {
            abstractC9405f.m13540v(this.f56653j);
            this.f56653j = null;
        }
        this.f56644a.f56597q0.remove(this.f56652i);
        this.f56645b.f34482c.f34510a.remove(this.f56651h);
        this.f56652i = null;
        this.f56651h = null;
        this.f56649f = null;
        this.f56650g = false;
    }

    /* JADX INFO: renamed from: c */
    public final void m22536c() {
        TabLayout tabLayout = this.f56644a;
        tabLayout.m22514k();
        RecyclerView.AbstractC9405f<?> abstractC9405f = this.f56649f;
        if (abstractC9405f != null) {
            int iMo8627d = abstractC9405f.mo8627d();
            for (int i10 = 0; i10 < iMo8627d; i10++) {
                TabLayout.C17675g c17675gM22512i = tabLayout.m22512i();
                this.f56648e.mo221b(c17675gM22512i, i10);
                tabLayout.m22505b(c17675gM22512i, false);
            }
            if (iMo8627d > 0) {
                int iMin = Math.min(this.f56645b.getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.m22515l(tabLayout.m22511h(iMin), true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements TabLayout.InterfaceC17672d {

        /* JADX INFO: renamed from: a */
        public final ViewPager2 f56658a;

        /* JADX INFO: renamed from: b */
        public final boolean f56659b;

        public d(ViewPager2 viewPager2, boolean z10) {
            this.f56658a = viewPager2;
            this.f56659b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
        /* JADX INFO: renamed from: a */
        public final void mo16536a(TabLayout.C17675g c17675g) {
            this.f56658a.m13906d(c17675g.f56622d, this.f56659b);
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC17671c
        /* JADX INFO: renamed from: b */
        public final void mo16537b(TabLayout.C17675g c17675g) {
        }
    }
}
