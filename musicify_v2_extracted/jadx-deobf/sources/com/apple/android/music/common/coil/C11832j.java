package com.apple.android.music.common.coil;

import ai.C8541r;
import android.content.Context;
import android.graphics.drawable.Drawable;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p483X5.C7662a;
import p483X5.InterfaceC7668g;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawable$1", m24904f = "ImageUtil.kt", m24905l = {91}, m24906m = "invokeSuspend")
public final class C11832j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Drawable>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f42587b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<String> f42588c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f42589d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f42590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11832j(int i10, int i11, Context context, List list, Continuation continuation) {
        super(2, continuation);
        this.f42587b = context;
        this.f42588c = list;
        this.f42589d = i10;
        this.f42590e = i11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11832j(this.f42589d, this.f42590e, this.f42587b, this.f42588c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Drawable> continuation) {
        return ((C11832j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42586a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Context context = this.f42587b;
            C19102g.a aVar = new C19102g.a(context);
            aVar.f61181c = C10083v.m14448d0(this.f42588c);
            aVar.m25314e(this.f42589d, this.f42590e);
            aVar.f61190l = Boolean.FALSE;
            C19102g c19102gM25311a = aVar.m25311a();
            InterfaceC7668g interfaceC7668gM10200a = C7662a.m10200a(context);
            this.f42586a = 1;
            obj = interfaceC7668gM10200a.mo10205b(c19102gM25311a, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return ((AbstractC19103h) obj).mo25307a();
    }
}
