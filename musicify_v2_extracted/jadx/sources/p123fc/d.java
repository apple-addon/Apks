package p123fc;

import Ac.a;
import C4.f;
import Qj.l0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.apple.android.music.library3.Q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.x;
import p312p1.AbstractC5643a;
import p312p1.i1;
import p506z0.C0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000fR+\u0010$\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lfc/d;", "Lp1/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "colors", "", "setIncomingColors", "(Ljava/util/List;)V", "LQj/x0;", "Landroid/graphics/Bitmap;", "l", "LQj/x0;", "getOnBitmapGenerated", "()LQj/x0;", "onBitmapGenerated", "<set-?>", "x", "Lz0/t0;", "getIncomingColorsState", "()Ljava/util/List;", "setIncomingColorsState", "incomingColorsState", "", "y", "getGenerateBitmap", "()Z", "setGenerateBitmap", "(Z)V", "generateBitmap", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends AbstractC5643a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y0 f58088k;
    public final l0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0 f58089x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0 f58090y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        this(context, null, 6, 0);
        l.g(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getGenerateBitmap() {
        return ((Boolean) this.f58090y.getValue()).booleanValue();
    }

    private final List<String> getIncomingColorsState() {
        return (List) this.f58089x.getValue();
    }

    private final void setGenerateBitmap(boolean z10) {
        this.f58090y.setValue(Boolean.valueOf(z10));
    }

    private final void setIncomingColorsState(List<String> list) {
        this.f58089x.setValue(list);
    }

    @Override // p312p1.AbstractC5643a
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1690674608);
        List<String> incomingColorsState = getIncomingColorsState();
        boolean generateBitmap = getGenerateBitmap();
        interfaceC6988n.P(-189532027);
        boolean zC = interfaceC6988n.C(this);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new a(this, 6);
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        k.a(incomingColorsState, generateBitmap, (p308oi.l) objA, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    public final x0<Bitmap> getOnBitmapGenerated() {
        return this.l;
    }

    public final void j(boolean z10) {
        setGenerateBitmap(z10);
    }

    public final void setIncomingColors(List<String> colors) {
        l.g(colors, "colors");
        setIncomingColorsState(colors);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        l.g(context, "context");
    }

    public /* synthetic */ d(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.g(context, "context");
        y0 y0VarA = z0.a(null);
        this.f58088k = y0VarA;
        this.l = Q0.f(y0VarA);
        this.f58089x = f.h(x.f36258a);
        this.f58090y = f.h(Boolean.FALSE);
        setViewCompositionStrategy(i1.c.f67935a);
    }
}
