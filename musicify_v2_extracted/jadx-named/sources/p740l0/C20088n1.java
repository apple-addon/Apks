package p740l0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p723k0.C19635e;

/* JADX INFO: renamed from: l0.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", m24904f = "TransformedTextFieldState.kt", m24905l = {755}, m24906m = "collectImeNotifications", m24907v = 1)
public final class C20088n1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19635e.a f64965a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f64966b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20085m1 f64967c;

    /* JADX INFO: renamed from: d */
    public int f64968d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20088n1(C20085m1 c20085m1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f64967c = c20085m1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f64966b = obj;
        this.f64968d |= Integer.MIN_VALUE;
        return this.f64967c.m26625b(null, this);
    }
}
