package com.apple.android.music;

import G4.C1135c;
import G4.C1138f;
import Gj.C1150b;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$sendUpdateExplicitPreferences$1", f = "AppleMusicApplication.kt", l = {878}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(Map<String, String> map, Continuation<? super F> continuation) {
        super(2, continuation);
        this.f37973b = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F(this.f37973b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((F) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f37972a;
        if (i10 == 0) {
            tb.c.a aVarB = C1138f.b(obj);
            aVarB.f76189a = "setParentalControl";
            aVarB.g("format", "json");
            aVarB.e(Request.Method.POST);
            ?? r10 = this.f37973b;
            aVarB.c("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            p400tb.b bVarD = C1135c.d(p042bi.v.j0(r10.entrySet(), "&", null, null, new Pb.c(6), 30), C1150b.f5517b, "getBytes(...)", aVarB);
            this.f37972a = 1;
            obj = p400tb.c.a(bVarD, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        p400tb.f fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        fVar.f76211b.bodyAsString();
        return Unit.f62964a;
    }
}
