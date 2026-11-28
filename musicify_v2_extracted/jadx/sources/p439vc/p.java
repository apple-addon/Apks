package p439vc;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.RecommendationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<RecommendationType> f77652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F<List<Recommendation>> f77653b;

    /* JADX WARN: Multi-variable type inference failed */
    public p(List<? extends RecommendationType> list, F<List<Recommendation>> f10) {
        this.f77652a = list;
        this.f77653b = f10;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        Integer queryCmdStatus;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (queryCmdStatus = mediaApiResponse.getQueryCmdStatus()) == null || queryCmdStatus.intValue() != 0) {
            return Unit.f62964a;
        }
        List<RecommendationType> list = this.f77652a;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RecommendationType) it.next()).getModuleName());
        }
        MediaEntity[] data = mediaApiResponse.getData();
        T t9 = null;
        if (data != null) {
            ArrayList arrayList2 = new ArrayList();
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity instanceof Recommendation) {
                    arrayList2.add(mediaEntity);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                Attributes attributes = ((Recommendation) obj2).getAttributes();
                if (v.T(arrayList, attributes != null ? attributes.getCanonicalKind() : null)) {
                    arrayList3.add(obj2);
                }
            }
            t9 = (T) arrayList3;
        }
        this.f77653b.f62969a = t9;
        return Unit.f62964a;
    }
}
