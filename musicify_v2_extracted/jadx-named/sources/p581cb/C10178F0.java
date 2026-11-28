package p581cb;

import bi.C10083v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: cb.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10178F0 implements InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f37269a;

    /* JADX WARN: Multi-variable type inference failed */
    public C10178F0(InterfaceC21233l<? super String, Unit> interfaceC21233l) {
        this.f37269a = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, ClickEvent.ClickTargetType clickTargetType) {
        String id2;
        int iIntValue = num.intValue();
        List<? extends MediaEntity> entities = list;
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(clickTargetType, "<unused var>");
        MediaEntity mediaEntity = (MediaEntity) C10083v.m14449e0(iIntValue, entities);
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null) {
            this.f37269a.invoke(id2);
        }
        return Unit.f64582a;
    }
}
