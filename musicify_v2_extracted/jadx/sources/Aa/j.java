package Aa;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import java.util.List;
import kotlin.Unit;
import p331q0.g1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f397b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f396a = i10;
        this.f397b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f397b;
        switch (this.f396a) {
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
                int iIntValue2 = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities2 = (List) obj2;
                ClickEvent.ClickTargetType targetType2 = (ClickEvent.ClickTargetType) obj3;
                kotlin.jvm.internal.l.g(entities2, "entities");
                kotlin.jvm.internal.l.g(targetType2, "targetType");
                Bundle bundle2 = new Bundle();
                bundle2.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType2.ordinal());
                Unit unit = Unit.f62964a;
                int i10 = SocialProfileRoomFragment.f50080c;
                ((SocialProfileRoomFragment) obj4).onLockupClicked(iIntValue2, entities2, bundle2);
                break;
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if (interfaceC6988n.s(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    g1.b((String) obj4, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 131070);
                } else {
                    interfaceC6988n.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
