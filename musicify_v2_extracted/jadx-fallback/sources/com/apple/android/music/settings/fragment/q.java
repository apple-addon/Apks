package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class q extends com.apple.android.music.commerce.fragments.StorePageFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f49212Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.commerce.SettingsDetailWebViewModel f49213M;

    public q() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final com.apple.android.music.commerce.WebViewModel A1() {
            r0 = this;
            com.apple.android.music.commerce.SettingsDetailWebViewModel r0 = r0.f49213M
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.lifecycle.f0 r4 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r3.getDefaultViewModelProviderFactory()
            s3.a r1 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "defaultCreationExtras"
            u3.d r4 = B3.b.b(r1, r2, r4, r0, r1)
            java.lang.Class<com.apple.android.music.commerce.SettingsDetailWebViewModel> r0 = com.apple.android.music.commerce.SettingsDetailWebViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L3a
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r4 = r4.a(r1, r0)
            com.apple.android.music.commerce.SettingsDetailWebViewModel r4 = (com.apple.android.music.commerce.SettingsDetailWebViewModel) r4
            r3.f49213M = r4
            return
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            android.view.View r2 = super.onCreateView(r2, r3, r4)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            android.os.Bundle r4 = r1.getArguments()
            java.lang.String r0 = "MANAGE_SUBSCRIPTION_WEBVIEW_TITLE"
            java.lang.String r4 = r4.getString(r0)
            java.lang.String r0 = "key_page_title"
            r3.putString(r0, r4)
            java.lang.String r4 = "key_page_icon"
            r0 = 2131231991(0x7f0804f7, float:1.8080079E38)
            r3.putInt(r4, r0)
            java.lang.String r4 = "content_description"
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            r3.putInt(r4, r0)
            java.lang.String r4 = "toolbar_visible"
            r0 = 1
            r3.putBoolean(r4, r0)
            r1.q1(r3)
            com.apple.android.music.collection.mediaapi.fragment.U r3 = new com.apple.android.music.collection.mediaapi.fragment.U
            r4 = 2
            r3.<init>(r1, r4)
            androidx.appcompat.widget.Toolbar r1 = r1.f40142h
            if (r1 == 0) goto L3e
            r1.setNavigationOnClickListener(r3)
        L3e:
            return r2
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void onSignInCancelled() {
            r0 = this;
            super.onSignInCancelled()
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void v1(com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.util.Objects.toString(r1)
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r1 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.getByLabel(r2)
            r1.setActionOnClick(r3)
            com.apple.android.music.commerce.WebViewModel r0 = r0.A1()
            r0.setCurrentUpButton(r1)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int x1() {
            r0 = this;
            r0 = 2131559385(0x7f0d03d9, float:1.8744113E38)
            return r0
    }
}
