package N5;

import J4.M0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.room.C2985t;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b0 implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f13021b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13022a;

    public /* synthetic */ b0(int i10) {
        this.f13022a = i10;
    }

    public static final void b(AutoCloseable autoCloseable, Throwable th2) {
        if (autoCloseable != null) {
            if (th2 == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th3) {
                L0.a.g(th2, th3);
            }
        }
    }

    public static Bf.d c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? new Bf.i() : new Bf.e();
        }
        return new Bf.i();
    }

    public static final Z d(Context p8, androidx.work.a p10) {
        androidx.room.w.a aVarA;
        kotlin.jvm.internal.l.g(p8, "context");
        kotlin.jvm.internal.l.g(p10, "configuration");
        V5.c cVar = new V5.c(p10.f34052c);
        Context applicationContext = p8.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        androidx.work.impl.utils.m mVar = cVar.f23499a;
        kotlin.jvm.internal.l.f(mVar, "getSerialTaskExecutor(...)");
        boolean z10 = p8.getResources().getBoolean(R.bool.workmanager_test_configuration);
        C4.f clock = p10.f34053d;
        kotlin.jvm.internal.l.g(clock, "clock");
        if (z10) {
            aVarA = new androidx.room.w.a(applicationContext, WorkDatabase.class, null);
            aVarA.f33819i = true;
        } else {
            aVarA = C2985t.a(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            aVarA.f33818h = new M0(applicationContext);
        }
        aVarA.f33816f = mVar;
        aVarA.f33814d.add(new C1650a(clock));
        aVarA.a(C1656g.f13040c);
        aVarA.a(new C1666q(applicationContext, 2, 3));
        aVarA.a(C1657h.f13042c);
        aVarA.a(C1658i.f13048c);
        aVarA.a(new C1666q(applicationContext, 5, 6));
        aVarA.a(C1659j.f13050c);
        aVarA.a(C1660k.f13074c);
        aVarA.a(C1661l.f13077c);
        aVarA.a(new c0(applicationContext));
        aVarA.a(new C1666q(applicationContext, 10, 11));
        aVarA.a(C1652c.f13023c);
        aVarA.a(C1653d.f13025c);
        aVarA.a(C1654e.f13027c);
        aVarA.a(C1655f.f13032c);
        aVarA.a(new C1666q(applicationContext, 21, 22));
        aVarA.f33825p = false;
        aVarA.f33826q = true;
        aVarA.f33827r = true;
        WorkDatabase p11 = (WorkDatabase) aVarA.b();
        Context applicationContext2 = p8.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext2, "getApplicationContext(...)");
        S5.p p12 = new S5.p(applicationContext2, cVar);
        C1665p p13 = new C1665p(p8.getApplicationContext(), p10, cVar, p11);
        a0 schedulersCreator = a0.f13020a;
        kotlin.jvm.internal.l.g(schedulersCreator, "schedulersCreator");
        schedulersCreator.getClass();
        V5.c p14 = cVar;
        kotlin.jvm.internal.l.g(p8, "p0");
        kotlin.jvm.internal.l.g(p10, "p1");
        kotlin.jvm.internal.l.g(p14, "p2");
        kotlin.jvm.internal.l.g(p11, "p3");
        kotlin.jvm.internal.l.g(p12, "p4");
        kotlin.jvm.internal.l.g(p13, "p5");
        int i10 = C1669u.f13120a;
        P5.c cVar2 = new P5.c(p8, p11, p10);
        androidx.work.impl.utils.j.a(p8, SystemJobService.class, true);
        M5.r.a().getClass();
        return new Z(p8.getApplicationContext(), p10, cVar, p11, p042bi.o.t(cVar2, new O5.c(p8, p10, p12, p13, new X(p13, p14), p14)), p13, p12);
    }

    public static String e(int i10) {
        if (i10 == 204) {
            return "LOG ONLY Modification was successful, but there’s no content in the response.";
        }
        if (i10 == 409) {
            return "LOG ONLY A modification or creation request couldn't be processed because there’s a conflict with the current state of the resource.";
        }
        if (i10 == 429) {
            return "LOG ONLY The user has made too many requests. See Simulate the Too Many Requests Error.";
        }
        if (i10 == 503) {
            return "LOG ONLY The service is currently unavailable to process requests.";
        }
        if (i10 == 301) {
            return "LOG ONLY Content may be available at a different URL.";
        }
        if (i10 == 302) {
            return "LOG ONLY Content definitely available at a specific URL.";
        }
        if (i10 == 400) {
            return "LOG ONLY The request wasn't accepted as formed.";
        }
        if (i10 == 401) {
            return "LOG ONLY Authorization is missing or invalid due to an issue with the developer token";
        }
        if (i10 == 413) {
            return "LOG ONLY The body of the request is too large.";
        }
        if (i10 == 414) {
            return "LOG ONLY The URI of the request is too long and won’t be processed";
        }
        if (i10 == 500) {
            return "LOG ONLY There's an error processing the request.";
        }
        if (i10 == 501) {
            return "LOG ONLY Endpoint is currently unavailable and reserved for future use.";
        }
        switch (i10) {
            case 200:
                return "LOG ONLY The request was successful; no errors or faults.";
            case BR.inviter_email_id /* 201 */:
                return "LOG ONLY Creation request was successful.";
            case BR.isActionDisabled /* 202 */:
                return "LOG ONLY Modification request was accepted but may not have completed.";
            default:
                switch (i10) {
                    case BR.skipTopPadding /* 403 */:
                        return "LOG ONLY The request wasn’t accepted due to an issue with the music user token or because it’s using incorrect authentication.";
                    case 404:
                        return "LOG ONLY The requested resource doesn't exist.";
                    case 405:
                        return "LOG ONLY The method can’t be used for the request.";
                    default:
                        return F9.c.a(i10, "LOG ONLY UNKNOWN code: ");
                }
        }
    }

    public static final ViewParent f(View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final boolean g(Ei.U u9) {
        kotlin.jvm.internal.l.g(u9, "<this>");
        return u9.getGetter() == null;
    }

    public static final boolean h(Throwable th2) {
        Class<?> superclass = th2.getClass();
        while (!kotlin.jvm.internal.l.c(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static void i(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = (Animator) arrayList.get(i10);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void j(ViewGroup viewGroup, float f10) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof Bf.g) {
            ((Bf.g) background).l(f10);
        }
    }

    public static void k(View view, Bf.g gVar) {
        p305of.a aVar = gVar.f1316a.f1330b;
        if (aVar == null || !aVar.f67418a) {
            return;
        }
        float fD = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            fD += x2.E.d.d((View) parent);
        }
        Bf.g.b bVar = gVar.f1316a;
        if (bVar.l != fD) {
            bVar.l = fD;
            gVar.u();
        }
    }

    public static void l(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof Bf.g) {
            k(viewGroup, (Bf.g) background);
        }
    }

    public static String m(int i10) {
        if (i10 == 204) {
            return "LOG ONLY HTTP No Content";
        }
        if (i10 == 409) {
            return "LOG ONLY HTTP Conflict";
        }
        if (i10 == 429) {
            return "LOG ONLY HTTP Too Many Requests";
        }
        if (i10 == 503) {
            return "LOG ONLY HTTP Service Unavailable";
        }
        if (i10 == 301) {
            return "LOG ONLY HTTP Moved Permanently";
        }
        if (i10 == 302) {
            return "LOG ONLY HTTP Found";
        }
        if (i10 == 400) {
            return "LOG ONLY HTTP Bad Request";
        }
        if (i10 == 401) {
            return "LOG ONLY HTTP Unauthorized";
        }
        if (i10 == 413) {
            return "LOG ONLY HTTP Payload Too Large";
        }
        if (i10 == 414) {
            return "LOG ONLY HTTP URI Too Long";
        }
        if (i10 == 500) {
            return "LOG ONLY HTTP Internal Server Error";
        }
        if (i10 == 501) {
            return "LOG ONLY HTTP Not Implemeneted";
        }
        switch (i10) {
            case 200:
                return "LOG ONLY HTTP OK";
            case BR.inviter_email_id /* 201 */:
                return "LOG ONLY HTTP Created";
            case BR.isActionDisabled /* 202 */:
                return "LOG ONLY HTTP Accepted";
            default:
                switch (i10) {
                    case BR.skipTopPadding /* 403 */:
                        return "LOG ONLY HTTP Forbidden";
                    case 404:
                        return "LOG ONLY HTTP Not Found";
                    case 405:
                        return "LOG ONLY HTTP Method Not Allowed";
                    default:
                        return F9.c.a(i10, "LOG ONLY HTTP UNKNOWN code: ");
                }
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f13022a) {
            case 5:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).f0());
            default:
                return ((L4) I4.f53457b.get()).l0();
        }
    }
}
