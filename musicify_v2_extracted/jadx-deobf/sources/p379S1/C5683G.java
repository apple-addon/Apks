package p379S1;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p048C4.C0558f;
import p771n2.C20728b;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24876U;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S1.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5683G extends AbstractC21428a implements InterfaceC5685I, InterfaceC24895q {

    /* JADX INFO: renamed from: H */
    public boolean f19218H;

    /* JADX INFO: renamed from: L */
    public boolean f19219L;

    /* JADX INFO: renamed from: k */
    public final Window f19220k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f19221l;

    /* JADX INFO: renamed from: x */
    public boolean f19222x;

    /* JADX INFO: renamed from: y */
    public boolean f19223y;

    /* JADX INFO: renamed from: S1.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C24876U.b {
        public a() {
            super(1);
        }

        @Override // p943x2.C24876U.b
        /* JADX INFO: renamed from: c */
        public final C24877V mo7167c(C24877V c24877v, List<C24876U> list) {
            C5683G c5683g = C5683G.this;
            if (!c5683g.f19223y) {
                View childAt = c5683g.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, c5683g.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, c5683g.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    return c24877v.f84666a.mo31002n(iMax, iMax2, iMax3, iMax4);
                }
            }
            return c24877v;
        }

        @Override // p943x2.C24876U.b
        /* JADX INFO: renamed from: d */
        public final C24876U.a mo7168d(C24876U c24876u, C24876U.a aVar) {
            C5683G c5683g = C5683G.this;
            if (!c5683g.f19223y) {
                View childAt = c5683g.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, c5683g.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, c5683g.getHeight() - childAt.getBottom());
                if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                    C20728b c20728bM27294a = C20728b.m27294a(iMax, iMax2, iMax3, iMax4);
                    C20728b c20728b = aVar.f84657a;
                    int i10 = c20728bM27294a.f67326a;
                    int i11 = c20728bM27294a.f67327b;
                    int i12 = c20728bM27294a.f67328c;
                    int i13 = c20728bM27294a.f67329d;
                    return new C24876U.a(C24877V.m30977e(c20728b, i10, i11, i12, i13), C24877V.m30977e(aVar.f84658b, i10, i11, i12, i13));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: S1.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f19226b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f19226b = i10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f19226b | 1);
            C5683G.this.mo8275a(interfaceC25604n, iM16738m);
            return Unit.f64582a;
        }
    }

    public C5683G(Context context, Window window) {
        super(context, null, 6, 0);
        this.f19220k = window;
        this.f19221l = C0558f.m1093h(C5681E.f19214a);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(this, this);
        C24861E.m30928m(this, new a());
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: a */
    public final void mo8275a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1735448596);
        int i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            ((InterfaceC21237p) this.f19221l.getValue()).invoke(c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new b(i10);
        }
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        if (!this.f19223y) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return c24877v.f84666a.mo31002n(iMax, iMax2, iMax3, iMax4);
            }
        }
        return c24877v;
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: g */
    public final void mo8276g(boolean z10, int i10, int i11, int i12, int i13) {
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

    @Override // p808p1.AbstractC21428a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f19219L;
    }

    @Override // p379S1.InterfaceC5685I
    public final Window getWindow() {
        return this.f19220k;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: h */
    public final void mo8277h(int i10, int i11) {
        int iM8270a;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.mo8277h(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        Window window = this.f19220k;
        if (mode != Integer.MIN_VALUE || this.f19222x || window.getAttributes().height != -2) {
            iM8270a = size2;
        } else if (!this.f19223y) {
            iM8270a = size2 + 1;
        } else if (Build.VERSION.SDK_INT < 32) {
            iM8270a = C5678B.f19212a.m8270a(window);
        } else {
            iM8270a = size2;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i12 = size - paddingRight;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = iM8270a - paddingBottom;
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
        if (this.f19223y || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.f19222x) {
            return;
        }
        window.setLayout(-1, -1);
    }
}
