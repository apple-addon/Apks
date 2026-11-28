package p378s7;

import Nj.O;
import O.D0;
import O1.a;
import R.d;
import Re.Q;
import Tj.b;
import Zf.v;
import android.text.Layout;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.L4;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class x implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75450a;

    public /* synthetic */ x(int i10) {
        this.f75450a = i10;
    }

    public static final b b(final O o10) {
        final b bVar = new b(o10);
        o10.G(new l() { // from class: Tj.c
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Throwable th2 = (Throwable) obj;
                b bVar2 = bVar;
                v<Object> vVar = bVar2.f21555b;
                if (th2 == null) {
                    vVar.l(o10.Y());
                } else if (th2 instanceof CancellationException) {
                    vVar.l(new a((CancellationException) th2));
                } else if (vVar.m(th2)) {
                    bVar2.f21556c = true;
                }
                return Unit.f62964a;
            }
        });
        return bVar;
    }

    public static final void c(long j10, D0 d10) {
        if (d10 == D0.Vertical) {
            if (a.g(j10) != Integer.MAX_VALUE) {
                return;
            }
            d.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (a.h(j10) != Integer.MAX_VALUE) {
                return;
            }
            d.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final int d(Layout layout, int i10, boolean z10) {
        if (i10 <= 0) {
            return 0;
        }
        if (i10 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i10);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i10 || lineEnd == i10) {
            if (lineStart == i10) {
                if (z10) {
                    return lineForOffset - 1;
                }
            } else if (!z10) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final float e(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 * f11;
        float f17 = 2;
        return (((((f14 + f15) * 3) * f16) + (f14 - (((f17 * f14) + f15) * (f17 * f11)))) * f10) - ((f12 - f13) * ((f11 - f16) * 6));
    }

    public static final String f(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static boolean g(byte b10) {
        return b10 > -65;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f75450a) {
            case 4:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).d());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).x());
        }
    }
}
