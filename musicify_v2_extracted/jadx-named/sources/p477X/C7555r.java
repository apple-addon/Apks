package p477X;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1715f;
import p293O.EnumC4150D0;
import p295O1.EnumC4300n;
import p314P.C4553n;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: X.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7555r implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25673a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25674b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f25675c;

    public /* synthetic */ C7555r(Object obj, Serializable serializable, int i10) {
        this.f25673a = i10;
        this.f25674b = obj;
        this.f25675c = serializable;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f25673a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                C7541d c7541d = (C7541d) this.f25674b;
                boolean zM2926l = C1715f.m2926l(c7541d, fFloatValue);
                char c10 = 0;
                if (c7541d.m9985n().mo9965a() != EnumC4150D0.Vertical) {
                    if (((EnumC4300n) this.f25675c) != EnumC4300n.Ltr) {
                        zM2926l = !zM2926l;
                    }
                }
                int iMo9970h = c7541d.m9985n().mo9970h();
                float fM2923i = iMo9970h == 0 ? 0.0f : C1715f.m2923i(c7541d) / iMo9970h;
                float f10 = fM2923i - ((int) fM2923i);
                if (Math.abs(fFloatValue) >= c7541d.f25586q.mo6312A1(C4553n.f15432a)) {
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
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                C19981l.m26525g(targetType, "targetType");
                Bundle bundle = new Bundle();
                bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                String kind = ((EditorialElement) this.f25675c).getKind();
                if (kind != null) {
                    bundle.putInt("key_parent_fc_kind", Integer.parseInt(kind));
                }
                ((InterfaceC21238q) this.f25674b).invoke(num, entitiesInShelf, bundle);
                return Unit.f64582a;
        }
    }
}
