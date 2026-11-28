package p312p1;

import Ei.k0;
import G5.o;
import G5.p;
import G5.q;
import Nj.C1727u0;
import O1.e;
import O1.m;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.view.View;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static final C5679q0 a(View view) {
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
            e eVarB = C1727u0.b(context);
            long jB = k0.b(configuration.screenWidthDp, configuration.screenHeightDp);
            return new C5679q0(m.b(eVarB.U1(jB)), jB);
        }
        p.f5055a.getClass();
        p.a aVar = p.a.f5056a;
        q it = p.a.f5057b;
        l.g(it, "it");
        o oVarA = it.a(baseContext);
        long jWidth = (((long) oVarA.a().width()) << 32) | (((long) oVarA.a().height()) & 4294967295L);
        return new C5679q0(jWidth, C1727u0.b(baseContext).C(m.c(jWidth)));
    }
}
