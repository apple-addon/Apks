package p010Aa;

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
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21238q;
import p843r2.C22902c;

/* JADX INFO: renamed from: Aa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0108n implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f371b;

    public /* synthetic */ C0108n(Object obj, int i10) {
        this.f370a = i10;
        this.f371b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f371b;
        switch (this.f370a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                C19981l.m26525g(entities, "entities");
                C19981l.m26525g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                ((PathRoomFragment) obj4).onLockupClicked(iIntValue, entities, bundle);
                break;
            case 1:
                String title = (String) obj;
                String url = (String) obj2;
                int i10 = SettingsFragment.f50859Y;
                C19981l.m26525g(title, "title");
                C19981l.m26525g(url, "url");
                C3671p.m5699p(C0953M.m1666g((SettingsFragment) obj4), R.id.webview_preference, C22902c.m29230a(new Pair("webpage_title", title), new Pair("webpage_url", url), new Pair("webpage_javascript", (String) obj3)), null, null, 12);
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities2 = (List) obj2;
                ClickEvent.ClickTargetType targetType2 = (ClickEvent.ClickTargetType) obj3;
                int i11 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(entities2, "entities");
                C19981l.m26525g(targetType2, "targetType");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType2.ordinal());
                ((ConcertHubRoomFragment) obj4).onLockupClicked(iIntValue2, entities2, bundle2);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                ClickEvent.ClickTargetType targetType3 = (ClickEvent.ClickTargetType) obj3;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                C19981l.m26525g(targetType3, "targetType");
                Bundle bundle3 = new Bundle();
                bundle3.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType3.ordinal());
                ((InterfaceC21238q) obj4).invoke(num, entitiesInShelf, bundle3);
                break;
        }
        return Unit.f64582a;
    }
}
