package p383sc;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final void a(final int i10, i.a aVar, final String str, final String str2, final List items, InterfaceC6988n interfaceC6988n) {
        l.g(items, "items");
        C6994q c6994qI = interfaceC6988n.i(-1187111008);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.C(items) ? 32 : 16) | BR.showDescription | (c6994qI.O(str2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = i.a.f14365a;
            int i12 = i11 << 3;
            y.b(str, false, false, str2, H0.i.c(1427555968, true, new f(items), c6994qI), c6994qI, (i12 & 112) | 196614 | (i12 & 57344), 12);
        }
        final i.a aVar2 = aVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, aVar2, str, str2, items) { // from class: sc.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f75601a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ List f75602b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i.a f75603c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f75604d;

                {
                    this.f75601a = str;
                    this.f75602b = items;
                    this.f75603c = aVar2;
                    this.f75604d = str2;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str3 = this.f75601a;
                    g.a(iM, this.f75603c, str3, this.f75604d, this.f75602b, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }
}
