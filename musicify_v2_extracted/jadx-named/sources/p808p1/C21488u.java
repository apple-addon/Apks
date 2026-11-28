package p808p1;

import androidx.compose.p555ui.platform.ViewOnAttachStateChangeListenerC8825b;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p786o1.C20956E;
import p803oi.InterfaceC21222a;
import p921w1.C24242A;
import p921w1.C24273n;
import p921w1.C24284y;
import p965y2.C25281j;

/* JADX INFO: renamed from: p1.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21488u extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21421W0 f69726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC8825b f69727b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21488u(C21421W0 c21421w0, ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b) {
        super(0);
        this.f69726a = c21421w0;
        this.f69727b = viewOnAttachStateChangeListenerC8825b;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C24284y c24284y;
        C20956E c20956e;
        C21421W0 c21421w0 = this.f69726a;
        C24273n c24273n = c21421w0.f69551e;
        C24273n c24273n2 = c21421w0.f69552f;
        Float f10 = c21421w0.f69549c;
        Float f11 = c21421w0.f69550d;
        float fFloatValue = (c24273n == null || f10 == null) ? 0.0f : c24273n.f81972a.invoke().floatValue() - f10.floatValue();
        float fFloatValue2 = (c24273n2 == null || f11 == null) ? 0.0f : c24273n2.f81972a.invoke().floatValue() - f11.floatValue();
        if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
            int i10 = c21421w0.f69547a;
            ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = this.f69727b;
            int iM11500A = viewOnAttachStateChangeListenerC8825b.m11500A(i10);
            C24242A c24242aM2118b = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(viewOnAttachStateChangeListenerC8825b.f30581x);
            if (c24242aM2118b != null) {
                try {
                    C25281j c25281j = viewOnAttachStateChangeListenerC8825b.f30546H;
                    if (c25281j != null) {
                        c25281j.f86683a.setBoundsInScreen(viewOnAttachStateChangeListenerC8825b.m11513k(c24242aM2118b));
                        Unit unit = Unit.f64582a;
                    }
                } catch (IllegalStateException unused) {
                    Unit unit2 = Unit.f64582a;
                }
            }
            C24242A c24242aM2118b2 = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(viewOnAttachStateChangeListenerC8825b.f30582y);
            if (c24242aM2118b2 != null) {
                try {
                    C25281j c25281j2 = viewOnAttachStateChangeListenerC8825b.f30547L;
                    if (c25281j2 != null) {
                        c25281j2.f86683a.setBoundsInScreen(viewOnAttachStateChangeListenerC8825b.m11513k(c24242aM2118b2));
                        Unit unit3 = Unit.f64582a;
                    }
                } catch (IllegalStateException unused2) {
                    Unit unit4 = Unit.f64582a;
                }
            }
            viewOnAttachStateChangeListenerC8825b.f30560d.invalidate();
            C24242A c24242aM2118b3 = viewOnAttachStateChangeListenerC8825b.m11521s().m2118b(iM11500A);
            if (c24242aM2118b3 != null && (c24284y = c24242aM2118b3.f81866a) != null && (c20956e = c24284y.f82015c) != null) {
                if (c24273n != null) {
                    viewOnAttachStateChangeListenerC8825b.f30549Q.m2002i(iM11500A, c24273n);
                }
                if (c24273n2 != null) {
                    viewOnAttachStateChangeListenerC8825b.f30550T.m2002i(iM11500A, c24273n2);
                }
                viewOnAttachStateChangeListenerC8825b.m11524w(c20956e);
            }
        }
        if (c24273n != null) {
            c21421w0.f69549c = c24273n.f81972a.invoke();
        }
        if (c24273n2 != null) {
            c21421w0.f69550d = c24273n2.f81972a.invoke();
        }
        return Unit.f64582a;
    }
}
