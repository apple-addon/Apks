package com.apple.android.music.browse;

import Ba.X;
import V0.C2558y;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p446w0.S5;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38391c;

    public /* synthetic */ o(Object obj, int i10, Object obj2) {
        this.f38389a = i10;
        this.f38390b = obj;
        this.f38391c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38389a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    F.a(Rb.n.f17006a.b((BlurTarget) this.f38390b), b.f38361a, interfaceC6988n, 56);
                    m mVar = m.f38382a;
                    interfaceC6988n.P(1593042004);
                    TopChartsFragment topChartsFragment = (TopChartsFragment) this.f38391c;
                    boolean zC = interfaceC6988n.C(topChartsFragment);
                    Object objA = interfaceC6988n.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new X(topChartsFragment, 3);
                        interfaceC6988n.t(objA);
                    }
                    interfaceC6988n.J();
                    mVar.a((p308oi.l) objA, interfaceC6988n, 48);
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    boolean zIsEmptyState = ((PlaylistEditViewModel) this.f38390b).isEmptyState(interfaceC6988n2, 0);
                    Context context = (Context) this.f38391c;
                    String string = zIsEmptyState ? context.getString(R.string.anthem_emptystate_search_hint) : context.getString(R.string.anthem_search_hint);
                    kotlin.jvm.internal.l.d(string);
                    S5.b(string, null, C2558y.b(((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).l, 0.7f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
                }
                break;
        }
        return Unit.f62964a;
    }
}
