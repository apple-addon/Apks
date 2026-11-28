package p383sc;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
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
public final class n {
    public static final void a(i.a aVar, final String str, final String str2, final String str3, final List listItems, final String listSectionTitle, final int i10, final String str4, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994q;
        l.g(listItems, "listItems");
        l.g(listSectionTitle, "listSectionTitle");
        C6994q c6994qI = interfaceC6988n.i(1219552616);
        int i12 = i11 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(listItems) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(listSectionTitle) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.e(i10) ? 1048576 : 524288) | (c6994qI.O(str4) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            aVar = i.a.f14365a;
            q qVar = (q) c6994qI.y(A.f75595a);
            boolean z10 = str4 != null;
            c6994q = c6994qI;
            y.b(str4 != null ? listSectionTitle : null, z10, false, str4, H0.i.c(-632690040, true, new m(str3, i10, str, qVar, str2, listSectionTitle, listItems), c6994qI), c6994q, 196614 | ((i12 >> 9) & 57344), 8);
        }
        final i.a aVar2 = aVar;
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, str3, listItems, listSectionTitle, i10, str4, i11) { // from class: sc.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f75626b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f75627c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f75628d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ List f75629e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f75630f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f75631g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ String f75632h;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    int i13 = this.f75631g;
                    String str5 = this.f75632h;
                    n.a(this.f75625a, this.f75626b, this.f75627c, this.f75628d, this.f75629e, this.f75630f, i13, str5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
