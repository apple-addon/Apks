package Vb;

import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: Vb.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2579i0 {
    public static final void a(final O0.i iVar, final p003a0.g artworkShape, final String str, final String str2, final String str3, final C2558y c2558y, p199j7.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        p199j7.a aVar2;
        kotlin.jvm.internal.l.g(artworkShape, "artworkShape");
        C6994q c6994qI = interfaceC6988n.i(580723870);
        if (((i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(artworkShape) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128) | (c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str3) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(c2558y) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | 1572864) & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            p199j7.a aVar3 = p199j7.a.SPECIFIC_RECTANGLE;
            O0.i iVarA = S.J0.a(iVar, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35826k, false);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35683h;
            float f10 = E1.M.f(c6994qI, R.dimen.image_border_stroke_width);
            E1 e10 = Rb.n.f17009d;
            aVar2 = aVar3;
            p446w0.T.a(iVarA, gVar, p446w0.O.a(((p036bc.a) c6994qI.y(e10)).f35665x, 0L, c6994qI, 0, 14), null, Bd.c.b(((p036bc.a) c6994qI.y(e10)).f35629P, f10), H0.i.c(2086320912, true, new C2577h0(aVar3, str3, artworkShape, c2558y, str, str2), c6994qI), c6994qI, 196608, 8);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final p199j7.a aVar4 = aVar2;
            s0A0.f85921d = new p308oi.p(artworkShape, str, str2, str3, c2558y, aVar4, i10) { // from class: Vb.g0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p003a0.g f23929b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f23930c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f23931d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f23932e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C2558y f23933f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p199j7.a f23934g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    C2558y c2558y2 = this.f23933f;
                    p199j7.a aVar5 = this.f23934g;
                    C2579i0.a(this.f23928a, this.f23929b, this.f23930c, this.f23931d, this.f23932e, c2558y2, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
