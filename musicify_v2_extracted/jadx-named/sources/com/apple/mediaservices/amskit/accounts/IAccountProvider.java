package com.apple.mediaservices.amskit.accounts;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\r\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00130\u0007H§@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u0006\u0010\r\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u000eJ&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u0006\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "", "createMediaAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "identity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getActiveMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "clientIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookieProvider", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "mediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalMediaAccount", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaAccounts", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAccount", "", "saveAccount", "option", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccountSaveOption", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IAccountProvider {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "", "<init>", "(Ljava/lang/String;I)V", "Update", "Create", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum AccountSaveOption {
        Update,
        Create;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<AccountSaveOption> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ Object saveAccount$default(IAccountProvider iAccountProvider, MediaAccount mediaAccount, AccountSaveOption accountSaveOption, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveAccount");
        }
        if ((i10 & 2) != 0) {
            accountSaveOption = AccountSaveOption.Update;
        }
        return iAccountProvider.saveAccount(mediaAccount, accountSaveOption, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default MediaAccount createMediaAccount(AccountIdentity identity) {
        C19981l.m26525g(identity, "identity");
        return new MediaAccount(identity, null, 2, 0 == true ? 1 : 0);
    }

    Object getActiveMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation);

    Object getCookieProvider(MediaAccount mediaAccount, Continuation<? super Expected<ICookieProvider>> continuation);

    Object getLocalMediaAccount(String str, Continuation<? super Expected<MediaAccount>> continuation);

    Object getMediaAccount(AccountIdentity accountIdentity, Continuation<? super Expected<MediaAccount>> continuation);

    Object getMediaAccounts(Continuation<? super Expected<List<MediaAccount>>> continuation);

    Object removeAccount(MediaAccount mediaAccount, Continuation<? super Expected<Unit>> continuation);

    Object saveAccount(MediaAccount mediaAccount, AccountSaveOption accountSaveOption, Continuation<? super Expected<Unit>> continuation);
}
