package p710j8;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p732k9.C19861b;
import p749l9.C20137b;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: j8.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchBulkReverseGeocode$2", m24904f = "ConcertRemoteDataSource.kt", m24905l = {141, C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
public final class C19352o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C19861b>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61896a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f61897b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19352o(String str, Continuation<? super C19352o> continuation) {
        super(2, continuation);
        this.f61897b = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19352o(this.f61897b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C19861b> continuation) {
        return ((C19352o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61896a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return (C19861b) obj;
        }
        C8541r.m11034b(obj);
        C20137b c20137b = new C20137b();
        this.f61896a = 1;
        obj = c20137b.m26668a(this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        Map mapM14324s = C10056H.m14324s(new Pair("searchRegionPriority", "Default"), new Pair("resultTypeFilter", "address"), new Pair("includeAddressCategories", "Locality,AdministrativeArea"));
        InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
        this.f61896a = 2;
        obj = mediaApiWithHTTPCache.mo30565D(this, str, this.f61897b, mapM14324s);
    }
}
