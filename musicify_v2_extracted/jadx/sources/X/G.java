package X;

import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import kotlin.Unit;
import p252m1.y0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25167c;

    public /* synthetic */ G(Object obj, int i10, Object obj2) {
        this.f25165a = i10;
        this.f25166b = obj;
        this.f25167c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Error[] errors;
        Error error;
        Error[] errors2;
        MediaEntity[] data;
        switch (this.f25165a) {
            case 0:
                y0.a aVar = (y0.a) obj;
                O4.D d10 = new O4.D((ArrayList) this.f25167c, 2);
                aVar.f65024a = true;
                d10.invoke(aVar);
                aVar.f65024a = false;
                ((InterfaceC7000t0) this.f25166b).getValue();
                return Unit.f62964a;
            case 1:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                Recommendation recommendation = mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null;
                RecommendationHelper recommendationHelper = (RecommendationHelper) this.f25166b;
                if (recommendation != null) {
                    recommendationHelper.a().postValue(new T0<>(U0.SUCCESS, recommendation, null));
                } else {
                    Exception exc = new Exception("Unable to find a single Recommendation in the response: " + (mediaApiResponse != null ? mediaApiResponse.getData() : null) + "   Error: " + ((mediaApiResponse == null || (errors2 = mediaApiResponse.getErrors()) == null) ? null : (Error) p042bi.n.S(errors2)));
                    exc.getMessage();
                    if (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null || (error = (Error) p042bi.n.S(errors)) == null) {
                        recommendationHelper.a().postValue(new T0<>(U0.FAIL, null, exc));
                    } else {
                        Integer status = error.getStatus();
                        recommendationHelper.a().postValue(new T0<>(((status != null && status.intValue() == 500) || (status != null && status.intValue() == 408) || (status != null && status.intValue() == 504)) ? U0.FAIL_RETRY_SUGGESTED : U0.FAIL, null, exc));
                    }
                }
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    recommendationHelper.a().removeSource((androidx.lifecycle.H) this.f25167c);
                }
                return Unit.f62964a;
            default:
                Gj.j jVar = (Gj.j) obj;
                kotlin.jvm.internal.D d11 = (kotlin.jvm.internal.D) this.f25166b;
                if (d11.f62967a == -1) {
                    d11.f62967a = jVar.a().f76976a;
                }
                ((kotlin.jvm.internal.D) this.f25167c).f62967a = jVar.a().f76977b + 1;
                return "";
        }
    }
}
