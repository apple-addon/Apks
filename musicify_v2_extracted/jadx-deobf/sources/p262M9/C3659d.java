package p262M9;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.views.C12140j0;
import com.apple.android.music.utils.ExtensionsKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p153H2.InterfaceC1883c;
import p298O4.AbstractC4357N;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4385r;
import p298O4.C4390w;
import p298O4.InterfaceC4377j;
import p382S4.C5732a;
import p722k.AbstractC19606a;
import p722k.ActivityC19609d;
import p722k.LayoutInflaterFactory2C19613h;
import p722k.LayoutInflaterFactory2C19613h.b;
import p728k5.C19676b;
import p755m.C20419b;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: M9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3659d implements C4390w.b {

    /* JADX INFO: renamed from: a */
    public final ActivityC9033t f12477a;

    /* JADX INFO: renamed from: b */
    public final C5732a f12478b;

    /* JADX INFO: renamed from: c */
    public final WeakReference<InterfaceC1883c> f12479c;

    /* JADX INFO: renamed from: d */
    public C12140j0 f12480d;

    /* JADX INFO: renamed from: e */
    public ObjectAnimator f12481e;

    public C3659d(ActivityC9033t activityC9033t, C5732a c5732a) {
        this.f12477a = activityC9033t;
        this.f12478b = c5732a;
        InterfaceC1883c interfaceC1883c = c5732a.f19363b;
        this.f12479c = interfaceC1883c != null ? new WeakReference<>(interfaceC1883c) : null;
    }

    @Override // p298O4.C4390w.b
    /* JADX INFO: renamed from: a */
    public final void mo5659a(C4390w controller, C4350G destination, Bundle bundle) {
        String string;
        String strValueOf;
        boolean z10;
        Pair pair;
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(destination, "destination");
        if (destination instanceof InterfaceC4377j) {
            return;
        }
        WeakReference<InterfaceC1883c> weakReference = this.f12479c;
        InterfaceC1883c interfaceC1883c = weakReference != null ? weakReference.get() : null;
        if (weakReference != null && interfaceC1883c == null) {
            controller.m6723h(this);
            return;
        }
        ActivityC9033t activityC9033t = this.f12477a;
        CharSequence charSequence = destination.f14822d;
        if (charSequence == null) {
            string = null;
        } else {
            Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
            StringBuffer stringBuffer = new StringBuffer();
            Map mapM26257e = bundle != null ? C19676b.m26257e(bundle) : C10086y.f36820a;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup == null || !mapM26257e.containsKey(strGroup)) {
                    throw new IllegalArgumentException(("Could not find \"" + strGroup + "\" in " + bundle + " to fill label \"" + ((Object) charSequence) + '\"').toString());
                }
                matcher.appendReplacement(stringBuffer, "");
                C4385r c4385r = destination.m6665g().get(strGroup);
                AbstractC4357N<Object> abstractC4357N = c4385r != null ? c4385r.f14904a : null;
                AbstractC4357N.a aVar = AbstractC4357N.f14860c;
                if (C19981l.m26521c(abstractC4357N, aVar)) {
                    C19981l.m26522d(bundle);
                    strValueOf = activityC9033t.getString(((Integer) aVar.mo6680a(strGroup, bundle)).intValue());
                } else {
                    C19981l.m26522d(abstractC4357N);
                    C19981l.m26522d(bundle);
                    strValueOf = String.valueOf(abstractC4357N.mo6680a(strGroup, bundle));
                }
                C19981l.m26522d(strValueOf);
                stringBuffer.append(strValueOf);
            }
            matcher.appendTail(stringBuffer);
            string = stringBuffer.toString();
        }
        if (string != null) {
            new C3656a(activityC9033t);
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(MainActivityViewModel.class);
            new C3657b(activityC9033t);
            new C3658c(activityC9033t);
            C9167f0 viewModelStore = activityC9033t.getViewModelStore();
            C9165e0.c factory = activityC9033t.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultViewModelCreationExtras = activityC9033t.getDefaultViewModelCreationExtras();
            C19981l.m26525g(factory, "factory");
            C23411d c23411d = new C23411d(viewModelStore, factory, defaultViewModelCreationExtras);
            String strMo26514h = interfaceC23815dMo26494b.mo26514h();
            if (strMo26514h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            ExtensionsKt.m19318x(((MainActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b)).getActionBarTitle(), string.toString());
        }
        C5732a c5732a = this.f12478b;
        int i10 = C4350G.f14818f;
        Iterator it = C4350G.a.m6669b(destination).iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            C4350G c4350g = (C4350G) it.next();
            if (c5732a.f19362a.contains(Integer.valueOf(c4350g.f14820b.f17135e))) {
                if (c4350g instanceof C4351H) {
                    int i11 = destination.f14820b.f17135e;
                    int i12 = C4351H.f14830h;
                    if (i11 == C4351H.a.m6674a((C4351H) c4350g).f14820b.f17135e) {
                    }
                }
                z10 = true;
                break;
            }
        }
        if (interfaceC1883c == null && z10) {
            m5660b(null, 0);
            return;
        }
        boolean z11 = interfaceC1883c != null && z10;
        C12140j0 c12140j0 = this.f12480d;
        if (c12140j0 != null) {
            pair = new Pair(c12140j0, Boolean.TRUE);
        } else {
            C12140j0 c12140j1 = new C12140j0(activityC9033t);
            this.f12480d = c12140j1;
            pair = new Pair(c12140j1, Boolean.FALSE);
        }
        C20419b c20419b = (C20419b) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        m5660b(c20419b, z11 ? R.string.nav_app_bar_open_drawer_description : R.string.nav_app_bar_navigate_up_description);
        float f10 = z11 ? 0.0f : 1.0f;
        if (!zBooleanValue) {
            c20419b.setProgress(f10);
            return;
        }
        float f11 = c20419b.f66263i;
        ObjectAnimator objectAnimator = this.f12481e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c20419b, "progress", f11, f10);
        this.f12481e = objectAnimatorOfFloat;
        C19981l.m26523e(objectAnimatorOfFloat, "null cannot be cast to non-null type android.animation.ObjectAnimator");
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: b */
    public final void m5660b(C20419b c20419b, int i10) {
        ActivityC9033t activityC9033t = this.f12477a;
        LayoutInflaterFactory2C19613h.b bVar = null;
        ActivityC19609d activityC19609d = activityC9033t instanceof ActivityC19609d ? (ActivityC19609d) activityC9033t : null;
        AbstractC19606a abstractC19606aM26102P = activityC19609d != null ? activityC19609d.m26102P() : null;
        if (abstractC19606aM26102P == null) {
            throw new IllegalStateException(("Activity " + activityC19609d + " does not have an ActionBar set via setSupportActionBar()").toString());
        }
        abstractC19606aM26102P.mo26083m(c20419b != null);
        if (activityC19609d != null) {
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) activityC19609d.m26101O();
            layoutInflaterFactory2C19613h.getClass();
            bVar = layoutInflaterFactory2C19613h.new b();
        }
        if (bVar == null) {
            throw new IllegalStateException(("Activity " + activityC19609d + " does not have an DrawerToggleDelegate set").toString());
        }
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h2 = LayoutInflaterFactory2C19613h.this;
        layoutInflaterFactory2C19613h2.m26133G();
        AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h2.f63178L;
        if (abstractC19606a != null) {
            abstractC19606a.mo26089s(c20419b);
            abstractC19606a.mo26087q(i10);
        }
    }
}
