package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SonosStorePageFragment extends com.apple.android.music.commerce.fragments.StorePageFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.commerce.SonosViewModel f39971M;

    public SonosStorePageFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void Q1(android.content.Intent r3) {
            r2 = this;
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L15
            androidx.fragment.app.t r0 = r2.getActivity()
            r1 = -1
            r0.setResult(r1, r3)
            androidx.fragment.app.t r2 = r2.getActivity()
            r2.finish()
        L15:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessage(int r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = ""
            if (r3 == 0) goto L23
            r1 = 14
            if (r3 == r1) goto Lc
            super.handleMessage(r3, r4)
            return
        Lc:
            java.lang.String r3 = "key_string_callback"
            java.lang.String r3 = r4.getString(r3, r0)
            java.lang.String r0 = "key_status"
            r1 = 0
            boolean r4 = r4.getBoolean(r0, r1)
            com.apple.android.music.commerce.SonosViewModel r0 = r2.f39971M
            android.content.Intent r3 = r0.getSonosResponseIntent(r4, r3)
            r2.Q1(r3)
            return
        L23:
            boolean r3 = r2.isAdded()
            if (r3 == 0) goto L3d
            android.content.Context r3 = r2.getContext()
            if (r3 == 0) goto L3d
            java.lang.String r3 = "key_contextstring"
            r4.getString(r3)
            com.apple.android.music.commerce.SonosViewModel r3 = r2.f39971M
            android.content.Intent r3 = r3.getErrorIntent(r0)
            r2.Q1(r3)
        L3d:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void s1(android.view.View r6) {
            r5 = this;
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L85
            androidx.lifecycle.f0 r1 = r5.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r5.getDefaultViewModelProviderFactory()
            s3.a r3 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r4 = "store"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "factory"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "defaultCreationExtras"
            u3.d r1 = B3.b.b(r3, r4, r1, r2, r3)
            java.lang.Class<com.apple.android.music.commerce.SonosViewModel> r2 = com.apple.android.music.commerce.SonosViewModel.class
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r3 = r2.h()
            if (r3 == 0) goto L7d
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r4.concat(r3)
            androidx.lifecycle.b0 r1 = r1.a(r3, r2)
            com.apple.android.music.commerce.SonosViewModel r1 = (com.apple.android.music.commerce.SonosViewModel) r1
            r5.f39971M = r1
            r1.parseArguments(r0)
            java.lang.String r1 = "url"
            java.lang.String r0 = r0.getString(r1)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.util.Objects.toString(r0)
            if (r0 != 0) goto L79
            com.apple.android.music.commerce.SonosViewModel r6 = r5.f39971M
            java.lang.String r6 = r6.getCallbackURL()
            if (r6 == 0) goto L62
            com.apple.android.music.commerce.SonosViewModel r6 = r5.f39971M
            java.lang.String r0 = ""
            android.content.Intent r6 = r6.getErrorIntent(r0)
            r5.Q1(r6)
            return
        L62:
            androidx.fragment.app.t r6 = r5.getActivity()
            if (r6 == 0) goto L78
            androidx.fragment.app.t r6 = r5.getActivity()
            r0 = 0
            r1 = 0
            r6.setResult(r0, r1)
            androidx.fragment.app.t r5 = r5.getActivity()
            r5.finish()
        L78:
            return
        L79:
            super.s1(r6)
            return
        L7d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
        L85:
            super.s1(r6)
            return
    }
}
