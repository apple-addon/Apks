package Aa;

import E1.M;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f407b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f406a = i10;
        this.f407b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f407b;
        switch (this.f406a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                kotlin.jvm.internal.l.g(entities, "entities");
                kotlin.jvm.internal.l.g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                ((PathRoomFragment) obj4).onLockupClicked(iIntValue, entities, bundle);
                break;
            case 1:
                String title = (String) obj;
                String url = (String) obj2;
                int i10 = SettingsFragment.f49489Y;
                kotlin.jvm.internal.l.g(title, "title");
                kotlin.jvm.internal.l.g(url, "url");
                M9.p.p(M.g((SettingsFragment) obj4), R.id.webview_preference, p352r2.c.a(new Pair("webpage_title", title), new Pair("webpage_url", url), new Pair("webpage_javascript", (String) obj3)), null, null, 12);
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities2 = (List) obj2;
                ClickEvent.ClickTargetType targetType2 = (ClickEvent.ClickTargetType) obj3;
                int i11 = ConcertHubRoomFragment.f42801e;
                kotlin.jvm.internal.l.g(entities2, "entities");
                kotlin.jvm.internal.l.g(targetType2, "targetType");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType2.ordinal());
                ((ConcertHubRoomFragment) obj4).onLockupClicked(iIntValue2, entities2, bundle2);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                ClickEvent.ClickTargetType targetType3 = (ClickEvent.ClickTargetType) obj3;
                kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                kotlin.jvm.internal.l.g(targetType3, "targetType");
                Bundle bundle3 = new Bundle();
                bundle3.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType3.ordinal());
                ((p308oi.q) obj4).invoke(num, entitiesInShelf, bundle3);
                break;
        }
        return Unit.f62964a;
    }
}
