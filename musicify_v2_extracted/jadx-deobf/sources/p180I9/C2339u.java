package p180I9;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntity$2", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {C13449BR.likeState}, m24906m = "invokeSuspend")
public final class C2339u extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f7610a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2322d f7611b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f7612c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2339u(C2322d c2322d, MediaEntity mediaEntity, Continuation continuation) {
        super(2, continuation);
        this.f7611b = c2322d;
        this.f7612c = mediaEntity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2339u(this.f7611b, this.f7612c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2339u) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f7610a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ArrayList arrayListM14386p = C10076o.m14386p(this.f7612c);
            this.f7610a = 1;
            if (this.f7611b.mo3688m(arrayListM14386p, null, false, -1, -1, true, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
