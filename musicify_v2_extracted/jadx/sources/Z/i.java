package Z;

import K.L0;
import K.V;
import P0.m;
import android.view.autofill.AutofillValue;
import kotlin.Unit;
import p447w1.C6557l;
import p447w1.H;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends V {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f27486p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p308oi.l<? super Boolean, Unit> f27487q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final L0 f27488r0;

    public i() {
        throw null;
    }

    public i(final boolean z10, Q.k kVar, boolean z11, boolean z12, C6557l c6557l, final p308oi.l lVar) {
        super(kVar, null, z11, z12, null, c6557l, new p308oi.a() { // from class: Z.h
            @Override // p308oi.a
            public final Object invoke() {
                lVar.invoke(Boolean.valueOf(!z10));
                return Unit.f62964a;
            }
        });
        this.f27486p0 = z10;
        this.f27487q0 = lVar;
        this.f27488r0 = new L0(this, 2);
    }

    @Override // K.AbstractC1526c
    public final void u2(L l) {
        H.q(l, this.f27486p0 ? p487y1.a.On : p487y1.a.Off);
        H.g(l, m.a.f15269b);
        H.j(l, new P0.g(AutofillValue.forToggle(this.f27486p0)));
        H.d(l, new C9.k(l, 4));
    }
}
