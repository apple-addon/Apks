package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertRecentLocationsSuspend$2", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19365A extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f61939a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JSONArray f61940b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ JSONArray f61941c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ JSONArray f61942d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19365A(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, Continuation<? super C19365A> continuation) {
        super(2, continuation);
        this.f61940b = jSONArray;
        this.f61941c = jSONArray2;
        this.f61942d = jSONArray3;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19365A c19365a = new C19365A(this.f61940b, this.f61941c, this.f61942d, continuation);
        c19365a.f61939a = obj;
        return c19365a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19365A) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f61939a;
        c4306a.m6537h(C19458r.f62490f, this.f61940b.toString());
        c4306a.m6537h(C19458r.f62491g, this.f61941c.toString());
        c4306a.m6537h(C19458r.f62492h, this.f61942d.toString());
        return Unit.f64582a;
    }
}
