package com.apple.android.music.storeapi.stores.interfaces;

import bi.C10076o;
import com.apple.android.music.storeapi.model.Account;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1732w;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0001\u001bJ\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0010\u001a\u00020\tH&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&J\u0012\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H&J\u0012\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0018\u001a\u00020\u0014H&J\b\u0010\u0019\u001a\u00020\u0014H&J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;", "", "accounts", "", "Lcom/apple/android/music/storeapi/model/Account;", "account", AccountProperties.DSID, "", "addAccount", "", "removeAccount", "setSignedOutDsid", "signedOutDsid", "()Ljava/lang/Long;", "activeAccount", "markActive", "clearActive", "isLoggedIn", "", "userEmail", "", "userName", "storeFrontId", "userInitials", "userFirstName", "userLastName", "shouldSwapNameOrder", "StoreFrontID", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface AccountStoreInterface {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        public static boolean shouldSwapNameOrder(AccountStoreInterface accountStoreInterface) {
            return accountStoreInterface.shouldSwapNameOrder(C0767v.m1394e().m26799k());
        }

        public static /* synthetic */ String userInitials$default(AccountStoreInterface accountStoreInterface, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: userInitials");
            }
            if ((i10 & 1) != 0) {
                str = C0767v.m1394e().m26799k();
            }
            return accountStoreInterface.userInitials(str);
        }

        public static /* synthetic */ String userName$default(AccountStoreInterface accountStoreInterface, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: userName");
            }
            if ((i10 & 1) != 0) {
                str = C0767v.m1394e().m26799k();
            }
            return accountStoreInterface.userName(str);
        }

        public static boolean shouldSwapNameOrder(AccountStoreInterface accountStoreInterface, String storeFrontId) {
            C19981l.m26525g(storeFrontId, "storeFrontId");
            ArrayList arrayListM14386p = C10076o.m14386p(StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), StoreFrontID.STOREFRONTID_JAPAN.getStoreFrontId(), StoreFrontID.STOREFRONTID_KOREA.getStoreFrontId(), StoreFrontID.STOREFRONTID_TAIWAN.getStoreFrontId(), StoreFrontID.STOREFRONTID_HONGKONG.getStoreFrontId());
            if (!arrayListM14386p.isEmpty()) {
                Iterator it = arrayListM14386p.iterator();
                while (it.hasNext()) {
                    if (C1732w.m2973E(storeFrontId, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;", "", "storeFrontId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStoreFrontId", "()Ljava/lang/String;", "STOREFRONTID_TURKEY", "STOREFRONTID_ISRAEL", "STOREFRONTID_SOUTHAFRICA", "STOREFRONTID_KOREA", "STOREFRONTID_CHINA", "STOREFRONTID_TAIWAN", "STOREFRONTID_JAPAN", "STOREFRONTID_US", "STOREFRONTID_GREECE", "STOREFRONTID_HONGKONG", "STOREFRONTID_UK", "STOREFRONTID_AUSTRALIA", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum StoreFrontID {
        STOREFRONTID_TURKEY("143480"),
        STOREFRONTID_ISRAEL("143491"),
        STOREFRONTID_SOUTHAFRICA("143472"),
        STOREFRONTID_KOREA("143466"),
        STOREFRONTID_CHINA("143465"),
        STOREFRONTID_TAIWAN("143470"),
        STOREFRONTID_JAPAN("143462"),
        STOREFRONTID_US("143441"),
        STOREFRONTID_GREECE("143448"),
        STOREFRONTID_HONGKONG("143463"),
        STOREFRONTID_UK("143444"),
        STOREFRONTID_AUSTRALIA("143460");

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final String storeFrontId;

        StoreFrontID(String str) {
            this.storeFrontId = str;
        }

        public static InterfaceC18961a<StoreFrontID> getEntries() {
            return $ENTRIES;
        }

        public final String getStoreFrontId() {
            return this.storeFrontId;
        }
    }

    Account account(long dsid);

    List<Account> accounts();

    Account activeAccount();

    void addAccount(Account account);

    void clearActive();

    long dsid();

    boolean isLoggedIn();

    void markActive(Account account);

    void removeAccount(Account account);

    void setSignedOutDsid(long dsid);

    boolean shouldSwapNameOrder();

    boolean shouldSwapNameOrder(String storeFrontId);

    Long signedOutDsid();

    String userEmail();

    String userFirstName();

    String userInitials(String storeFrontId);

    String userLastName();

    String userName(String storeFrontId);
}
