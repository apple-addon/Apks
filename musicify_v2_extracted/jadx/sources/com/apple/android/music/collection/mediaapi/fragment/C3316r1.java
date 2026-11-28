package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3316r1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f39277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f39278e;

    public /* synthetic */ C3316r1(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f39274a = i10;
        this.f39275b = obj;
        this.f39276c = obj2;
        this.f39277d = obj3;
        this.f39278e = obj4;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39276c;
        Object obj4 = this.f39275b;
        Object obj5 = this.f39278e;
        Object obj6 = this.f39277d;
        char c10 = 1;
        switch (this.f39274a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    HashMap<String, String> map = PlaylistEditFragment.f38861e;
                    PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj4;
                    boolean z10 = playlistEditFragment.A1().getTitleToShow().getValue().length() > 0;
                    interfaceC6988n.P(-1070688350);
                    Object obj7 = (InterfaceC5645a1) obj3;
                    Object obj8 = (Nj.G) obj6;
                    Object obj9 = (p308oi.l) obj5;
                    boolean zO = interfaceC6988n.O(obj7) | interfaceC6988n.C(playlistEditFragment) | interfaceC6988n.C(obj8) | interfaceC6988n.O(obj9);
                    Object objA = interfaceC6988n.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        Object c3314q1 = new C3314q1(obj7, playlistEditFragment, obj8, obj9, 0);
                        interfaceC6988n.t(c3314q1);
                        objA = c3314q1;
                    }
                    interfaceC6988n.J();
                    p453w7.I.c(z10, (p308oi.a) objA, interfaceC6988n, 0);
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p446w0.N1.b((p308oi.a) obj4, (O0.i) obj3, true, null, null, H0.i.c(-1301085432, true, new com.apple.android.music.ui.modal.l1((p025b1.d) obj6, c10 == true ? 1 : 0, (String) obj5), interfaceC6988n2), interfaceC6988n2, 1572864, 56);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
