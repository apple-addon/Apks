package p558b0;

import bi.C10086y;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0964Y;
import p170I.C2084W;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p419U0.C6544d;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20482M;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p985z1.C25659Q;

/* JADX INFO: renamed from: b0.d2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9673d2 implements InterfaceC20482M {

    /* JADX INFO: renamed from: a */
    public final C9610J1 f35018a;

    /* JADX INFO: renamed from: b */
    public final int f35019b;

    /* JADX INFO: renamed from: c */
    public final C0964Y f35020c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<C9625O1> f35021d;

    public C9673d2(C9610J1 c9610j1, int i10, C0964Y c0964y, InterfaceC21222a<C9625O1> interfaceC21222a) {
        this.f35018a = c9610j1;
        this.f35019b = i10;
        this.f35020c = c0964y;
        this.f35021d = interfaceC21222a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9673d2)) {
            return false;
        }
        C9673d2 c9673d2 = (C9673d2) obj;
        return C19981l.m26521c(this.f35018a, c9673d2.f35018a) && this.f35019b == c9673d2.f35019b && C19981l.m26521c(this.f35020c, c9673d2.f35020c) && C19981l.m26521c(this.f35021d, c9673d2.f35021d);
    }

    public final int hashCode() {
        return this.f35021d.hashCode() + ((this.f35020c.hashCode() + C2084W.m3470a(this.f35019b, this.f35018a.hashCode() * 31, 31)) * 31);
    }

    @Override // p757m1.InterfaceC20482M
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo10391o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.m6446a(j10, 0, 0, 0, Log.LOG_LEVEL_OFF, 7));
        final int iMin = Math.min(abstractC20556y0Mo27057z.f66671b, C4287a.m6452g(j10));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, iMin, C10086y.f36820a, new InterfaceC21233l() { // from class: b0.c2
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                C9673d2 c9673d2 = this.f35011a;
                C9625O1 c9625o1Invoke = c9673d2.f35021d.invoke();
                C25659Q c25659q = c9625o1Invoke != null ? c9625o1Invoke.f34860a : null;
                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                C6544d c6544dM13969a = C9604H1.m13969a(aVar, c9673d2.f35019b, c9673d2.f35020c, c25659q, false, abstractC20556y0.f66670a);
                EnumC4150D0 enumC4150D0 = EnumC4150D0.Vertical;
                int i10 = abstractC20556y0.f66671b;
                C9610J1 c9610j1 = c9673d2.f35018a;
                c9610j1.m13978a(enumC4150D0, c6544dM13969a, iMin, i10);
                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, 0, Math.round(-c9610j1.f34795a.mo31756a()));
                return Unit.f64582a;
            }
        });
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f35018a + ", cursorOffset=" + this.f35019b + ", transformedText=" + this.f35020c + ", textLayoutResultProvider=" + this.f35021d + ')';
    }
}
