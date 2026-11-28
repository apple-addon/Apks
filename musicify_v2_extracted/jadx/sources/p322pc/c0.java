package p322pc;

import H0.i;
import O1.f;
import X2.s;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public static final void a(final List items, s sVar, f fVar, final q itemContentProvider, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(items, "items");
        l.g(itemContentProvider, "itemContentProvider");
        C6994q c6994qI = interfaceC6988n.i(374239596);
        if (((i10 | (c6994qI.C(items) ? 4 : 2) | 3248) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                sVar = s.a.f25535a;
                fVar = new f(0);
            } else {
                c6994qI.I();
            }
            c6994qI.Z();
            p135g3.f.a(B.c(sVar), null, i.c(-1828837174, true, new b0(items, itemContentProvider, fVar), c6994qI), c6994qI, BR.showDescription, 2);
        }
        final s sVar2 = sVar;
        final f fVar2 = fVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(items, sVar2, fVar2, itemContentProvider, i10) { // from class: pc.X

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f68448a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ s f68449b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ f f68450c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f68451d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(24577);
                    f fVar3 = this.f68450c;
                    q qVar = this.f68451d;
                    c0.a(this.f68448a, this.f68449b, fVar3, qVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
