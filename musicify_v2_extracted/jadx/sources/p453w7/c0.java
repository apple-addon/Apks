package p453w7;

import E1.M;
import F3.m;
import K.A0;
import K.C1565w;
import K.D;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import Sb.O4;
import V0.C2541g;
import V0.C2558y;
import V0.N;
import V0.a0;
import Y0.e;
import Y5.r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import p036bc.g;
import p057cb.F;
import p252m1.InterfaceC5434a0;
import p277n7.a;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p292o2.b;
import p308oi.l;
import p308oi.p;
import p312p1.AbstractC5643a;
import p312p1.C5675o0;
import p446w0.S5;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    public static final void a(final i modifier, final a.C0776a c0776a, final String playlistTitle, final boolean z10, final l onSaveCoverBitmap, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        p308oi.a aVar2;
        boolean z11;
        int i11;
        C2086q c2086q;
        InterfaceC6988n.a.C0912a c0912a;
        boolean z12;
        C6994q c6994q;
        int i12;
        Pair pair;
        final p308oi.a aVar3;
        boolean z13;
        boolean z14;
        C6994q c6994q2;
        C2086q c2086q2;
        InterfaceC6988n.a.C0912a c0912a2;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(playlistTitle, "playlistTitle");
        kotlin.jvm.internal.l.g(onSaveCoverBitmap, "onSaveCoverBitmap");
        C6994q c6994qI = interfaceC6988n.i(-1659993161);
        int i13 = i10 | (c6994qI.O(modifier) ? 4 : 2) | (c6994qI.C(c0776a) ? 32 : 16) | (c6994qI.O(playlistTitle) ? 256 : 128) | (c6994qI.c(z10) ? 2048 : 1024) | (c6994qI.C(onSaveCoverBitmap) ? 16384 : C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if ((74899 & i13) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            c6994qI.P(683163034);
            Object objA = c6994qI.A();
            if (objA == c0912a3) {
                objA = new F(3);
                c6994qI.t(objA);
            }
            p308oi.a aVar4 = (p308oi.a) objA;
            c6994qI.Y(false);
            e eVarA = N.a(c6994qI);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(683168033);
            boolean zC = ((i13 & 7168) == 2048) | c6994qI.C(eVarA) | ((i13 & 57344) == 16384);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a3) {
                b0 b0Var = new b0(z10, eVarA, onSaveCoverBitmap, aVar4, null);
                aVar2 = aVar4;
                c6994qI.t(b0Var);
                objA2 = b0Var;
            } else {
                aVar2 = aVar4;
            }
            c6994qI.Y(false);
            V.g(boolValueOf, (p) objA2, c6994qI);
            c6994qI.P(683184954);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a3) {
                objA3 = new D(9);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            i iVarB = v.b(modifier, true, (l) objA3);
            c6994qI.P(683186413);
            boolean z15 = c0776a.f65773j;
            a0.a aVar5 = a0.f23213a;
            i iVarB2 = z15 ? C1565w.b(modifier, C2558y.b(((p036bc.a) c6994qI.y(n.f17009d)).l, 0.02f), aVar5) : modifier;
            c6994qI.Y(false);
            i iVarD1 = iVarB.d1(iVarB2);
            c6994qI.P(683195808);
            boolean zC2 = c6994qI.C(eVarA);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a3) {
                objA4 = new K.F(eVarA, 9);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            i iVarC = S0.l.c(iVarD1, (l) objA4);
            O0.e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q3 = C2086q.f18836a;
            O0.e eVar2 = c.a.f14343e;
            Drawable drawable = c0776a.f65769f;
            Drawable drawable2 = c0776a.f65770g;
            if (drawable != null) {
                c6994qI.P(1160016423);
                if (drawable2 != null) {
                    c6994qI.P(1160058707);
                    i11 = i13;
                    r.b(c0776a.f65770g, null, c2086q3.a(S0.r.a(modifier, new Z0.a(new C2541g(b.b(drawable, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), 4))), null, null, 0.0f, null, 62), eVar2), null, null, c6994qI, 48, 4088);
                    c6994qI.Y(false);
                    z14 = false;
                    c0912a2 = c0912a3;
                    z13 = true;
                    c6994q2 = c6994qI;
                    c2086q2 = c2086q3;
                } else {
                    i11 = i13;
                    c6994qI.P(1160616738);
                    z13 = true;
                    z14 = false;
                    c6994q2 = c6994qI;
                    c2086q2 = c2086q3;
                    c0912a2 = c0912a3;
                    r.b(c0776a.f65769f, null, modifier, null, null, c6994q2, ((i11 << 6) & 896) | 48, 4088);
                    c6994q2.Y(false);
                }
                c6994q2.Y(z14);
                Unit unit = Unit.f62964a;
                c0912a = c0912a2;
                z12 = z14;
                z11 = z13;
                c2086q = c2086q2;
                i12 = 8;
                c6994q = c6994q2;
            } else {
                z11 = true;
                i11 = i13;
                c2086q = c2086q3;
                Integer num = c0776a.f65768e;
                if (num != null) {
                    c6994qI.P(1160876394);
                    if (drawable2 == null) {
                        c0912a = c0912a3;
                        z12 = false;
                        c6994q = c6994qI;
                    } else {
                        i iVarA = c2086q.a(C1565w.b(modifier, m.c(num.intValue()), aVar5), eVar2);
                        c0912a = c0912a3;
                        z12 = false;
                        c6994q = c6994qI;
                        A0.c(new C2541g(b.b(drawable2, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), 4)), "", iVarA, null, c6994q, 48, BR.isProfileEditMode);
                        Unit unit2 = Unit.f62964a;
                    }
                    c6994q.Y(z12);
                    i12 = 8;
                } else {
                    c0912a = c0912a3;
                    z12 = false;
                    z11 = true;
                    c2086q = c2086q;
                    c6994q = c6994qI;
                    c6994q.P(1161427202);
                    AbstractC5643a abstractC5643a = c0776a.f65771h;
                    if (abstractC5643a == null) {
                        i12 = 8;
                    } else {
                        int i14 = AbstractC5643a.f67873j;
                        i12 = 8;
                        abstractC5643a.a(c6994q, 8);
                        Unit unit3 = Unit.f62964a;
                    }
                    c6994q.Y(false);
                }
            }
            O1.c cVar = (O1.c) c6994q.y(C5675o0.f67966h);
            c6994q.P(-1625092063);
            if (playlistTitle.length() <= 30) {
                c6994q.P(376267115);
                pair = new Pair(new O1.p(cVar.B(M.f(c6994q, R.dimen.artwork_cover_textsize_1))), new O1.p(cVar.B(M.f(c6994q, R.dimen.artwork_cover_linespacing_1_compose))));
                c6994q.Y(z12);
            } else {
                c6994q.P(376496267);
                pair = new Pair(new O1.p(cVar.B(M.f(c6994q, R.dimen.artwork_cover_textsize_2))), new O1.p(cVar.B(M.f(c6994q, R.dimen.artwork_cover_linespacing_2_compose))));
                c6994q.Y(z12);
            }
            c6994q.Y(z12);
            X xA = X.a(((g) c6994q.y(n.f17010e)).f35704g.d(c6994q), 0L, ((O1.p) pair.component1()).f14410a, null, null, 0L, null, 0, ((O1.p) pair.component2()).f14410a, null, null, 0, 16646141);
            Integer num2 = c0776a.f65767d;
            long jC = m.c(num2 != null ? num2.intValue() : z12);
            i.a aVar7 = i.a.f14365a;
            c6994q.P(-1625064103);
            Object objA5 = c6994q.A();
            if (objA5 == c0912a) {
                objA5 = new O4(5);
                c6994q.t(objA5);
            }
            c6994q.Y(z12);
            C6994q c6994q3 = c6994q;
            S5.b(playlistTitle, O0.g(C2062f1.w(c2086q.a(v.a(aVar7, (l) objA5), eVar), null, 3), 12, i12), jC, 0L, null, null, null, 0L, null, null, 0L, 0, false, 8, 0, null, xA, c6994q3, (i11 >> 6) & 14, 24576, 114680);
            c6994qI = c6994q3;
            c6994qI.Y(z11);
            aVar3 = aVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(c0776a, playlistTitle, z10, onSaveCoverBitmap, aVar3, i10) { // from class: w7.a0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a.C0776a f80446b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f80447c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f80448d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ l f80449e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f80450f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a.C0776a c0776a2 = this.f80446b;
                    l lVar = this.f80449e;
                    p308oi.a aVar8 = this.f80450f;
                    c0.a(this.f80445a, c0776a2, this.f80447c, this.f80448d, lVar, aVar8, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final String b(Bitmap bitmap, Context context, String str) {
        File file;
        kotlin.jvm.internal.l.g(bitmap, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        if (str == null) {
            file = new File(context.getCacheDir(), "plCover-" + System.currentTimeMillis() + ".png");
        } else {
            file = new File(context.getCacheDir(), str);
        }
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            Unit unit = Unit.f62964a;
            fileOutputStream.close();
            if (file.exists()) {
                return Uri.fromFile(file).toString();
            }
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(fileOutputStream, th2);
                throw th3;
            }
        }
    }
}
