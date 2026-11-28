package p057cb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p042bi.v;
import p308oi.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 implements q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f36696a;

    /* JADX WARN: Multi-variable type inference failed */
    public F0(l<? super String, Unit> lVar) {
        this.f36696a = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, ClickEvent.ClickTargetType clickTargetType) {
        String id2;
        int iIntValue = num.intValue();
        List<? extends MediaEntity> entities = list;
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(clickTargetType, "<unused var>");
        MediaEntity mediaEntity = (MediaEntity) v.e0(iIntValue, entities);
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null) {
            this.f36696a.invoke(id2);
        }
        return Unit.f62964a;
    }
}
