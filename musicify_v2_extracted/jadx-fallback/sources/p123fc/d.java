package p123fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R7\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000fR+\u0010$\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lfc/d;", "Lp1/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "colors", "", "setIncomingColors", "(Ljava/util/List;)V", "LQj/x0;", "Landroid/graphics/Bitmap;", "l", "LQj/x0;", "getOnBitmapGenerated", "()LQj/x0;", "onBitmapGenerated", "<set-?>", "x", "Lz0/t0;", "getIncomingColorsState", "()Ljava/util/List;", "setIncomingColorsState", "incomingColorsState", "", "y", "getGenerateBitmap", "()Z", "setGenerateBitmap", "(Z)V", "generateBitmap", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends p312p1.AbstractC5643a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Qj.y0 f58088k;
    public final Qj.l0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p506z0.C0 f58089x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p506z0.C0 f58090y;

    public d(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public d(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public d(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            r2 = 0
            Qj.y0 r2 = Qj.z0.a(r2)
            r1.f58088k = r2
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r2)
            r1.l = r2
            bi.x r2 = p042bi.x.f36258a
            z0.C0 r2 = C4.f.h(r2)
            r1.f58089x = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            r1.f58090y = r2
            p1.i1$c r2 = p1.i1.c.f67935a
            r1.setViewCompositionStrategy(r2)
            return
    }

    public /* synthetic */ d(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    private final boolean getGenerateBitmap() {
            r0 = this;
            z0.C0 r0 = r0.f58090y
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final java.util.List<java.lang.String> getIncomingColorsState() {
            r0 = this;
            z0.C0 r0 = r0.f58089x
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final void setGenerateBitmap(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f58090y
            r0.setValue(r1)
            return
    }

    private final void setIncomingColorsState(java.util.List<java.lang.String> r1) {
            r0 = this;
            z0.C0 r0 = r0.f58089x
            r0.setValue(r1)
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r4, int r5) {
            r3 = this;
            r5 = 1690674608(0x64c5a5b0, float:2.916758E22)
            r4.P(r5)
            java.util.List r5 = r3.getIncomingColorsState()
            boolean r0 = r3.getGenerateBitmap()
            r1 = -189532027(0xfffffffff4b3f885, float:-1.1407003E32)
            r4.P(r1)
            boolean r1 = r4.C(r3)
            java.lang.Object r2 = r4.A()
            if (r1 != 0) goto L22
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L2b
        L22:
            Ac.a r2 = new Ac.a
            r1 = 6
            r2.<init>(r3, r1)
            r4.t(r2)
        L2b:
            oi.l r2 = (p308oi.l) r2
            r4.J()
            r3 = 0
            p123fc.k.a(r5, r0, r2, r4, r3)
            r4.J()
            return
    }

    public final Qj.x0<android.graphics.Bitmap> getOnBitmapGenerated() {
            r0 = this;
            Qj.l0 r0 = r0.l
            return r0
    }

    public final void j(boolean r1) {
            r0 = this;
            r0.setGenerateBitmap(r1)
            return
    }

    public final void setIncomingColors(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "colors"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setIncomingColorsState(r2)
            return
    }
}
