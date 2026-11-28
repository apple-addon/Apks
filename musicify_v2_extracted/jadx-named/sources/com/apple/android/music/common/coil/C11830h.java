package com.apple.android.music.common.coil;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpArtworkFromML$2$1", m24904f = "ImageUtil.kt", m24905l = {68}, m24906m = "invokeSuspend")
public final class C11830h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25623t0 f42576a;

    /* JADX INFO: renamed from: b */
    public int f42577b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Bitmap> f42578c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f42579d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<List<String>> f42580e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11830h(Context context, Continuation continuation, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        super(2, continuation);
        this.f42578c = interfaceC25623t0;
        this.f42579d = context;
        this.f42580e = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC25623t0<List<String>> interfaceC25623t0 = this.f42580e;
        return new C11830h(this.f42579d, continuation, this.f42578c, interfaceC25623t0);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11830h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC25623t0 interfaceC25623t0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42577b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            List<String> value = this.f42580e.getValue();
            InterfaceC25623t0<Bitmap> interfaceC25623t1 = this.f42578c;
            this.f42576a = interfaceC25623t1;
            this.f42577b = 1;
            obj = ImageUtilKt.m16008a(this.f42579d, 500, 500, value, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
            interfaceC25623t0 = interfaceC25623t1;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC25623t0 = this.f42576a;
            C8541r.m11034b(obj);
        }
        interfaceC25623t0.setValue(obj);
        return Unit.f64582a;
    }
}
