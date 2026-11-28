package p439vc;

import Gj.w;
import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<Recommendation> f77644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f77645b;

    public n(String str, F f10) {
        this.f77644a = f10;
        this.f77645b = str;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        Integer queryCmdStatus;
        MediaEntity mediaEntity;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (queryCmdStatus = mediaApiResponse.getQueryCmdStatus()) == null || queryCmdStatus.intValue() != 0) {
            return Unit.f62964a;
        }
        MediaEntity[] data = mediaApiResponse.getData();
        T t9 = null;
        if (data == null) {
            mediaEntity = null;
            break;
        }
        int length = data.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                mediaEntity = null;
                break;
            }
            mediaEntity = data[i10];
            if (mediaEntity instanceof Recommendation) {
                Attributes attributes = mediaEntity.getAttributes();
                if (w.y(attributes != null ? attributes.getCanonicalKind() : null, this.f77645b, false)) {
                    break;
                }
            }
            i10++;
        }
        if (mediaEntity instanceof Recommendation) {
            t9 = (T) ((Recommendation) mediaEntity);
        }
        this.f77644a.f62969a = t9;
        return Unit.f62964a;
    }
}
