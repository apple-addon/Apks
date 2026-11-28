package p170I;

import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p920w0.C24167p1;
import p920w0.InterfaceC24042Z3;

/* JADX INFO: renamed from: I.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2054G0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6670a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6671b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6672c;

    public /* synthetic */ C2054G0(Object obj, int i10, Object obj2) {
        this.f6670a = i10;
        this.f6671b = obj;
        this.f6672c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6672c;
        Object obj3 = this.f6671b;
        switch (this.f6670a) {
            case 0:
                return new C2066M0((C2046C0) obj3, (C2046C0.a) obj2);
            case 1:
                ((MediatorLiveData) obj3).setValue(((InterfaceC21233l) obj2).invoke(obj));
                return Unit.f64582a;
            case 2:
                int i10 = AccountSettingsSubscriptionFragment.f50647h;
                ((AccountSettingsSubscriptionFragment) obj3).m18987u1((ManageSubscriptionsBaseVM) obj2);
                return Unit.f64582a;
            default:
                List list = (List) obj;
                Long l = (Long) list.get(0);
                Long l10 = (Long) list.get(1);
                Long l11 = (Long) list.get(2);
                Object obj4 = list.get(3);
                C19981l.m26523e(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = list.get(4);
                C19981l.m26523e(obj5, "null cannot be cast to non-null type kotlin.Int");
                C23535f c23535f = new C23535f(iIntValue, ((Integer) obj5).intValue(), 1);
                Object obj6 = list.get(5);
                C19981l.m26523e(obj6, "null cannot be cast to non-null type kotlin.Int");
                return new C24167p1(l, l10, l11, c23535f, ((Integer) obj6).intValue(), (InterfaceC24042Z3) obj3, (Locale) obj2);
        }
    }
}
