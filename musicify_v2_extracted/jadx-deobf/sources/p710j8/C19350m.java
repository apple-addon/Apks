package p710j8;

import ai.C8541r;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchAllGenres$2", m24904f = "ConcertRemoteDataSource.kt", m24905l = {93}, m24906m = "invokeSuspend")
public final class C19350m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaEntity[]>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61891a;

    public C19350m() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19350m(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaEntity[]> continuation) {
        return ((C19350m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        MediaEntity[] mediaEntityArr;
        MediaEntity[] data;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61891a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f61891a = 1;
            obj = mediaApiWithHTTPCache.mo30593V(C10086y.f36820a, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            mediaEntityArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity : data) {
                if (!C19981l.m26521c(mediaEntity.getId(), "34")) {
                    arrayList.add(mediaEntity);
                }
            }
            mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        }
        if (mediaEntityArr != null) {
            new Integer(mediaEntityArr.length);
        }
        return mediaEntityArr;
    }
}
