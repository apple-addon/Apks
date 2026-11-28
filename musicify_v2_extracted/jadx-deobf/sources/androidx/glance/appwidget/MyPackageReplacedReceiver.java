package androidx.glance.appwidget;

import ai.C8541r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p343Q7.C4743b;
import p520Z2.C8069K;
import p520Z2.C8128j0;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/glance/appwidget/MyPackageReplacedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class MyPackageReplacedReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f31639a = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.MyPackageReplacedReceiver$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.MyPackageReplacedReceiver$onReceive$3", m24904f = "MyPackageReplacedReceiver.kt", m24905l = {39}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9043a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31640a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f31641b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9043a(Context context, Continuation<? super C9043a> continuation) {
            super(2, continuation);
            this.f31641b = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9043a(this.f31641b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C9043a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31640a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C8128j0 c8128j0 = new C8128j0(this.f31641b);
                this.f31640a = 1;
                if (c8128j0.m10649a(this) == enumC18475a) {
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

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null) {
            throw new IllegalStateException("onReceive context is null");
        }
        if (intent == null) {
            throw new IllegalStateException("onReceive intent is null");
        }
        if (C9049b.m12374a(context, new C4743b(3))) {
            return;
        }
        C8069K.m10617a(this, C4087Y.f13770a, new C9043a(context, null));
    }
}
