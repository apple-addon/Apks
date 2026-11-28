package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class F extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f40068a = 0;

    public F() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean d1(androidx.fragment.app.G r4) {
            r3 = this;
            androidx.fragment.app.t r0 = r3.getActivity()
            r1 = 0
            r2 = 1
            if (r4 == 0) goto L10
            boolean r4 = r4.Q()
            if (r4 == 0) goto L10
            r4 = r2
            goto L11
        L10:
            r4 = r1
        L11:
            if (r0 == 0) goto L20
            boolean r0 = r0.isFinishing()
            if (r0 == 0) goto L20
            boolean r3 = r3.isAdded()
            if (r3 != 0) goto L20
            goto L23
        L20:
            if (r4 != 0) goto L23
            return r2
        L23:
            return r1
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
            r2 = this;
            r0 = 0
            boolean r1 = r2.d1(r0)
            if (r1 == 0) goto La
            super.dismiss()
        La:
            r2.h1(r0)
            return
    }

    public void e1() {
            r2 = this;
            android.app.Dialog r0 = r2.getDialog()
            if (r0 == 0) goto L23
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            r0 = -1
            r2.setLayout(r0, r0)
            r0 = 80
            r2.setGravity(r0)
            android.view.WindowManager$LayoutParams r0 = r2.getAttributes()
            r1 = 0
            r0.x = r1
            r0.y = r1
            r2.setAttributes(r0)
        L23:
            return
    }

    public void f1() {
            r5 = this;
            android.app.Dialog r0 = r5.getDialog()
            if (r0 == 0) goto L66
            android.app.Dialog r0 = r5.getDialog()
            android.view.Window r0 = r0.getWindow()
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            androidx.fragment.app.t r2 = r5.getActivity()
            java.lang.String r3 = "window"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.view.WindowManager r2 = (android.view.WindowManager) r2
            android.view.Display r2 = r2.getDefaultDisplay()
            r2.getMetrics(r1)
            android.content.res.Resources r2 = r5.getResources()
            r3 = 2131165470(0x7f07011e, float:1.7945158E38)
            float r3 = r2.getDimension(r3)
            int r3 = (int) r3
            r4 = 2131165467(0x7f07011b, float:1.7945152E38)
            float r2 = r2.getDimension(r4)
            int r2 = (int) r2
            int r4 = r1.heightPixels
            androidx.fragment.app.t r5 = r5.getActivity()
            int r5 = com.apple.android.music.utils.f1.i(r5)
            if (r5 != 0) goto L4b
            float r5 = r1.density
            int r5 = (int) r5
            int r5 = r5 * 21
        L4b:
            int r5 = r5 * 2
            int r4 = r4 - r5
            int r5 = java.lang.Math.min(r4, r2)
            r0.setLayout(r3, r5)
            r5 = 17
            r0.setGravity(r5)
            android.view.WindowManager$LayoutParams r5 = r0.getAttributes()
            r1 = 0
            r5.x = r1
            r5.y = r1
            r0.setAttributes(r5)
        L66:
            return
    }

    public void g1(com.apple.android.music.storeapi.model.Error r1) {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$a r0 = com.apple.android.music.utils.StoreListener.a.DISMISS_SIGNIN_DIALOG
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r0, r1)
            r0.toString()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r1 = com.apple.android.music.utils.StoreListener.f51176f
            if (r1 == 0) goto L13
            r1.postEvent(r0)
        L13:
            return
    }

    public com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void h1(android.content.Intent r5) {
            r4 = this;
            androidx.fragment.app.t r5 = r4.getActivity()
            if (r5 == 0) goto L41
            androidx.fragment.app.t r5 = r4.getActivity()
            android.content.Intent r5 = r5.getIntent()
            java.lang.String r0 = "finishEnterTransition"
            boolean r1 = r5.hasExtra(r0)
            r2 = 0
            if (r1 == 0) goto L28
            java.lang.String r1 = "finishExitTransition"
            boolean r3 = r5.hasExtra(r1)
            if (r3 == 0) goto L28
            int r0 = r5.getIntExtra(r0, r2)
            int r5 = r5.getIntExtra(r1, r2)
            goto L36
        L28:
            int[] r5 = new int[]{r2, r2, r2, r2}
            r0 = 2
            r0 = r5[r0]
            int[] r5 = new int[]{r2, r2, r2, r2}
            r1 = 3
            r5 = r5[r1]
        L36:
            if (r0 < 0) goto L41
            if (r5 < 0) goto L41
            androidx.fragment.app.t r4 = r4.getActivity()
            r4.overridePendingTransition(r0, r5)
        L41:
            return
    }

    public final void i1(android.content.Intent r5) {
            r4 = this;
            java.lang.String r0 = "startEnterTransition"
            boolean r1 = r5.hasExtra(r0)
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = "startExitTransition"
            boolean r3 = r5.hasExtra(r1)
            if (r3 == 0) goto L1a
            int r0 = r5.getIntExtra(r0, r2)
            int r5 = r5.getIntExtra(r1, r2)
            goto L30
        L1a:
            java.lang.String r5 = r5.getAction()
            if (r5 == 0) goto L23
            r0 = -1
            r5 = r0
            goto L30
        L23:
            int[] r5 = new int[]{r2, r2, r2, r2}
            r0 = r5[r2]
            int[] r5 = new int[]{r2, r2, r2, r2}
            r1 = 1
            r5 = r5[r1]
        L30:
            if (r0 < 0) goto L3b
            if (r5 < 0) goto L3b
            androidx.fragment.app.t r4 = r4.getActivity()
            r4.overridePendingTransition(r0, r5)
        L3b:
            return
    }

    public void j1() {
            r3 = this;
            lh.b r0 = p248lh.b.b()
            boolean r0 = r0.e(r3)
            if (r0 != 0) goto L13
            lh.b r0 = p248lh.b.b()
            r1 = 0
            r2 = 2
            r0.j(r2, r3, r1)
        L13:
            return
    }

    public final void k1(java.lang.String r2, java.lang.String r3, java.util.ArrayList r4, boolean r5) {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L28
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r0.f40223a = r2
            r0.f40224b = r3
            r0.f40225c = r4
            r0.f40226d = r5
            com.apple.android.music.commerce.fragments.b r2 = com.apple.android.music.commerce.fragments.C3368b.e1(r0)
            androidx.fragment.app.t r1 = r1.getActivity()
            androidx.fragment.app.H r1 = r1.M()
            java.lang.String r3 = "b"
            r2.show(r1, r3)
        L28:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            r0 = 1003(0x3eb, float:1.406E-42)
            if (r2 != r0) goto Le
            r1.getActivity()
            r0 = -1
            if (r3 != r0) goto Le
            r0 = 0
            r1.showLoader(r0)
        Le:
            super.onActivityResult(r2, r3, r4)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.utils.J0 r3 = new com.apple.android.music.utils.J0
            r3.<init>()
            androidx.fragment.app.t r3 = r2.getActivity()
            android.content.Intent r3 = r3.getIntent()
            android.os.Bundle r3 = r3.getExtras()
            if (r3 == 0) goto L4d
            androidx.fragment.app.t r3 = r2.getActivity()
            android.content.Intent r3 = r3.getIntent()
            android.os.Bundle r3 = r3.getExtras()
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L2a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            androidx.fragment.app.t r1 = r2.getActivity()
            android.content.Intent r1 = r1.getIntent()
            android.os.Bundle r1 = r1.getExtras()
            java.lang.Object r0 = r1.get(r0)
            r2.toString()
            java.util.Objects.toString(r0)
            goto L2a
        L4d:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> r0 = com.apple.android.music.utils.StoreListener.f51173c
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.E r2 = new com.apple.android.music.commerce.fragments.E
            r3 = 0
            r2.<init>(r4, r3)
            r0.observe(r1, r2)
            android.view.View r4 = super.onCreateView(r5, r6, r7)
            return r4
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r1 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            com.apple.android.music.utils.StoreListener.a(r0)
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
            r1 = this;
            super.onPause()
            r0 = 0
            r1.h1(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrimaryNavigationFragmentChanged(boolean r1) {
            r0 = this;
            r0.toString()
            super.onPrimaryNavigationFragmentChanged(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L11
            r1.f1()
            return
        L11:
            r1.e1()
            return
    }

    public void onSignInCancelled() {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            r0.j1()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r1 = this;
            super.onStop()
            lh.b r0 = p248lh.b.b()
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L14
            lh.b r0 = p248lh.b.b()     // Catch: java.lang.Exception -> L14
            r0.l(r1)     // Catch: java.lang.Exception -> L14
        L14:
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int show(androidx.fragment.app.S r2, java.lang.String r3) {
            r1 = this;
            r0 = 0
            boolean r0 = r1.d1(r0)
            if (r0 == 0) goto Lc
            int r1 = super.show(r2, r3)
            return r1
        Lc:
            java.util.Objects.toString(r2)
            r1 = 0
            return r1
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(androidx.fragment.app.G r2, java.lang.String r3) {
            r1 = this;
            boolean r0 = r1.d1(r2)
            if (r0 == 0) goto La
            super.show(r2, r3)
            return
        La:
            java.util.Objects.toString(r2)
            return
    }

    public final void showLoader(boolean r1) {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.getLoader()
            if (r0 == 0) goto L10
            if (r1 == 0) goto Ld
            r1 = 1
            r0.e(r1)
            return
        Ld:
            r0.b()
        L10:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void startActivity(android.content.Intent r1) {
            r0 = this;
            super.startActivity(r1)
            r0.i1(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void startActivityForResult(android.content.Intent r1, int r2) {
            r0 = this;
            super.startActivityForResult(r1, r2)
            r0.i1(r1)
            return
    }
}
