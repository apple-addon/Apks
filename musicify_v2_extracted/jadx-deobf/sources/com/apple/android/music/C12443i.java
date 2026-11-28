package com.apple.android.music;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import com.apple.mediaservices.amsfacade.ErrorCode;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p712ja.C19367B;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver$performAMSBootStrap$2", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.seeking, C13449BR.shareCount}, m24906m = "invokeSuspend")
public final class C12443i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f44498a;

    public C12443i() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12443i(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12443i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f44498a;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            boolean z10 = AMApplicationObserver.f38454h;
            Objects.toString((ErrorCode) obj);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C19367B c19367b = C19367B.f61946a;
        this.f44498a = 1;
        obj = C19367B.m25674b().m25680e(C19367B.f61968w, Boolean.FALSE, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        if (!((Boolean) obj).booleanValue()) {
            return Unit.f64582a;
        }
        AmsApi amsApi = AmsApiKt.getAmsApi();
        this.f44498a = 2;
        obj = amsApi.performBootstrapAuthenticateTask(this);
    }
}
