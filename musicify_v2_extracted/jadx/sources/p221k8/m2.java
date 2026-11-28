package p221k8;

import K.U;
import O0.i;
import O1.q;
import Rb.n;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p033b9.M;
import p036bc.g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 {
    public static final void a(i iVar, final String str, final String str2, final l<? super String, Unit> onVendorFootnoteClicked, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        i iVar2;
        int i12;
        Object obj;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C6994q c6994qI = interfaceC6988n.i(-1855513626);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            obj = str;
            i12 |= c6994qI.O(obj) ? 32 : 16;
        } else {
            obj = str;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(onVendorFootnoteClicked) ? 2048 : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            i iVar3 = i13 != 0 ? i.a.f14365a : iVar2;
            c6994qI.P(1875431915);
            boolean z10 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new M(onVendorFootnoteClicked, 1, str2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            iVar2 = iVar3;
            c6994q = c6994qI;
            S5.b(q.r(R.string.concert_vendor_footnote, new Object[]{obj}, c6994qI), ExtensionsKt.b(U.c(iVar3, false, null, null, (a) objA, 15), "vendor_footnote", c6994qI), ((p036bc.a) c6994qI.y(n.f17009d)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994q, 0, 0, 131064);
        }
        final i iVar4 = iVar2;
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.l2
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(i10 | 1);
                    String str3 = str;
                    String str4 = str2;
                    l lVar = onVendorFootnoteClicked;
                    m2.a(iVar4, str3, str4, lVar, (InterfaceC6988n) obj2, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
