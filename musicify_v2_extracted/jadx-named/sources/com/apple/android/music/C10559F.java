package com.apple.android.music;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p134G4.C1521c;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p292Nj.InterfaceC4052G;
import p326Pb.C4601c;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: com.apple.android.music.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$sendUpdateExplicitPreferences$1", m24904f = "AppleMusicApplication.kt", m24905l = {878}, m24906m = "invokeSuspend")
public final class C10559F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f38577a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f38578b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10559F(Map<String, String> map, Continuation<? super C10559F> continuation) {
        super(2, continuation);
        this.f38578b = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10559F(this.f38578b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10559F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f38577a;
        if (i10 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(obj);
            aVarM2628b.f77934a = "setParentalControl";
            aVarM2628b.m29624g("format", "json");
            aVarM2628b.m29622e(Request.Method.POST);
            ?? r10 = this.f38578b;
            aVarM2628b.m29620c("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            C23309b c23309bM2624d = C1521c.m2624d(C10083v.m14454j0(r10.entrySet(), "&", null, null, new C4601c(6), 30), C1711b.f5563b, "getBytes(...)", aVarM2628b);
            this.f38577a = 1;
            obj = AbstractC23310c.m29616a(c23309bM2624d, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C23313f c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        c23313f.f77956b.bodyAsString();
        return Unit.f64582a;
    }
}
