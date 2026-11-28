package p477X;

import androidx.lifecycle.AbstractC9138H;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import p149Gj.InterfaceC1719j;
import p298O4.C4347D;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: X.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7519G implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25504c;

    public /* synthetic */ C7519G(Object obj, int i10, Object obj2) {
        this.f25502a = i10;
        this.f25503b = obj;
        this.f25504c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Error[] errors;
        Error error;
        Error[] errors2;
        MediaEntity[] data;
        switch (this.f25502a) {
            case 0:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C4347D c4347d = new C4347D((ArrayList) this.f25504c, 2);
                aVar.f66675a = true;
                c4347d.invoke(aVar);
                aVar.f66675a = false;
                ((InterfaceC25623t0) this.f25503b).getValue();
                return Unit.f64582a;
            case 1:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
                RecommendationHelper recommendationHelper = (RecommendationHelper) this.f25503b;
                if (recommendation != null) {
                    recommendationHelper.m16856a().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, recommendation, null));
                } else {
                    Exception exc = new Exception("Unable to find a single Recommendation in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) C10075n.m14359S(errors2)));
                    exc.getMessage();
                    if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) C10075n.m14359S(errors)) == null) {
                        recommendationHelper.m16856a().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, exc));
                    } else {
                        Integer status = error.getStatus();
                        recommendationHelper.m16856a().postValue(new C11590T0<>(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? EnumC11592U0.FAIL_RETRY_SUGGESTED : EnumC11592U0.FAIL, null, exc));
                    }
                }
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    recommendationHelper.m16856a().removeSource((AbstractC9138H) this.f25504c);
                }
                return Unit.f64582a;
            default:
                InterfaceC1719j interfaceC1719j = (InterfaceC1719j) obj;
                C19962D c19962d = (C19962D) this.f25503b;
                if (c19962d.f64585a == -1) {
                    c19962d.f64585a = interfaceC1719j.mo2931a().f78732a;
                }
                ((C19962D) this.f25504c).f64585a = interfaceC1719j.mo2931a().f78733b + 1;
                return "";
        }
    }
}
