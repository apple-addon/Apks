package androidx.navigation.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/o;", "", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NavHostFragment extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f32414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f32415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32417d;

    public NavHostFragment() {
            r2 = this;
            r2.<init>()
            E5.a r0 = new E5.a
            r1 = 4
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f32414a = r0
            return
    }

    public final O4.J d1() {
            r0 = this;
            ai.t r0 = r0.f32414a
            java.lang.Object r0 = r0.getValue()
            O4.J r0 = (O4.J) r0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttach(r2)
            boolean r2 = r1.f32417d
            if (r2 == 0) goto L1f
            androidx.fragment.app.G r2 = r1.getParentFragmentManager()
            r2.getClass()
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r2)
            r0.o(r1)
            r1 = 0
            r0.h(r1)
        L1f:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            r3.d1()
            if (r4 == 0) goto L23
            java.lang.String r0 = "android-support-nav:fragment:defaultHost"
            r1 = 0
            boolean r0 = r4.getBoolean(r0, r1)
            if (r0 == 0) goto L23
            r0 = 1
            r3.f32417d = r0
            androidx.fragment.app.G r0 = r3.getParentFragmentManager()
            r0.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r0)
            r2.o(r3)
            r2.h(r1)
        L23:
            super.onCreate(r4)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r1, android.view.ViewGroup r2, android.os.Bundle r3) {
            r0 = this;
            java.lang.String r2 = "inflater"
            kotlin.jvm.internal.l.g(r1, r2)
            androidx.fragment.app.FragmentContainerView r2 = new androidx.fragment.app.FragmentContainerView
            android.content.Context r1 = r1.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r2.<init>(r1)
            int r0 = r0.getId()
            if (r0 == 0) goto L1d
            r1 = -1
            if (r0 == r1) goto L1d
            goto L20
        L1d:
            r0 = 2131363879(0x7f0a0827, float:1.834758E38)
        L20:
            r2.setId(r0)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            super.onDestroyView()
            android.view.View r0 = r4.f32415b
            r1 = 0
            if (r0 == 0) goto L18
            O4.w r2 = O4.Q.a(r0)
            O4.J r3 = r4.d1()
            if (r2 != r3) goto L18
            r2 = 2131363875(0x7f0a0823, float:1.8347571E38)
            r0.setTag(r2, r1)
        L18:
            r4.f32415b = r1
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onInflate(android.content.Context r4, android.util.AttributeSet r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onInflate(r4, r5, r6)
            int[] r6 = O4.V.f14705b
            android.content.res.TypedArray r6 = r4.obtainStyledAttributes(r5, r6)
            java.lang.String r0 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            r1 = 0
            int r2 = r6.getResourceId(r1, r1)
            if (r2 == 0) goto L21
            r3.f32416c = r2
        L21:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r6.recycle()
            int[] r6 = androidx.navigation.fragment.j.f32442c
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r6)
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r5 = r4.getBoolean(r1, r1)
            if (r5 == 0) goto L38
            r5 = 1
            r3.f32417d = r5
        L38:
            r4.recycle()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            boolean r1 = r1.f32417d
            if (r1 == 0) goto L12
            java.lang.String r1 = "android-support-nav:fragment:defaultHost"
            r0 = 1
            r2.putBoolean(r1, r0)
        L12:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L44
            O4.J r3 = r1.d1()
            O4.Q r0 = O4.Q.f14693a
            r0 = 2131363875(0x7f0a0823, float:1.8347571E38)
            r2.setTag(r0, r3)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            android.view.ViewParent r3 = r2.getParent()
            if (r3 == 0) goto L43
            android.view.ViewParent r2 = r2.getParent()
            java.lang.String r3 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.l.e(r2, r3)
            android.view.View r2 = (android.view.View) r2
            r1.f32415b = r2
            int r2 = r2.getId()
            int r3 = r1.getId()
            if (r2 != r3) goto L43
            android.view.View r2 = r1.f32415b
            kotlin.jvm.internal.l.d(r2)
            O4.J r1 = r1.d1()
            r2.setTag(r0, r1)
        L43:
            return
        L44:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "created host view "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = " is not a ViewGroup"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }
}
