package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/storeapi/stores/UserProfileStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "store", "Lcom/apple/android/music/storeapi/stores/UserProfileStore$UserProfileTable;", "existsJsonPreferenceFile", "", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "", "clearJsonPreferenceFile", "runMigration", "userProfiles", "", "Lcom/apple/android/music/storeapi/model/UserProfile;", "userProfile", "dsid", "", "addProfile", "profile", "removeProfile", "clear", "UserProfileTable", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileStore extends com.apple.android.music.storeapi.stores.BaseStore implements com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface {
    private final java.lang.String TAG;
    private com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable store;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/UserProfileStore$UserProfileTable;", "", "<init>", "()V", "userProfiles", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Lkotlin/collections/ArrayList;", "getUserProfiles", "()Ljava/util/ArrayList;", "setUserProfiles", "(Ljava/util/ArrayList;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserProfileTable {
        private java.util.ArrayList<com.apple.android.music.storeapi.model.UserProfile> userProfiles;

        public UserProfileTable() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.userProfiles = r0
                return
        }

        public final java.util.ArrayList<com.apple.android.music.storeapi.model.UserProfile> getUserProfiles() {
                r0 = this;
                java.util.ArrayList<com.apple.android.music.storeapi.model.UserProfile> r0 = r0.userProfiles
                return r0
        }

        public final void setUserProfiles(java.util.ArrayList<com.apple.android.music.storeapi.model.UserProfile> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.userProfiles = r2
                return
        }
    }

    public UserProfileStore() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "UserProfileStore"
            r1.TAG = r0
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = new com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable
            r0.<init>()
            r1.store = r0
            r1.constructStore()
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.storeapi.model.UserProfile r0, com.apple.android.music.storeapi.model.UserProfile r1) {
            boolean r0 = addProfile$lambda$6$lambda$5(r0, r1)
            return r0
    }

    private static final boolean addProfile$lambda$6$lambda$5(com.apple.android.music.storeapi.model.UserProfile r2, com.apple.android.music.storeapi.model.UserProfile r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r3.getProfileDSID()
            long r2 = r2.getProfileDSID()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void addProfile(com.apple.android.music.storeapi.model.UserProfile r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L25
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r3.store     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            b9.m r1 = new b9.m     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r2 = 7
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            p042bi.s.K(r0, r1)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r3.store     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r0.add(r4)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r3.save()     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            monitor-exit(r3)
            return
        L25:
            r4 = move-exception
            goto L3a
        L27:
            r4 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L25
            java.lang.String r1 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L25
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L25
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L25
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)     // Catch: java.lang.Throwable -> L25
            throw r4     // Catch: java.lang.Throwable -> L25
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void clear() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r1.store     // Catch: java.lang.Throwable -> Lf
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> Lf
            r0.clear()     // Catch: java.lang.Throwable -> Lf
            r1.save()     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return
        Lf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r1 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r3 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            monitor-enter(r3)
            r0.delete()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            return
        L2b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
            r3 = this;
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r1 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r0.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r3 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            monitor-enter(r3)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)
            return r0
        L34:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() {
            r9 = this;
            java.lang.String r0 = "Content: "
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r1 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r3)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Object r1 = r1.newInstance(r3)
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r4 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r5 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r5 = r6.b(r5)
            java.lang.String r5 = r5.i()
            if (r5 != 0) goto L2b
            java.lang.String r5 = "unknown"
        L2b:
            java.lang.String r6 = ".json"
            java.lang.String r5 = r5.concat(r6)
            r4.<init>(r3, r5)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r4.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r3 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            monitor-enter(r3)
            boolean r5 = r4.exists()     // Catch: java.lang.Throwable -> L4b
            r6 = 1
            if (r5 != 0) goto L4d
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L4b:
            r9 = move-exception
            goto Lae
        L4d:
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            java.lang.String r5 = li.d.j(r4, r5)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> La0
            int r7 = r5.length()     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L63
            r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)
            goto L72
        L63:
            com.google.gson.Gson r7 = p203jb.n.c()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r8 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            java.lang.Object r0 = r7.fromJson(r5, r8)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L7a
            if (r0 != 0) goto L70
            goto L71
        L70:
            r1 = r0
        L71:
            monitor-exit(r3)
        L72:
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r1 = (com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable) r1
            if (r1 == 0) goto L79
            r9.store = r1
            return r6
        L79:
            return r2
        L7a:
            r9 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "Failed to parse JSON"
            r1.getClass()     // Catch: java.lang.Throwable -> L4b
            p203jb.n.d(r2, r9, r4, r6, r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r0.concat(r5)     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.recordException(r1)     // Catch: java.lang.Throwable -> L4b
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L4b
            r0.sendUnsentReports()     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        La0:
            r9 = move-exception
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "Failed to read preferences file"
            r2 = 24
            p203jb.n.e(r0, r1, r9, r4, r2)     // Catch: java.lang.Throwable -> L4b
            E.a.e(r4)     // Catch: java.lang.Throwable -> L4b
            throw r9     // Catch: java.lang.Throwable -> L4b
        Lae:
            monitor-exit(r3)
            throw r9
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized void removeProfile(com.apple.android.music.storeapi.model.UserProfile r4) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.l.g(r4, r0)     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r3.store     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            r0.remove(r4)     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            r3.save()     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16 java.lang.Exception -> L18
            monitor-exit(r3)
            return
        L16:
            r4 = move-exception
            goto L2b
        L18:
            r4 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L16
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)     // Catch: java.lang.Throwable -> L16
            throw r4     // Catch: java.lang.Throwable -> L16
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L16
            throw r4
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() {
            r3 = this;
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r3 = r3.store     // Catch: java.lang.Exception -> L11
            com.apple.android.music.storeapi.stores.migrators.UserProfileStoreMigrator r0 = new com.apple.android.music.storeapi.stores.migrators.UserProfileStoreMigrator     // Catch: java.lang.Exception -> L11
            r0.<init>()     // Catch: java.lang.Exception -> L11
            java.util.ArrayList r0 = r0.convert()     // Catch: java.lang.Exception -> L11
            r3.setUserProfiles(r0)     // Catch: java.lang.Exception -> L11
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L11
            return
        L11:
            r3 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r0 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException
            java.lang.String r1 = r3.getLocalizedMessage()
            java.lang.String r2 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r3)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r3
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
            r7 = this;
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r7 = r7.store
            lb.a r0 = Oc.c.h()
            java.io.File r0 = r0.i()
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r1 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1a
            java.lang.String r1 = "unknown"
        L1a:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r0, r1)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".tmp"
            java.lang.String r4 = A.c.d(r1, r4)
            r3.<init>(r0, r4)
            java.io.File r4 = new java.io.File
            java.lang.String r5 = ".bak"
            java.lang.String r1 = A.c.d(r1, r5)
            r4.<init>(r0, r1)
            jb.n r0 = p203jb.n.f61073a
            r0.getClass()
            r2.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r0 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            monitor-enter(r0)
            com.google.gson.Gson r1 = p203jb.n.c()     // Catch: java.lang.Throwable -> Laf
            java.lang.Class<com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable> r5 = com.apple.android.music.storeapi.stores.UserProfileStore.UserProfileTable.class
            java.lang.String r7 = r1.toJson(r7, r5)     // Catch: java.lang.Throwable -> Laf
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Throwable -> Lb1
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r6 = "UTF_8"
            kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> Lb1
            byte[] r7 = r7.getBytes(r5)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r5)     // Catch: java.lang.Throwable -> Lb1
            r1.write(r7)     // Catch: java.lang.Throwable -> Lb1
            java.io.FileDescriptor r7 = r1.getFD()     // Catch: java.lang.Throwable -> Lb1
            r7.sync()     // Catch: java.lang.Throwable -> Lb1
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb1
            r1.close()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            boolean r7 = r2.exists()     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L89
            p203jb.n.b(r2, r4)     // Catch: java.lang.Exception -> L81 java.lang.Throwable -> L87
            goto L89
        L81:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            r7.getClass()     // Catch: java.lang.Throwable -> L87
            goto L89
        L87:
            r7 = move-exception
            goto Lc6
        L89:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            r7.getClass()     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            p203jb.n.a(r3, r2)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> L92
            goto L9f
        L92:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Atomic move failed"
            r4 = 16
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
        L9f:
            jb.n r7 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r7.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r7 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r7)     // Catch: java.lang.Throwable -> Laf
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r0)
            return
        Laf:
            r7 = move-exception
            goto Ld3
        Lb1:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r2 = move-exception
            Bd.c.g(r1, r7)     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
            throw r2     // Catch: java.lang.Throwable -> L87 java.lang.Exception -> Lb8
        Lb8:
            r7 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Failed to write temp file"
            r4 = 24
            p203jb.n.e(r1, r2, r7, r3, r4)     // Catch: java.lang.Throwable -> L87
            E.a.e(r3)     // Catch: java.lang.Throwable -> L87
            throw r7     // Catch: java.lang.Throwable -> L87
        Lc6:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Laf
            r1.getClass()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Path r1 = r3.toPath()     // Catch: java.lang.Throwable -> Laf
            java.nio.file.Files.deleteIfExists(r1)     // Catch: java.lang.Throwable -> Laf
            throw r7     // Catch: java.lang.Throwable -> Laf
        Ld3:
            monitor-exit(r0)
            throw r7
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized com.apple.android.music.storeapi.model.UserProfile userProfile(long r5) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r4.store     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2 = r1
            com.apple.android.music.storeapi.model.UserProfile r2 = (com.apple.android.music.storeapi.model.UserProfile) r2     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            long r2 = r2.getProfileDSID()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto Lb
            goto L26
        L21:
            r5 = move-exception
            goto L3c
        L23:
            r5 = move-exception
            goto L2a
        L25:
            r1 = 0
        L26:
            com.apple.android.music.storeapi.model.UserProfile r1 = (com.apple.android.music.storeapi.model.UserProfile) r1     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            monitor-exit(r4)
            return r1
        L2a:
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r6 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r5.getLocalizedMessage()     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L21
            r6.<init>(r0, r5)     // Catch: java.lang.Throwable -> L21
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r6)     // Catch: java.lang.Throwable -> L21
            throw r5     // Catch: java.lang.Throwable -> L21
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21
            throw r5
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface
    public synchronized java.util.List<com.apple.android.music.storeapi.model.UserProfile> userProfiles() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.storeapi.stores.UserProfileStore$UserProfileTable r0 = r4.store     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            java.util.ArrayList r0 = r0.getUserProfiles()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            java.util.List r0 = p042bi.v.M0(r0)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> Lf
            monitor-exit(r4)
            return r0
        Ld:
            r0 = move-exception
            goto L22
        Lf:
            r0 = move-exception
            com.apple.android.music.storeapi.stores.migrators.StoreApiLogException r1 = new com.apple.android.music.storeapi.stores.migrators.StoreApiLogException     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r0.getLocalizedMessage()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r3 = "getLocalizedMessage(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> Ld
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> Ld
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0     // Catch: java.lang.Throwable -> Ld
        L22:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }
}
