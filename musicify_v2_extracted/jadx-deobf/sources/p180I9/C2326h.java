package p180I9;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p139G9.C1606a;
import p139G9.C1612g;
import p222K9.C3250g;
import p222K9.EnumC3244a;
import p292Nj.InterfaceC4052G;
import p793o8.C21136h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$executeAnthemQuery$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1631}, m24906m = "invokeSuspend")
public final class C2326h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C1606a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f7547a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2322d f7548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC3244a f7549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f7550d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f7551e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f7552f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f7553g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ List<C3250g> f7554h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C21136h<C3250g> f7555j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List<C21136h<C3250g>> f7556k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2326h(C2322d c2322d, EnumC3244a enumC3244a, String str, String str2, String str3, String str4, List<C3250g> list, C21136h<C3250g> c21136h, List<C21136h<C3250g>> list2, Continuation<? super C2326h> continuation) {
        super(2, continuation);
        this.f7548b = c2322d;
        this.f7549c = enumC3244a;
        this.f7550d = str;
        this.f7551e = str2;
        this.f7552f = str3;
        this.f7553g = str4;
        this.f7554h = list;
        this.f7555j = c21136h;
        this.f7556k = list2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2326h(this.f7548b, this.f7549c, this.f7550d, this.f7551e, this.f7552f, this.f7553g, this.f7554h, this.f7555j, this.f7556k, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C1606a> continuation) {
        return ((C2326h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7547a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C1612g c1612g = this.f7548b.f7496x;
        C21136h<C3250g> c21136h = this.f7555j;
        String str = c21136h != null ? c21136h.f68767a : null;
        this.f7547a = 1;
        Object objM2706f = c1612g.m2706f(this.f7549c, this.f7550d, "playlist-idea", this.f7551e, this.f7552f, this.f7553g, this.f7554h, str, this.f7556k, this);
        return objM2706f == enumC18475a ? enumC18475a : objM2706f;
    }
}
