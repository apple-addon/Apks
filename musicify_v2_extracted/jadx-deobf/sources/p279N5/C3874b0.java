package p279N5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.room.AbstractC9504w;
import androidx.room.C9501t;
import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.C9566j;
import androidx.work.impl.utils.C9569m;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0382d;
import p037Bf.C0383e;
import p037Bf.C0385g;
import p037Bf.C0387i;
import p048C4.C0558f;
import p106Ei.InterfaceC1124U;
import p118F9.C1357c;
import p196J4.C2600M0;
import p234L0.C3408a;
import p258M5.AbstractC3639r;
import p299O5.C4396c;
import p320P5.C4582c;
import p371Re.InterfaceC5193Q;
import p383S5.C5749p;
import p443V5.C7046c;
import p800of.C21209a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: N5.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C3874b0 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f13185b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13186a;

    public /* synthetic */ C3874b0(int i10) {
        this.f13186a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m5957b(AutoCloseable autoCloseable, Throwable th2) {
        if (autoCloseable != null) {
            if (th2 == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th3) {
                C3408a.m5302g(th2, th3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C0382d m5958c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? new C0387i() : new C0383e();
        }
        return new C0387i();
    }

    /* JADX INFO: renamed from: d */
    public static final C3870Z m5959d(Context p8, C9552a p10) {
        AbstractC9504w.a aVarM13857a;
        C19981l.m26525g(p8, "context");
        C19981l.m26525g(p10, "configuration");
        C7046c c7046c = new C7046c(p10.f34572c);
        Context applicationContext = p8.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        C9569m c9569m = c7046c.f23803a;
        C19981l.m26524f(c9569m, "getSerialTaskExecutor(...)");
        boolean z10 = p8.getResources().getBoolean(R.bool.workmanager_test_configuration);
        C0558f clock = p10.f34573d;
        C19981l.m26525g(clock, "clock");
        if (z10) {
            aVarM13857a = new AbstractC9504w.a(applicationContext, WorkDatabase.class, null);
            aVarM13857a.f34334i = true;
        } else {
            aVarM13857a = C9501t.m13857a(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            aVarM13857a.f34333h = new C2600M0(applicationContext);
        }
        aVarM13857a.f34331f = c9569m;
        aVarM13857a.f34329d.add(new C3871a(clock));
        aVarM13857a.m13864a(C3883g.f13204c);
        aVarM13857a.m13864a(new C3903q(applicationContext, 2, 3));
        aVarM13857a.m13864a(C3885h.f13206c);
        aVarM13857a.m13864a(C3887i.f13212c);
        aVarM13857a.m13864a(new C3903q(applicationContext, 5, 6));
        aVarM13857a.m13864a(C3889j.f13214c);
        aVarM13857a.m13864a(C3891k.f13239c);
        aVarM13857a.m13864a(C3893l.f13242c);
        aVarM13857a.m13864a(new C3876c0(applicationContext));
        aVarM13857a.m13864a(new C3903q(applicationContext, 10, 11));
        aVarM13857a.m13864a(C3875c.f13187c);
        aVarM13857a.m13864a(C3877d.f13189c);
        aVarM13857a.m13864a(C3879e.f13191c);
        aVarM13857a.m13864a(C3881f.f13196c);
        aVarM13857a.m13864a(new C3903q(applicationContext, 21, 22));
        aVarM13857a.f34341p = false;
        aVarM13857a.f34342q = true;
        aVarM13857a.f34343r = true;
        WorkDatabase p11 = (WorkDatabase) aVarM13857a.m13865b();
        Context applicationContext2 = p8.getApplicationContext();
        C19981l.m26524f(applicationContext2, "getApplicationContext(...)");
        C5749p p12 = new C5749p(applicationContext2, c7046c);
        C3901p p13 = new C3901p(p8.getApplicationContext(), p10, c7046c, p11);
        C3872a0 schedulersCreator = C3872a0.f13184a;
        C19981l.m26525g(schedulersCreator, "schedulersCreator");
        schedulersCreator.getClass();
        C7046c p14 = c7046c;
        C19981l.m26525g(p8, "p0");
        C19981l.m26525g(p10, "p1");
        C19981l.m26525g(p14, "p2");
        C19981l.m26525g(p11, "p3");
        C19981l.m26525g(p12, "p4");
        C19981l.m26525g(p13, "p5");
        int i10 = C3907u.f13285a;
        C4582c c4582c = new C4582c(p8, p11, p10);
        C9566j.m13954a(p8, SystemJobService.class, true);
        AbstractC3639r.m5643a().getClass();
        return new C3870Z(p8.getApplicationContext(), p10, c7046c, p11, C10076o.m14390t(c4582c, new C4396c(p8, p10, p12, p13, new C3868X(p13, p14), p14)), p13, p12);
    }

    /* JADX INFO: renamed from: e */
    public static String m5960e(int i10) {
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
            case C13449BR.inviter_email_id /* 201 */:
                return "LOG ONLY Creation request was successful.";
            case C13449BR.isActionDisabled /* 202 */:
                return "LOG ONLY Modification request was accepted but may not have completed.";
            default:
                switch (i10) {
                    case C13449BR.skipTopPadding /* 403 */:
                        return "LOG ONLY The request wasn’t accepted due to an issue with the music user token or because it’s using incorrect authentication.";
                    case 404:
                        return "LOG ONLY The requested resource doesn't exist.";
                    case 405:
                        return "LOG ONLY The method can’t be used for the request.";
                    default:
                        return C1357c.m2282a(i10, "LOG ONLY UNKNOWN code: ");
                }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final ViewParent m5961f(View view) {
        C19981l.m26525g(view, "<this>");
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

    /* JADX INFO: renamed from: g */
    public static final boolean m5962g(InterfaceC1124U interfaceC1124U) {
        C19981l.m26525g(interfaceC1124U, "<this>");
        return interfaceC1124U.getGetter() == null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m5963h(Throwable th2) {
        Class<?> superclass = th2.getClass();
        while (!C19981l.m26521c(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static void m5964i(AnimatorSet animatorSet, ArrayList arrayList) {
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

    /* JADX INFO: renamed from: j */
    public static void m5965j(ViewGroup viewGroup, float f10) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof C0385g) {
            ((C0385g) background).m666l(f10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m5966k(View view, C0385g c0385g) {
        C21209a c21209a = c0385g.f1299a.f1314b;
        if (c21209a == null || !c21209a.f69096a) {
            return;
        }
        float fM30935d = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            fM30935d += C24861E.d.m30935d((View) parent);
        }
        C0385g.b bVar = c0385g.f1299a;
        if (bVar.f1324l != fM30935d) {
            bVar.f1324l = fM30935d;
            c0385g.m675u();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m5967l(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof C0385g) {
            m5966k(viewGroup, (C0385g) background);
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m5968m(int i10) {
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
            case C13449BR.inviter_email_id /* 201 */:
                return "LOG ONLY HTTP Created";
            case C13449BR.isActionDisabled /* 202 */:
                return "LOG ONLY HTTP Accepted";
            default:
                switch (i10) {
                    case C13449BR.skipTopPadding /* 403 */:
                        return "LOG ONLY HTTP Forbidden";
                    case 404:
                        return "LOG ONLY HTTP Not Found";
                    case 405:
                        return "LOG ONLY HTTP Method Not Allowed";
                    default:
                        return C1357c.m2282a(i10, "LOG ONLY HTTP UNKNOWN code: ");
                }
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f13186a) {
            case 5:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20924f0());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20936l0();
        }
    }
}
