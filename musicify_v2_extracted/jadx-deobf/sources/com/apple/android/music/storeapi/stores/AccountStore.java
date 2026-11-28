package com.apple.android.music.storeapi.stores;

import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.storeapi.stores.migrators.AccountStoreMigrator;
import com.apple.android.music.storeapi.stores.migrators.StoreApiLogException;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0002c;
import p035Bd.C0354c;
import p087E.C0911a;
import p170I.C2050E0;
import p306Oc.C4446c;
import p679hi.InterfaceC18961a;
import p713jb.C19489n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002:\u0002()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\fH\u0016J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\b\u0010\"\u001a\u00020\u0006H\u0016J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0017J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\r¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore;", "Lcom/apple/android/music/storeapi/stores/BaseStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "store", "Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;", "signedOutDsid", "", "Ljava/lang/Long;", "existsJsonPreferenceFile", "", "loadJsonPreferenceFile", "saveJsonPreferenceFile", "", "clearJsonPreferenceFile", "runMigration", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", AccountProperties.DSID, "addAccount", "setSignedOutDsid", "()Ljava/lang/Long;", "removeAccount", "activeAccount", "markActive", "clearActive", "isLoggedIn", "userEmail", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "Errors", "AccountTable", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountStore extends BaseStore implements AccountStoreInterface {
    private Long signedOutDsid;
    private final String TAG = "AccountStore";
    private AccountTable store = new AccountTable();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;", "", "<init>", "()V", "accounts", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/Account;", "Lkotlin/collections/ArrayList;", "getAccounts", "()Ljava/util/ArrayList;", "setAccounts", "(Ljava/util/ArrayList;)V", "activeAccount", "", "getActiveAccount", "()Ljava/lang/Integer;", "setActiveAccount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AccountTable {
        private ArrayList<Account> accounts = new ArrayList<>();
        private Integer activeAccount;

        public final ArrayList<Account> getAccounts() {
            return this.accounts;
        }

        public final Integer getActiveAccount() {
            return this.activeAccount;
        }

        public final void setAccounts(ArrayList<Account> arrayList) {
            C19981l.m26525g(arrayList, "<set-?>");
            this.accounts = arrayList;
        }

        public final void setActiveAccount(Integer num) {
            this.activeAccount = num;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/AccountStore$Errors;", "", "<init>", "(Ljava/lang/String;I)V", "FileNotFound", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Errors {
        FileNotFound;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Errors> getEntries() {
            return $ENTRIES;
        }
    }

    public AccountStore() {
        constructStore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addAccount$lambda$8$lambda$6(Account account, Account it) {
        C19981l.m26525g(it, "it");
        return it.getDsid() == account.getDsid();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized Account account(long dsid) {
        Object next;
        try {
            try {
                Iterator<T> it = this.store.getAccounts().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Account) next).getDsid() != dsid);
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Account) next;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized List<Account> accounts() {
        try {
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return this.store.getAccounts();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized Account activeAccount() {
        Integer activeAccount;
        try {
            activeAccount = this.store.getActiveAccount();
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return activeAccount != null ? (Account) C10083v.m14449e0(activeAccount.intValue(), this.store.getAccounts()) : null;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void addAccount(Account account) {
        try {
            C19981l.m26525g(account, "account");
            try {
                C10080s.m14407K(this.store.getAccounts(), new C2050E0(account, 7));
                account.toString();
                this.store.getAccounts().add(account);
                AccountTable accountTable = this.store;
                Iterator<Account> it = accountTable.getAccounts().iterator();
                int i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (it.next().getActive()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                accountTable.setActiveAccount(Integer.valueOf(i10));
                this.signedOutDsid = null;
                save();
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void clearActive() {
        try {
            try {
                Account accountActiveAccount = activeAccount();
                if (accountActiveAccount != null) {
                    accountActiveAccount.setActive(false);
                }
                this.store.setActiveAccount(null);
                save();
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void clearJsonPreferenceFile() {
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(AccountTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        synchronized (AccountTable.class) {
            file.delete();
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized long dsid() {
        Account accountActiveAccount;
        try {
            accountActiveAccount = activeAccount();
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return accountActiveAccount != null ? accountActiveAccount.getDsid() : 0L;
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean existsJsonPreferenceFile() {
        boolean zExists;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(AccountTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (AccountTable.class) {
            zExists = file.exists();
        }
        return zExists;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized boolean isLoggedIn() {
        try {
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
        return dsid() != 0;
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public boolean loadJsonPreferenceFile() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = AccountTable.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(AccountTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (AccountTable.class) {
            try {
                if (file.exists()) {
                    try {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        String strM26884j = C20405d.m26884j(file, UTF_8);
                        if (strM26884j.length() == 0) {
                            file.getAbsolutePath();
                        } else {
                            try {
                                Object objFromJson = C19489n.m25845c().fromJson(strM26884j, (Class<Object>) AccountTable.class);
                                if (objFromJson != null) {
                                    objNewInstance = objFromJson;
                                }
                            } catch (Exception e10) {
                                C19489n.f62662a.getClass();
                                C19489n.m25846d("Failed to parse JSON", e10, file, true, strM26884j);
                                FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strM26884j), e10));
                                FirebaseCrashlytics.getInstance().sendUnsentReports();
                                C0911a.m1573e(file);
                                throw e10;
                            }
                        }
                    } catch (Exception e11) {
                        C19489n.m25847e(C19489n.f62662a, "Failed to read preferences file", e11, file, 24);
                        C0911a.m1573e(file);
                        throw e11;
                    }
                } else {
                    file.getAbsolutePath();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AccountTable accountTable = (AccountTable) objNewInstance;
        if (accountTable == null) {
            return false;
        }
        this.store = accountTable;
        return true;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void markActive(Account account) {
        try {
            C19981l.m26525g(account, "account");
            try {
                Iterator<Account> it = this.store.getAccounts().iterator();
                int i10 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i10 = -1;
                        break;
                    } else if (it.next().getDsid() == account.getDsid()) {
                        break;
                    } else {
                        i10++;
                    }
                }
                Account account2 = (Account) C10083v.m14449e0(i10, this.store.getAccounts());
                if (account2 != null) {
                    account2.setActive(true);
                    this.store.setActiveAccount(Integer.valueOf(i10));
                    save();
                }
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized void removeAccount(Account account) {
        try {
            C19981l.m26525g(account, "account");
            try {
                account.toString();
                this.store.getAccounts().remove(account);
                if (account.getActive()) {
                    this.store.setActiveAccount(null);
                }
                save();
                Unit unit = Unit.f64582a;
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
                BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
                throw e10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void runMigration() throws Exception {
        ArrayList<Account> arrayListConvert = new AccountStoreMigrator().convert();
        try {
            this.store.setAccounts(arrayListConvert);
            AccountTable accountTable = this.store;
            Iterator<Account> it = arrayListConvert.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (it.next().getActive()) {
                    accountTable.setActiveAccount(Integer.valueOf(i10));
                    Unit unit = Unit.f64582a;
                }
                i10++;
            }
            i10 = -1;
            accountTable.setActiveAccount(Integer.valueOf(i10));
            Unit unit2 = Unit.f64582a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.BaseStore
    public void saveJsonPreferenceFile() {
        AccountTable accountTable = this.store;
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(AccountTable.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        String strConcat = strMo26515i.concat(".json");
        File file = new File(fileM26784i, strConcat);
        File file2 = new File(fileM26784i, C0002c.m10d(strConcat, ".tmp"));
        File file3 = new File(fileM26784i, C0002c.m10d(strConcat, ".bak"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (AccountTable.class) {
            String json = C19489n.m25845c().toJson(accountTable, AccountTable.class);
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        C19981l.m26522d(json);
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        byte[] bytes = json.getBytes(UTF_8);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        fileOutputStream.getFD().sync();
                        Unit unit = Unit.f64582a;
                        fileOutputStream.close();
                        if (file.exists()) {
                            try {
                                C19489n.m25844b(file, file3);
                            } catch (Exception unused) {
                                C19489n.f62662a.getClass();
                            }
                            try {
                                C19489n.f62662a.getClass();
                                C19489n.m25843a(file2, file);
                            } catch (Exception e10) {
                                C19489n.m25847e(C19489n.f62662a, "Atomic move failed", e10, file2, 16);
                                C0911a.m1573e(file2);
                            }
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit2 = Unit.f64582a;
                        } else {
                            C19489n.f62662a.getClass();
                            C19489n.m25843a(file2, file);
                            C19489n.f62662a.getClass();
                            Files.deleteIfExists(file2.toPath());
                            Unit unit3 = Unit.f64582a;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e11) {
                    C19489n.m25847e(C19489n.f62662a, "Failed to write temp file", e11, file2, 24);
                    C0911a.m1573e(file2);
                    throw e11;
                }
            } catch (Throwable th4) {
                C19489n.f62662a.getClass();
                Files.deleteIfExists(file2.toPath());
                throw th4;
            }
            throw th;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public void setSignedOutDsid(long dsid) throws Exception {
        try {
            this.signedOutDsid = Long.valueOf(dsid);
            Unit unit = Unit.f64582a;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder() {
        return AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(this);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public Long signedOutDsid() throws Exception {
        try {
            return this.signedOutDsid;
        } catch (Exception e10) {
            String localizedMessage = e10.getLocalizedMessage();
            C19981l.m26524f(localizedMessage, "getLocalizedMessage(...)");
            BaseStoreKt.reportThrowableToCrashlytics(new StoreApiLogException(localizedMessage, e10));
            throw e10;
        }
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized String userEmail() {
        String id2;
        try {
            Account accountActiveAccount = activeAccount();
            if (accountActiveAccount == null || (id2 = accountActiveAccount.getId()) == null) {
                id2 = "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return id2;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized String userFirstName() {
        String firstName;
        try {
            Account accountActiveAccount = activeAccount();
            if (accountActiveAccount == null || (firstName = accountActiveAccount.getFirstName()) == null) {
                firstName = "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return firstName;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized String userInitials(String storeFrontId) {
        String strSubstring;
        String str;
        String lastName;
        String firstName;
        String strSubstring2;
        String firstName2;
        String lastName2;
        try {
            C19981l.m26525g(storeFrontId, "storeFrontId");
            Account accountActiveAccount = activeAccount();
            String strSubstring3 = null;
            if (shouldSwapNameOrder(storeFrontId)) {
                if (accountActiveAccount == null || (lastName2 = accountActiveAccount.getLastName()) == null) {
                    strSubstring2 = null;
                } else {
                    strSubstring2 = lastName2.substring(0, 1);
                    C19981l.m26524f(strSubstring2, "substring(...)");
                }
                if (accountActiveAccount != null && (firstName2 = accountActiveAccount.getFirstName()) != null) {
                    strSubstring3 = firstName2.substring(0, 1);
                    C19981l.m26524f(strSubstring3, "substring(...)");
                }
                str = strSubstring2 + strSubstring3;
            } else {
                if (accountActiveAccount == null || (firstName = accountActiveAccount.getFirstName()) == null) {
                    strSubstring = null;
                } else {
                    strSubstring = firstName.substring(0, 1);
                    C19981l.m26524f(strSubstring, "substring(...)");
                }
                if (accountActiveAccount != null && (lastName = accountActiveAccount.getLastName()) != null) {
                    strSubstring3 = lastName.substring(0, 1);
                    C19981l.m26524f(strSubstring3, "substring(...)");
                }
                str = strSubstring + strSubstring3;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return str;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized String userLastName() {
        String lastName;
        try {
            Account accountActiveAccount = activeAccount();
            if (accountActiveAccount == null || (lastName = accountActiveAccount.getLastName()) == null) {
                lastName = "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return lastName;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public synchronized String userName(String storeFrontId) {
        String str;
        try {
            C19981l.m26525g(storeFrontId, "storeFrontId");
            Account accountActiveAccount = activeAccount();
            if (shouldSwapNameOrder(storeFrontId)) {
                str = (accountActiveAccount != null ? accountActiveAccount.getLastName() : null) + (accountActiveAccount != null ? accountActiveAccount.getFirstName() : null);
            } else {
                str = (accountActiveAccount != null ? accountActiveAccount.getFirstName() : null) + " " + (accountActiveAccount != null ? accountActiveAccount.getLastName() : null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return str;
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface
    public boolean shouldSwapNameOrder(String str) {
        return AccountStoreInterface.DefaultImpls.shouldSwapNameOrder(this, str);
    }
}
