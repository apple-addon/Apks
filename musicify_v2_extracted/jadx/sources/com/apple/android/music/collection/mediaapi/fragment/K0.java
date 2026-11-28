package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import U5.C2449x;
import com.apple.android.music.library3.C3716v0;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38763a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f38765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38766d;

    public /* synthetic */ K0(Nj.G g10, PlaylistEditFragment playlistEditFragment, p308oi.l lVar) {
        this.f38764b = g10;
        this.f38765c = lVar;
        this.f38766d = playlistEditFragment;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f38764b;
        Object obj4 = this.f38766d;
        switch (this.f38763a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                Nj.G g10 = (Nj.G) obj3;
                C1699g.c(g10, null, null, new C3340z1(iIntValue, (PlaylistEditFragment) obj4, null, this.f38765c, zBooleanValue), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                Q7.e eVar = (Q7.e) obj3;
                C3716v0.e(eVar, (C2449x) this.f38765c, (U0) obj4, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ K0(Q7.e eVar, C2449x c2449x, U0 u9, int i10) {
        this.f38764b = eVar;
        this.f38765c = c2449x;
        this.f38766d = u9;
    }
}
