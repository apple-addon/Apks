package p383sc;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final void a(final String title, final String str, final String str2, i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(1622378975);
        if ((((c6994qI.O(title) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | 3072) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = i.a.f14365a;
            y.b(null, false, false, null, H0.i.c(1231988927, true, new i(str2, (q) c6994qI.y(A.f75595a), title, str), c6994qI), c6994qI, 196998, 26);
        }
        final i.a aVar2 = aVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(title, str, str2, aVar2, i10) { // from class: sc.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f75608a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f75609b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f75610c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i.a f75611d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str3 = this.f75610c;
                    i.a aVar3 = this.f75611d;
                    j.a(this.f75608a, this.f75609b, str3, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
