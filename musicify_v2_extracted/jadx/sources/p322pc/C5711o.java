package p322pc;

import X2.j;
import Z2.C2752f;
import android.content.Context;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p135g3.B;
import p135g3.E;
import p302oc.b;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: pc.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5711o {
    public static final void a(final float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-99857849);
        if ((i10 & 1) == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            f10 = b.f67353x;
            C2752f.a(new RemoteViews(((Context) c6994qI.y(j.f25517b)).getPackageName(), R.layout.appwidget_empty_list_item), B.g(new E(m3.b.e.f65081a)), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(f10, i10) { // from class: pc.n

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f68521a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C5711o.a(this.f68521a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
