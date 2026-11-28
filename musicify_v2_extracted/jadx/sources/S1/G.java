package S1;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p312p1.AbstractC5643a;
import p468x2.InterfaceC6773q;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC5643a implements I, InterfaceC6773q {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f18975H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f18976L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Window f18977k;
    public final C0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f18978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f18979y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends x2.U.b {
        public a() {
            super(1);
        }

        @Override // x2.U.b
        public final p468x2.V c(p468x2.V v9, List<p468x2.U> list) {
            G g10 = G.this;
            if (!g10.f18979y) {
                View childAt = g10.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, g10.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, g10.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    return v9.f82818a.n(iMax, iMax2, iMax3, iMax4);
                }
            }
            return v9;
        }

        @Override // x2.U.b
        public final x2.U.a d(p468x2.U u9, x2.U.a aVar) {
            G g10 = G.this;
            if (!g10.f18979y) {
                View childAt = g10.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, g10.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, g10.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    p272n2.b bVarA = p272n2.b.a(iMax, iMax2, iMax3, iMax4);
                    p272n2.b bVar = aVar.f82809a;
                    int i10 = bVarA.f65670a;
                    int i11 = bVarA.f65671b;
                    int i12 = bVarA.f65672c;
                    int i13 = bVarA.f65673d;
                    return new x2.U.a(p468x2.V.e(bVar, i10, i11, i12, i13), p468x2.V.e(aVar.f82810b, i10, i11, i12, i13));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f18982b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f18982b = i10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f18982b | 1);
            G.this.a(interfaceC6988n, iM);
            return Unit.f62964a;
        }
    }

    public G(Context context, Window window) {
        super(context, null, 6, 0);
        this.f18977k = window;
        this.l = C4.f.h(E.f18971a);
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        x2.E.d.m(this, this);
        p468x2.E.m(this, new a());
    }

    @Override // p312p1.AbstractC5643a
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1735448596);
        int i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            ((p308oi.p) this.l.getValue()).invoke(c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b(i10);
        }
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(View view, p468x2.V v9) {
        if (!this.f18979y) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return v9.f82818a.n(iMax, iMax2, iMax3, iMax4);
            }
        }
        return v9;
    }

    @Override // p312p1.AbstractC5643a
    public final void g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i14 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i15 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // p312p1.AbstractC5643a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f18976L;
    }

    @Override // S1.I
    public final Window getWindow() {
        return this.f18977k;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // p312p1.AbstractC5643a
    public final void h(int i10, int i11) {
        int iA;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.h(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        Window window = this.f18977k;
        if (mode != Integer.MIN_VALUE || this.f18978x || window.getAttributes().height != -2) {
            iA = size2;
        } else if (!this.f18979y) {
            iA = size2 + 1;
        } else if (Build.VERSION.SDK_INT < 32) {
            iA = B.f18969a.a(window);
        } else {
            iA = size2;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i12 = size - paddingRight;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = iA - paddingBottom;
        int i14 = i13 >= 0 ? i13 : 0;
        int mode2 = View.MeasureSpec.getMode(i10);
        if (mode2 != 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
        }
        childAt.measure(i10, i11);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        if (mode != Integer.MIN_VALUE) {
            iMin = mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2;
        } else {
            iMin = Math.min(size2, childAt.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, iMin);
        if (this.f18979y || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.f18978x) {
            return;
        }
        window.setLayout(-1, -1);
    }
}
