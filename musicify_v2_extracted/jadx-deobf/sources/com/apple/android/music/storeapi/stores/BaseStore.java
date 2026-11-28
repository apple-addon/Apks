package com.apple.android.music.storeapi.stores;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003J#\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0003R\u001c\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u00100\u001a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/BaseStore;", "", "<init>", "()V", "", "existsJsonPreferenceFile", "()Z", "loadJsonPreferenceFile", "", "saveJsonPreferenceFile", "clearJsonPreferenceFile", "runMigration", "constructStore", "reset", "save", "reload", "Lkotlin/Function1;", "Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;", "callback", "setErrorListener", "(Loi/l;)V", "invokeErrorListeners", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "errorListeners", "Ljava/util/List;", "getErrorListeners", "()Ljava/util/List;", "StoreApiMigrationException", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseStore {
    private final String TAG = getClass().getSimpleName();
    private final List<InterfaceC21233l<AccountStore.Errors, Unit>> errorListeners = new ArrayList();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/BaseStore$StoreApiMigrationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "msg", "", "e", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class StoreApiMigrationException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreApiMigrationException(String msg, Throwable e10) {
            super(msg, e10);
            C19981l.m26525g(msg, "msg");
            C19981l.m26525g(e10, "e");
        }
    }

    public abstract void clearJsonPreferenceFile();

    public final void constructStore() {
        if (existsJsonPreferenceFile()) {
            reload();
            return;
        }
        try {
            runMigration();
            save();
        } catch (Exception e10) {
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiMigrationException("Migration failed. ", e10));
            throw e10;
        }
    }

    public abstract boolean existsJsonPreferenceFile();

    public final List<InterfaceC21233l<AccountStore.Errors, Unit>> getErrorListeners() {
        return this.errorListeners;
    }

    public final void invokeErrorListeners() {
        this.errorListeners.size();
        Iterator<T> it = this.errorListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC21233l) it.next()).invoke(AccountStore.Errors.FileNotFound);
        }
    }

    public abstract boolean loadJsonPreferenceFile();

    public final void reload() {
        if (loadJsonPreferenceFile()) {
            return;
        }
        invokeErrorListeners();
    }

    public final void reset() {
        clearJsonPreferenceFile();
        reload();
    }

    public abstract void runMigration();

    public final void save() {
        saveJsonPreferenceFile();
    }

    public abstract void saveJsonPreferenceFile();

    public void setErrorListener(InterfaceC21233l<? super AccountStore.Errors, Unit> callback) {
        C19981l.m26525g(callback, "callback");
        this.errorListeners.add(callback);
    }
}
