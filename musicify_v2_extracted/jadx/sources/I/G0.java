package I;

import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import p446w0.C6472p1;
import p446w0.Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6607c;

    public /* synthetic */ G0(Object obj, int i10, Object obj2) {
        this.f6605a = i10;
        this.f6606b = obj;
        this.f6607c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6607c;
        Object obj3 = this.f6606b;
        switch (this.f6605a) {
            case 0:
                return new M0((C0) obj3, (C0.a) obj2);
            case 1:
                ((MediatorLiveData) obj3).setValue(((p308oi.l) obj2).invoke(obj));
                return Unit.f62964a;
            case 2:
                int i10 = AccountSettingsSubscriptionFragment.f49278h;
                ((AccountSettingsSubscriptionFragment) obj3).u1((ManageSubscriptionsBaseVM) obj2);
                return Unit.f62964a;
            default:
                List list = (List) obj;
                Long l = (Long) list.get(0);
                Long l10 = (Long) list.get(1);
                Long l11 = (Long) list.get(2);
                Object obj4 = list.get(3);
                kotlin.jvm.internal.l.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = list.get(4);
                kotlin.jvm.internal.l.e(obj5, "null cannot be cast to non-null type kotlin.Int");
                p425ui.f fVar = new p425ui.f(iIntValue, ((Integer) obj5).intValue(), 1);
                Object obj6 = list.get(5);
                kotlin.jvm.internal.l.e(obj6, "null cannot be cast to non-null type kotlin.Int");
                return new C6472p1(l, l10, l11, fVar, ((Integer) obj6).intValue(), (Z3) obj3, (Locale) obj2);
        }
    }
}
