package M9;

import O4.C1812w;
import O4.G;
import O4.H;
import O4.InterfaceC1800j;
import O4.N;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.C3547j0;
import com.apple.android.music.utils.ExtensionsKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k.h.b;
import kotlin.Pair;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityC2871t f12325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S4.a f12326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<H2.c> f12327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3547j0 f12328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f12329e;

    public d(ActivityC2871t activityC2871t, S4.a aVar) {
        this.f12325a = activityC2871t;
        this.f12326b = aVar;
        H2.c cVar = aVar.f19118b;
        this.f12327c = cVar != null ? new WeakReference<>(cVar) : null;
    }

    @Override // O4.C1812w.b
    public final void a(C1812w controller, G destination, Bundle bundle) {
        String string;
        String strValueOf;
        boolean z10;
        Pair pair;
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(destination, "destination");
        if (destination instanceof InterfaceC1800j) {
            return;
        }
        WeakReference<H2.c> weakReference = this.f12327c;
        H2.c cVar = weakReference != null ? weakReference.get() : null;
        if (weakReference != null && cVar == null) {
            controller.h(this);
            return;
        }
        ActivityC2871t activityC2871t = this.f12325a;
        CharSequence charSequence = destination.f14635d;
        if (charSequence == null) {
            string = null;
        } else {
            Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
            StringBuffer stringBuffer = new StringBuffer();
            Map mapE = bundle != null ? p218k5.b.e(bundle) : y.f36259a;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup == null || !mapE.containsKey(strGroup)) {
                    throw new IllegalArgumentException(("Could not find \"" + strGroup + "\" in " + bundle + " to fill label \"" + ((Object) charSequence) + '\"').toString());
                }
                matcher.appendReplacement(stringBuffer, "");
                O4.r rVar = destination.g().get(strGroup);
                N<Object> n10 = rVar != null ? rVar.f14716a : null;
                N.a aVar = N.f14673c;
                if (kotlin.jvm.internal.l.c(n10, aVar)) {
                    kotlin.jvm.internal.l.d(bundle);
                    strValueOf = activityC2871t.getString(((Integer) aVar.a(strGroup, bundle)).intValue());
                } else {
                    kotlin.jvm.internal.l.d(n10);
                    kotlin.jvm.internal.l.d(bundle);
                    strValueOf = String.valueOf(n10.a(strGroup, bundle));
                }
                kotlin.jvm.internal.l.d(strValueOf);
                stringBuffer.append(strValueOf);
            }
            matcher.appendTail(stringBuffer);
            string = stringBuffer.toString();
        }
        if (string != null) {
            new a(activityC2871t);
            p445vi.d dVarB = kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class);
            new b(activityC2871t);
            new c(activityC2871t);
            f0 viewModelStore = activityC2871t.getViewModelStore();
            e0.c factory = activityC2871t.getDefaultViewModelProviderFactory();
            p374s3.a defaultViewModelCreationExtras = activityC2871t.getDefaultViewModelCreationExtras();
            kotlin.jvm.internal.l.g(factory, "factory");
            p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultViewModelCreationExtras);
            String strH = dVarB.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ExtensionsKt.x(((MainActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB)).getActionBarTitle(), string.toString());
        }
        S4.a aVar2 = this.f12326b;
        int i10 = G.f14631f;
        Iterator it = G.a.b(destination).iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            G g10 = (G) it.next();
            if (aVar2.f19117a.contains(Integer.valueOf(g10.f14633b.f16919e))) {
                if (g10 instanceof H) {
                    int i11 = destination.f14633b.f16919e;
                    int i12 = H.f14643h;
                    if (i11 == H.a.a((H) g10).f14633b.f16919e) {
                    }
                }
                z10 = true;
                break;
            }
        }
        if (cVar == null && z10) {
            b(null, 0);
            return;
        }
        boolean z11 = cVar != null && z10;
        C3547j0 c3547j0 = this.f12328d;
        if (c3547j0 != null) {
            pair = new Pair(c3547j0, Boolean.TRUE);
        } else {
            C3547j0 c3547j1 = new C3547j0(activityC2871t);
            this.f12328d = c3547j1;
            pair = new Pair(c3547j1, Boolean.FALSE);
        }
        p250m.b bVar = (p250m.b) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        b(bVar, z11 ? R.string.nav_app_bar_open_drawer_description : R.string.nav_app_bar_navigate_up_description);
        float f10 = z11 ? 0.0f : 1.0f;
        if (!zBooleanValue) {
            bVar.setProgress(f10);
            return;
        }
        float f11 = bVar.f64615i;
        ObjectAnimator objectAnimator = this.f12329e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bVar, "progress", f11, f10);
        this.f12329e = objectAnimatorOfFloat;
        kotlin.jvm.internal.l.e(objectAnimatorOfFloat, "null cannot be cast to non-null type android.animation.ObjectAnimator");
        objectAnimatorOfFloat.start();
    }

    public final void b(p250m.b bVar, int i10) {
        ActivityC2871t activityC2871t = this.f12325a;
        k.h.b bVar2 = null;
        p212k.d dVar = activityC2871t instanceof p212k.d ? (p212k.d) activityC2871t : null;
        p212k.a aVarP = dVar != null ? dVar.P() : null;
        if (aVarP == null) {
            throw new IllegalStateException(("Activity " + dVar + " does not have an ActionBar set via setSupportActionBar()").toString());
        }
        aVarP.m(bVar != null);
        if (dVar != null) {
            p212k.h hVar = (p212k.h) dVar.O();
            hVar.getClass();
            bVar2 = hVar.new b();
        }
        if (bVar2 == null) {
            throw new IllegalStateException(("Activity " + dVar + " does not have an DrawerToggleDelegate set").toString());
        }
        p212k.h hVar2 = p212k.h.this;
        hVar2.G();
        p212k.a aVar = hVar2.f61580L;
        if (aVar != null) {
            aVar.s(bVar);
            aVar.q(i10);
        }
    }
}
