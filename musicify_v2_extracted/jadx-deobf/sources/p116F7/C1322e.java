package p116F7;

import android.content.Context;
import android.widget.Toast;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11018r0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.utils.C15585s;
import dk.C18173a;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p139G9.C1612g;
import p222K9.C3250g;
import p262M9.C3671p;
import p388Sa.C5798e0;
import p569bk.C10089a;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25549S;

/* JADX INFO: renamed from: F7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1322e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4007a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4008b;

    public /* synthetic */ C1322e(C1612g c1612g, Map map) {
        this.f4007a = 1;
        this.f4008b = map;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f4008b;
        switch (this.f4007a) {
            case 0:
                return ((AlbumViewModel) obj2).handleAlbumResponse((MediaApiResponse) obj);
            case 1:
                AddOperation addOperation = (AddOperation) obj;
                C19981l.m26525g(addOperation, "addOperation");
                String catalogId = addOperation.getCatalogId();
                if (catalogId == null && (catalogId = addOperation.getCloudID()) == null) {
                    addOperation.toString();
                    return null;
                }
                String str = catalogId;
                MediaEntity mediaEntity = (MediaEntity) ((Map) obj2).get(str);
                if (mediaEntity == null) {
                    addOperation.toString();
                    return null;
                }
                String itemUUID = addOperation.getItemUUID();
                if (itemUUID == null) {
                    itemUUID = UUID.randomUUID().toString();
                    C19981l.m26524f(itemUUID, "toString(...)");
                }
                String str2 = itemUUID;
                String positionUUID = addOperation.getPositionUUID();
                if (positionUUID == null) {
                    positionUUID = UUID.randomUUID().toString();
                    C19981l.m26524f(positionUUID, "toString(...)");
                }
                return new C3250g(str2, positionUUID, str, mediaEntity.getPersistentId(), mediaEntity);
            case 2:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((C10089a) obj2).getClass();
                buildSerialDescriptor.f58452b = C10085x.f36819a;
                return Unit.f64582a;
            case 3:
                C25549S DisposableEffect = (C25549S) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C13332c.m16938i((PlaylistEditCoverFragment) obj2, null);
                return new C11018r0();
            case 4:
                C5798e0 subscription = (C5798e0) obj;
                int i10 = AccountSettingsSubscriptionFragment.f50647h;
                C19981l.m26525g(subscription, "subscription");
                String str3 = subscription.f19530a;
                if (str3 != null) {
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                    accountSettingsSubscriptionFragment.f50650c = true;
                    C3671p.m5699p(C0953M.m1666g(accountSettingsSubscriptionFragment), R.id.settings_manage_subscription, C22902c.m29230a(new Pair("show_subscription_detail", str3)), null, null, 12);
                }
                return Unit.f64582a;
            case 5:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj2;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    Toast.makeText(context, internalDebugSettingsFragment.getString(R.string.debug_settings_libraryaudit_executing, bool), 0).show();
                }
                C15585s c15585sM19476a = C15585s.f52788c.m19476a();
                C15585s.a auditSource = C15585s.a.DEBUG_SETTINGS;
                C19981l.m26525g(auditSource, "auditSource");
                c15585sM19476a.m19475f(auditSource, -1L, zBooleanValue);
                return Unit.f64582a;
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C1322e(Object obj, int i10) {
        this.f4007a = i10;
        this.f4008b = obj;
    }
}
