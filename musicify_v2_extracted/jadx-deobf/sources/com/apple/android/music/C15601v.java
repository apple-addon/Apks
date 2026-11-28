package com.apple.android.music;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p765m9.C20598b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AppleMusicApplication$Companion$initializeMediaApiRepository$1", m24904f = "AppleMusicApplication.kt", m24905l = {1774}, m24906m = "invokeSuspend")
public final class C15601v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20598b f52881b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15601v(C20598b c20598b, Continuation<? super C15601v> continuation) {
        super(2, continuation);
        this.f52881b = c20598b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15601v(this.f52881b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15601v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52880a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f52880a = 1;
            if (this.f52881b.m27157k(new String[]{"key_private_client_id_timestamp_day", "JWT_MAP_AUTH_TOKEN_TIME_STAMP", "JWT_MAP_ACCESS_TOKEN_TIME_STAMP"}, this) == enumC18475a) {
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
