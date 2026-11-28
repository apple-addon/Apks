package com.apple.android.music.common.coil;

import ai.C8541r;
import android.content.Context;
import android.graphics.drawable.Drawable;
import bi.C10077p;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129G.C1477b;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p483X5.C7662a;
import p483X5.InterfaceC7668g;
import p688i6.AbstractC19103h;
import p688i6.C19102g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1", m24904f = "ImageUtil.kt", m24905l = {105}, m24906m = "invokeSuspend")
public final class C11833k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends Drawable>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42591a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f42592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<String> f42593c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f42594d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f42595e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f42596f;

    /* JADX INFO: renamed from: com.apple.android.music.common.coil.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawables$1$1$1", m24904f = "ImageUtil.kt", m24905l = {103}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Drawable>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42597a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f42598b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f42599c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f42600d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f42601e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, int i10, int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42598b = context;
            this.f42599c = str;
            this.f42600d = i10;
            this.f42601e = i11;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f42598b, this.f42599c, this.f42600d, this.f42601e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Drawable> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42597a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Context context = this.f42598b;
                C19102g.a aVar = new C19102g.a(context);
                aVar.f61181c = this.f42599c;
                aVar.m25314e(this.f42600d / 2, this.f42601e / 2);
                aVar.f61190l = Boolean.FALSE;
                C19102g c19102gM25311a = aVar.m25311a();
                InterfaceC7668g interfaceC7668gM10200a = C7662a.m10200a(context);
                this.f42597a = 1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11833k(int i10, int i11, Context context, List list, Continuation continuation) {
        super(2, continuation);
        this.f42593c = list;
        this.f42594d = context;
        this.f42595e = i10;
        this.f42596f = i11;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        List<String> list = this.f42593c;
        C11833k c11833k = new C11833k(this.f42595e, this.f42596f, this.f42594d, list, continuation);
        c11833k.f42592b = obj;
        return c11833k;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends Drawable>> continuation) {
        return ((C11833k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42591a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f42592b;
        List<String> list = this.f42593c;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C4101g.m6219a(interfaceC4052G, null, null, new a(this.f42594d, (String) it.next(), this.f42595e, this.f42596f, null), 3));
        }
        this.f42591a = 1;
        Object objM2530d = C1477b.m2530d(arrayList, this);
        return objM2530d == enumC18475a ? enumC18475a : objM2530d;
    }
}
