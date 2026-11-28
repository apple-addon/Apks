package p869s7;

import android.text.Layout;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p292Nj.C4068O;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p356R.C4907d;
import p371Re.InterfaceC5193Q;
import p417Tj.C6496b;
import p533Zf.C8302v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: s7.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C23116x implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77181a;

    public /* synthetic */ C23116x(int i10) {
        this.f77181a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C6496b m29404b(final C4068O c4068o) {
        final C6496b c6496b = new C6496b(c4068o);
        c4068o.mo6129G(new InterfaceC21233l() { // from class: Tj.c
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                Throwable th2 = (Throwable) obj;
                C6496b c6496b2 = c6496b;
                C8302v<Object> c8302v = c6496b2.f21823b;
                if (th2 == null) {
                    c8302v.m10833l(c4068o.m6285Y());
                } else if (th2 instanceof CancellationException) {
                    c8302v.m10833l(new C6495a((CancellationException) th2));
                } else if (c8302v.m10834m(th2)) {
                    c6496b2.f21824c = true;
                }
                return Unit.f64582a;
            }
        });
        return c6496b;
    }

    /* JADX INFO: renamed from: c */
    public static final void m29405c(long j10, EnumC4150D0 enumC4150D0) {
        if (enumC4150D0 == EnumC4150D0.Vertical) {
            if (C4287a.m6452g(j10) != Integer.MAX_VALUE) {
                return;
            }
            C4907d.m7141c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (C4287a.m6453h(j10) != Integer.MAX_VALUE) {
                return;
            }
            C4907d.m7141c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int m29406d(Layout layout, int i10, boolean z10) {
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

    /* JADX INFO: renamed from: e */
    public static final float m29407e(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 * f11;
        float f17 = 2;
        return (((((f14 + f15) * 3) * f16) + (f14 - (((f17 * f14) + f15) * (f17 * f11)))) * f10) - ((f12 - f13) * ((f11 - f16) * 6));
    }

    /* JADX INFO: renamed from: f */
    public static final String m29408f(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m29409g(byte b10) {
        return b10 > -65;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f77181a) {
            case 4:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21735d());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20955x());
        }
    }
}
