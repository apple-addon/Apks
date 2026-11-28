package androidx.work.impl.utils;

import ai.C8541r;
import android.content.Context;
import androidx.work.AbstractC9554c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p258M5.AbstractC3639r;
import p258M5.C3632k;
import p279N5.C3902p0;
import p292Nj.InterfaceC4052G;
import p399T1.C6265c;
import p424U5.C6665z;
import p533Zf.InterfaceFutureC8297q;
import p731k8.C19754V;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.work.impl.utils.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", m24904f = "WorkForeground.kt", m24905l = {42, 50}, m24906m = "invokeSuspend")
public final class C9574r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Void>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9554c f34640b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6665z f34641c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9577u f34642d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f34643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9574r(AbstractC9554c abstractC9554c, C6665z c6665z, C9577u c9577u, Context context, Continuation continuation) {
        super(2, continuation);
        this.f34640b = abstractC9554c;
        this.f34641c = c6665z;
        this.f34642d = c9577u;
        this.f34643e = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9574r(this.f34640b, this.f34641c, this.f34642d, this.f34643e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Void> continuation) {
        return ((C9574r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34639a;
        AbstractC9554c abstractC9554c = this.f34640b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceFutureC8297q<C3632k> foregroundInfoAsync = abstractC9554c.getForegroundInfoAsync();
            C19981l.m26524f(foregroundInfoAsync, "getForegroundInfoAsync(...)");
            this.f34639a = 1;
            obj = C3902p0.m5978a(foregroundInfoAsync, abstractC9554c, this);
            if (obj != enumC18475a) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C3632k c3632k = (C3632k) obj;
        C6665z c6665z = this.f34641c;
        if (c3632k == null) {
            throw new IllegalStateException(C2446B.m3847a(new StringBuilder("Worker was marked important ("), c6665z.f22454c, ") but did not provide ForegroundInfo"));
        }
        int i11 = C9575s.f34644a;
        AbstractC3639r.m5643a().getClass();
        C6265c.d dVarM13958a = this.f34642d.m13958a(this.f34643e, abstractC9554c.getId(), c3632k);
        this.f34639a = 2;
        Object objM26289b = C19754V.m26289b(dVarM13958a, this);
        return objM26289b == enumC18475a ? enumC18475a : objM26289b;
    }
}
