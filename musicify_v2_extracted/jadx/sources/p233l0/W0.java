package p233l0;

import M.a;
import M.c;
import android.content.ClipData;
import com.apple.android.music.library3.librarypin.o;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.l;
import p173i1.x;
import p308oi.p;
import p312p1.C5665j0;
import p439vc.k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f63123b;

    public /* synthetic */ W0(int i10, ArrayList arrayList) {
        this.f63122a = 2;
        this.f63123b = arrayList;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        String string;
        switch (this.f63122a) {
            case 0:
                C5665j0 c5665j0 = (C5665j0) obj;
                b1 b1Var = (b1) this.f63123b;
                b1Var.v2();
                b1Var.f63155U.d();
                int itemCount = c5665j0.f67942a.getItemCount();
                int i10 = 0;
                boolean z10 = false;
                while (true) {
                    ClipData clipData = c5665j0.f67942a;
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
                            l.f(string, "toString(...)");
                        } else {
                            string = null;
                        }
                        a aVarA = c.a(b1Var);
                        if (aVarA != null) {
                            aVarA.a();
                            throw null;
                        }
                        if (string != null) {
                            m1.h(b1Var.f63153Q, string, null, false, 14);
                        }
                        return Boolean.TRUE;
                    }
                    z10 = z10 || clipData.getItemAt(i10).getText() != null;
                    i10++;
                }
                break;
            case 1:
                ((x) obj).a();
                ((E) this.f63123b).f62968a = ((U0.c) obj2).f21743a;
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                k.a((ArrayList) this.f63123b, (InterfaceC6988n) obj, o.m(1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ W0(Object obj, int i10) {
        this.f63122a = i10;
        this.f63123b = obj;
    }
}
