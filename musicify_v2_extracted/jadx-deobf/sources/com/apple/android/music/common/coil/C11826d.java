package com.apple.android.music.common.coil;

import ai.C8541r;
import android.content.Context;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p483X5.InterfaceC7668g;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageDownloader$downloadImage$result$1", m24904f = "ImageDownloader.kt", m24905l = {52}, m24906m = "invokeSuspend")
public final class C11826d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC19103h>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42565a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f42566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f42567c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f42568d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f42569e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC11823a f42570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11826d(Context context, String str, int i10, int i11, EnumC11823a enumC11823a, Continuation continuation) {
        super(2, continuation);
        this.f42566b = context;
        this.f42567c = str;
        this.f42568d = i10;
        this.f42569e = i11;
        this.f42570f = enumC11823a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11826d(this.f42566b, this.f42567c, this.f42568d, this.f42569e, this.f42570f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC19103h> continuation) {
        return ((C11826d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42565a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19102g.a aVar = new C19102g.a(this.f42566b);
        aVar.f61181c = this.f42567c;
        aVar.m25314e(this.f42568d, this.f42569e);
        aVar.m25312b(false);
        aVar.f61196r = null;
        aVar.f61195q = 0;
        C19102g.a.m25310d(aVar, "coil_crop_code", null);
        C19102g.a.m25310d(aVar, "coil_file_format", this.f42570f.m16011a());
        C19102g c19102gM25311a = aVar.m25311a();
        InterfaceC7668g interfaceC7668gM16014a = C11828f.m16014a();
        this.f42565a = 1;
        Object objMo10205b = interfaceC7668gM16014a.mo10205b(c19102gM25311a, this);
        return objMo10205b == enumC18475a ? enumC18475a : objMo10205b;
    }
}
