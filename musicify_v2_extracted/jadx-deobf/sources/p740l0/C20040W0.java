package p740l0;

import android.content.ClipData;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19981l;
import p252M.AbstractC3563a;
import p252M.C3565c;
import p419U0.C6543c;
import p683i1.C19081x;
import p803oi.InterfaceC21237p;
import p808p1.C21456j0;
import p984z0.InterfaceC25604n;
import vc.C23732k;

/* JADX INFO: renamed from: l0.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20040W0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f64743a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f64744b;

    public /* synthetic */ C20040W0(int i10, ArrayList arrayList) {
        this.f64743a = 2;
        this.f64744b = arrayList;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        String string;
        switch (this.f64743a) {
            case 0:
                C21456j0 c21456j0 = (C21456j0) obj;
                C20052b1 c20052b1 = (C20052b1) this.f64744b;
                c20052b1.m26577v2();
                c20052b1.f64776U.m26964d();
                int itemCount = c21456j0.f69627a.getItemCount();
                int i10 = 0;
                boolean z10 = false;
                while (true) {
                    ClipData clipData = c21456j0.f69627a;
                    if (i10 >= itemCount) {
                        if (z10) {
                            StringBuilder sb2 = new StringBuilder();
                            int itemCount2 = clipData.getItemCount();
                            boolean z11 = false;
                            for (int i11 = 0; i11 < itemCount2; i11++) {
                                CharSequence text = clipData.getItemAt(i11).getText();
                                if (text != null) {
                                    if (z11) {
                                        sb2.append("\n");
                                    }
                                    sb2.append(text);
                                    z11 = true;
                                }
                            }
                            string = sb2.toString();
                            C19981l.m26524f(string, "toString(...)");
                        } else {
                            string = null;
                        }
                        AbstractC3563a abstractC3563aM5479a = C3565c.m5479a(c20052b1);
                        if (abstractC3563aM5479a != null) {
                            abstractC3563aM5479a.m5478a();
                            throw null;
                        }
                        if (string != null) {
                            C20085m1.m26622h(c20052b1.f64774Q, string, null, false, 14);
                        }
                        return Boolean.TRUE;
                    }
                    z10 = z10 || clipData.getItemAt(i10).getText() != null;
                    i10++;
                }
                break;
            case 1:
                ((C19081x) obj).m25297a();
                ((C19963E) this.f64744b).f64586a = ((C6543c) obj2).f22019a;
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                C23732k.m30079a((ArrayList) this.f64744b, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C20040W0(Object obj, int i10) {
        this.f64743a = i10;
        this.f64744b = obj;
    }
}
