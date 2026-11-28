package p095E7;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p201J9.InterfaceC2854a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: E7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionPlaybackHelper$playInAddMusicMode$1", m24904f = "CollectionPlaybackHelper.kt", m24905l = {90}, m24906m = "invokeSuspend")
public final class C1011h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3226a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2854a f3227b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity[] f3228c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Album f3229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1011h(InterfaceC2854a interfaceC2854a, MediaEntity[] mediaEntityArr, Album album, Continuation continuation) {
        super(2, continuation);
        this.f3227b = interfaceC2854a;
        this.f3228c = mediaEntityArr;
        this.f3229d = album;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1011h(this.f3227b, this.f3228c, this.f3229d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1011h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3226a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC2854a interfaceC2854a = this.f3227b;
                ArrayList arrayListM14382p0 = C10075n.m14382p0(this.f3228c);
                Album album = this.f3229d;
                this.f3226a = 1;
                if (interfaceC2854a.mo3688m(arrayListM14382p0, album, false, -1, -1, true, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
        }
        return Unit.f64582a;
    }
}
