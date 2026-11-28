package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/E;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/collection/mediaapi/fragment/F;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E extends androidx.fragment.app.DialogFragment implements com.apple.android.music.collection.mediaapi.fragment.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f38718a = 0;

    public E() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r6 = "inflater"
            kotlin.jvm.internal.l.g(r4, r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r0 = 2131558769(0x7f0d0171, float:1.8742863E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r0, r5, r1, r6)
            q8.O1 r4 = (p338q8.O1) r4
            androidx.fragment.app.G r5 = r3.getParentFragmentManager()
            java.lang.String r6 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            boolean r5 = r3.e(r3, r5)
            if (r5 == 0) goto L6b
            com.apple.android.music.common.views.CustomTextView r5 = r4.f70704Z
            java.lang.String r6 = "notesText"
            kotlin.jvm.internal.l.f(r5, r6)
            android.os.Bundle r6 = r3.getArguments()
            com.apple.android.music.collection.mediaapi.fragment.F$a r0 = com.apple.android.music.collection.mediaapi.fragment.F.f38723s
            r1 = 0
            if (r6 == 0) goto L42
            r0.getClass()
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b
            java.lang.String r6 = r6.getString(r2)
            if (r6 == 0) goto L42
            r2 = 63
            android.text.Spanned r6 = android.text.Html.fromHtml(r6, r2, r1, r1)
            goto L43
        L42:
            r6 = r1
        L43:
            r5.setText(r6)
            android.widget.ImageView r5 = r4.f70702X
            if (r5 == 0) goto L52
            com.apple.android.music.collection.mediaapi.fragment.D r6 = new com.apple.android.music.collection.mediaapi.fragment.D
            r6.<init>(r3)
            r5.setOnClickListener(r6)
        L52:
            com.apple.android.music.common.views.CustomTextView r5 = r4.f70703Y
            java.lang.String r6 = "notesCollectionTitle"
            kotlin.jvm.internal.l.f(r5, r6)
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L68
            r0.getClass()
            java.lang.String r6 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c
            java.lang.String r1 = r3.getString(r6)
        L68:
            r5.setText(r1)
        L6b:
            android.view.View r3 = r4.f30564d
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r5 = this;
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.IllegalStateException -> L45
            boolean r0 = com.apple.android.music.utils.f1.j(r0)     // Catch: java.lang.IllegalStateException -> L45
            if (r0 == 0) goto L52
            android.app.Dialog r0 = r5.requireDialog()     // Catch: java.lang.IllegalStateException -> L45
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.IllegalStateException -> L45
            android.content.res.Resources r1 = r5.getResources()     // Catch: java.lang.IllegalStateException -> L45
            r2 = 2131165647(0x7f0701cf, float:1.7945517E38)
            int r1 = r1.getDimensionPixelSize(r2)     // Catch: java.lang.IllegalStateException -> L45
            android.content.res.Resources r2 = r5.getResources()     // Catch: java.lang.IllegalStateException -> L45
            r3 = 2131166451(0x7f0704f3, float:1.7947148E38)
            int r2 = r2.getDimensionPixelSize(r3)     // Catch: java.lang.IllegalStateException -> L45
            android.content.res.Resources r3 = r5.getResources()     // Catch: java.lang.IllegalStateException -> L45
            r4 = 2131166450(0x7f0704f2, float:1.7947146E38)
            int r3 = r3.getDimensionPixelSize(r4)     // Catch: java.lang.IllegalStateException -> L45
            android.util.DisplayMetrics r4 = com.apple.android.music.utils.f1.g()     // Catch: java.lang.IllegalStateException -> L45
            int r4 = r4.widthPixels     // Catch: java.lang.IllegalStateException -> L45
            if (r4 > r2) goto L3f
            int r1 = r1 * 2
            int r2 = r4 - r1
        L3f:
            if (r0 == 0) goto L47
            r0.setLayout(r2, r3)     // Catch: java.lang.IllegalStateException -> L45
            goto L47
        L45:
            r0 = move-exception
            goto L4f
        L47:
            if (r0 == 0) goto L52
            r1 = 17
            r0.setGravity(r1)     // Catch: java.lang.IllegalStateException -> L45
            goto L52
        L4f:
            r0.getMessage()
        L52:
            super.onResume()
            return
    }
}
