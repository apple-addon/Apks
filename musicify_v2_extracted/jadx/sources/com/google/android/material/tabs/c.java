package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TabLayout f55174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f55175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55176c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f55178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView.f<?> f55179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f55180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0639c f55181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f55182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f55183j;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.h {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            c.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b(int i10, int i11) {
            c.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(int i10, int i11, Object obj) {
            c.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            c.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            c.this.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            c.this.c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void b(TabLayout.g gVar, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0639c extends ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<TabLayout> f55185a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55187c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55186b = 0;

        public C0639c(TabLayout tabLayout) {
            this.f55185a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int i10) {
            this.f55186b = this.f55187c;
            this.f55187c = i10;
            TabLayout tabLayout = this.f55185a.get();
            if (tabLayout != null) {
                tabLayout.f55139z0 = this.f55187c;
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void b(float f10, int i10, int i11) {
            TabLayout tabLayout = this.f55185a.get();
            if (tabLayout != null) {
                int i12 = this.f55187c;
                boolean z10 = true;
                if (i12 == 2 && this.f55186b != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.f55186b == 0) {
                    z10 = false;
                }
                tabLayout.n(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            TabLayout tabLayout = this.f55185a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.f55187c;
            tabLayout.l(tabLayout.h(i10), i11 == 0 || (i11 == 2 && this.f55186b == 0));
        }
    }

    public c(TabLayout tabLayout, ViewPager2 viewPager2, boolean z10, b bVar) {
        this.f55174a = tabLayout;
        this.f55175b = viewPager2;
        this.f55177d = z10;
        this.f55178e = bVar;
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
    public final void a() {
        if (this.f55180g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager2 = this.f55175b;
        RecyclerView.f adapter = viewPager2.getAdapter();
        this.f55179f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f55180g = true;
        TabLayout tabLayout = this.f55174a;
        C0639c c0639c = new C0639c(tabLayout);
        this.f55181h = c0639c;
        viewPager2.b(c0639c);
        d dVar = new d(viewPager2, this.f55177d);
        this.f55182i = dVar;
        tabLayout.a(dVar);
        if (this.f55176c) {
            a aVar = new a();
            this.f55183j = aVar;
            this.f55179f.t(aVar);
        }
        c();
        tabLayout.n(viewPager2.getCurrentItem(), 0.0f, true, true, true);
    }

    public final void b() {
        RecyclerView.f<?> fVar;
        if (this.f55176c && (fVar = this.f55179f) != null) {
            fVar.v(this.f55183j);
            this.f55183j = null;
        }
        this.f55174a.f55128q0.remove(this.f55182i);
        this.f55175b.f33964c.f33991a.remove(this.f55181h);
        this.f55182i = null;
        this.f55181h = null;
        this.f55179f = null;
        this.f55180g = false;
    }

    public final void c() {
        TabLayout tabLayout = this.f55174a;
        tabLayout.k();
        RecyclerView.f<?> fVar = this.f55179f;
        if (fVar != null) {
            int iD = fVar.d();
            for (int i10 = 0; i10 < iD; i10++) {
                TabLayout.g gVarI = tabLayout.i();
                this.f55178e.b(gVarI, i10);
                tabLayout.b(gVarI, false);
            }
            if (iD > 0) {
                int iMin = Math.min(this.f55175b.getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.l(tabLayout.h(iMin), true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewPager2 f55188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55189b;

        public d(ViewPager2 viewPager2, boolean z10) {
            this.f55188a = viewPager2;
            this.f55189b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(TabLayout.g gVar) {
            this.f55188a.d(gVar.f55153d, this.f55189b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(TabLayout.g gVar) {
        }
    }
}
