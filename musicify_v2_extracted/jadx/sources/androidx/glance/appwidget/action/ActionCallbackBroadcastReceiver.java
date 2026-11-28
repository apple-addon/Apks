package androidx.glance.appwidget.action;

import Nj.G;
import Nj.Y;
import Y2.c;
import Y2.d;
import Y2.f;
import Z2.C2758i;
import Z2.K;
import Z2.o1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p005a3.t;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ActionCallbackBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31208a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Intent a(o1 o1Var, c cVar) {
            new Intent().setComponent(o1Var.f27854o.f27908c);
            throw null;
        }

        public static f b(Bundle bundle) {
            LinkedHashMap linkedHashMap;
            Bundle bundle2 = bundle.getBundle("ActionCallbackBroadcastReceiver:parameters");
            if (bundle2 == null) {
                throw new IllegalArgumentException("The intent must contain a parameters bundle using extra: ActionCallbackBroadcastReceiver:parameters");
            }
            f fVarA = d.a(new c.b[0]);
            Iterator<T> it = bundle2.keySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedHashMap = fVarA.f26606a;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                c.a aVar = new c.a(str);
                Object obj = bundle2.get(str);
                linkedHashMap.get(aVar);
                if (obj == null) {
                    linkedHashMap.remove(aVar);
                } else {
                    linkedHashMap.put(aVar, obj);
                }
            }
            if (bundle.containsKey("android.widget.extra.CHECKED")) {
                c.a<Boolean> aVar2 = t.f28750a;
                Boolean boolValueOf = Boolean.valueOf(bundle.getBoolean("android.widget.extra.CHECKED"));
                linkedHashMap.get(aVar2);
                linkedHashMap.put(aVar2, boolValueOf);
            }
            return fVarA;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver$onReceive$4", f = "ActionCallbackBroadcastReceiver.kt", l = {70}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f31210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f31211c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C2758i f31212d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f31213e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str, C2758i c2758i, f fVar, Continuation continuation) {
            super(2, continuation);
            this.f31210b = context;
            this.f31211c = str;
            this.f31212d = c2758i;
            this.f31213e = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f31210b, this.f31211c, this.f31212d, this.f31213e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31209a;
            if (i10 == 0) {
                r.b(obj);
                this.f31209a = 1;
                Class<?> cls = Class.forName(this.f31211c);
                if (!p005a3.a.class.isAssignableFrom(cls)) {
                    throw new IllegalStateException("Provided class must implement ActionCallback.");
                }
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                l.e(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
                Object objA = ((p005a3.a) objNewInstance).a();
                if (objA != aVar) {
                    objA = Unit.f62964a;
                }
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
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
            f fVarB = a.b(extras);
            String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
            if (string == null) {
                throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
            }
            if (!intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
            }
            C2758i c2758i = new C2758i(extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
            if (androidx.glance.appwidget.b.a(context, new p005a3.b(string, c2758i, fVarB, 0))) {
                return;
            }
            K.a(this, Y.f13596a, new b(context, string, c2758i, fVarB, null));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused) {
        }
    }
}
