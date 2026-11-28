package com.apple.android.music.common;

import O4.C1808s;
import O4.C1812w;
import android.os.Bundle;
import androidx.compose.ui.platform.ComposeView;
import com.apple.android.music.R;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f40701a;

    public T(MainActivity mainActivity) {
        this.f40701a = mainActivity;
    }

    @Override // O4.C1812w.b
    public final void a(C1812w controller, O4.G destination, Bundle bundle) {
        Object next;
        O4.G g10;
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(destination, "destination");
        boolean z10 = destination.f14633b.f16919e == R.id.music_content;
        boolean zC = kotlin.jvm.internal.l.c(destination.f14632a, "dialog");
        Iterator it = p042bi.v.x0(controller.f14735b.f16894f).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = ((Fj.a) Fj.p.t(it)).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((C1808s) next).f14721b instanceof O4.H);
        C1808s c1808s = (C1808s) next;
        boolean z11 = zC && (c1808s != null && (g10 = c1808s.f14721b) != null && g10.f14633b.f16919e == R.id.music_content);
        int i10 = MainActivity.f40503n1;
        p338q8.S s10 = this.f40701a.f40505c1;
        if (s10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ComposeView topAndBottomGradients = s10.f71057h0;
        kotlin.jvm.internal.l.f(topAndBottomGradients, "topAndBottomGradients");
        topAndBottomGradients.setVisibility((z10 || z11) ? 8 : 0);
    }
}
