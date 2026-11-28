package com.apple.android.music.common;

import android.os.Bundle;
import androidx.compose.p555ui.platform.ComposeView;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1452a;
import p128Fj.C1467p;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4386s;
import p298O4.C4390w;
import p829q8.AbstractC22174S;

/* JADX INFO: renamed from: com.apple.android.music.common.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11589T implements C4390w.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MainActivity f41889a;

    public C11589T(MainActivity mainActivity) {
        this.f41889a = mainActivity;
    }

    @Override // p298O4.C4390w.b
    /* JADX INFO: renamed from: a */
    public final void mo5659a(C4390w controller, C4350G destination, Bundle bundle) {
        Object next;
        C4350G c4350g;
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(destination, "destination");
        boolean z10 = destination.f14820b.f17135e == R.id.music_content;
        boolean zM26521c = C19981l.m26521c(destination.f14819a, "dialog");
        Iterator it = C10083v.m14468x0(controller.f14923b.f17108f).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = ((C1452a) C1467p.m2504t(it)).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((C4386s) next).f14909b instanceof C4351H);
        C4386s c4386s = (C4386s) next;
        boolean z11 = zM26521c && (c4386s != null && (c4350g = c4386s.f14909b) != null && c4350g.f14820b.f17135e == R.id.music_content);
        int i10 = MainActivity.f41689n1;
        AbstractC22174S abstractC22174S = this.f41889a.f41691c1;
        if (abstractC22174S == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ComposeView topAndBottomGradients = abstractC22174S.f72765h0;
        C19981l.m26524f(topAndBottomGradients, "topAndBottomGradients");
        topAndBottomGradients.setVisibility((z10 || z11) ? 8 : 0);
    }
}
