package p927w7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p089E1.C0953M;
import p112F3.C1255m;
import p212K.C2942A0;
import p212K.C2947D;
import p212K.C2951F;
import p212K.C3058w;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4302p;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p378S0.C5662l;
import p378S0.C5668r;
import p389Sb.C5925O4;
import p438V0.C6968N;
import p438V0.C6981a0;
import p438V0.C6992g;
import p438V0.C7017y;
import p498Y0.C7880e;
import p503Y5.C7935r;
import p518Z0.C8039a;
import p568bc.C9916a;
import p568bc.C9922g;
import p581cb.C10177F;
import p757m1.InterfaceC20508a0;
import p776n7.C20765a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p787o2.C21041b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p808p1.C21471o0;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w7.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24351c0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX INFO: renamed from: a */
    public static final void m30547a(final InterfaceC4280i modifier, final C20765a.a aVar, final String playlistTitle, final boolean z10, final InterfaceC21233l onSaveCoverBitmap, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21222a interfaceC21222a2;
        boolean z11;
        int i11;
        C5620q c5620q;
        InterfaceC25604n.a.C26305a c26305a;
        boolean z12;
        C25613q c25613q;
        int i12;
        Pair pair;
        final InterfaceC21222a interfaceC21222a3;
        boolean z13;
        boolean z14;
        C25613q c25613q2;
        C5620q c5620q2;
        InterfaceC25604n.a.C26305a c26305a2;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(playlistTitle, "playlistTitle");
        C19981l.m26525g(onSaveCoverBitmap, "onSaveCoverBitmap");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1659993161);
        int i13 = i10 | (c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | (c25613qMo31819i.mo31797C(aVar) ? 32 : 16) | (c25613qMo31819i.mo31809O(playlistTitle) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? 2048 : 1024) | (c25613qMo31819i.mo31797C(onSaveCoverBitmap) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if ((74899 & i13) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a;
        } else {
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            c25613qMo31819i.mo31810P(683163034);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a3) {
                objMo31795A = new C10177F(3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C7880e c7880eM9359a = C6968N.m9359a(c25613qMo31819i);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(683168033);
            boolean zMo31797C = ((i13 & 7168) == 2048) | c25613qMo31819i.mo31797C(c7880eM9359a) | ((i13 & 57344) == 16384);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a3) {
                C24349b0 c24349b0 = new C24349b0(z10, c7880eM9359a, onSaveCoverBitmap, interfaceC21222a4, null);
                interfaceC21222a2 = interfaceC21222a4;
                c25613qMo31819i.mo31830t(c24349b0);
                objMo31795A2 = c24349b0;
            } else {
                interfaceC21222a2 = interfaceC21222a4;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(683184954);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a3) {
                objMo31795A3 = new C2947D(9);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(modifier, true, (InterfaceC21233l) objMo31795A3);
            c25613qMo31819i.mo31810P(683186413);
            boolean z15 = aVar.f67429j;
            C6981a0.a aVar2 = C6981a0.f23513a;
            InterfaceC4280i interfaceC4280iM4886b = z15 ? C3058w.m4886b(modifier, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.02f), aVar2) : modifier;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM30493b.mo6436d1(interfaceC4280iM4886b);
            c25613qMo31819i.mo31810P(683195808);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c7880eM9359a);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a3) {
                objMo31795A4 = new C2951F(c7880eM9359a, 9);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A4);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q3 = C5620q.f19077a;
            C4276e c4276e2 = InterfaceC4274c.a.f14524e;
            Drawable drawable = aVar.f67425f;
            Drawable drawable2 = aVar.f67426g;
            if (drawable != null) {
                c25613qMo31819i.mo31810P(1160016423);
                if (drawable2 != null) {
                    c25613qMo31819i.mo31810P(1160058707);
                    i11 = i13;
                    C7935r.m10399b(aVar.f67426g, null, c5620q3.mo8226a(C5668r.m8259a(modifier, new C8039a(new C6992g(C21041b.m27806b(drawable, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), 4))), null, null, 0.0f, null, 62), c4276e2), null, null, c25613qMo31819i, 48, 4088);
                    c25613qMo31819i.m31917Y(false);
                    z14 = false;
                    c26305a2 = c26305a3;
                    z13 = true;
                    c25613q2 = c25613qMo31819i;
                    c5620q2 = c5620q3;
                } else {
                    i11 = i13;
                    c25613qMo31819i.mo31810P(1160616738);
                    z13 = true;
                    z14 = false;
                    c25613q2 = c25613qMo31819i;
                    c5620q2 = c5620q3;
                    c26305a2 = c26305a3;
                    C7935r.m10399b(aVar.f67425f, null, modifier, null, null, c25613q2, ((i11 << 6) & 896) | 48, 4088);
                    c25613q2.m31917Y(false);
                }
                c25613q2.m31917Y(z14);
                Unit unit = Unit.f64582a;
                c26305a = c26305a2;
                z12 = z14;
                z11 = z13;
                c5620q = c5620q2;
                i12 = 8;
                c25613q = c25613q2;
            } else {
                z11 = true;
                i11 = i13;
                c5620q = c5620q3;
                Integer num = aVar.f67424e;
                if (num != null) {
                    c25613qMo31819i.mo31810P(1160876394);
                    if (drawable2 == null) {
                        c26305a = c26305a3;
                        z12 = false;
                        c25613q = c25613qMo31819i;
                    } else {
                        InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(C3058w.m4886b(modifier, C1255m.m2189c(num.intValue()), aVar2), c4276e2);
                        c26305a = c26305a3;
                        z12 = false;
                        c25613q = c25613qMo31819i;
                        C2942A0.m4781c(new C6992g(C21041b.m27806b(drawable2, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), 4)), "", interfaceC4280iMo8226a, null, c25613q, 48, C13449BR.isProfileEditMode);
                        Unit unit2 = Unit.f64582a;
                    }
                    c25613q.m31917Y(z12);
                    i12 = 8;
                } else {
                    c26305a = c26305a3;
                    z12 = false;
                    z11 = true;
                    c5620q = c5620q;
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(1161427202);
                    AbstractC21428a abstractC21428a = aVar.f67427h;
                    if (abstractC21428a == null) {
                        i12 = 8;
                    } else {
                        int i14 = AbstractC21428a.f69558j;
                        i12 = 8;
                        abstractC21428a.mo8275a(c25613q, 8);
                        Unit unit3 = Unit.f64582a;
                    }
                    c25613q.m31917Y(false);
                }
            }
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613q.mo31835y(C21471o0.f69651h);
            c25613q.mo31810P(-1625092063);
            if (playlistTitle.length() <= 30) {
                c25613q.mo31810P(376267115);
                pair = new Pair(new C4302p(interfaceC4289c.mo6313B(C0953M.m1665f(c25613q, R.dimen.artwork_cover_textsize_1))), new C4302p(interfaceC4289c.mo6313B(C0953M.m1665f(c25613q, R.dimen.artwork_cover_linespacing_1_compose))));
                c25613q.m31917Y(z12);
            } else {
                c25613q.mo31810P(376496267);
                pair = new Pair(new C4302p(interfaceC4289c.mo6313B(C0953M.m1665f(c25613q, R.dimen.artwork_cover_textsize_2))), new C4302p(interfaceC4289c.mo6313B(C0953M.m1665f(c25613q, R.dimen.artwork_cover_linespacing_2_compose))));
                c25613q.m31917Y(z12);
            }
            c25613q.m31917Y(z12);
            C25665X c25665xM31994a = C25665X.m31994a(((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36253g.m24823d(c25613q), 0L, ((C4302p) pair.component1()).f14593a, null, null, 0L, null, 0, ((C4302p) pair.component2()).f14593a, null, null, 0, 16646141);
            Integer num2 = aVar.f67423d;
            long jM2189c = C1255m.m2189c(num2 != null ? num2.intValue() : z12);
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            c25613q.mo31810P(-1625064103);
            Object objMo31795A5 = c25613q.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C5925O4(5);
                c25613q.mo31830t(objMo31795A5);
            }
            c25613q.m31917Y(z12);
            C25613q c25613q3 = c25613q;
            C23995S5.m30325b(playlistTitle, C5550O0.m8149g(C5589f1.m8212w(c5620q.mo8226a(C24281v.m30492a(aVar4, (InterfaceC21233l) objMo31795A5), c4276e), null, 3), 12, i12), jM2189c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 8, 0, null, c25665xM31994a, c25613q3, (i11 >> 6) & 14, 24576, 114680);
            c25613qMo31819i = c25613q3;
            c25613qMo31819i.m31917Y(z11);
            interfaceC21222a3 = interfaceC21222a2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(aVar, playlistTitle, z10, onSaveCoverBitmap, interfaceC21222a3, i10) { // from class: w7.a0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20765a.a f82281b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f82282c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f82283d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f82284e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f82285f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20765a.a aVar5 = this.f82281b;
                    InterfaceC21233l interfaceC21233l = this.f82284e;
                    InterfaceC21222a interfaceC21222a5 = this.f82285f;
                    C24351c0.m30547a(this.f82280a, aVar5, this.f82282c, this.f82283d, interfaceC21233l, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m30548b(Bitmap bitmap, Context context, String str) {
        File file;
        C19981l.m26525g(bitmap, "<this>");
        C19981l.m26525g(context, "context");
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
            Unit unit = Unit.f64582a;
            fileOutputStream.close();
            if (file.exists()) {
                return Uri.fromFile(file).toString();
            }
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C0354c.m563g(fileOutputStream, th2);
                throw th3;
            }
        }
    }
}
