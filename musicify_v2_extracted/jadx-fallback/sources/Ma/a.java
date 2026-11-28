package Ma;

import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T extends com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12371a = 0;

    /* JADX INFO: renamed from: Ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0116a {
        public static com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM a(androidx.fragment.app.ActivityC2871t r7) {
                Qj.y0 r0 = p202ja.a1.f60657H
                java.lang.Object r0 = r0.getValue()
                O2.e r0 = (O2.e) r0
                if (r0 == 0) goto L14
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
                java.lang.Object r0 = r0.c(r1)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L16
            L14:
                java.lang.String r0 = ""
            L16:
                java.lang.String r1 = "google-play"
                boolean r1 = r1.equals(r0)
                java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
                java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
                java.lang.String r4 = "defaultCreationExtras"
                java.lang.String r5 = "factory"
                if (r1 == 0) goto L5a
                androidx.lifecycle.f0 r0 = r7.getViewModelStore()
                androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
                s3.a r7 = r7.getDefaultViewModelCreationExtras()
                kotlin.jvm.internal.l.g(r1, r5)
                kotlin.jvm.internal.l.g(r7, r4)
                u3.d r4 = new u3.d
                r4.<init>(r0, r1, r7)
                java.lang.Class<com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel> r7 = com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel.class
                vi.d r7 = p287ni.a.k(r7)
                java.lang.String r0 = r7.h()
                if (r0 == 0) goto L54
                java.lang.String r0 = r3.concat(r0)
                androidx.lifecycle.b0 r7 = r4.a(r0, r7)
                com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r7 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r7
                return r7
            L54:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r2)
                throw r7
            L5a:
                Qb.a r1 = Qb.a.f15781a
                r1.getClass()
                boolean r1 = Qb.a.h()
                if (r1 == 0) goto Ld1
                int r0 = r0.length()
                java.lang.Class<com.apple.android.music.commerce.subscription.Subscriptions3ViewModel> r1 = com.apple.android.music.commerce.subscription.Subscriptions3ViewModel.class
                if (r0 != 0) goto L9f
                androidx.lifecycle.f0 r0 = r7.getViewModelStore()
                androidx.lifecycle.e0$c r6 = r7.getDefaultViewModelProviderFactory()
                s3.a r7 = r7.getDefaultViewModelCreationExtras()
                kotlin.jvm.internal.l.g(r6, r5)
                kotlin.jvm.internal.l.g(r7, r4)
                u3.d r4 = new u3.d
                r4.<init>(r0, r6, r7)
                vi.d r7 = p287ni.a.k(r1)
                java.lang.String r0 = r7.h()
                if (r0 == 0) goto L99
                java.lang.String r0 = r3.concat(r0)
                androidx.lifecycle.b0 r7 = r4.a(r0, r7)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r7 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel) r7
                return r7
            L99:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r2)
                throw r7
            L9f:
                androidx.lifecycle.f0 r0 = r7.getViewModelStore()
                androidx.lifecycle.e0$c r6 = r7.getDefaultViewModelProviderFactory()
                s3.a r7 = r7.getDefaultViewModelCreationExtras()
                kotlin.jvm.internal.l.g(r6, r5)
                kotlin.jvm.internal.l.g(r7, r4)
                u3.d r4 = new u3.d
                r4.<init>(r0, r6, r7)
                vi.d r7 = p287ni.a.k(r1)
                java.lang.String r0 = r7.h()
                if (r0 == 0) goto Lcb
                java.lang.String r0 = r3.concat(r0)
                androidx.lifecycle.b0 r7 = r4.a(r0, r7)
                com.apple.android.music.commerce.subscription.Subscriptions3ViewModel r7 = (com.apple.android.music.commerce.subscription.Subscriptions3ViewModel) r7
                return r7
            Lcb:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r2)
                throw r7
            Ld1:
                r7 = 0
                return r7
        }
    }
}
