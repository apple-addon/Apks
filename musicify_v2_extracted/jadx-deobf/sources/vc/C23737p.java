package vc;

import bi.C10077p;
import bi.C10083v;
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
import kotlin.jvm.internal.C19964F;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: vc.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23737p<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<RecommendationType> f79411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<List<Recommendation>> f79412b;

    /* JADX WARN: Multi-variable type inference failed */
    public C23737p(List<? extends RecommendationType> list, C19964F<List<Recommendation>> c19964f) {
        this.f79411a = list;
        this.f79412b = c19964f;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        Integer queryCmdStatus;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (queryCmdStatus = mediaApiResponse.getQueryCmdStatus()) == null || queryCmdStatus.intValue() != 0) {
            return Unit.f64582a;
        }
        List<RecommendationType> list = this.f79411a;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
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
                if (C10083v.m14436T(arrayList, attributes != null ? attributes.getCanonicalKind() : null)) {
                    arrayList3.add(obj2);
                }
            }
            t9 = (T) arrayList3;
        }
        this.f79412b.f64587a = t9;
        return Unit.f64582a;
    }
}
