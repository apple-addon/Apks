package vc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p149Gj.C1732w;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: vc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23735n<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<Recommendation> f79403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f79404b;

    public C23735n(String str, C19964F c19964f) {
        this.f79403a = c19964f;
        this.f79404b = str;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        Integer queryCmdStatus;
        MediaEntity mediaEntity;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (queryCmdStatus = mediaApiResponse.getQueryCmdStatus()) == null || queryCmdStatus.intValue() != 0) {
            return Unit.f64582a;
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
                if (C1732w.m2980y(attributes != null ? attributes.getCanonicalKind() : null, this.f79404b, false)) {
                    break;
                }
            }
            i10++;
        }
        if (mediaEntity instanceof Recommendation) {
            t9 = (T) ((Recommendation) mediaEntity);
        }
        this.f79403a.f64587a = t9;
        return Unit.f64582a;
    }
}
