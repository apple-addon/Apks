package p641fc;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import bi.C10085x;
import com.apple.android.music.library3.C12947Q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p012Ac.C0114a;
import p048C4.C0558f;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21233l;
import p808p1.AbstractC21428a;
import p808p1.InterfaceC21454i1;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: fc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000fR+\u0010$\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m26487d2 = {"Lfc/d;", "Lp1/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "colors", "", "setIncomingColors", "(Ljava/util/List;)V", "LQj/x0;", "Landroid/graphics/Bitmap;", "l", "LQj/x0;", "getOnBitmapGenerated", "()LQj/x0;", "onBitmapGenerated", "<set-?>", "x", "Lz0/t0;", "getIncomingColorsState", "()Ljava/util/List;", "setIncomingColorsState", "incomingColorsState", "", "y", "getGenerateBitmap", "()Z", "setGenerateBitmap", "(Z)V", "generateBitmap", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C18447d extends AbstractC21428a {

    /* JADX INFO: renamed from: k */
    public final C4901y0 f59633k;

    /* JADX INFO: renamed from: l */
    public final C4875l0 f59634l;

    /* JADX INFO: renamed from: x */
    public final C25512C0 f59635x;

    /* JADX INFO: renamed from: y */
    public final C25512C0 f59636y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18447d(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getGenerateBitmap() {
        return ((Boolean) this.f59636y.getValue()).booleanValue();
    }

    private final List<String> getIncomingColorsState() {
        return (List) this.f59635x.getValue();
    }

    private final void setGenerateBitmap(boolean z10) {
        this.f59636y.setValue(Boolean.valueOf(z10));
    }

    private final void setIncomingColorsState(List<String> list) {
        this.f59635x.setValue(list);
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: a */
    public final void mo8275a(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1690674608);
        List<String> incomingColorsState = getIncomingColorsState();
        boolean generateBitmap = getGenerateBitmap();
        interfaceC25604n.mo31810P(-189532027);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C0114a(this, 6);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C18454k.m24591a(incomingColorsState, generateBitmap, (InterfaceC21233l) objMo31795A, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    public final InterfaceC4899x0<Bitmap> getOnBitmapGenerated() {
        return this.f59634l;
    }

    /* JADX INFO: renamed from: j */
    public final void m24590j(boolean z10) {
        setGenerateBitmap(z10);
    }

    public final void setIncomingColors(List<String> colors) {
        C19981l.m26525g(colors, "colors");
        setIncomingColorsState(colors);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18447d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ C18447d(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18447d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this.f59633k = c4901y0M7132a;
        this.f59634l = C12947Q0.m16676f(c4901y0M7132a);
        this.f59635x = C0558f.m1093h(C10085x.f36819a);
        this.f59636y = C0558f.m1093h(Boolean.FALSE);
        setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
    }
}
