package X;

import O.D0;
import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f25333c;

    public /* synthetic */ r(Object obj, Serializable serializable, int i10) {
        this.f25331a = i10;
        this.f25332b = obj;
        this.f25333c = serializable;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f25331a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                C2677d c2677d = (C2677d) this.f25332b;
                boolean zL = Gj.f.l(c2677d, fFloatValue);
                char c10 = 0;
                if (c2677d.n().a() != D0.Vertical) {
                    if (((O1.n) this.f25333c) != O1.n.Ltr) {
                        zL = !zL;
                    }
                }
                int iH = c2677d.n().h();
                float fI = iH == 0 ? 0.0f : Gj.f.i(c2677d) / iH;
                float f10 = fI - ((int) fI);
                if (Math.abs(fFloatValue) >= c2677d.f25247q.A1(P.n.f15243a)) {
                    c10 = fFloatValue > 0.0f ? (char) 1 : (char) 2;
                }
                if (c10 == 0) {
                    fFloatValue2 = Math.abs(f10) > 0.5f ? fFloatValue3 : fFloatValue3;
                } else if (c10 != 1) {
                    if (c10 != 2) {
                        fFloatValue2 = 0.0f;
                    }
                }
                return Float.valueOf(fFloatValue2);
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj3;
                kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                kotlin.jvm.internal.l.g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                String kind = ((EditorialElement) this.f25333c).getKind();
                if (kind != null) {
                    bundle.putInt("key_parent_fc_kind", Integer.parseInt(kind));
                }
                ((p308oi.q) this.f25332b).invoke(num, entitiesInShelf, bundle);
                return Unit.f62964a;
        }
    }
}
