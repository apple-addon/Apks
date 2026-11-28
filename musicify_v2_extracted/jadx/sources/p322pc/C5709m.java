package p322pc;

import X2.j;
import X2.s;
import Z2.C2752f;
import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import com.apple.android.music.ui.modal.C4092d;
import p135g3.B;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: pc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5709m {
    public static final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2064844981);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C2752f.a(new RemoteViews(((Context) c6994qI.y(j.f25517b)).getPackageName(), R.layout.appwidget_empty_grid_item), B.h(s.a.f25535a), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4092d(i10, 1);
        }
    }
}
