package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003J#\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0003R\u001c\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u00100\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/apple/android/music/storeapi/stores/BaseStore;", "", "<init>", "()V", "", "existsJsonPreferenceFile", "()Z", "loadJsonPreferenceFile", "", "saveJsonPreferenceFile", "clearJsonPreferenceFile", "runMigration", "constructStore", "reset", "save", "reload", "Lkotlin/Function1;", "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;", "callback", "setErrorListener", "(Loi/l;)V", "invokeErrorListeners", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "errorListeners", "Ljava/util/List;", "getErrorListeners", "()Ljava/util/List;", "StoreApiMigrationException", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseStore {
    private final java.lang.String TAG;
    private final java.util.List<p308oi.l<com.apple.android.music.storeapi.stores.AccountStore.Errors, kotlin.Unit>> errorListeners;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/stores/BaseStore$StoreApiMigrationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "msg", "", "e", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StoreApiMigrationException extends java.lang.RuntimeException {
        public StoreApiMigrationException(java.lang.String r2, java.lang.Throwable r3) {
                r1 = this;
                java.lang.String r0 = "msg"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r2, r3)
                return
        }
    }

    public BaseStore() {
            r1 = this;
            r1.<init>()
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.TAG = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.errorListeners = r0
            return
    }

    public abstract void clearJsonPreferenceFile();

    public final void constructStore() {
            r2 = this;
            boolean r0 = r2.existsJsonPreferenceFile()
            if (r0 == 0) goto La
            r2.reload()
            return
        La:
            r2.runMigration()     // Catch: java.lang.Exception -> L11
            r2.save()     // Catch: java.lang.Exception -> L11
            return
        L11:
            r2 = move-exception
            com.apple.android.music.storeapi.stores.BaseStore$StoreApiMigrationException r0 = new com.apple.android.music.storeapi.stores.BaseStore$StoreApiMigrationException
            java.lang.String r1 = "Migration failed. "
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.stores.BaseStoreKt.reportThrowableToCrashlytics(r0)
            throw r2
    }

    public abstract boolean existsJsonPreferenceFile();

    public final java.util.List<p308oi.l<com.apple.android.music.storeapi.stores.AccountStore.Errors, kotlin.Unit>> getErrorListeners() {
            r0 = this;
            java.util.List<oi.l<com.apple.android.music.storeapi.stores.AccountStore$Errors, kotlin.Unit>> r0 = r0.errorListeners
            return r0
    }

    public final void invokeErrorListeners() {
            r2 = this;
            java.util.List<oi.l<com.apple.android.music.storeapi.stores.AccountStore$Errors, kotlin.Unit>> r0 = r2.errorListeners
            r0.size()
            java.util.List<oi.l<com.apple.android.music.storeapi.stores.AccountStore$Errors, kotlin.Unit>> r2 = r2.errorListeners
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.next()
            oi.l r0 = (p308oi.l) r0
            com.apple.android.music.storeapi.stores.AccountStore$Errors r1 = com.apple.android.music.storeapi.stores.AccountStore.Errors.FileNotFound
            r0.invoke(r1)
            goto Ld
        L1f:
            return
    }

    public abstract boolean loadJsonPreferenceFile();

    public final void reload() {
            r1 = this;
            boolean r0 = r1.loadJsonPreferenceFile()
            if (r0 != 0) goto L9
            r1.invokeErrorListeners()
        L9:
            return
    }

    public final void reset() {
            r0 = this;
            r0.clearJsonPreferenceFile()
            r0.reload()
            return
    }

    public abstract void runMigration();

    public final void save() {
            r0 = this;
            r0.saveJsonPreferenceFile()
            return
    }

    public abstract void saveJsonPreferenceFile();

    public void setErrorListener(p308oi.l<? super com.apple.android.music.storeapi.stores.AccountStore.Errors, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<oi.l<com.apple.android.music.storeapi.stores.AccountStore$Errors, kotlin.Unit>> r1 = r1.errorListeners
            r1.add(r2)
            return
    }
}
