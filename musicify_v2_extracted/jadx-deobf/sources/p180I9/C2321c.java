package p180I9;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C2321c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList<MediaEntity> f7469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2322d f7470b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2321c(C2322d c2322d, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f7469a = arrayList;
        this.f7470b = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2321c(this.f7470b, this.f7469a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2321c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        for (MediaEntity mediaEntity : this.f7469a) {
            C2322d c2322d = this.f7470b;
            c2322d.getClass();
            C2322d.m3659Q(c2322d);
            C4101g.m6221c(c2322d.f7487o, c2322d.f7482j, null, new C2340v(c2322d, mediaEntity, null, true, -1, null), 2);
        }
        return Unit.f64582a;
    }
}
