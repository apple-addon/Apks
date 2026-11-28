package p064Ck;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ck.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.Scroller", m24904f = "Scroller.kt", m24905l = {C13449BR.hideSeparator, C13449BR.horizontalMargin, C13449BR.inLibrary}, m24906m = "scrollLoop")
public final class C0723w0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0719u0 f2430a;

    /* JADX INFO: renamed from: b */
    public C0719u0.b f2431b;

    /* JADX INFO: renamed from: c */
    public C0719u0.a f2432c;

    /* JADX INFO: renamed from: d */
    public InterfaceC21222a f2433d;

    /* JADX INFO: renamed from: e */
    public float f2434e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f2435f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0719u0 f2436g;

    /* JADX INFO: renamed from: h */
    public int f2437h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0723w0(C0719u0 c0719u0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2436g = c0719u0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2435f = obj;
        this.f2437h |= Integer.MIN_VALUE;
        return C0719u0.m1294a(this.f2436g, this);
    }
}
