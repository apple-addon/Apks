package androidx.glance.appwidget.action;

import Sb.J4;
import Y2.c;
import Y2.e;
import Y2.g;
import Z2.o1;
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
import p005a3.d;
import p005a3.f;
import p005a3.h;
import p005a3.i;
import p005a3.j;
import p005a3.k;
import p005a3.l;
import p005a3.m;
import p005a3.o;
import p005a3.p;
import p005a3.q;
import p005a3.r;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Intent a(h hVar, o1 o1Var) {
        if (hVar instanceof k) {
            Intent intent = new Intent();
            ((k) hVar).getClass();
            return intent.setComponent(null);
        }
        if (hVar instanceof j) {
            Context context = o1Var.f27841a;
            ((j) hVar).getClass();
            return new Intent(context, (Class<?>) null);
        }
        if (hVar instanceof l) {
            ((l) hVar).getClass();
            return null;
        }
        if (!(hVar instanceof i)) {
            throw new n();
        }
        i iVar = (i) hVar;
        iVar.getClass();
        Intent intent2 = new Intent((String) null);
        iVar.getClass();
        return intent2.setComponent(null);
    }

    public static final Intent b(Y2.a aVar, o1 o1Var, int i10, p308oi.l<? super c, ? extends c> lVar) {
        if (aVar instanceof g) {
            g gVar = (g) aVar;
            Intent intentE = e(gVar, o1Var, lVar.invoke(gVar.getParameters()));
            if (intentE.getData() == null) {
                intentE.setData(p005a3.c.b(o1Var, i10, d.CALLBACK, String.valueOf(intentE.getFlags())));
            }
            return intentE;
        }
        if (aVar instanceof o) {
            o oVar = (o) aVar;
            return p005a3.c.a(d(oVar, o1Var), o1Var, i10, oVar.b() ? d.FOREGROUND_SERVICE : d.SERVICE);
        }
        if (aVar instanceof h) {
            return p005a3.c.a(a((h) aVar, o1Var), o1Var, i10, d.BROADCAST);
        }
        if (aVar instanceof p005a3.g) {
            int i11 = ActionCallbackBroadcastReceiver.f31208a;
            ((p005a3.g) aVar).getClass();
            ActionCallbackBroadcastReceiver.a.a(o1Var, lVar.invoke(null));
            throw null;
        }
        if (aVar instanceof e) {
            ComponentName componentName = o1Var.f27853n;
            if (componentName != null) {
                return p005a3.c.a(new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", ((e) aVar).f26604a).putExtra("EXTRA_APPWIDGET_ID", o1Var.f27842b), o1Var, i10, d.BROADCAST);
            }
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        if (aVar instanceof f) {
            f fVar = (f) aVar;
            fVar.getClass();
            return b(null, o1Var, i10, new J4(fVar, 1));
        }
        throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + aVar).toString());
    }

    public static final PendingIntent c(Y2.a aVar, o1 o1Var, int i10, p308oi.l<? super c, ? extends c> lVar, int i11) {
        if (aVar instanceof g) {
            g gVar = (g) aVar;
            c cVarInvoke = lVar.invoke(gVar.getParameters());
            Context context = o1Var.f27841a;
            Intent intentE = e(gVar, o1Var, cVarInvoke);
            if (intentE.getData() == null) {
                intentE.setData(p005a3.c.b(o1Var, i10, d.CALLBACK, String.valueOf(intentE.getFlags())));
            }
            Unit unit = Unit.f62964a;
            return PendingIntent.getActivity(context, 0, intentE, i11 | 134217728, gVar.a());
        }
        if (aVar instanceof o) {
            o oVar = (o) aVar;
            Intent intentD = d(oVar, o1Var);
            if (intentD.getData() == null) {
                intentD.setData(p005a3.c.b(o1Var, i10, d.CALLBACK, String.valueOf(intentD.getFlags())));
            }
            return oVar.b() ? PendingIntent.getForegroundService(o1Var.f27841a, 0, intentD, 201326592) : PendingIntent.getService(o1Var.f27841a, 0, intentD, i11 | 134217728);
        }
        if (aVar instanceof h) {
            Context context2 = o1Var.f27841a;
            Intent intentA = a((h) aVar, o1Var);
            if (intentA.getData() == null) {
                intentA.setData(p005a3.c.b(o1Var, i10, d.CALLBACK, String.valueOf(intentA.getFlags())));
            }
            Unit unit2 = Unit.f62964a;
            return PendingIntent.getBroadcast(context2, 0, intentA, i11 | 134217728);
        }
        if (aVar instanceof p005a3.g) {
            Context context3 = o1Var.f27841a;
            int i12 = ActionCallbackBroadcastReceiver.f31208a;
            ((p005a3.g) aVar).getClass();
            ActionCallbackBroadcastReceiver.a.a(o1Var, lVar.invoke(null));
            throw null;
        }
        if (aVar instanceof e) {
            ComponentName componentName = o1Var.f27853n;
            if (componentName == null) {
                throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            }
            e eVar = (e) aVar;
            Intent intentPutExtra = new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", eVar.f26604a).putExtra("EXTRA_APPWIDGET_ID", o1Var.f27842b);
            intentPutExtra.setData(p005a3.c.b(o1Var, i10, d.CALLBACK, eVar.f26604a));
            Unit unit3 = Unit.f62964a;
            return PendingIntent.getBroadcast(o1Var.f27841a, 0, intentPutExtra, i11 | 134217728);
        }
        if (!(aVar instanceof f)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + aVar).toString());
        }
        f fVar = (f) aVar;
        fVar.getClass();
        J4 j10 = new J4(fVar, 1);
        if (Build.VERSION.SDK_INT >= 31) {
            i11 = 33554432;
        }
        return c(null, o1Var, i10, j10, i11);
    }

    public static final Intent d(o oVar, o1 o1Var) {
        if (oVar instanceof q) {
            Intent intent = new Intent();
            ((q) oVar).getClass();
            return intent.setComponent(null);
        }
        if (oVar instanceof p) {
            Context context = o1Var.f27841a;
            ((p) oVar).getClass();
            return new Intent(context, (Class<?>) null);
        }
        if (oVar instanceof r) {
            return ((r) oVar).f28749a;
        }
        throw new n();
    }

    public static final Intent e(g gVar, o1 o1Var, c cVar) {
        Intent intent;
        if (gVar instanceof Y2.i) {
            Intent intent2 = new Intent();
            ((Y2.i) gVar).getClass();
            intent = intent2.setComponent(null);
        } else if (gVar instanceof Y2.h) {
            Context context = o1Var.f27841a;
            ((Y2.h) gVar).getClass();
            intent = new Intent(context, (Class<?>) null);
        } else {
            if (!(gVar instanceof m)) {
                throw new IllegalStateException(("Action type not defined in app widget package: " + gVar).toString());
            }
            intent = ((m) gVar).f28747a;
        }
        Map<c.a<? extends Object>, Object> mapA = cVar.a();
        ArrayList arrayList = new ArrayList(mapA.size());
        for (Map.Entry<c.a<? extends Object>, Object> entry : mapA.entrySet()) {
            arrayList.add(new Pair(entry.getKey().f26603a, entry.getValue()));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        intent.putExtras(p352r2.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return intent;
    }
}
