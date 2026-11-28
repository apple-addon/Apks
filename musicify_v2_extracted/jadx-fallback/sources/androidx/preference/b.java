package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends androidx.fragment.app.ComponentCallbacksC2867o implements androidx.preference.DialogPreference.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.preference.b.c f32997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W4.f f32998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f32999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.preference.b.a f33003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.preference.b.RunnableC0395b f33004h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.b f33005a;

        public a(androidx.preference.b r1, android.os.Looper r2) {
                r0 = this;
                r0.f33005a = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r2) {
                r1 = this;
                int r2 = r2.what
                r0 = 1
                if (r2 == r0) goto L6
                goto L1b
            L6:
                androidx.preference.b r1 = r1.f33005a
                W4.f r2 = r1.f32998b
                androidx.preference.PreferenceScreen r2 = r2.f24766g
                if (r2 == 0) goto L1b
                androidx.recyclerview.widget.RecyclerView r1 = r1.f32999c
                androidx.preference.c r0 = new androidx.preference.c
                r0.<init>(r2)
                r1.setAdapter(r0)
                r2.t()
            L1b:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.preference.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0395b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.b f33006a;

        public RunnableC0395b(androidx.preference.b r1) {
                r0 = this;
                r0.<init>()
                r0.f33006a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                androidx.preference.b r0 = r0.f33006a
                androidx.recyclerview.widget.RecyclerView r0 = r0.f32999c
                r0.focusableViewAvailable(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.recyclerview.widget.RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.graphics.drawable.Drawable f33007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.b f33010d;

        public c(androidx.preference.b r1) {
                r0 = this;
                r0.f33010d = r1
                r0.<init>()
                r1 = 1
                r0.f33009c = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
                r0 = this;
                boolean r2 = r0.i(r2, r3)
                if (r2 == 0) goto La
                int r0 = r0.f33008b
                r1.bottom = r0
            La:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void h(android.graphics.Canvas r8, androidx.recyclerview.widget.RecyclerView r9) {
                r7 = this;
                android.graphics.drawable.Drawable r0 = r7.f33007a
                if (r0 != 0) goto L5
                goto L35
            L5:
                int r0 = r9.getChildCount()
                int r1 = r9.getWidth()
                r2 = 0
                r3 = r2
            Lf:
                if (r3 >= r0) goto L35
                android.view.View r4 = r9.getChildAt(r3)
                boolean r5 = r7.i(r4, r9)
                if (r5 == 0) goto L32
                float r5 = r4.getY()
                int r5 = (int) r5
                int r4 = r4.getHeight()
                int r4 = r4 + r5
                android.graphics.drawable.Drawable r5 = r7.f33007a
                int r6 = r7.f33008b
                int r6 = r6 + r4
                r5.setBounds(r2, r4, r1, r6)
                android.graphics.drawable.Drawable r4 = r7.f33007a
                r4.draw(r8)
            L32:
                int r3 = r3 + 1
                goto Lf
            L35:
                return
        }

        public final boolean i(android.view.View r4, androidx.recyclerview.widget.RecyclerView r5) {
                r3 = this;
                androidx.recyclerview.widget.RecyclerView$D r0 = r5.N(r4)
                boolean r1 = r0 instanceof W4.h
                r2 = 0
                if (r1 == 0) goto L33
                W4.h r0 = (W4.h) r0
                boolean r0 = r0.f24777y
                if (r0 == 0) goto L33
                boolean r3 = r3.f33009c
                int r4 = r5.indexOfChild(r4)
                int r0 = r5.getChildCount()
                r1 = 1
                int r0 = r0 - r1
                if (r4 >= r0) goto L32
                int r4 = r4 + r1
                android.view.View r3 = r5.getChildAt(r4)
                androidx.recyclerview.widget.RecyclerView$D r3 = r5.N(r3)
                boolean r4 = r3 instanceof W4.h
                if (r4 == 0) goto L31
                W4.h r3 = (W4.h) r3
                boolean r3 = r3.f24776x
                if (r3 == 0) goto L31
                return r1
            L31:
                return r2
            L32:
                return r3
            L33:
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        boolean a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        boolean a();
    }

    public b() {
            r2 = this;
            r2.<init>()
            androidx.preference.b$c r0 = new androidx.preference.b$c
            r0.<init>(r2)
            r2.f32997a = r0
            r0 = 2131559617(0x7f0d04c1, float:1.8744583E38)
            r2.f33002f = r0
            androidx.preference.b$a r0 = new androidx.preference.b$a
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r2, r1)
            r2.f33003g = r0
            androidx.preference.b$b r0 = new androidx.preference.b$b
            r0.<init>(r2)
            r2.f33004h = r0
            return
    }

    public final void d1(int r6) {
            r5 = this;
            W4.f r0 = r5.f32998b
            if (r0 == 0) goto L5b
            android.content.Context r1 = r5.requireContext()
            W4.f r2 = r5.f32998b
            androidx.preference.PreferenceScreen r2 = r2.f24766g
            r3 = 1
            r0.f24764e = r3
            W4.e r4 = new W4.e
            r4.<init>(r1, r0)
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.XmlResourceParser r6 = r1.getXml(r6)
            androidx.preference.PreferenceGroup r1 = r4.c(r6, r2)     // Catch: java.lang.Throwable -> L56
            r6.close()
            androidx.preference.PreferenceScreen r1 = (androidx.preference.PreferenceScreen) r1
            r1.u(r0)
            android.content.SharedPreferences$Editor r6 = r0.f24763d
            if (r6 == 0) goto L2f
            r6.apply()
        L2f:
            r6 = 0
            r0.f24764e = r6
            W4.f r6 = r5.f32998b
            androidx.preference.PreferenceScreen r0 = r6.f24766g
            if (r1 == r0) goto L55
            if (r0 == 0) goto L3d
            r0.x()
        L3d:
            r6.f24766g = r1
            r5.f33000d = r3
            boolean r6 = r5.f33001e
            if (r6 == 0) goto L55
            androidx.preference.b$a r5 = r5.f33003g
            boolean r6 = r5.hasMessages(r3)
            if (r6 == 0) goto L4e
            goto L55
        L4e:
            android.os.Message r5 = r5.obtainMessage(r3)
            r5.sendToTarget()
        L55:
            return
        L56:
            r5 = move-exception
            r6.close()
            throw r5
        L5b:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "This should be called after super.onCreate."
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.util.TypedValue r4 = new android.util.TypedValue
            r4.<init>()
            android.content.Context r0 = r3.requireContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            r1 = 2130969733(0x7f040485, float:1.7548156E38)
            r2 = 1
            r0.resolveAttribute(r1, r4, r2)
            int r4 = r4.resourceId
            if (r4 != 0) goto L1e
            r4 = 2132083305(0x7f150269, float:1.9806749E38)
        L1e:
            android.content.Context r0 = r3.requireContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            r1 = 0
            r0.applyStyle(r4, r1)
            W4.f r4 = new W4.f
            android.content.Context r0 = r3.requireContext()
            r4.<init>(r0)
            r3.f32998b = r4
            r4.f24769j = r3
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L46
            android.os.Bundle r3 = r3.getArguments()
            java.lang.String r4 = "androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT"
            r3.getString(r4)
        L46:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
            r8 = this;
            android.content.Context r11 = r8.requireContext()
            int[] r0 = W4.i.f24785h
            r1 = 0
            r2 = 2130969727(0x7f04047f, float:1.7548144E38)
            r3 = 0
            android.content.res.TypedArray r11 = r11.obtainStyledAttributes(r1, r0, r2, r3)
            int r0 = r8.f33002f
            int r0 = r11.getResourceId(r3, r0)
            r8.f33002f = r0
            r0 = 1
            android.graphics.drawable.Drawable r1 = r11.getDrawable(r0)
            r2 = 2
            r4 = -1
            int r2 = r11.getDimensionPixelSize(r2, r4)
            r5 = 3
            boolean r5 = r11.getBoolean(r5, r0)
            r11.recycle()
            android.content.Context r11 = r8.requireContext()
            android.view.LayoutInflater r9 = r9.cloneInContext(r11)
            int r11 = r8.f33002f
            android.view.View r10 = r9.inflate(r11, r10, r3)
            r11 = 16908351(0x102003f, float:2.3877406E-38)
            android.view.View r11 = r10.findViewById(r11)
            boolean r6 = r11 instanceof android.view.ViewGroup
            if (r6 == 0) goto Lbc
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            android.content.Context r6 = r8.requireContext()
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            java.lang.String r7 = "android.hardware.type.automotive"
            boolean r6 = r6.hasSystemFeature(r7)
            if (r6 == 0) goto L61
            r6 = 2131364151(0x7f0a0937, float:1.834813E38)
            android.view.View r6 = r11.findViewById(r6)
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L61
            goto L7e
        L61:
            r6 = 2131559619(0x7f0d04c3, float:1.8744587E38)
            android.view.View r9 = r9.inflate(r6, r11, r3)
            r6 = r9
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            androidx.recyclerview.widget.LinearLayoutManager r9 = new androidx.recyclerview.widget.LinearLayoutManager
            r8.requireContext()
            r9.<init>(r0)
            r6.setLayoutManager(r9)
            W4.g r9 = new W4.g
            r9.<init>(r6)
            r6.setAccessibilityDelegateCompat(r9)
        L7e:
            r8.f32999c = r6
            androidx.preference.b$c r9 = r8.f32997a
            r6.g(r9)
            if (r1 == 0) goto L91
            r9.getClass()
            int r0 = r1.getIntrinsicHeight()
            r9.f33008b = r0
            goto L93
        L91:
            r9.f33008b = r3
        L93:
            r9.f33007a = r1
            androidx.preference.b r0 = r9.f33010d
            androidx.recyclerview.widget.RecyclerView r1 = r0.f32999c
            r1.S()
            if (r2 == r4) goto La5
            r9.f33008b = r2
            androidx.recyclerview.widget.RecyclerView r0 = r0.f32999c
            r0.S()
        La5:
            r9.f33009c = r5
            androidx.recyclerview.widget.RecyclerView r9 = r8.f32999c
            android.view.ViewParent r9 = r9.getParent()
            if (r9 != 0) goto Lb4
            androidx.recyclerview.widget.RecyclerView r9 = r8.f32999c
            r11.addView(r9)
        Lb4:
            androidx.preference.b$a r9 = r8.f33003g
            androidx.preference.b$b r8 = r8.f33004h
            r9.post(r8)
            return r10
        Lbc:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class"
            r8.<init>(r9)
            throw r8
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            androidx.preference.b$b r0 = r2.f33004h
            androidx.preference.b$a r1 = r2.f33003g
            r1.removeCallbacks(r0)
            r0 = 1
            r1.removeMessages(r0)
            boolean r0 = r2.f33000d
            r1 = 0
            if (r0 == 0) goto L1e
            androidx.recyclerview.widget.RecyclerView r0 = r2.f32999c
            r0.setAdapter(r1)
            W4.f r0 = r2.f32998b
            androidx.preference.PreferenceScreen r0 = r0.f24766g
            if (r0 == 0) goto L1e
            r0.x()
        L1e:
            r2.f32999c = r1
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            W4.f r1 = r1.f32998b
            androidx.preference.PreferenceScreen r1 = r1.f24766g
            if (r1 == 0) goto L16
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.g(r0)
            java.lang.String r1 = "android:preferences"
            r2.putBundle(r1, r0)
        L16:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            W4.f r0 = r1.f32998b
            r0.f24767h = r1
            r0.f24768i = r1
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            W4.f r1 = r1.f32998b
            r0 = 0
            r1.f24767h = r0
            r1.f24768i = r0
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            super.onViewCreated(r2, r3)
            if (r3 == 0) goto L16
            java.lang.String r2 = "android:preferences"
            android.os.Bundle r2 = r3.getBundle(r2)
            if (r2 == 0) goto L16
            W4.f r3 = r1.f32998b
            androidx.preference.PreferenceScreen r3 = r3.f24766g
            if (r3 == 0) goto L16
            r3.e(r2)
        L16:
            boolean r2 = r1.f33000d
            if (r2 == 0) goto L2d
            W4.f r2 = r1.f32998b
            androidx.preference.PreferenceScreen r2 = r2.f24766g
            if (r2 == 0) goto L2d
            androidx.recyclerview.widget.RecyclerView r3 = r1.f32999c
            androidx.preference.c r0 = new androidx.preference.c
            r0.<init>(r2)
            r3.setAdapter(r0)
            r2.t()
        L2d:
            r2 = 1
            r1.f33001e = r2
            return
    }

    @Override // androidx.preference.DialogPreference.a
    public final androidx.preference.Preference r0(java.lang.String r2) {
            r1 = this;
            W4.f r1 = r1.f32998b
            r0 = 0
            if (r1 != 0) goto L6
            return r0
        L6:
            androidx.preference.PreferenceScreen r1 = r1.f24766g
            if (r1 != 0) goto Lb
            return r0
        Lb:
            androidx.preference.Preference r1 = r1.H(r2)
            return r1
    }
}
