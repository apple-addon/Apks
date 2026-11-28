package p446w0;

import C4.f;
import S1.I;
import android.content.Context;
import android.view.Window;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.p;
import p312p1.AbstractC5643a;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: w0.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6466o2 extends AbstractC5643a implements I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Window f79549k;
    public final C0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f79550x;

    public C6466o2(Context context, Window window) {
        super(context, null, 6, 0);
        this.f79549k = window;
        this.l = f.h(C6491s0.f79711a);
    }

    @Override // p312p1.AbstractC5643a
    public final void a(InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(576708319);
        int i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            ((p) this.l.getValue()).invoke(c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.n2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    this.f79422a.a((InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    @Override // p312p1.AbstractC5643a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f79550x;
    }

    @Override // S1.I
    public final Window getWindow() {
        return this.f79549k;
    }
}
