package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.appcompat.view.menu.j, android.widget.AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f29414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.LayoutInflater f29415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.f f29416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.view.menu.ExpandedMenuView f29417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.view.menu.j.a f29418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.appcompat.view.menu.d.a f29419f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.widget.BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.d f29421b;

        public a(androidx.appcompat.view.menu.d r1) {
                r0 = this;
                r0.f29421b = r1
                r0.<init>()
                r1 = -1
                r0.f29420a = r1
                r0.b()
                return
        }

        public final void b() {
                r5 = this;
                androidx.appcompat.view.menu.d r0 = r5.f29421b
                androidx.appcompat.view.menu.f r0 = r0.f29416c
                androidx.appcompat.view.menu.h r1 = r0.f29449v
                if (r1 == 0) goto L22
                r0.i()
                java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29438j
                int r2 = r0.size()
                r3 = 0
            L12:
                if (r3 >= r2) goto L22
                java.lang.Object r4 = r0.get(r3)
                androidx.appcompat.view.menu.h r4 = (androidx.appcompat.view.menu.h) r4
                if (r4 != r1) goto L1f
                r5.f29420a = r3
                return
            L1f:
                int r3 = r3 + 1
                goto L12
            L22:
                r0 = -1
                r5.f29420a = r0
                return
        }

        public final androidx.appcompat.view.menu.h c(int r3) {
                r2 = this;
                androidx.appcompat.view.menu.d r0 = r2.f29421b
                androidx.appcompat.view.menu.f r1 = r0.f29416c
                r1.i()
                java.util.ArrayList<androidx.appcompat.view.menu.h> r1 = r1.f29438j
                r0.getClass()
                int r2 = r2.f29420a
                if (r2 < 0) goto L14
                if (r3 < r2) goto L14
                int r3 = r3 + 1
            L14:
                java.lang.Object r2 = r1.get(r3)
                androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
                return r2
        }

        @Override // android.widget.Adapter
        public final int getCount() {
                r2 = this;
                androidx.appcompat.view.menu.d r0 = r2.f29421b
                androidx.appcompat.view.menu.f r1 = r0.f29416c
                r1.i()
                java.util.ArrayList<androidx.appcompat.view.menu.h> r1 = r1.f29438j
                int r1 = r1.size()
                r0.getClass()
                int r2 = r2.f29420a
                if (r2 >= 0) goto L15
                return r1
            L15:
                int r1 = r1 + (-1)
                return r1
        }

        @Override // android.widget.Adapter
        public final /* bridge */ /* synthetic */ java.lang.Object getItem(int r1) {
                r0 = this;
                androidx.appcompat.view.menu.h r0 = r0.c(r1)
                return r0
        }

        @Override // android.widget.Adapter
        public final long getItemId(int r1) {
                r0 = this;
                long r0 = (long) r1
                return r0
        }

        @Override // android.widget.Adapter
        public final android.view.View getView(int r3, android.view.View r4, android.view.ViewGroup r5) {
                r2 = this;
                if (r4 != 0) goto Le
                androidx.appcompat.view.menu.d r4 = r2.f29421b
                android.view.LayoutInflater r4 = r4.f29415b
                r0 = 2131558416(0x7f0d0010, float:1.8742147E38)
                r1 = 0
                android.view.View r4 = r4.inflate(r0, r5, r1)
            Le:
                r5 = r4
                androidx.appcompat.view.menu.k$a r5 = (androidx.appcompat.view.menu.k.a) r5
                androidx.appcompat.view.menu.h r2 = r2.c(r3)
                r5.c(r2)
                return r4
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
                r0 = this;
                r0.b()
                super.notifyDataSetChanged()
                return
        }
    }

    public d(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f29414a = r1
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r0.f29415b = r1
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(androidx.appcompat.view.menu.f r1, boolean r2) {
            r0 = this;
            androidx.appcompat.view.menu.j$a r0 = r0.f29418e
            if (r0 == 0) goto L7
            r0.c(r1, r2)
        L7:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(androidx.appcompat.view.menu.j.a r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(androidx.appcompat.view.menu.h r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(android.os.Parcelable r2) {
            r1 = this;
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "android:menu:list"
            android.util.SparseArray r2 = r2.getSparseParcelableArray(r0)
            if (r2 == 0) goto Lf
            androidx.appcompat.view.menu.ExpandedMenuView r1 = r1.f29417d
            r1.restoreHierarchyState(r2)
        Lf:
            return
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(androidx.appcompat.view.menu.m r6) {
            r5 = this;
            boolean r0 = r6.hasVisibleItems()
            if (r0 != 0) goto L8
            r5 = 0
            return r5
        L8:
            androidx.appcompat.view.menu.g r0 = new androidx.appcompat.view.menu.g
            r0.<init>()
            r0.f29451a = r6
            androidx.appcompat.app.d$a r1 = new androidx.appcompat.app.d$a
            android.content.Context r2 = r6.f29429a
            r1.<init>(r2)
            androidx.appcompat.view.menu.d r3 = new androidx.appcompat.view.menu.d
            android.content.Context r4 = r1.getContext()
            r3.<init>(r4)
            r0.f29453c = r3
            r3.f29418e = r0
            r6.b(r3, r2)
            androidx.appcompat.view.menu.d r2 = r0.f29453c
            androidx.appcompat.view.menu.d$a r3 = r2.f29419f
            if (r3 != 0) goto L33
            androidx.appcompat.view.menu.d$a r3 = new androidx.appcompat.view.menu.d$a
            r3.<init>(r2)
            r2.f29419f = r3
        L33:
            androidx.appcompat.view.menu.d$a r2 = r2.f29419f
            androidx.appcompat.app.AlertController$b r3 = r1.f29340a
            r3.f29323m = r2
            r3.f29324n = r0
            android.view.View r2 = r6.f29442o
            if (r2 == 0) goto L42
            r3.f29316e = r2
            goto L4b
        L42:
            android.graphics.drawable.Drawable r2 = r6.f29441n
            r3.f29314c = r2
            java.lang.CharSequence r2 = r6.f29440m
            r1.setTitle(r2)
        L4b:
            r3.f29322k = r0
            androidx.appcompat.app.d r1 = r1.create()
            r0.f29452b = r1
            r1.setOnDismissListener(r0)
            androidx.appcompat.app.d r1 = r0.f29452b
            android.view.Window r1 = r1.getWindow()
            android.view.WindowManager$LayoutParams r1 = r1.getAttributes()
            r2 = 1003(0x3eb, float:1.406E-42)
            r1.type = r2
            int r2 = r1.flags
            r3 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 | r3
            r1.flags = r2
            androidx.appcompat.app.d r0 = r0.f29452b
            r0.show()
            androidx.appcompat.view.menu.j$a r5 = r5.f29418e
            if (r5 == 0) goto L77
            r5.d(r6)
        L77:
            r5 = 1
            return r5
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.appcompat.view.menu.j
    public final android.os.Parcelable h() {
            r2 = this;
            androidx.appcompat.view.menu.ExpandedMenuView r0 = r2.f29417d
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            androidx.appcompat.view.menu.ExpandedMenuView r2 = r2.f29417d
            if (r2 == 0) goto L17
            r2.saveHierarchyState(r1)
        L17:
            java.lang.String r2 = "android:menu:list"
            r0.putSparseParcelableArray(r2, r1)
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
            androidx.appcompat.view.menu.d$a r0 = r0.f29419f
            if (r0 == 0) goto L7
            r0.notifyDataSetChanged()
        L7:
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
            android.content.Context r0 = r1.f29414a
            if (r0 == 0) goto L10
            r1.f29414a = r2
            android.view.LayoutInflater r0 = r1.f29415b
            if (r0 != 0) goto L10
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            r1.f29415b = r2
        L10:
            r1.f29416c = r3
            androidx.appcompat.view.menu.d$a r1 = r1.f29419f
            if (r1 == 0) goto L19
            r1.notifyDataSetChanged()
        L19:
            return
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
            r0 = this;
            androidx.appcompat.view.menu.f r1 = r0.f29416c
            androidx.appcompat.view.menu.d$a r2 = r0.f29419f
            androidx.appcompat.view.menu.h r2 = r2.c(r3)
            r3 = 0
            r1.q(r2, r0, r3)
            return
    }
}
