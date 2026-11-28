package androidx.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/navigation/NavControllerViewModel;", "Landroidx/lifecycle/b0;", "LO4/P;", "<init>", "()V", "", "backStackEntryId", "", "clear", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/f0;", "getViewModelStore", "(Ljava/lang/String;)Landroidx/lifecycle/f0;", "toString", "()Ljava/lang/String;", "", "viewModelStores", "Ljava/util/Map;", "Companion", "a", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavControllerViewModel extends androidx.lifecycle.b0 implements O4.P {
    public static final androidx.navigation.NavControllerViewModel.a Companion = null;
    private final java.util.Map<java.lang.String, androidx.lifecycle.f0> viewModelStores;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.navigation.NavControllerViewModel a(androidx.lifecycle.f0 r3) {
                s3.b r0 = O4.C1814y.f14746a
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                java.lang.String r2 = "factory"
                kotlin.jvm.internal.l.g(r0, r2)
                java.lang.String r2 = "extras"
                kotlin.jvm.internal.l.g(r1, r2)
                u3.d r2 = new u3.d
                r2.<init>(r3, r0, r1)
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<androidx.navigation.NavControllerViewModel> r0 = androidx.navigation.NavControllerViewModel.class
                vi.d r3 = r3.b(r0)
                java.lang.String r0 = r3.h()
                if (r0 == 0) goto L2e
                java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
                java.lang.String r0 = r1.concat(r0)
                androidx.lifecycle.b0 r3 = r2.a(r0, r3)
                androidx.navigation.NavControllerViewModel r3 = (androidx.navigation.NavControllerViewModel) r3
                return r3
            L2e:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
                r3.<init>(r0)
                throw r3
        }
    }

    static {
            androidx.navigation.NavControllerViewModel$a r0 = new androidx.navigation.NavControllerViewModel$a
            r0.<init>()
            androidx.navigation.NavControllerViewModel.Companion = r0
            return
    }

    public NavControllerViewModel() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.viewModelStores = r0
            return
    }

    public final void clear(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "backStackEntryId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r1 = r1.viewModelStores
            java.lang.Object r1 = r1.remove(r2)
            androidx.lifecycle.f0 r1 = (androidx.lifecycle.f0) r1
            if (r1 == 0) goto L12
            r1.a()
        L12:
            return
    }

    @Override // O4.P
    public androidx.lifecycle.f0 getViewModelStore(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "backStackEntryId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r0 = r1.viewModelStores
            java.lang.Object r0 = r0.get(r2)
            androidx.lifecycle.f0 r0 = (androidx.lifecycle.f0) r0
            if (r0 != 0) goto L19
            androidx.lifecycle.f0 r0 = new androidx.lifecycle.f0
            r0.<init>()
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r1 = r1.viewModelStores
            r1.put(r2, r0)
        L19:
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r0 = r2.viewModelStores
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            androidx.lifecycle.f0 r1 = (androidx.lifecycle.f0) r1
            r1.a()
            goto La
        L1a:
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r2 = r2.viewModelStores
            r2.clear()
            return
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NavControllerViewModel{"
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r7)
            r2 = 16
            Gj.C1149a.h(r2)
            long r3 = (long) r1
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            java.lang.String r1 = E1.M.u(r2, r3)
            r0.append(r1)
            java.lang.String r1 = "} ViewModelStores ("
            r0.append(r1)
            java.util.Map<java.lang.String, androidx.lifecycle.f0> r7 = r7.viewModelStores
            java.util.Set r7 = r7.keySet()
            java.util.Iterator r7 = r7.iterator()
        L2d:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L2d
            java.lang.String r1 = ", "
            r0.append(r1)
            goto L2d
        L48:
            r7 = 41
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            return r7
    }
}
