package androidx.glance.appwidget.action;

import ai.C8537n;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p389Sb.C5890J4;
import p500Y2.AbstractC7898c;
import p500Y2.C7900e;
import p500Y2.C7903h;
import p500Y2.C7904i;
import p500Y2.InterfaceC7896a;
import p500Y2.InterfaceC7902g;
import p520Z2.C8144o1;
import p542a3.C8390c;
import p542a3.C8393f;
import p542a3.C8394g;
import p542a3.C8396i;
import p542a3.C8397j;
import p542a3.C8398k;
import p542a3.C8399l;
import p542a3.C8400m;
import p542a3.C8403p;
import p542a3.C8404q;
import p542a3.C8405r;
import p542a3.EnumC8391d;
import p542a3.InterfaceC8395h;
import p542a3.InterfaceC8402o;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;

/* JADX INFO: renamed from: androidx.glance.appwidget.action.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9048a {
    /* JADX INFO: renamed from: a */
    public static final Intent m12369a(InterfaceC8395h interfaceC8395h, C8144o1 c8144o1) {
        if (interfaceC8395h instanceof C8398k) {
            Intent intent = new Intent();
            ((C8398k) interfaceC8395h).getClass();
            return intent.setComponent(null);
        }
        if (interfaceC8395h instanceof C8397j) {
            Context context = c8144o1.f28234a;
            ((C8397j) interfaceC8395h).getClass();
            return new Intent(context, (Class<?>) null);
        }
        if (interfaceC8395h instanceof C8399l) {
            ((C8399l) interfaceC8395h).getClass();
            return null;
        }
        if (!(interfaceC8395h instanceof C8396i)) {
            throw new C8537n();
        }
        C8396i c8396i = (C8396i) interfaceC8395h;
        c8396i.getClass();
        Intent intent2 = new Intent((String) null);
        c8396i.getClass();
        return intent2.setComponent(null);
    }

    /* JADX INFO: renamed from: b */
    public static final Intent m12370b(InterfaceC7896a interfaceC7896a, C8144o1 c8144o1, int i10, InterfaceC21233l<? super AbstractC7898c, ? extends AbstractC7898c> interfaceC21233l) {
        if (interfaceC7896a instanceof InterfaceC7902g) {
            InterfaceC7902g interfaceC7902g = (InterfaceC7902g) interfaceC7896a;
            Intent intentM12373e = m12373e(interfaceC7902g, c8144o1, interfaceC21233l.invoke(interfaceC7902g.getParameters()));
            if (intentM12373e.getData() == null) {
                intentM12373e.setData(C8390c.m10902b(c8144o1, i10, EnumC8391d.CALLBACK, String.valueOf(intentM12373e.getFlags())));
            }
            return intentM12373e;
        }
        if (interfaceC7896a instanceof InterfaceC8402o) {
            InterfaceC8402o interfaceC8402o = (InterfaceC8402o) interfaceC7896a;
            return C8390c.m10901a(m12372d(interfaceC8402o, c8144o1), c8144o1, i10, interfaceC8402o.mo10907b() ? EnumC8391d.FOREGROUND_SERVICE : EnumC8391d.SERVICE);
        }
        if (interfaceC7896a instanceof InterfaceC8395h) {
            return C8390c.m10901a(m12369a((InterfaceC8395h) interfaceC7896a, c8144o1), c8144o1, i10, EnumC8391d.BROADCAST);
        }
        if (interfaceC7896a instanceof C8394g) {
            int i11 = ActionCallbackBroadcastReceiver.f31671a;
            ((C8394g) interfaceC7896a).getClass();
            ActionCallbackBroadcastReceiver.C9046a.m12367a(c8144o1, interfaceC21233l.invoke(null));
            throw null;
        }
        if (interfaceC7896a instanceof C7900e) {
            ComponentName componentName = c8144o1.f28247n;
            if (componentName != null) {
                return C8390c.m10901a(new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", ((C7900e) interfaceC7896a).f26962a).putExtra("EXTRA_APPWIDGET_ID", c8144o1.f28235b), c8144o1, i10, EnumC8391d.BROADCAST);
            }
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        if (interfaceC7896a instanceof C8393f) {
            C8393f c8393f = (C8393f) interfaceC7896a;
            c8393f.getClass();
            return m12370b(null, c8144o1, i10, new C5890J4(c8393f, 1));
        }
        throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + interfaceC7896a).toString());
    }

    /* JADX INFO: renamed from: c */
    public static final PendingIntent m12371c(InterfaceC7896a interfaceC7896a, C8144o1 c8144o1, int i10, InterfaceC21233l<? super AbstractC7898c, ? extends AbstractC7898c> interfaceC21233l, int i11) {
        if (interfaceC7896a instanceof InterfaceC7902g) {
            InterfaceC7902g interfaceC7902g = (InterfaceC7902g) interfaceC7896a;
            AbstractC7898c abstractC7898cInvoke = interfaceC21233l.invoke(interfaceC7902g.getParameters());
            Context context = c8144o1.f28234a;
            Intent intentM12373e = m12373e(interfaceC7902g, c8144o1, abstractC7898cInvoke);
            if (intentM12373e.getData() == null) {
                intentM12373e.setData(C8390c.m10902b(c8144o1, i10, EnumC8391d.CALLBACK, String.valueOf(intentM12373e.getFlags())));
            }
            Unit unit = Unit.f64582a;
            return PendingIntent.getActivity(context, 0, intentM12373e, i11 | 134217728, interfaceC7902g.mo10369a());
        }
        if (interfaceC7896a instanceof InterfaceC8402o) {
            InterfaceC8402o interfaceC8402o = (InterfaceC8402o) interfaceC7896a;
            Intent intentM12372d = m12372d(interfaceC8402o, c8144o1);
            if (intentM12372d.getData() == null) {
                intentM12372d.setData(C8390c.m10902b(c8144o1, i10, EnumC8391d.CALLBACK, String.valueOf(intentM12372d.getFlags())));
            }
            return interfaceC8402o.mo10907b() ? PendingIntent.getForegroundService(c8144o1.f28234a, 0, intentM12372d, 201326592) : PendingIntent.getService(c8144o1.f28234a, 0, intentM12372d, i11 | 134217728);
        }
        if (interfaceC7896a instanceof InterfaceC8395h) {
            Context context2 = c8144o1.f28234a;
            Intent intentM12369a = m12369a((InterfaceC8395h) interfaceC7896a, c8144o1);
            if (intentM12369a.getData() == null) {
                intentM12369a.setData(C8390c.m10902b(c8144o1, i10, EnumC8391d.CALLBACK, String.valueOf(intentM12369a.getFlags())));
            }
            Unit unit2 = Unit.f64582a;
            return PendingIntent.getBroadcast(context2, 0, intentM12369a, i11 | 134217728);
        }
        if (interfaceC7896a instanceof C8394g) {
            Context context3 = c8144o1.f28234a;
            int i12 = ActionCallbackBroadcastReceiver.f31671a;
            ((C8394g) interfaceC7896a).getClass();
            ActionCallbackBroadcastReceiver.C9046a.m12367a(c8144o1, interfaceC21233l.invoke(null));
            throw null;
        }
        if (interfaceC7896a instanceof C7900e) {
            ComponentName componentName = c8144o1.f28247n;
            if (componentName == null) {
                throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            }
            C7900e c7900e = (C7900e) interfaceC7896a;
            Intent intentPutExtra = new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", c7900e.f26962a).putExtra("EXTRA_APPWIDGET_ID", c8144o1.f28235b);
            intentPutExtra.setData(C8390c.m10902b(c8144o1, i10, EnumC8391d.CALLBACK, c7900e.f26962a));
            Unit unit3 = Unit.f64582a;
            return PendingIntent.getBroadcast(c8144o1.f28234a, 0, intentPutExtra, i11 | 134217728);
        }
        if (!(interfaceC7896a instanceof C8393f)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + interfaceC7896a).toString());
        }
        C8393f c8393f = (C8393f) interfaceC7896a;
        c8393f.getClass();
        C5890J4 c5890j4 = new C5890J4(c8393f, 1);
        if (Build.VERSION.SDK_INT >= 31) {
            i11 = 33554432;
        }
        return m12371c(null, c8144o1, i10, c5890j4, i11);
    }

    /* JADX INFO: renamed from: d */
    public static final Intent m12372d(InterfaceC8402o interfaceC8402o, C8144o1 c8144o1) {
        if (interfaceC8402o instanceof C8404q) {
            Intent intent = new Intent();
            ((C8404q) interfaceC8402o).getClass();
            return intent.setComponent(null);
        }
        if (interfaceC8402o instanceof C8403p) {
            Context context = c8144o1.f28234a;
            ((C8403p) interfaceC8402o).getClass();
            return new Intent(context, (Class<?>) null);
        }
        if (interfaceC8402o instanceof C8405r) {
            return ((C8405r) interfaceC8402o).f29157a;
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: e */
    public static final Intent m12373e(InterfaceC7902g interfaceC7902g, C8144o1 c8144o1, AbstractC7898c abstractC7898c) {
        Intent intent;
        if (interfaceC7902g instanceof C7904i) {
            Intent intent2 = new Intent();
            ((C7904i) interfaceC7902g).getClass();
            intent = intent2.setComponent(null);
        } else if (interfaceC7902g instanceof C7903h) {
            Context context = c8144o1.f28234a;
            ((C7903h) interfaceC7902g).getClass();
            intent = new Intent(context, (Class<?>) null);
        } else {
            if (!(interfaceC7902g instanceof C8400m)) {
                throw new IllegalStateException(("Action type not defined in app widget package: " + interfaceC7902g).toString());
            }
            intent = ((C8400m) interfaceC7902g).f29155a;
        }
        Map<AbstractC7898c.a<? extends Object>, Object> mapMo10367a = abstractC7898c.mo10367a();
        ArrayList arrayList = new ArrayList(mapMo10367a.size());
        for (Map.Entry<AbstractC7898c.a<? extends Object>, Object> entry : mapMo10367a.entrySet()) {
            arrayList.add(new Pair(entry.getKey().f26961a, entry.getValue()));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        intent.putExtras(C22902c.m29230a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return intent;
    }
}
