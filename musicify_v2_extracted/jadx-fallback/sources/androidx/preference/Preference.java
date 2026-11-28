package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Preference implements java.lang.Comparable<androidx.preference.Preference> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f32910H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.os.Bundle f32911L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f32912M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f32913Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f32914T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.lang.String f32915U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final java.lang.Object f32916V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f32917W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f32918X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final boolean f32919Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final boolean f32920Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f32921a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f32922a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W4.f f32923b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f32924b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32925c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f32926c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32927d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f32928d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.settings.fragment.BasePreferenceFragment f32929e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f32930e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.preference.Preference.d f32931f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f32932f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32933g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f32934g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.CharSequence f32935h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int f32936h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public androidx.preference.c f32937i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f32938j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public java.util.ArrayList f32939j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32940k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public androidx.preference.PreferenceGroup f32941k0;
    public android.graphics.drawable.Drawable l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f32942l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public androidx.preference.Preference.e f32943m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public androidx.preference.Preference.f f32944n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final androidx.preference.Preference.a f32945o0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f32946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.content.Intent f32947y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.Preference f32948a;

        public a(androidx.preference.Preference r1) {
                r0 = this;
                r0.<init>()
                r0.f32948a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                androidx.preference.Preference r0 = r0.f32948a
                r0.C(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.view.AbsSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.Preference.b> CREATOR = null;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<androidx.preference.Preference.b> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.Preference.b createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.Preference$b r0 = new androidx.preference.Preference$b
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.Preference.b[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.Preference$b[] r0 = new androidx.preference.Preference.b[r1]
                    return r0
            }
        }

        static {
                androidx.preference.Preference$b$a r0 = new androidx.preference.Preference$b$a
                r0.<init>()
                androidx.preference.Preference.b.CREATOR = r0
                return
        }

        public b(android.os.Parcel r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void E(androidx.preference.Preference r1, java.io.Serializable r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a(androidx.preference.Preference r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e implements android.view.View.OnCreateContextMenuListener, android.view.MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.preference.Preference f32949a;

        public e(androidx.preference.Preference r1) {
                r0 = this;
                r0.<init>()
                r0.f32949a = r1
                return
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(android.view.ContextMenu r1, android.view.View r2, android.view.ContextMenu.ContextMenuInfo r3) {
                r0 = this;
                androidx.preference.Preference r2 = r0.f32949a
                java.lang.CharSequence r3 = r2.p()
                boolean r2 = r2.f32930e0
                if (r2 == 0) goto L1f
                boolean r2 = android.text.TextUtils.isEmpty(r3)
                if (r2 == 0) goto L11
                goto L1f
            L11:
                r1.setHeaderTitle(r3)
                r2 = 2132018076(0x7f14039c, float:1.9674448E38)
                r3 = 0
                android.view.MenuItem r1 = r1.add(r3, r3, r3, r2)
                r1.setOnMenuItemClickListener(r0)
            L1f:
                return
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(android.view.MenuItem r3) {
                r2 = this;
                androidx.preference.Preference r2 = r2.f32949a
                android.content.Context r3 = r2.f32921a
                java.lang.String r0 = "clipboard"
                java.lang.Object r3 = r3.getSystemService(r0)
                android.content.ClipboardManager r3 = (android.content.ClipboardManager) r3
                java.lang.CharSequence r0 = r2.p()
                java.lang.String r1 = "Preference"
                android.content.ClipData r1 = android.content.ClipData.newPlainText(r1, r0)
                r3.setPrimaryClip(r1)
                android.content.Context r2 = r2.f32921a
                r3 = 2132019223(0x7f140817, float:1.9676775E38)
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r3 = r2.getString(r3, r0)
                r0 = 0
                android.widget.Toast r2 = android.widget.Toast.makeText(r2, r3, r0)
                r2.show()
                r2 = 1
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f<T extends androidx.preference.Preference> {
        java.lang.CharSequence a(T r1);
    }

    public Preference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public Preference(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 2130969732(0x7f040484, float:1.7548154E38)
            r1 = 16842894(0x101008e, float:2.3693956E-38)
            int r0 = p253m2.i.a(r3, r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    public Preference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public Preference(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8) {
            r4 = this;
            r4.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r4.f32933g = r0
            r1 = 1
            r4.f32912M = r1
            r4.f32913Q = r1
            r4.f32914T = r1
            r4.f32917W = r1
            r4.f32918X = r1
            r4.f32919Y = r1
            r4.f32920Z = r1
            r4.f32922a0 = r1
            r4.f32926c0 = r1
            r4.f32932f0 = r1
            r2 = 2131559607(0x7f0d04b7, float:1.8744563E38)
            r4.f32934g0 = r2
            androidx.preference.Preference$a r3 = new androidx.preference.Preference$a
            r3.<init>(r4)
            r4.f32945o0 = r3
            r4.f32921a = r5
            int[] r3 = W4.i.f24784g
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r3, r7, r8)
            r6 = 0
            int r7 = r5.getResourceId(r6, r6)
            r8 = 23
            int r7 = r5.getResourceId(r8, r7)
            r4.f32940k = r7
            r7 = 26
            java.lang.String r7 = r5.getString(r7)
            if (r7 != 0) goto L4b
            r7 = 6
            java.lang.String r7 = r5.getString(r7)
        L4b:
            r4.f32946x = r7
            r7 = 34
            java.lang.CharSequence r7 = r5.getText(r7)
            if (r7 != 0) goto L5a
            r7 = 4
            java.lang.CharSequence r7 = r5.getText(r7)
        L5a:
            r4.f32935h = r7
            r7 = 33
            java.lang.CharSequence r7 = r5.getText(r7)
            if (r7 != 0) goto L69
            r7 = 7
            java.lang.CharSequence r7 = r5.getText(r7)
        L69:
            r4.f32938j = r7
            r7 = 8
            int r7 = r5.getInt(r7, r0)
            r8 = 28
            int r7 = r5.getInt(r8, r7)
            r4.f32933g = r7
            r7 = 22
            java.lang.String r7 = r5.getString(r7)
            if (r7 != 0) goto L87
            r7 = 13
            java.lang.String r7 = r5.getString(r7)
        L87:
            r4.f32910H = r7
            r7 = 3
            int r7 = r5.getResourceId(r7, r2)
            r8 = 27
            int r7 = r5.getResourceId(r8, r7)
            r4.f32934g0 = r7
            r7 = 9
            int r7 = r5.getResourceId(r7, r6)
            r8 = 35
            int r7 = r5.getResourceId(r8, r7)
            r4.f32936h0 = r7
            r7 = 2
            boolean r7 = r5.getBoolean(r7, r1)
            r8 = 21
            boolean r7 = r5.getBoolean(r8, r7)
            r4.f32912M = r7
            r7 = 5
            boolean r7 = r5.getBoolean(r7, r1)
            r8 = 30
            boolean r7 = r5.getBoolean(r8, r7)
            r4.f32913Q = r7
            boolean r8 = r5.getBoolean(r1, r1)
            r0 = 29
            boolean r8 = r5.getBoolean(r0, r8)
            r4.f32914T = r8
            r8 = 19
            java.lang.String r8 = r5.getString(r8)
            if (r8 != 0) goto Ld8
            r8 = 10
            java.lang.String r8 = r5.getString(r8)
        Ld8:
            r4.f32915U = r8
            r8 = 16
            boolean r0 = r5.getBoolean(r8, r7)
            boolean r8 = r5.getBoolean(r8, r0)
            r4.f32920Z = r8
            r8 = 17
            boolean r7 = r5.getBoolean(r8, r7)
            boolean r7 = r5.getBoolean(r8, r7)
            r4.f32922a0 = r7
            r7 = 18
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto L101
            java.lang.Object r7 = r4.y(r5, r7)
            r4.f32916V = r7
            goto L10f
        L101:
            r7 = 11
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto L10f
            java.lang.Object r7 = r4.y(r5, r7)
            r4.f32916V = r7
        L10f:
            r7 = 12
            boolean r7 = r5.getBoolean(r7, r1)
            r8 = 31
            boolean r7 = r5.getBoolean(r8, r7)
            r4.f32932f0 = r7
            r7 = 32
            boolean r8 = r5.hasValue(r7)
            r4.f32924b0 = r8
            if (r8 == 0) goto L133
            r8 = 14
            boolean r8 = r5.getBoolean(r8, r1)
            boolean r7 = r5.getBoolean(r7, r8)
            r4.f32926c0 = r7
        L133:
            r7 = 15
            boolean r7 = r5.getBoolean(r7, r6)
            r8 = 24
            boolean r7 = r5.getBoolean(r8, r7)
            r4.f32928d0 = r7
            r7 = 25
            boolean r8 = r5.getBoolean(r7, r1)
            boolean r7 = r5.getBoolean(r7, r8)
            r4.f32919Y = r7
            r7 = 20
            boolean r6 = r5.getBoolean(r7, r6)
            boolean r6 = r5.getBoolean(r7, r6)
            r4.f32930e0 = r6
            r5.recycle()
            return
    }

    public static void E(android.view.View r2, boolean r3) {
            r2.setEnabled(r3)
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L1b
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r0 = r2.getChildCount()
            int r0 = r0 + (-1)
        Lf:
            if (r0 < 0) goto L1b
            android.view.View r1 = r2.getChildAt(r0)
            E(r1, r3)
            int r0 = r0 + (-1)
            goto Lf
        L1b:
            return
    }

    public android.os.Parcelable A() {
            r1 = this;
            r0 = 1
            r1.f32942l0 = r0
            android.view.AbsSavedState r1 = android.view.AbsSavedState.EMPTY_STATE
            return r1
    }

    public void B(java.lang.Object r1) {
            r0 = this;
            return
    }

    public void C(android.view.View r7) {
            r6 = this;
            boolean r7 = r6.q()
            if (r7 == 0) goto Lb8
            boolean r7 = r6.f32913Q
            if (r7 != 0) goto Lc
            goto Lb8
        Lc:
            r6.w()
            androidx.preference.Preference$d r7 = r6.f32931f
            if (r7 == 0) goto L1b
            boolean r7 = r7.a(r6)
            if (r7 == 0) goto L1b
            goto Lb8
        L1b:
            W4.f r7 = r6.f32923b
            if (r7 == 0) goto Laf
            androidx.preference.b r7 = r7.f24767h
            if (r7 == 0) goto Laf
            java.lang.String r0 = r6.f32910H
            r1 = 0
            if (r0 == 0) goto Lac
            r3 = r7
            r2 = r1
        L2a:
            if (r2 != 0) goto L3e
            if (r3 == 0) goto L3e
            boolean r4 = r3 instanceof androidx.preference.b.e
            if (r4 == 0) goto L39
            r2 = r3
            androidx.preference.b$e r2 = (androidx.preference.b.e) r2
            boolean r2 = r2.a()
        L39:
            androidx.fragment.app.o r3 = r3.getParentFragment()
            goto L2a
        L3e:
            if (r2 != 0) goto L52
            android.content.Context r3 = r7.getContext()
            boolean r3 = r3 instanceof androidx.preference.b.e
            if (r3 == 0) goto L52
            android.content.Context r2 = r7.getContext()
            androidx.preference.b$e r2 = (androidx.preference.b.e) r2
            boolean r2 = r2.a()
        L52:
            if (r2 != 0) goto L66
            androidx.fragment.app.t r3 = r7.getActivity()
            boolean r3 = r3 instanceof androidx.preference.b.e
            if (r3 == 0) goto L66
            androidx.fragment.app.t r2 = r7.getActivity()
            androidx.preference.b$e r2 = (androidx.preference.b.e) r2
            boolean r2 = r2.a()
        L66:
            if (r2 != 0) goto Lab
            androidx.fragment.app.G r2 = r7.getParentFragmentManager()
            android.os.Bundle r3 = r6.f32911L
            if (r3 != 0) goto L77
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r6.f32911L = r3
        L77:
            android.os.Bundle r3 = r6.f32911L
            androidx.fragment.app.x r4 = r2.K()
            androidx.fragment.app.t r5 = r7.requireActivity()
            r5.getClassLoader()
            androidx.fragment.app.o r0 = r4.a(r0)
            r0.setArguments(r3)
            r0.setTargetFragment(r7, r1)
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r2)
            android.view.View r7 = r7.requireView()
            android.view.ViewParent r7 = r7.getParent()
            android.view.View r7 = (android.view.View) r7
            int r7 = r7.getId()
            r2 = 0
            r3.e(r7, r0, r2)
            r3.c(r2)
            r3.h(r1)
        Lab:
            r1 = 1
        Lac:
            if (r1 == 0) goto Laf
            goto Lb8
        Laf:
            android.content.Intent r7 = r6.f32947y
            if (r7 == 0) goto Lb8
            android.content.Context r6 = r6.f32921a
            r6.startActivity(r7)
        Lb8:
            return
    }

    public final void D(java.lang.String r3) {
            r2 = this;
            boolean r0 = r2.G()
            if (r0 != 0) goto L7
            return
        L7:
            r0 = 0
            java.lang.String r0 = r2.o(r0)
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L13
            goto L27
        L13:
            W4.f r0 = r2.f32923b
            android.content.SharedPreferences$Editor r0 = r0.b()
            java.lang.String r1 = r2.f32946x
            r0.putString(r1, r3)
            W4.f r2 = r2.f32923b
            boolean r2 = r2.f24764e
            if (r2 != 0) goto L27
            r0.apply()
        L27:
            return
    }

    public boolean F() {
            r0 = this;
            boolean r0 = r0.q()
            r0 = r0 ^ 1
            return r0
    }

    public final boolean G() {
            r1 = this;
            W4.f r0 = r1.f32923b
            if (r0 == 0) goto L12
            boolean r0 = r1.f32914T
            if (r0 == 0) goto L12
            java.lang.String r1 = r1.f32946x
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean a(java.io.Serializable r2) {
            r1 = this;
            com.apple.android.music.settings.fragment.BasePreferenceFragment r0 = r1.f32929e
            if (r0 == 0) goto L9
            r0.E(r1, r2)
            r1 = 0
            return r1
        L9:
            r1 = 1
            return r1
    }

    @Override // java.lang.Comparable
    public final int compareTo(androidx.preference.Preference r3) {
            r2 = this;
            androidx.preference.Preference r3 = (androidx.preference.Preference) r3
            int r0 = r2.f32933g
            int r1 = r3.f32933g
            if (r0 == r1) goto La
            int r0 = r0 - r1
            return r0
        La:
            java.lang.CharSequence r2 = r2.f32935h
            java.lang.CharSequence r0 = r3.f32935h
            if (r2 != r0) goto L12
            r2 = 0
            return r2
        L12:
            if (r2 != 0) goto L16
            r2 = 1
            return r2
        L16:
            if (r0 != 0) goto L1a
            r2 = -1
            return r2
        L1a:
            java.lang.String r2 = r2.toString()
            java.lang.CharSequence r3 = r3.f32935h
            java.lang.String r3 = r3.toString()
            int r2 = r2.compareToIgnoreCase(r3)
            return r2
    }

    public void e(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = r1.f32946x
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L23
            java.lang.String r0 = r1.f32946x
            android.os.Parcelable r2 = r2.getParcelable(r0)
            if (r2 == 0) goto L23
            r0 = 0
            r1.f32942l0 = r0
            r1.z(r2)
            boolean r1 = r1.f32942l0
            if (r1 == 0) goto L1b
            goto L23
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Derived class did not call super.onRestoreInstanceState()"
            r1.<init>(r2)
            throw r1
        L23:
            return
    }

    public void g(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = r2.f32946x
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L23
            r0 = 0
            r2.f32942l0 = r0
            android.os.Parcelable r0 = r2.A()
            boolean r1 = r2.f32942l0
            if (r1 == 0) goto L1b
            if (r0 == 0) goto L23
            java.lang.String r2 = r2.f32946x
            r3.putParcelable(r2, r0)
            return
        L1b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Derived class did not call super.onSaveInstanceState()"
            r2.<init>(r3)
            throw r2
        L23:
            return
    }

    public long n() {
            r2 = this;
            long r0 = r2.f32925c
            return r0
    }

    public final java.lang.String o(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.G()
            if (r0 != 0) goto L7
            return r2
        L7:
            W4.f r0 = r1.f32923b
            android.content.SharedPreferences r0 = r0.c()
            java.lang.String r1 = r1.f32946x
            java.lang.String r1 = r0.getString(r1, r2)
            return r1
    }

    public java.lang.CharSequence p() {
            r1 = this;
            androidx.preference.Preference$f r0 = r1.f32944n0
            if (r0 == 0) goto L9
            java.lang.CharSequence r1 = r0.a(r1)
            return r1
        L9:
            java.lang.CharSequence r1 = r1.f32938j
            return r1
    }

    public boolean q() {
            r1 = this;
            boolean r0 = r1.f32912M
            if (r0 == 0) goto Le
            boolean r0 = r1.f32917W
            if (r0 == 0) goto Le
            boolean r1 = r1.f32918X
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public void r() {
            r3 = this;
            androidx.preference.c r0 = r3.f32937i0
            if (r0 == 0) goto L13
            java.util.ArrayList r1 = r0.f33013f
            int r1 = r1.indexOf(r3)
            r2 = -1
            if (r1 == r2) goto L13
            androidx.recyclerview.widget.RecyclerView$g r0 = r0.f33237a
            r2 = 1
            r0.d(r1, r2, r3)
        L13:
            return
    }

    public void s(boolean r5) {
            r4 = this;
            java.util.ArrayList r4 = r4.f32939j0
            if (r4 != 0) goto L5
            goto L27
        L5:
            int r0 = r4.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L27
            java.lang.Object r2 = r4.get(r1)
            androidx.preference.Preference r2 = (androidx.preference.Preference) r2
            boolean r3 = r2.f32917W
            if (r3 != r5) goto L24
            r3 = r5 ^ 1
            r2.f32917W = r3
            boolean r3 = r2.F()
            r2.s(r3)
            r2.r()
        L24:
            int r1 = r1 + 1
            goto La
        L27:
            return
    }

    public void t() {
            r4 = this;
            java.lang.String r0 = r4.f32915U
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L9
            goto L40
        L9:
            W4.f r1 = r4.f32923b
            r2 = 0
            if (r1 != 0) goto Lf
            goto L18
        Lf:
            androidx.preference.PreferenceScreen r1 = r1.f24766g
            if (r1 != 0) goto L14
            goto L18
        L14:
            androidx.preference.Preference r2 = r1.H(r0)
        L18:
            if (r2 == 0) goto L41
            java.util.ArrayList r0 = r2.f32939j0
            if (r0 != 0) goto L25
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f32939j0 = r0
        L25:
            java.util.ArrayList r0 = r2.f32939j0
            r0.add(r4)
            boolean r0 = r2.F()
            boolean r1 = r4.f32917W
            if (r1 != r0) goto L40
            r0 = r0 ^ 1
            r4.f32917W = r0
            boolean r0 = r4.F()
            r4.s(r0)
            r4.r()
        L40:
            return
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Dependency \""
            java.lang.String r3 = "\" not found for preference \""
            java.lang.StringBuilder r0 = H.C1151a.h(r2, r0, r3)
            java.lang.String r2 = r4.f32946x
            r0.append(r2)
            java.lang.String r2 = "\" (title: \""
            r0.append(r2)
            java.lang.CharSequence r4 = r4.f32935h
            r0.append(r4)
            java.lang.String r4 = "\""
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r1.<init>(r4)
            throw r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.CharSequence r1 = r4.f32935h
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            r3 = 32
            if (r2 != 0) goto L15
            r0.append(r1)
            r0.append(r3)
        L15:
            java.lang.CharSequence r4 = r4.p()
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L25
            r0.append(r4)
            r0.append(r3)
        L25:
            int r4 = r0.length()
            if (r4 <= 0) goto L34
            int r4 = r0.length()
            int r4 = r4 + (-1)
            r0.setLength(r4)
        L34:
            java.lang.String r4 = r0.toString()
            return r4
    }

    public final void u(W4.f r5) {
            r4 = this;
            r4.f32923b = r5
            boolean r0 = r4.f32927d
            if (r0 != 0) goto L15
            monitor-enter(r5)
            long r0 = r5.f24761b     // Catch: java.lang.Throwable -> L12
            r2 = 1
            long r2 = r2 + r0
            r5.f24761b = r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            r4.f32925c = r0
            goto L15
        L12:
            r4 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r4
        L15:
            boolean r5 = r4.G()
            if (r5 == 0) goto L33
            W4.f r5 = r4.f32923b
            r0 = 0
            if (r5 == 0) goto L25
            android.content.SharedPreferences r5 = r5.c()
            goto L26
        L25:
            r5 = r0
        L26:
            java.lang.String r1 = r4.f32946x
            boolean r5 = r5.contains(r1)
            if (r5 != 0) goto L2f
            goto L33
        L2f:
            r4.B(r0)
            return
        L33:
            java.lang.Object r5 = r4.f32916V
            if (r5 == 0) goto L3a
            r4.B(r5)
        L3a:
            return
    }

    public void v(W4.h r11) {
            r10 = this;
            androidx.preference.Preference$a r0 = r10.f32945o0
            android.view.View r1 = r11.f33215a
            r1.setOnClickListener(r0)
            r0 = 0
            r1.setId(r0)
            r2 = 16908304(0x1020010, float:2.3877274E-38)
            android.view.View r2 = r11.s(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 8
            r4 = 0
            if (r2 == 0) goto L35
            java.lang.CharSequence r5 = r10.p()
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L32
            r2.setText(r5)
            r2.setVisibility(r0)
            int r2 = r2.getCurrentTextColor()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L36
        L32:
            r2.setVisibility(r3)
        L35:
            r2 = r4
        L36:
            r5 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r5 = r11.s(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r6 = r10.f32913Q
            if (r5 == 0) goto L6f
            java.lang.CharSequence r7 = r10.f32935h
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L6c
            r5.setText(r7)
            r5.setVisibility(r0)
            boolean r7 = r10.f32924b0
            if (r7 == 0) goto L5a
            boolean r7 = r10.f32926c0
            r5.setSingleLine(r7)
        L5a:
            if (r6 != 0) goto L6f
            boolean r7 = r10.q()
            if (r7 == 0) goto L6f
            if (r2 == 0) goto L6f
            int r2 = r2.intValue()
            r5.setTextColor(r2)
            goto L6f
        L6c:
            r5.setVisibility(r3)
        L6f:
            r2 = 16908294(0x1020006, float:2.3877246E-38)
            android.view.View r2 = r11.s(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            boolean r5 = r10.f32928d0
            r7 = 4
            if (r2 == 0) goto La8
            int r8 = r10.f32940k
            if (r8 != 0) goto L85
            android.graphics.drawable.Drawable r9 = r10.l
            if (r9 == 0) goto L98
        L85:
            android.graphics.drawable.Drawable r9 = r10.l
            if (r9 != 0) goto L91
            android.content.Context r9 = r10.f32921a
            android.graphics.drawable.Drawable r8 = Bj.a.f(r9, r8)
            r10.l = r8
        L91:
            android.graphics.drawable.Drawable r8 = r10.l
            if (r8 == 0) goto L98
            r2.setImageDrawable(r8)
        L98:
            android.graphics.drawable.Drawable r8 = r10.l
            if (r8 == 0) goto La0
            r2.setVisibility(r0)
            goto La8
        La0:
            if (r5 == 0) goto La4
            r8 = r7
            goto La5
        La4:
            r8 = r3
        La5:
            r2.setVisibility(r8)
        La8:
            r2 = 2131363443(0x7f0a0673, float:1.8346695E38)
            android.view.View r2 = r11.s(r2)
            if (r2 != 0) goto Lb8
            r2 = 16908350(0x102003e, float:2.3877403E-38)
            android.view.View r2 = r11.s(r2)
        Lb8:
            if (r2 == 0) goto Lc8
            android.graphics.drawable.Drawable r8 = r10.l
            if (r8 == 0) goto Lc2
            r2.setVisibility(r0)
            goto Lc8
        Lc2:
            if (r5 == 0) goto Lc5
            r3 = r7
        Lc5:
            r2.setVisibility(r3)
        Lc8:
            boolean r0 = r10.f32932f0
            if (r0 == 0) goto Ld4
            boolean r0 = r10.q()
            E(r1, r0)
            goto Ld8
        Ld4:
            r0 = 1
            E(r1, r0)
        Ld8:
            r1.setFocusable(r6)
            r1.setClickable(r6)
            boolean r0 = r10.f32920Z
            r11.f24776x = r0
            boolean r0 = r10.f32922a0
            r11.f24777y = r0
            boolean r11 = r10.f32930e0
            if (r11 == 0) goto Lf5
            androidx.preference.Preference$e r0 = r10.f32943m0
            if (r0 != 0) goto Lf5
            androidx.preference.Preference$e r0 = new androidx.preference.Preference$e
            r0.<init>(r10)
            r10.f32943m0 = r0
        Lf5:
            if (r11 == 0) goto Lfa
            androidx.preference.Preference$e r10 = r10.f32943m0
            goto Lfb
        Lfa:
            r10 = r4
        Lfb:
            r1.setOnCreateContextMenuListener(r10)
            r1.setLongClickable(r11)
            if (r11 == 0) goto L10a
            if (r6 != 0) goto L10a
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            r1.setBackground(r4)
        L10a:
            return
    }

    public void w() {
            r0 = this;
            return
    }

    public void x() {
            r3 = this;
            java.lang.String r0 = r3.f32915U
            if (r0 == 0) goto L1c
            W4.f r1 = r3.f32923b
            r2 = 0
            if (r1 != 0) goto La
            goto L13
        La:
            androidx.preference.PreferenceScreen r1 = r1.f24766g
            if (r1 != 0) goto Lf
            goto L13
        Lf:
            androidx.preference.Preference r2 = r1.H(r0)
        L13:
            if (r2 == 0) goto L1c
            java.util.ArrayList r0 = r2.f32939j0
            if (r0 == 0) goto L1c
            r0.remove(r3)
        L1c:
            return
    }

    public java.lang.Object y(android.content.res.TypedArray r1, int r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void z(android.os.Parcelable r2) {
            r1 = this;
            r0 = 1
            r1.f32942l0 = r0
            android.view.AbsSavedState r1 = android.view.AbsSavedState.EMPTY_STATE
            if (r2 == r1) goto L12
            if (r2 != 0) goto La
            goto L12
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Wrong state class -- expecting Preference State"
            r1.<init>(r2)
            throw r1
        L12:
            return
    }
}
