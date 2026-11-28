package com.apple.android.music;

import ai.C8541r;
import com.apple.android.music.utils.C15546c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p713jb.C19494s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$requestIntegrityToken$1", m24904f = "AppleMusicApplication.kt", m24905l = {1642}, m24906m = "invokeSuspend")
public final class C10556E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f38560a;

    public C10556E() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C10556E(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C10556E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f38560a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C15546c c15546c = new C15546c();
            this.f38560a = 1;
            obj = c15546c.m19390a(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        String str = (String) obj;
        if (str != null) {
            ((C19494s) C0767v.m1394e().f65950p.getValue()).getClass();
            C0767v.m1394e().m26795g().setKey("appIntegrityToken", str);
        }
        return Unit.f64582a;
    }
}
