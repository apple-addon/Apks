package p377S;

import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1199a;
import p424U5.C6634S;
import p757m1.AbstractC20556y0;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5552P0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18891b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18892c;

    public /* synthetic */ C5552P0(Object obj, int i10, Object obj2) {
        this.f18890a = i10;
        this.f18891b = obj;
        this.f18892c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18890a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C5554Q0 c5554q0 = (C5554Q0) this.f18891b;
                boolean z10 = c5554q0.f18899U;
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) this.f18892c;
                if (z10) {
                    AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, aVar.mo6324x0(c5554q0.f18895L), aVar.mo6324x0(c5554q0.f18896M));
                } else {
                    aVar.m27094h(abstractC20556y0, aVar.mo6324x0(c5554q0.f18895L), aVar.mo6324x0(c5554q0.f18896M), 0.0f);
                }
                return Unit.f64582a;
            case 1:
                return RestrictionsSettingsViewModel.getPreferenceItems$lambda$4((InterfaceC21233l) this.f18891b, (RestrictionsSettingsViewModel) this.f18892c, ((Boolean) obj).booleanValue());
            default:
                C1199a<String, List<String>> _tmpMap = (C1199a) obj;
                C19981l.m26525g(_tmpMap, "_tmpMap");
                ((C6634S) this.f18891b).m8991D((InterfaceC21050a) this.f18892c, _tmpMap);
                return Unit.f64582a;
        }
    }
}
