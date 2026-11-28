package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.recyclerview.widget.RecyclerView.f<W4.h> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.preference.PreferenceGroup f33011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.ArrayList f33012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.ArrayList f33013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f33014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.os.Handler f33015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.preference.c.a f33016i;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.c f33017a;

        public a(androidx.preference.c r1) {
                r0 = this;
                r0.<init>()
                r0.f33017a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                androidx.preference.c r0 = r0.f33017a
                r0.z()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f33020c;

        public b(androidx.preference.Preference r2) {
                r1 = this;
                r1.<init>()
                java.lang.Class r0 = r2.getClass()
                java.lang.String r0 = r0.getName()
                r1.f33020c = r0
                int r0 = r2.f32934g0
                r1.f33018a = r0
                int r2 = r2.f32936h0
                r1.f33019b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof androidx.preference.c.b
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.preference.c$b r4 = (androidx.preference.c.b) r4
                int r0 = r4.f33018a
                int r2 = r3.f33018a
                if (r2 != r0) goto L20
                int r0 = r3.f33019b
                int r2 = r4.f33019b
                if (r0 != r2) goto L20
                java.lang.String r3 = r3.f33020c
                java.lang.String r4 = r4.f33020c
                boolean r3 = android.text.TextUtils.equals(r3, r4)
                if (r3 == 0) goto L20
                r3 = 1
                return r3
            L20:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                r0 = 527(0x20f, float:7.38E-43)
                int r1 = r2.f33018a
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.f33019b
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r2 = r2.f33020c
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                return r2
        }
    }

    public c(androidx.preference.PreferenceGroup r3) {
            r2 = this;
            r2.<init>()
            androidx.preference.c$a r0 = new androidx.preference.c$a
            r0.<init>(r2)
            r2.f33016i = r0
            r2.f33011d = r3
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f33015h = r0
            r3.f32937i0 = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33012e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33013f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33014g = r0
            boolean r0 = r3 instanceof androidx.preference.PreferenceScreen
            if (r0 == 0) goto L3a
            androidx.preference.PreferenceScreen r3 = (androidx.preference.PreferenceScreen) r3
            boolean r3 = r3.f32957v0
            r2.u(r3)
            goto L3e
        L3a:
            r3 = 1
            r2.u(r3)
        L3e:
            r2.z()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            java.util.ArrayList r0 = r0.f33013f
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int r2) {
            r1 = this;
            boolean r0 = r1.f33238b
            if (r0 != 0) goto L7
            r1 = -1
            return r1
        L7:
            androidx.preference.Preference r1 = r1.y(r2)
            long r1 = r1.n()
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r3) {
            r2 = this;
            androidx.preference.Preference r3 = r2.y(r3)
            androidx.preference.c$b r0 = new androidx.preference.c$b
            r0.<init>(r3)
            java.util.ArrayList r2 = r2.f33014g
            int r3 = r2.indexOf(r0)
            r1 = -1
            if (r3 == r1) goto L13
            return r3
        L13:
            int r3 = r2.size()
            r2.add(r0)
            return r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r3, int r4) {
            r2 = this;
            W4.h r3 = (W4.h) r3
            androidx.preference.Preference r2 = r2.y(r4)
            android.view.View r4 = r3.f33215a
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            android.graphics.drawable.Drawable r1 = r3.f24774u
            if (r0 == r1) goto L15
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r4.setBackground(r1)
        L15:
            r4 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r4 = r3.s(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L31
            android.content.res.ColorStateList r0 = r3.f24775v
            if (r0 == 0) goto L31
            android.content.res.ColorStateList r1 = r4.getTextColors()
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            r4.setTextColor(r0)
        L31:
            r2.v(r3)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r5, int r6) {
            r4 = this;
            java.util.ArrayList r4 = r4.f33014g
            java.lang.Object r4 = r4.get(r6)
            androidx.preference.c$b r4 = (androidx.preference.c.b) r4
            android.content.Context r6 = r5.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            android.content.Context r0 = r5.getContext()
            int[] r1 = W4.i.f24778a
            r2 = 0
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r2, r1)
            r1 = 0
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r1)
            if (r2 != 0) goto L2d
            android.content.Context r2 = r5.getContext()
            r3 = 17301602(0x1080062, float:2.497953E-38)
            android.graphics.drawable.Drawable r2 = Bj.a.f(r2, r3)
        L2d:
            r0.recycle()
            int r0 = r4.f33018a
            android.view.View r5 = r6.inflate(r0, r5, r1)
            android.graphics.drawable.Drawable r0 = r5.getBackground()
            if (r0 != 0) goto L41
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r5.setBackground(r2)
        L41:
            r0 = 16908312(0x1020018, float:2.3877296E-38)
            android.view.View r0 = r5.findViewById(r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L59
            int r4 = r4.f33019b
            if (r4 == 0) goto L54
            r6.inflate(r4, r0)
            goto L59
        L54:
            r4 = 8
            r0.setVisibility(r4)
        L59:
            W4.h r4 = new W4.h
            r4.<init>(r5)
            return r4
    }

    public final java.util.ArrayList w(androidx.preference.PreferenceGroup r13) {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = r13.f32951q0
            int r2 = r2.size()
            r3 = 0
            r4 = r3
            r5 = r4
        L13:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 >= r2) goto L76
            androidx.preference.Preference r7 = r13.I(r4)
            boolean r8 = r7.f32919Y
            if (r8 != 0) goto L21
            goto L73
        L21:
            int r8 = r13.f32955u0
            if (r8 == r6) goto L2c
            if (r5 >= r8) goto L28
            goto L2c
        L28:
            r1.add(r7)
            goto L2f
        L2c:
            r0.add(r7)
        L2f:
            boolean r8 = r7 instanceof androidx.preference.PreferenceGroup
            if (r8 != 0) goto L36
            int r5 = r5 + 1
            goto L73
        L36:
            androidx.preference.PreferenceGroup r7 = (androidx.preference.PreferenceGroup) r7
            boolean r8 = r7 instanceof androidx.preference.PreferenceScreen
            if (r8 == 0) goto L3d
            goto L73
        L3d:
            int r8 = r13.f32955u0
            if (r8 == r6) goto L4e
            int r8 = r7.f32955u0
            if (r8 != r6) goto L46
            goto L4e
        L46:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Nesting an expandable group inside of another expandable group is not supported!"
            r12.<init>(r13)
            throw r12
        L4e:
            java.util.ArrayList r7 = r12.w(r7)
            java.util.Iterator r7 = r7.iterator()
        L56:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L73
            java.lang.Object r8 = r7.next()
            androidx.preference.Preference r8 = (androidx.preference.Preference) r8
            int r9 = r13.f32955u0
            if (r9 == r6) goto L6d
            if (r5 >= r9) goto L69
            goto L6d
        L69:
            r1.add(r8)
            goto L70
        L6d:
            r0.add(r8)
        L70:
            int r5 = r5 + 1
            goto L56
        L73:
            int r4 = r4 + 1
            goto L13
        L76:
            int r2 = r13.f32955u0
            if (r2 == r6) goto L142
            if (r5 <= r2) goto L142
            W4.b r2 = new W4.b
            long r4 = r13.f32925c
            android.content.Context r6 = r13.f32921a
            r2.<init>(r6)
            r6 = 2131558954(0x7f0d022a, float:1.8743238E38)
            r2.f32934g0 = r6
            android.content.Context r6 = r2.f32921a
            r7 = 2131231965(0x7f0804dd, float:1.8080026E38)
            android.graphics.drawable.Drawable r8 = Bj.a.f(r6, r7)
            android.graphics.drawable.Drawable r9 = r2.l
            if (r9 == r8) goto L9e
            r2.l = r8
            r2.f32940k = r3
            r2.r()
        L9e:
            r2.f32940k = r7
            r3 = 2132018464(0x7f140520, float:1.9675235E38)
            java.lang.String r3 = r6.getString(r3)
            java.lang.CharSequence r7 = r2.f32935h
            boolean r7 = android.text.TextUtils.equals(r3, r7)
            if (r7 != 0) goto Lb4
            r2.f32935h = r3
            r2.r()
        Lb4:
            int r3 = r2.f32933g
            r7 = 999(0x3e7, float:1.4E-42)
            if (r7 == r3) goto Lca
            r2.f32933g = r7
            androidx.preference.c r3 = r2.f32937i0
            if (r3 == 0) goto Lca
            android.os.Handler r7 = r3.f33015h
            androidx.preference.c$a r3 = r3.f33016i
            r7.removeCallbacks(r3)
            r7.post(r3)
        Lca:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
            r7 = 0
        Ld4:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L118
            java.lang.Object r8 = r1.next()
            androidx.preference.Preference r8 = (androidx.preference.Preference) r8
            java.lang.CharSequence r9 = r8.f32935h
            boolean r10 = r8 instanceof androidx.preference.PreferenceGroup
            if (r10 == 0) goto Lf2
            boolean r11 = android.text.TextUtils.isEmpty(r9)
            if (r11 != 0) goto Lf2
            r11 = r8
            androidx.preference.PreferenceGroup r11 = (androidx.preference.PreferenceGroup) r11
            r3.add(r11)
        Lf2:
            androidx.preference.PreferenceGroup r11 = r8.f32941k0
            boolean r11 = r3.contains(r11)
            if (r11 == 0) goto L102
            if (r10 == 0) goto Ld4
            androidx.preference.PreferenceGroup r8 = (androidx.preference.PreferenceGroup) r8
            r3.add(r8)
            goto Ld4
        L102:
            boolean r8 = android.text.TextUtils.isEmpty(r9)
            if (r8 != 0) goto Ld4
            if (r7 != 0) goto L10c
            r7 = r9
            goto Ld4
        L10c:
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r9}
            r8 = 2132019986(0x7f140b12, float:1.9678322E38)
            java.lang.String r7 = r6.getString(r8, r7)
            goto Ld4
        L118:
            androidx.preference.Preference$f r1 = r2.f32944n0
            if (r1 != 0) goto L13a
            java.lang.CharSequence r1 = r2.f32938j
            boolean r1 = android.text.TextUtils.equals(r1, r7)
            if (r1 != 0) goto L129
            r2.f32938j = r7
            r2.r()
        L129:
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 + r6
            r2.f24746p0 = r4
            androidx.preference.d r1 = new androidx.preference.d
            r1.<init>(r12, r13)
            r2.f32931f = r1
            r0.add(r2)
            return r0
        L13a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Preference already has a SummaryProvider set."
            r12.<init>(r13)
            throw r12
        L142:
            return r0
    }

    public final void x(java.util.ArrayList r6, androidx.preference.PreferenceGroup r7) {
            r5 = this;
            monitor-enter(r7)
            java.util.ArrayList r0 = r7.f32951q0     // Catch: java.lang.Throwable -> L3d
            java.util.Collections.sort(r0)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r0 = r7.f32951q0
            int r0 = r0.size()
            r1 = 0
        Le:
            if (r1 >= r0) goto L3c
            androidx.preference.Preference r2 = r7.I(r1)
            r6.add(r2)
            androidx.preference.c$b r3 = new androidx.preference.c$b
            r3.<init>(r2)
            java.util.ArrayList r4 = r5.f33014g
            boolean r4 = r4.contains(r3)
            if (r4 != 0) goto L29
            java.util.ArrayList r4 = r5.f33014g
            r4.add(r3)
        L29:
            boolean r3 = r2 instanceof androidx.preference.PreferenceGroup
            if (r3 == 0) goto L37
            r3 = r2
            androidx.preference.PreferenceGroup r3 = (androidx.preference.PreferenceGroup) r3
            boolean r4 = r3 instanceof androidx.preference.PreferenceScreen
            if (r4 != 0) goto L37
            r5.x(r6, r3)
        L37:
            r2.f32937i0 = r5
            int r1 = r1 + 1
            goto Le
        L3c:
            return
        L3d:
            r5 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3d
            throw r5
    }

    public final androidx.preference.Preference y(int r2) {
            r1 = this;
            if (r2 < 0) goto L14
            java.util.ArrayList r0 = r1.f33013f
            int r0 = r0.size()
            if (r2 < r0) goto Lb
            goto L14
        Lb:
            java.util.ArrayList r1 = r1.f33013f
            java.lang.Object r1 = r1.get(r2)
            androidx.preference.Preference r1 = (androidx.preference.Preference) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final void z() {
            r3 = this;
            java.util.ArrayList r0 = r3.f33012e
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            androidx.preference.Preference r1 = (androidx.preference.Preference) r1
            r2 = 0
            r1.f32937i0 = r2
            goto L6
        L16:
            java.util.ArrayList r0 = r3.f33012e
            int r0 = r0.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r3.f33012e = r1
            androidx.preference.PreferenceGroup r0 = r3.f33011d
            r3.x(r1, r0)
            java.util.ArrayList r0 = r3.w(r0)
            r3.f33013f = r0
            r3.g()
            java.util.ArrayList r3 = r3.f33012e
            java.util.Iterator r3 = r3.iterator()
        L37:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.next()
            androidx.preference.Preference r0 = (androidx.preference.Preference) r0
            r0.getClass()
            goto L37
        L47:
            return
    }
}
