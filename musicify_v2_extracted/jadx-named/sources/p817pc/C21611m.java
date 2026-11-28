package p817pc;

import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15421d;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p520Z2.C8115f;
import p651g3.C18637B;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21611m {
    /* JADX INFO: renamed from: a */
    public static final void m28291a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2064844981);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C8115f.m10636a(new RemoteViews(((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getPackageName(), R.layout.appwidget_empty_grid_item), C18637B.m24775h(InterfaceC7616s.a.f25880a), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15421d(i10, 1);
        }
    }
}
