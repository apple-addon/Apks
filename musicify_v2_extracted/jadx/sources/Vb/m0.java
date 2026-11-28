package Vb;

import V0.C2558y;
import com.apple.android.music.R;
import java.util.Date;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m0 {
    public static final void a(final O0.i iVar, final String str, final Date date, final Date date2, final String str2, final String str3, final String str4, final C2558y c2558y, p199j7.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final p199j7.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(1910468566);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.C(date) ? 256 : 128) | (c6994qI.C(date2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(str3) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(str4) ? 1048576 : 524288) | (c6994qI.O(c2558y) ? 8388608 : 4194304) | 100663296;
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            p199j7.a aVar3 = p199j7.a.SPECIFIC_RECTANGLE;
            p446w0.T.a(iVar, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35684i, null, null, Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width)), H0.i.c(-1331035228, true, new l0(aVar3, str4, c2558y, str, date, date2, str2, str3), c6994qI), c6994qI, (i11 & 14) | 196608, 12);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, date, date2, str2, str3, str4, c2558y, aVar2, i10) { // from class: Vb.k0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f23978b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Date f23979c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Date f23980d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f23981e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f23982f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ String f23983g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ C2558y f23984h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p199j7.a f23985j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    C2558y c2558y2 = this.f23984h;
                    p199j7.a aVar4 = this.f23985j;
                    m0.a(this.f23977a, this.f23978b, this.f23979c, this.f23980d, this.f23981e, this.f23982f, this.f23983g, c2558y2, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
