package p263mc;

import O2.a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p474x9.a2;

/* JADX INFO: renamed from: mc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$setDataSource$2", f = "BaseConfigurableWidgetRepository.kt", l = {}, m = "invokeSuspend")
public final class C5487f extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f65361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f65362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f65363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC5489h f65364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5487f(String str, MediaEntity mediaEntity, AbstractC5489h abstractC5489h, Continuation<? super C5487f> continuation) {
        super(2, continuation);
        this.f65362b = str;
        this.f65363c = mediaEntity;
        this.f65364d = abstractC5489h;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5487f c5487f = new C5487f(this.f65362b, this.f65363c, this.f65364d, continuation);
        c5487f.f65361a = obj;
        return c5487f;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((C5487f) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f65361a;
        AbstractC5489h abstractC5489h = this.f65364d;
        String str = this.f65362b;
        if (str != null) {
            aVar2.h(abstractC5489h.d(), str);
        }
        MediaEntity mediaEntity = this.f65363c;
        if (mediaEntity != null) {
            aVar2.h(abstractC5489h.c(), a2.d(mediaEntity));
        }
        return Unit.f62964a;
    }
}
