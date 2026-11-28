package F7;

import E1.M;
import Sa.e0;
import android.content.Context;
import android.widget.Toast;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3315r0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.utils.C4172s;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import p447w1.L;
import p506z0.S;

/* JADX INFO: renamed from: F7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1126e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3995b;

    public /* synthetic */ C1126e(G9.g gVar, Map map) {
        this.f3994a = 1;
        this.f3995b = map;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f3995b;
        switch (this.f3994a) {
            case 0:
                return ((AlbumViewModel) obj2).handleAlbumResponse((MediaApiResponse) obj);
            case 1:
                AddOperation addOperation = (AddOperation) obj;
                kotlin.jvm.internal.l.g(addOperation, "addOperation");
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
                    kotlin.jvm.internal.l.f(itemUUID, "toString(...)");
                }
                String str2 = itemUUID;
                String positionUUID = addOperation.getPositionUUID();
                if (positionUUID == null) {
                    positionUUID = UUID.randomUUID().toString();
                    kotlin.jvm.internal.l.f(positionUUID, "toString(...)");
                }
                return new K9.g(str2, positionUUID, str, mediaEntity.getPersistentId(), mediaEntity);
            case 2:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ((p044bk.a) obj2).getClass();
                buildSerialDescriptor.f56941b = p042bi.x.f36258a;
                return Unit.f62964a;
            case 3:
                S DisposableEffect = (S) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                com.apple.android.music.metrics.c.i((PlaylistEditCoverFragment) obj2, null);
                return new C3315r0();
            case 4:
                e0 subscription = (e0) obj;
                int i10 = AccountSettingsSubscriptionFragment.f49278h;
                kotlin.jvm.internal.l.g(subscription, "subscription");
                String str3 = subscription.f19283a;
                if (str3 != null) {
                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                    accountSettingsSubscriptionFragment.f49281c = true;
                    M9.p.p(M.g(accountSettingsSubscriptionFragment), R.id.settings_manage_subscription, p352r2.c.a(new Pair("show_subscription_detail", str3)), null, null, 12);
                }
                return Unit.f62964a;
            case 5:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                int i11 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj2;
                Context context = internalDebugSettingsFragment.getContext();
                if (context != null) {
                    Toast.makeText(context, internalDebugSettingsFragment.getString(R.string.debug_settings_libraryaudit_executing, bool), 0).show();
                }
                C4172s c4172sA = C4172s.f51405c.a();
                C4172s.a auditSource = C4172s.a.DEBUG_SETTINGS;
                kotlin.jvm.internal.l.g(auditSource, "auditSource");
                c4172sA.f(auditSource, -1L, zBooleanValue);
                return Unit.f62964a;
            default:
                L semantics = (L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C1126e(Object obj, int i10) {
        this.f3994a = i10;
        this.f3995b = obj;
    }
}
