package p010Aa;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;
import p822q0.C21800g1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Aa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0104j implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f361b;

    public /* synthetic */ C0104j(Object obj, int i10) {
        this.f360a = i10;
        this.f361b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f361b;
        switch (this.f360a) {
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
                int iIntValue2 = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities2 = (List) obj2;
                ClickEvent.ClickTargetType targetType2 = (ClickEvent.ClickTargetType) obj3;
                C19981l.m26525g(entities2, "entities");
                C19981l.m26525g(targetType2, "targetType");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType2.ordinal());
                Unit unit = Unit.f64582a;
                int i10 = SocialProfileRoomFragment.f51451c;
                ((SocialProfileRoomFragment) obj4).onLockupClicked(iIntValue2, entities2, bundle2);
                break;
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (interfaceC25604n.mo31829s(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    C21800g1.m28487b((String) obj4, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 131070);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
