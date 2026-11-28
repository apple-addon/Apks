package com.apple.android.music.collection.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f38431b;

    public /* synthetic */ b(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f38430a = r2
            r0.f38431b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            androidx.fragment.app.o r0 = r2.f38431b
            int r2 = r2.f38430a
            switch(r2) {
                case 0: goto L16;
                default: goto L7;
            }
        L7:
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r0 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r0
            h9.c r2 = r0.f43801V
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r0.f43810e0
            com.apple.android.music.model.CollectionItemView r0 = r0.getSeeMoreCollectionItemView()
            r1 = -1
            r2.z(r1, r3, r0)
            return
        L16:
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            r0.e1()
            return
    }
}
