package androidx.glance.appwidget.action;

import ai.C8541r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.glance.appwidget.C9049b;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p500Y2.AbstractC7898c;
import p500Y2.C7899d;
import p500Y2.C7901f;
import p520Z2.C8069K;
import p520Z2.C8124i;
import p520Z2.C8144o1;
import p542a3.C8389b;
import p542a3.C8407t;
import p542a3.InterfaceC8388a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class ActionCallbackBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f31671a = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9046a {
        /* JADX INFO: renamed from: a */
        public static Intent m12367a(C8144o1 c8144o1, AbstractC7898c abstractC7898c) {
            new Intent().setComponent(c8144o1.f28248o.f28302c);
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public static C7901f m12368b(Bundle bundle) {
            LinkedHashMap linkedHashMap;
            Bundle bundle2 = bundle.getBundle("ActionCallbackBroadcastReceiver:parameters");
            if (bundle2 == null) {
                throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
            }
            C7901f c7901fM10368a = C7899d.m10368a(new AbstractC7898c.b[0]);
            Iterator<T> it = bundle2.keySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedHashMap = c7901fM10368a.f26964a;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                AbstractC7898c.a aVar = new AbstractC7898c.a(str);
                Object obj = bundle2.get(str);
                linkedHashMap.get(aVar);
                if (obj == null) {
                    linkedHashMap.remove(aVar);
                } else {
                    linkedHashMap.put(aVar, obj);
                }
            }
            if (bundle.containsKey("android.widget.extra.CHECKED")) {
                AbstractC7898c.a<Boolean> aVar2 = C8407t.f29158a;
                Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("android.widget.extra.CHECKED"));
                linkedHashMap.get(aVar2);
                linkedHashMap.put(aVar2, boolValueOf);
            }
            return c7901fM10368a;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$onReceive$4", m24904f = "ActionCallbackBroadcastReceiver.kt", m24905l = {70}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9047b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31672a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f31673b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f31674c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8124i f31675d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C7901f f31676e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9047b(Context context, String str, C8124i c8124i, C7901f c7901f, Continuation continuation) {
            super(2, continuation);
            this.f31673b = context;
            this.f31674c = str;
            this.f31675d = c8124i;
            this.f31676e = c7901f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9047b(this.f31673b, this.f31674c, this.f31675d, this.f31676e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C9047b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f31672a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f31672a = 1;
                Class<?> cls = Class.forName(this.f31674c);
                if (!InterfaceC8388a.class.isAssignableFrom(cls)) {
                    throw new IllegalStateException("Provided class must implement ActionCallback.");
                }
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
                Object objM10900a = ((InterfaceC8388a) objNewInstance).m10900a();
                if (objM10900a != enumC18475a) {
                    objM10900a = Unit.f64582a;
                }
                if (objM10900a == enumC18475a) {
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
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context is null");
            }
            if (intent == null) {
                throw new IllegalArgumentException("Intent is null");
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                throw new IllegalArgumentException("The intent must have action parameters extras.");
            }
            C7901f c7901fM12368b = C9046a.m12368b(extras);
            String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
            if (string == null) {
                throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
            }
            if (!intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
            }
            C8124i c8124i = new C8124i(extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
            if (C9049b.m12374a(context, new C8389b(string, c8124i, c7901fM12368b, 0))) {
                return;
            }
            C8069K.m10617a(this, C4087Y.f13770a, new C9047b(context, string, c8124i, c7901fM12368b, null));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused) {
        }
    }
}
