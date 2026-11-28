package p010Aa;

import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p053C9.C0582E;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Aa.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.room2.PathRoomRemoteDataSource$fetchRoomResponseFlow$1", m24904f = "PathRoomViewModel.kt", m24905l = {C13449BR.foregroundDrawable, C13449BR.genre, C13449BR.hasNext, C13449BR.fullName}, m24906m = "invokeSuspend")
public final class C0110p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4866h f374a;

    /* JADX INFO: renamed from: b */
    public int f375b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f376c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f377d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map<String, String> f378e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0110p(String str, Map<String, String> map, Continuation<? super C0110p> continuation) {
        super(2, continuation);
        this.f377d = str;
        this.f378e = map;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C0110p c0110p = new C0110p(this.f377d, this.f378e, continuation);
        c0110p.f376c = obj;
        return c0110p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super MediaApiResponse> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C0110p) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r9.emit(null, r8) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r1.emit(r3, r8) == r0) goto L29;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        Object obj2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f375b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4866h = (InterfaceC4866h) this.f376c;
                    C8541r.m11034b(obj);
                    this.f376c = obj;
                    this.f374a = interfaceC4866h;
                    this.f375b = 3;
                    if (C0582E.m1124e((MediaApiResponse) obj, this) != enumC18475a) {
                        obj2 = obj;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    interfaceC4866h = this.f374a;
                    obj2 = this.f376c;
                    C8541r.m11034b(obj);
                } else if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.f376c = null;
                this.f374a = null;
                this.f375b = 4;
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        InterfaceC4866h interfaceC4866h2 = (InterfaceC4866h) this.f376c;
        String str = this.f377d;
        if (str == null) {
            this.f375b = 1;
        } else {
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            this.f376c = interfaceC4866h2;
            this.f375b = 2;
            Object objMo30591T = mediaApiWithHTTPCache.mo30591T(this, str, this.f378e);
            if (objMo30591T != enumC18475a) {
                interfaceC4866h = interfaceC4866h2;
                obj = objMo30591T;
                this.f376c = obj;
                this.f374a = interfaceC4866h;
                this.f375b = 3;
                if (C0582E.m1124e((MediaApiResponse) obj, this) != enumC18475a) {
                    obj2 = obj;
                    this.f376c = null;
                    this.f374a = null;
                    this.f375b = 4;
                }
            }
        }
        return enumC18475a;
    }
}
