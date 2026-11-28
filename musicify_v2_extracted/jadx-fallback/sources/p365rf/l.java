package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements androidx.appcompat.view.menu.j {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.graphics.drawable.RippleDrawable f75053H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f75054L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f75055M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f75056Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f75057T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f75058U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f75059V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f75060W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f75061X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f75062Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f75063Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.material.internal.NavigationMenuView f75064a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f75065a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.LinearLayout f75066b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f75067b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f75068c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f75069c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75070d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f75071d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public rf.l.c f75072e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final rf.l.a f75073e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.LayoutInflater f75074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f75075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.res.ColorStateList f75076h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f75078k;
    public android.content.res.ColorStateList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.content.res.ColorStateList f75079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.graphics.drawable.Drawable f75080y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p365rf.l f75081a;

        public a(p365rf.l r1) {
                r0 = this;
                r0.<init>()
                r0.f75081a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r5) {
                r4 = this;
                com.google.android.material.internal.NavigationMenuItemView r5 = (com.google.android.material.internal.NavigationMenuItemView) r5
                rf.l r4 = r4.f75081a
                rf.l$c r0 = r4.f75072e
                r1 = 1
                if (r0 == 0) goto Lb
                r0.f75084f = r1
            Lb:
                androidx.appcompat.view.menu.h r5 = r5.getItemData()
                androidx.appcompat.view.menu.f r0 = r4.f75068c
                r2 = 0
                boolean r0 = r0.q(r5, r4, r2)
                if (r5 == 0) goto L26
                boolean r3 = r5.isCheckable()
                if (r3 == 0) goto L26
                if (r0 == 0) goto L26
                rf.l$c r0 = r4.f75072e
                r0.x(r5)
                goto L27
            L26:
                r1 = r2
            L27:
                rf.l$c r5 = r4.f75072e
                if (r5 == 0) goto L2d
                r5.f75084f = r2
            L2d:
                if (r1 == 0) goto L32
                r4.j(r2)
            L32:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p365rf.l.AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.recyclerview.widget.RecyclerView.f<p365rf.l.AbstractC0820l> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList<rf.l.e> f75082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.appcompat.view.menu.h f75083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f75084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p365rf.l f75085g;

        public c(p365rf.l r1) {
                r0 = this;
                r0.f75085g = r1
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f75082d = r1
                r0.w()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
                r0 = this;
                java.util.ArrayList<rf.l$e> r0 = r0.f75082d
                int r0 = r0.size()
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final long e(int r1) {
                r0 = this;
                long r0 = (long) r1
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int r1) {
                r0 = this;
                java.util.ArrayList<rf.l$e> r0 = r0.f75082d
                java.lang.Object r0 = r0.get(r1)
                rf.l$e r0 = (rf.l.e) r0
                boolean r1 = r0 instanceof rf.l.f
                if (r1 == 0) goto Le
                r0 = 2
                return r0
            Le:
                boolean r1 = r0 instanceof rf.l.d
                if (r1 == 0) goto L14
                r0 = 3
                return r0
            L14:
                boolean r1 = r0 instanceof rf.l.g
                if (r1 == 0) goto L26
                rf.l$g r0 = (rf.l.g) r0
                androidx.appcompat.view.menu.h r0 = r0.f75088a
                boolean r0 = r0.hasSubMenu()
                if (r0 == 0) goto L24
                r0 = 1
                return r0
            L24:
                r0 = 0
                return r0
            L26:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "Unknown item type."
                r0.<init>(r1)
                throw r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(androidx.recyclerview.widget.RecyclerView.D r7, int r8) {
                r6 = this;
                rf.l$l r7 = (p365rf.l.AbstractC0820l) r7
                int r0 = r6.f(r8)
                java.util.ArrayList<rf.l$e> r1 = r6.f75082d
                rf.l r2 = r6.f75085g
                android.view.View r7 = r7.f33215a
                if (r0 == 0) goto L5a
                r3 = 1
                if (r0 == r3) goto L27
                r6 = 2
                if (r0 == r6) goto L15
                return
            L15:
                java.lang.Object r6 = r1.get(r8)
                rf.l$f r6 = (rf.l.f) r6
                int r8 = r2.f75058U
                int r0 = r6.f75086a
                int r1 = r2.f75059V
                int r6 = r6.f75087b
                r7.setPadding(r8, r0, r1, r6)
                return
            L27:
                android.widget.TextView r7 = (android.widget.TextView) r7
                java.lang.Object r0 = r1.get(r8)
                rf.l$g r0 = (rf.l.g) r0
                androidx.appcompat.view.menu.h r0 = r0.f75088a
                java.lang.CharSequence r0 = r0.f29461e
                r7.setText(r0)
                int r0 = r2.f75075g
                r7.setTextAppearance(r0)
                int r0 = r2.f75060W
                int r1 = r7.getPaddingTop()
                int r4 = r2.f75061X
                int r5 = r7.getPaddingBottom()
                r7.setPadding(r0, r1, r4, r5)
                android.content.res.ColorStateList r0 = r2.f75076h
                if (r0 == 0) goto L51
                r7.setTextColor(r0)
            L51:
                rf.m r0 = new rf.m
                r0.<init>(r6, r8, r3)
                p468x2.E.k(r7, r0)
                return
            L5a:
                com.google.android.material.internal.NavigationMenuItemView r7 = (com.google.android.material.internal.NavigationMenuItemView) r7
                android.content.res.ColorStateList r0 = r2.f75079x
                r7.setIconTintList(r0)
                int r0 = r2.f75077j
                r7.setTextAppearance(r0)
                android.content.res.ColorStateList r0 = r2.l
                if (r0 == 0) goto L6d
                r7.setTextColor(r0)
            L6d:
                android.graphics.drawable.Drawable r0 = r2.f75080y
                if (r0 == 0) goto L7a
                android.graphics.drawable.Drawable$ConstantState r0 = r0.getConstantState()
                android.graphics.drawable.Drawable r0 = r0.newDrawable()
                goto L7b
            L7a:
                r0 = 0
            L7b:
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                r7.setBackground(r0)
                android.graphics.drawable.RippleDrawable r0 = r2.f75053H
                if (r0 == 0) goto L8f
                android.graphics.drawable.Drawable$ConstantState r0 = r0.getConstantState()
                android.graphics.drawable.Drawable r0 = r0.newDrawable()
                r7.setForeground(r0)
            L8f:
                java.lang.Object r0 = r1.get(r8)
                rf.l$g r0 = (rf.l.g) r0
                boolean r1 = r0.f75089b
                r7.setNeedsEmptyIcon(r1)
                int r1 = r2.f75054L
                int r3 = r2.f75055M
                r7.setPadding(r1, r3, r1, r3)
                int r1 = r2.f75056Q
                r7.setIconPadding(r1)
                boolean r1 = r2.f75062Y
                if (r1 == 0) goto Laf
                int r1 = r2.f75057T
                r7.setIconSize(r1)
            Laf:
                int r1 = r2.f75065a0
                r7.setMaxLines(r1)
                boolean r1 = r2.f75078k
                r7.f54898d0 = r1
                androidx.appcompat.view.menu.h r0 = r0.f75088a
                r7.c(r0)
                rf.m r0 = new rf.m
                r1 = 0
                r0.<init>(r6, r8, r1)
                p468x2.E.k(r7, r0)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
                r3 = this;
                rf.l r3 = r3.f75085g
                r0 = 0
                if (r5 == 0) goto L36
                r1 = 1
                if (r5 == r1) goto L27
                r1 = 2
                if (r5 == r1) goto L18
                r4 = 3
                if (r5 == r4) goto L10
                r3 = 0
                return r3
            L10:
                rf.l$b r4 = new rf.l$b
                android.widget.LinearLayout r3 = r3.f75066b
                r4.<init>(r3)
                return r4
            L18:
                rf.l$j r5 = new rf.l$j
                android.view.LayoutInflater r3 = r3.f75074f
                r1 = 2131558905(0x7f0d01f9, float:1.874314E38)
                android.view.View r3 = r3.inflate(r1, r4, r0)
                r5.<init>(r3)
                return r5
            L27:
                rf.l$k r5 = new rf.l$k
                android.view.LayoutInflater r3 = r3.f75074f
                r1 = 2131558906(0x7f0d01fa, float:1.8743141E38)
                android.view.View r3 = r3.inflate(r1, r4, r0)
                r5.<init>(r3)
                return r5
            L36:
                rf.l$i r5 = new rf.l$i
                android.view.LayoutInflater r1 = r3.f75074f
                rf.l$a r3 = r3.f75073e0
                r2 = 2131558903(0x7f0d01f7, float:1.8743135E38)
                android.view.View r4 = r1.inflate(r2, r4, r0)
                r5.<init>(r4)
                r4.setOnClickListener(r3)
                return r5
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(androidx.recyclerview.widget.RecyclerView.D r1) {
                r0 = this;
                rf.l$l r1 = (p365rf.l.AbstractC0820l) r1
                boolean r0 = r1 instanceof rf.l.i
                if (r0 == 0) goto L17
                android.view.View r0 = r1.f33215a
                com.google.android.material.internal.NavigationMenuItemView r0 = (com.google.android.material.internal.NavigationMenuItemView) r0
                android.widget.FrameLayout r1 = r0.f54900f0
                if (r1 == 0) goto L11
                r1.removeAllViews()
            L11:
                android.widget.CheckedTextView r0 = r0.f54899e0
                r1 = 0
                r0.setCompoundDrawables(r1, r1, r1, r1)
            L17:
                return
        }

        public final void w() {
                r17 = this;
                r0 = r17
                boolean r1 = r0.f75084f
                if (r1 == 0) goto L7
                return
            L7:
                r1 = 1
                r0.f75084f = r1
                java.util.ArrayList<rf.l$e> r2 = r0.f75082d
                r2.clear()
                rf.l$d r3 = new rf.l$d
                r3.<init>()
                r2.add(r3)
                rf.l r3 = r0.f75085g
                androidx.appcompat.view.menu.f r4 = r3.f75068c
                java.util.ArrayList r4 = r4.l()
                int r4 = r4.size()
                r5 = 0
                r6 = -1
                r7 = r5
                r8 = r7
                r9 = r8
            L28:
                if (r7 >= r4) goto L113
                androidx.appcompat.view.menu.f r10 = r3.f75068c
                java.util.ArrayList r10 = r10.l()
                java.lang.Object r10 = r10.get(r7)
                androidx.appcompat.view.menu.h r10 = (androidx.appcompat.view.menu.h) r10
                boolean r11 = r10.isChecked()
                if (r11 == 0) goto L3f
                r0.x(r10)
            L3f:
                boolean r11 = r10.isCheckable()
                if (r11 == 0) goto L48
                r10.d(r5)
            L48:
                boolean r11 = r10.hasSubMenu()
                if (r11 == 0) goto Lc4
                androidx.appcompat.view.menu.m r11 = r10.f29470o
                boolean r12 = r11.hasVisibleItems()
                if (r12 == 0) goto Lc2
                if (r7 == 0) goto L62
                rf.l$f r12 = new rf.l$f
                int r13 = r3.f75069c0
                r12.<init>(r13, r5)
                r2.add(r12)
            L62:
                rf.l$g r12 = new rf.l$g
                r12.<init>(r10)
                r2.add(r12)
                int r12 = r2.size()
                java.util.ArrayList<androidx.appcompat.view.menu.h> r13 = r11.f29434f
                int r13 = r13.size()
                r14 = r5
                r15 = r14
            L76:
                if (r14 >= r13) goto Lae
                android.view.MenuItem r16 = r11.getItem(r14)
                r1 = r16
                androidx.appcompat.view.menu.h r1 = (androidx.appcompat.view.menu.h) r1
                boolean r16 = r1.isVisible()
                if (r16 == 0) goto La9
                if (r15 != 0) goto L8f
                android.graphics.drawable.Drawable r16 = r1.getIcon()
                if (r16 == 0) goto L8f
                r15 = 1
            L8f:
                boolean r16 = r1.isCheckable()
                if (r16 == 0) goto L98
                r1.d(r5)
            L98:
                boolean r16 = r10.isChecked()
                if (r16 == 0) goto La1
                r0.x(r10)
            La1:
                rf.l$g r5 = new rf.l$g
                r5.<init>(r1)
                r2.add(r5)
            La9:
                int r14 = r14 + 1
                r1 = 1
                r5 = 0
                goto L76
            Lae:
                if (r15 == 0) goto Lc2
                int r1 = r2.size()
            Lb4:
                if (r12 >= r1) goto Lc2
                java.lang.Object r5 = r2.get(r12)
                rf.l$g r5 = (rf.l.g) r5
                r10 = 1
                r5.f75089b = r10
                int r12 = r12 + 1
                goto Lb4
            Lc2:
                r11 = 1
                goto L10d
            Lc4:
                int r1 = r10.f29458b
                if (r1 == r6) goto Le5
                int r9 = r2.size()
                android.graphics.drawable.Drawable r5 = r10.getIcon()
                if (r5 == 0) goto Ld4
                r8 = 1
                goto Ld5
            Ld4:
                r8 = 0
            Ld5:
                if (r7 == 0) goto Le3
                int r9 = r9 + 1
                rf.l$f r5 = new rf.l$f
                int r6 = r3.f75069c0
                r5.<init>(r6, r6)
                r2.add(r5)
            Le3:
                r11 = 1
                goto L102
            Le5:
                if (r8 != 0) goto Le3
                android.graphics.drawable.Drawable r5 = r10.getIcon()
                if (r5 == 0) goto Le3
                int r5 = r2.size()
                r6 = r9
            Lf2:
                if (r6 >= r5) goto L100
                java.lang.Object r8 = r2.get(r6)
                rf.l$g r8 = (rf.l.g) r8
                r11 = 1
                r8.f75089b = r11
                int r6 = r6 + 1
                goto Lf2
            L100:
                r11 = 1
                r8 = r11
            L102:
                rf.l$g r5 = new rf.l$g
                r5.<init>(r10)
                r5.f75089b = r8
                r2.add(r5)
                r6 = r1
            L10d:
                int r7 = r7 + 1
                r1 = r11
                r5 = 0
                goto L28
            L113:
                r1 = r5
                r0.f75084f = r1
                return
        }

        public final void x(androidx.appcompat.view.menu.h r3) {
                r2 = this;
                androidx.appcompat.view.menu.h r0 = r2.f75083e
                if (r0 == r3) goto L19
                boolean r0 = r3.isCheckable()
                if (r0 != 0) goto Lb
                goto L19
            Lb:
                androidx.appcompat.view.menu.h r0 = r2.f75083e
                if (r0 == 0) goto L13
                r1 = 0
                r0.setChecked(r1)
            L13:
                r2.f75083e = r3
                r2 = 1
                r3.setChecked(r2)
            L19:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements rf.l.e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements rf.l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75087b;

        public f(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f75086a = r1
                r0.f75087b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g implements rf.l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.appcompat.view.menu.h f75088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75089b;

        public g(androidx.appcompat.view.menu.h r1) {
                r0 = this;
                r0.<init>()
                r0.f75088a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends androidx.recyclerview.widget.D {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p365rf.l f75090f;

        public h(p365rf.l r1, com.google.android.material.internal.NavigationMenuView r2) {
                r0 = this;
                r0.f75090f = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.D, p468x2.C6757a
        public final void d(android.view.View r6, p488y2.j r7) {
                r5 = this;
                super.d(r6, r7)
                rf.l r5 = r5.f75090f
                rf.l$c r5 = r5.f75072e
                r6 = 0
                r0 = r6
                r1 = r0
            La:
                rf.l r2 = r5.f75085g
                rf.l$c r3 = r2.f75072e
                java.util.ArrayList<rf.l$e> r3 = r3.f75082d
                int r3 = r3.size()
                r4 = 1
                if (r0 >= r3) goto L26
                rf.l$c r2 = r2.f75072e
                int r2 = r2.f(r0)
                if (r2 == 0) goto L21
                if (r2 != r4) goto L23
            L21:
                int r1 = r1 + 1
            L23:
                int r0 = r0 + 1
                goto La
            L26:
                android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r5 = android.view.accessibility.AccessibilityNodeInfo.CollectionInfo.obtain(r1, r4, r6)
                android.view.accessibility.AccessibilityNodeInfo r6 = r7.f84798a
                r6.setCollectionInfo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends p365rf.l.AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends p365rf.l.AbstractC0820l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends p365rf.l.AbstractC0820l {
    }

    /* JADX INFO: renamed from: rf.l$l, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0820l extends androidx.recyclerview.widget.RecyclerView.D {
    }

    public l() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f75075g = r0
            r1.f75077j = r0
            r0 = 1
            r1.f75078k = r0
            r1.f75063Z = r0
            r0 = -1
            r1.f75071d0 = r0
            rf.l$a r0 = new rf.l$a
            r0.<init>(r1)
            r1.f75073e0 = r0
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(androidx.appcompat.view.menu.h r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r10) {
            r9 = this;
            boolean r0 = r10 instanceof android.os.Bundle
            if (r0 == 0) goto L95
            android.os.Bundle r10 = (android.os.Bundle) r10
            java.lang.String r0 = "android:menu:list"
            android.util.SparseArray r0 = r10.getSparseParcelableArray(r0)
            if (r0 == 0) goto L13
            com.google.android.material.internal.NavigationMenuView r1 = r9.f75064a
            r1.restoreHierarchyState(r0)
        L13:
            java.lang.String r0 = "android:menu:adapter"
            android.os.Bundle r0 = r10.getBundle(r0)
            if (r0 == 0) goto L88
            rf.l$c r1 = r9.f75072e
            r1.getClass()
            java.lang.String r2 = "android:menu:checked"
            r3 = 0
            int r2 = r0.getInt(r2, r3)
            java.util.ArrayList<rf.l$e> r4 = r1.f75082d
            if (r2 == 0) goto L53
            r5 = 1
            r1.f75084f = r5
            int r5 = r4.size()
            r6 = r3
        L33:
            if (r6 >= r5) goto L4e
            java.lang.Object r7 = r4.get(r6)
            rf.l$e r7 = (rf.l.e) r7
            boolean r8 = r7 instanceof rf.l.g
            if (r8 == 0) goto L4b
            rf.l$g r7 = (rf.l.g) r7
            androidx.appcompat.view.menu.h r7 = r7.f75088a
            int r8 = r7.f29457a
            if (r8 != r2) goto L4b
            r1.x(r7)
            goto L4e
        L4b:
            int r6 = r6 + 1
            goto L33
        L4e:
            r1.f75084f = r3
            r1.w()
        L53:
            java.lang.String r1 = "android:menu:action_views"
            android.util.SparseArray r0 = r0.getSparseParcelableArray(r1)
            if (r0 == 0) goto L88
            int r1 = r4.size()
        L5f:
            if (r3 >= r1) goto L88
            java.lang.Object r2 = r4.get(r3)
            rf.l$e r2 = (rf.l.e) r2
            boolean r5 = r2 instanceof rf.l.g
            if (r5 != 0) goto L6c
            goto L85
        L6c:
            rf.l$g r2 = (rf.l.g) r2
            androidx.appcompat.view.menu.h r2 = r2.f75088a
            android.view.View r5 = r2.getActionView()
            if (r5 != 0) goto L77
            goto L85
        L77:
            int r2 = r2.f29457a
            java.lang.Object r2 = r0.get(r2)
            rf.o r2 = (p365rf.o) r2
            if (r2 != 0) goto L82
            goto L85
        L82:
            r5.restoreHierarchyState(r2)
        L85:
            int r3 = r3 + 1
            goto L5f
        L88:
            java.lang.String r0 = "android:menu:header"
            android.util.SparseArray r10 = r10.getSparseParcelableArray(r0)
            if (r10 == 0) goto L95
            android.widget.LinearLayout r9 = r9.f75066b
            r9.restoreHierarchyState(r10)
        L95:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
            r0 = this;
            int r0 = r0.f75070d
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r9 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.google.android.material.internal.NavigationMenuView r1 = r9.f75064a
            if (r1 == 0) goto L18
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            com.google.android.material.internal.NavigationMenuView r2 = r9.f75064a
            r2.saveHierarchyState(r1)
            java.lang.String r2 = "android:menu:list"
            r0.putSparseParcelableArray(r2, r1)
        L18:
            rf.l$c r1 = r9.f75072e
            if (r1 == 0) goto L6f
            r1.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            androidx.appcompat.view.menu.h r3 = r1.f75083e
            if (r3 == 0) goto L2f
            java.lang.String r4 = "android:menu:checked"
            int r3 = r3.f29457a
            r2.putInt(r4, r3)
        L2f:
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            java.util.ArrayList<rf.l$e> r1 = r1.f75082d
            int r4 = r1.size()
            r5 = 0
        L3b:
            if (r5 >= r4) goto L65
            java.lang.Object r6 = r1.get(r5)
            rf.l$e r6 = (rf.l.e) r6
            boolean r7 = r6 instanceof rf.l.g
            if (r7 == 0) goto L62
            rf.l$g r6 = (rf.l.g) r6
            androidx.appcompat.view.menu.h r6 = r6.f75088a
            if (r6 == 0) goto L52
            android.view.View r7 = r6.getActionView()
            goto L53
        L52:
            r7 = 0
        L53:
            if (r7 == 0) goto L62
            rf.o r8 = new rf.o
            r8.<init>()
            r7.saveHierarchyState(r8)
            int r6 = r6.f29457a
            r3.put(r6, r8)
        L62:
            int r5 = r5 + 1
            goto L3b
        L65:
            java.lang.String r1 = "android:menu:action_views"
            r2.putSparseParcelableArray(r1, r3)
            java.lang.String r1 = "android:menu:adapter"
            r0.putBundle(r1, r2)
        L6f:
            android.widget.LinearLayout r1 = r9.f75066b
            if (r1 == 0) goto L82
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            android.widget.LinearLayout r9 = r9.f75066b
            r9.saveHierarchyState(r1)
            java.lang.String r9 = "android:menu:header"
            r0.putSparseParcelableArray(r9, r1)
        L82:
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(androidx.appcompat.view.menu.h r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean r1) {
            r0 = this;
            rf.l$c r0 = r0.f75072e
            if (r0 == 0) goto La
            r0.w()
            r0.g()
        La:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(android.content.Context r2, androidx.appcompat.view.menu.f r3) {
            r1 = this;
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r2)
            r1.f75074f = r0
            r1.f75068c = r3
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165448(0x7f070108, float:1.7945113E38)
            int r2 = r2.getDimensionPixelOffset(r3)
            r1.f75069c0 = r2
            return
    }
}
