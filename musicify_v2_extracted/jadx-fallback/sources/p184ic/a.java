package p184ic;

import com.apple.android.music.common.BaseViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class a<T extends com.apple.android.music.common.BaseViewModel> implements androidx.lifecycle.e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.ActivityViewModel f59770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.viewmodel.PlayerActivityViewModel f59771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.common.ActivityViewModel f59772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.library2.LibraryViewModel f59773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.figarometrics.events.PageRenderEvent f59774e;

    public a(androidx.fragment.app.ActivityC2871t r7) {
            r6 = this;
            r6.<init>()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r7, r0)
            androidx.lifecycle.f0 r0 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
            s3.a r2 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            if (r2 == 0) goto L95
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r6.f59772c = r0
            r6.f59770a = r0
            androidx.lifecycle.f0 r0 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
            s3.a r2 = r7.getDefaultViewModelCreationExtras()
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L8f
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            r6.f59771b = r0
            androidx.lifecycle.f0 r0 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
            s3.a r7 = r7.getDefaultViewModelCreationExtras()
            u3.d r7 = C3.C0993k.c(r1, r3, r0, r1, r7)
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r0 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L89
            java.lang.String r1 = r5.concat(r1)
            androidx.lifecycle.b0 r7 = r7.a(r1, r0)
            com.apple.android.music.library2.LibraryViewModel r7 = (com.apple.android.music.library2.LibraryViewModel) r7
            r6.f59773d = r7
            return
        L89:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
        L8f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
        L95:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
    }

    public a(androidx.fragment.app.ActivityC2871t r1, com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f59774e = r2
            return
    }

    @Override // androidx.lifecycle.e0.c
    public <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r9) {
            r8 = this;
            com.apple.android.music.common.ActivityViewModel r0 = r8.f59772c
            com.apple.android.music.library2.LibraryViewModel r1 = r8.f59773d
            com.apple.android.music.viewmodel.PlayerActivityViewModel r2 = r8.f59771b
            com.apple.android.music.common.ActivityViewModel r3 = r8.f59770a
            com.apple.android.music.figarometrics.events.PageRenderEvent r8 = r8.f59774e
            java.lang.Class<com.apple.android.music.viewmodel.c> r4 = com.apple.android.music.viewmodel.c.class
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r5 = com.apple.android.music.library2.LibraryViewModel.class
            java.lang.Class<com.apple.android.music.viewmodel.a> r6 = com.apple.android.music.viewmodel.a.class
            if (r8 == 0) goto L29
            java.lang.Class<com.apple.android.music.figarometrics.events.PageRenderEvent> r7 = com.apple.android.music.figarometrics.events.PageRenderEvent.class
            java.lang.Class[] r7 = new java.lang.Class[]{r6, r6, r5, r4, r7}     // Catch: java.lang.Exception -> L27 java.lang.NoSuchMethodException -> L29
            java.lang.reflect.Constructor r7 = r9.getConstructor(r7)     // Catch: java.lang.Exception -> L27 java.lang.NoSuchMethodException -> L29
            java.lang.Object[] r8 = new java.lang.Object[]{r3, r2, r1, r0, r8}     // Catch: java.lang.Exception -> L27 java.lang.NoSuchMethodException -> L29
            java.lang.Object r8 = r7.newInstance(r8)     // Catch: java.lang.Exception -> L27 java.lang.NoSuchMethodException -> L29
            androidx.lifecycle.b0 r8 = (androidx.lifecycle.b0) r8     // Catch: java.lang.Exception -> L27 java.lang.NoSuchMethodException -> L29
            return r8
        L27:
            r8 = move-exception
            goto L3c
        L29:
            java.lang.Class[] r8 = new java.lang.Class[]{r6, r6, r5, r4}     // Catch: java.lang.Exception -> L27
            java.lang.reflect.Constructor r8 = r9.getConstructor(r8)     // Catch: java.lang.Exception -> L27
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r2, r1, r0}     // Catch: java.lang.Exception -> L27
            java.lang.Object r8 = r8.newInstance(r0)     // Catch: java.lang.Exception -> L27
            androidx.lifecycle.b0 r8 = (androidx.lifecycle.b0) r8     // Catch: java.lang.Exception -> L27
            return r8
        L3c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Cannot create an instance of "
            java.lang.String r9 = Hd.a.c(r9, r1)
            r0.<init>(r9, r8)
            throw r0
    }
}
