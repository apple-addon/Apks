package p808p1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.view.View;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1151k0;
import p135G5.C1559o;
import p135G5.C1561q;
import p135G5.InterfaceC1560p;
import p292Nj.C4130u0;
import p295O1.C4291e;
import p295O1.C4299m;

/* JADX INFO: renamed from: p1.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21424Y {
    /* JADX INFO: renamed from: a */
    public static final C21477q0 m28163a(View view) {
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            C4291e c4291eM6258b = C4130u0.m6258b(context);
            long jM1879b = C1151k0.m1879b(configuration.screenWidthDp, configuration.screenHeightDp);
            return new C21477q0(C4299m.m6494b(c4291eM6258b.mo6318U1(jM1879b)), jM1879b);
        }
        InterfaceC1560p.f5093a.getClass();
        InterfaceC1560p.a aVar = InterfaceC1560p.a.f5094a;
        C1561q it = InterfaceC1560p.a.f5095b;
        C19981l.m26525g(it, "it");
        C1559o c1559oMo2667a = it.mo2667a(baseContext);
        long jWidth = (((long) c1559oMo2667a.m2666a().width()) << 32) | (((long) c1559oMo2667a.m2666a().height()) & 4294967295L);
        return new C21477q0(jWidth, C4130u0.m6258b(baseContext).mo6314C(C4299m.m6495c(jWidth)));
    }
}
