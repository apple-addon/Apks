package p312p1;

import androidx.compose.ui.platform.b;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.E;
import p308oi.a;
import p447w1.A;
import p447w1.C6559n;
import p447w1.y;
import p488y2.j;

/* JADX INFO: renamed from: p1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5685u extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W0 f68039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f68040b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5685u(W0 w10, b bVar) {
        super(0);
        this.f68039a = w10;
        this.f68040b = bVar;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        y yVar;
        E e10;
        W0 w10 = this.f68039a;
        C6559n c6559n = w10.f67866e;
        C6559n c6559n2 = w10.f67867f;
        Float f10 = w10.f67864c;
        Float f11 = w10.f67865d;
        float fFloatValue = (c6559n == null || f10 == null) ? 0.0f : c6559n.f80147a.invoke().floatValue() - f10.floatValue();
        float fFloatValue2 = (c6559n2 == null || f11 == null) ? 0.0f : c6559n2.f80147a.invoke().floatValue() - f11.floatValue();
        if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
            int i10 = w10.f67862a;
            b bVar = this.f68040b;
            int iA = bVar.A(i10);
            A aB = bVar.s().b(bVar.f30141x);
            if (aB != null) {
                try {
                    j jVar = bVar.f30107H;
                    if (jVar != null) {
                        jVar.f84798a.setBoundsInScreen(bVar.k(aB));
                        Unit unit = Unit.f62964a;
                    }
                } catch (IllegalStateException unused) {
                    Unit unit2 = Unit.f62964a;
                }
            }
            A aB2 = bVar.s().b(bVar.f30142y);
            if (aB2 != null) {
                try {
                    j jVar2 = bVar.f30108L;
                    if (jVar2 != null) {
                        jVar2.f84798a.setBoundsInScreen(bVar.k(aB2));
                        Unit unit3 = Unit.f62964a;
                    }
                } catch (IllegalStateException unused2) {
                    Unit unit4 = Unit.f62964a;
                }
            }
            bVar.f30121d.invalidate();
            A aB3 = bVar.s().b(iA);
            if (aB3 != null && (yVar = aB3.f80043a) != null && (e10 = yVar.f80188c) != null) {
                if (c6559n != null) {
                    bVar.f30110Q.i(iA, c6559n);
                }
                if (c6559n2 != null) {
                    bVar.f30111T.i(iA, c6559n2);
                }
                bVar.w(e10);
            }
        }
        if (c6559n != null) {
            w10.f67864c = c6559n.f80147a.invoke();
        }
        if (c6559n2 != null) {
            w10.f67865d = c6559n2.f80147a.invoke();
        }
        return Unit.f62964a;
    }
}
