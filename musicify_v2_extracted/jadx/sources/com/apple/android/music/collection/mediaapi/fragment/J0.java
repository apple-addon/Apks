package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import java.util.HashMap;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p200j8.C5094c;
import p221k8.C5202k1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38751a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f38753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38754d;

    public /* synthetic */ J0(Nj.G g10, PlaylistEditFragment playlistEditFragment, p308oi.l lVar) {
        this.f38752b = g10;
        this.f38753c = lVar;
        this.f38754d = playlistEditFragment;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f38752b;
        Object obj4 = this.f38754d;
        InterfaceC2826f interfaceC2826f = this.f38753c;
        switch (this.f38751a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                Nj.G g10 = (Nj.G) obj3;
                C1699g.c(g10, null, null, new A1(iIntValue, (PlaylistEditFragment) obj4, null, (p308oi.l) interfaceC2826f, zBooleanValue), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                C5094c c5094c = (C5094c) obj3;
                C5202k1.c(c5094c, (p308oi.a) interfaceC2826f, (p308oi.a) obj4, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ J0(C5094c c5094c, p308oi.a aVar, p308oi.a aVar2, int i10) {
        this.f38752b = c5094c;
        this.f38753c = aVar;
        this.f38754d = aVar2;
    }
}
