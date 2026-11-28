package H1;

import A1.q;
import C1.m;
import D1.f;
import D1.n;
import D1.o;
import D1.p;
import H1.d;
import O1.r;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.d0;
import V0.e0;
import V0.i0;
import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p506z0.D1;
import p507z1.A;
import p507z1.B;
import p507z1.C7015c;
import p507z1.C7017e;
import p507z1.C7021i;
import p507z1.C7025m;
import p507z1.C7036y;
import p507z1.D;
import p507z1.InterfaceC7034w;
import p507z1.L;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC7034w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f5976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C7015c.d<? extends C7015c.a>> f5977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<C7015c.d<A>> f5978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.f.a f5979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O1.c f5980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f5981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f5982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f5983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f5984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5985k;
    public final int l;

    /* JADX WARN: Code duplicated, block: B:15:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:228:0x044e  */
    /* JADX WARN: Code duplicated, block: B:230:0x045d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0469  */
    /* JADX WARN: Code duplicated, block: B:242:0x048c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0496  */
    /* JADX WARN: Code duplicated, block: B:245:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:246:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:249:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:250:0x04be  */
    /* JADX WARN: Code duplicated, block: B:252:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:253:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:255:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:258:0x0506  */
    /* JADX WARN: Code duplicated, block: B:260:0x0512  */
    /* JADX WARN: Code duplicated, block: B:262:0x0519  */
    /* JADX WARN: Code duplicated, block: B:269:0x0528  */
    /* JADX WARN: Code duplicated, block: B:273:0x0534  */
    /* JADX WARN: Code duplicated, block: B:282:0x0544  */
    /* JADX WARN: Code duplicated, block: B:285:0x057f  */
    /* JADX WARN: Code duplicated, block: B:287:0x0585  */
    /* JADX WARN: Code duplicated, block: B:290:0x0593  */
    /* JADX WARN: Code duplicated, block: B:293:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:295:0x05c8 A[LOOP:9: B:294:0x05c6->B:295:0x05c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:298:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:300:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:302:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:304:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:305:0x0600  */
    /* JADX WARN: Code duplicated, block: B:307:0x060a  */
    /* JADX WARN: Code duplicated, block: B:309:0x061e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0646  */
    /* JADX WARN: Code duplicated, block: B:323:0x0664  */
    /* JADX WARN: Code duplicated, block: B:325:0x0670  */
    /* JADX WARN: Code duplicated, block: B:333:0x0684  */
    /* JADX WARN: Code duplicated, block: B:383:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:385:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:387:0x07df  */
    /* JADX WARN: Code duplicated, block: B:395:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:409:0x083d  */
    /* JADX WARN: Code duplicated, block: B:411:0x084e  */
    /* JADX WARN: Code duplicated, block: B:412:0x0853  */
    /* JADX WARN: Code duplicated, block: B:414:0x085e  */
    /* JADX WARN: Code duplicated, block: B:415:0x0865  */
    /* JADX WARN: Code duplicated, block: B:417:0x086a  */
    /* JADX WARN: Code duplicated, block: B:420:0x0873  */
    /* JADX WARN: Code duplicated, block: B:422:0x087f  */
    /* JADX WARN: Code duplicated, block: B:423:0x0882  */
    /* JADX WARN: Code duplicated, block: B:425:0x0885  */
    /* JADX WARN: Code duplicated, block: B:427:0x089f  */
    /* JADX WARN: Code duplicated, block: B:432:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:434:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:438:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:440:0x08ff A[LOOP:8: B:439:0x08fd->B:440:0x08ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:443:0x0924  */
    /* JADX WARN: Code duplicated, block: B:444:0x092c  */
    /* JADX WARN: Code duplicated, block: B:446:0x0937  */
    /* JADX WARN: Code duplicated, block: B:447:0x093a  */
    /* JADX WARN: Code duplicated, block: B:450:0x094e  */
    /* JADX WARN: Code duplicated, block: B:451:0x0951  */
    /* JADX WARN: Code duplicated, block: B:453:0x0957  */
    /* JADX WARN: Code duplicated, block: B:454:0x095a  */
    /* JADX WARN: Code duplicated, block: B:457:0x0961  */
    /* JADX WARN: Code duplicated, block: B:458:0x0967  */
    /* JADX WARN: Code duplicated, block: B:460:0x096a  */
    /* JADX WARN: Code duplicated, block: B:461:0x096f  */
    /* JADX WARN: Code duplicated, block: B:463:0x0972  */
    /* JADX WARN: Code duplicated, block: B:464:0x0976  */
    /* JADX WARN: Code duplicated, block: B:466:0x0979  */
    /* JADX WARN: Code duplicated, block: B:467:0x097c  */
    /* JADX WARN: Code duplicated, block: B:469:0x097f  */
    /* JADX WARN: Code duplicated, block: B:470:0x0982  */
    /* JADX WARN: Code duplicated, block: B:472:0x0985  */
    /* JADX WARN: Code duplicated, block: B:473:0x0988  */
    /* JADX WARN: Code duplicated, block: B:475:0x098b  */
    /* JADX WARN: Code duplicated, block: B:481:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:493:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x099f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:516:0x0631 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:438:0x08e7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not found block with instruction: 0x0732: MOVE (r2v20 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    /* JADX WARN: Type inference failed for: r18v7, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List<z1.c$d<? extends z1.c$a>>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r53v0, types: [java.util.List, java.util.List<? extends z1.c$d<? extends z1.c$a>>, java.util.List<z1.c$d<? extends z1.c$a>>] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.text.Spannable, android.text.Spanned, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r8v26 */
    public d(String str, X x10, List<? extends C7015c.d<? extends C7015c.a>> list, List<C7015c.d<A>> list2, D1.f.a aVar, O1.c cVar) {
        boolean zBooleanValue;
        Locale locale;
        int i10;
        Object obj;
        Typeface typeface;
        c cVar2;
        ?? arrayList;
        final ?? spannableString;
        long j10;
        float f10;
        int i11;
        K1.m mVar;
        C7036y c7036y;
        float f11;
        ArrayList arrayList2;
        Collection collection;
        int size;
        int i12;
        L l;
        D1.f fVar;
        L l10;
        p308oi.q qVar;
        int size2;
        int i13;
        int[] iArr;
        int size3;
        int i14;
        L l11;
        int i15;
        int i16;
        int i17;
        int i18;
        int size4;
        L lC;
        ArrayList arrayList3;
        Collection collection2;
        int i19;
        int i20;
        int i21;
        O1.c cVar3;
        Collection collection3;
        int size5;
        boolean z10;
        int i22;
        O1.c cVar4;
        K1.m mVar2;
        float f12;
        int size6;
        int i23;
        O1.c cVar5;
        int size7;
        int i24;
        int i25;
        long jB;
        long j11;
        int i26;
        long jB2;
        int i27;
        int i28;
        int i29;
        Object obj2;
        C7021i c7021i;
        O1.c cVar6;
        float f13;
        float fA;
        long j12;
        long jB3;
        float fC;
        int size8;
        int i30;
        C7015c.a aVar2;
        int i31;
        int i32;
        int i33;
        C7015c.d dVar;
        C7036y c7036y2;
        O1.c cVar7;
        int i34;
        int i35;
        int i36;
        int i37;
        C7015c.d dVar2;
        Object obj3;
        L l12;
        long j13;
        boolean zA;
        long j14;
        long jB4;
        float fC2;
        long jB5;
        float fC3;
        B b10;
        B b11;
        this.f5975a = str;
        this.f5976b = x10;
        this.f5977c = list;
        this.f5978d = list2;
        this.f5979e = aVar;
        this.f5980f = cVar;
        float density = cVar.getDensity();
        g gVar = new g(1);
        ((TextPaint) gVar).density = density;
        gVar.f5989b = K1.i.f9875b;
        gVar.f5990c = 3;
        gVar.f5991d = e0.f23245d;
        this.f5981g = gVar;
        if (e.a(x10)) {
            i iVar = k.f6002a;
            i iVar2 = k.f6002a;
            D1<Boolean> d1A = iVar2.f5998a;
            if (d1A == null) {
                if (androidx.emoji2.text.c.d()) {
                    d1A = iVar2.a();
                    iVar2.f5998a = d1A;
                } else {
                    d1A = l.f6003a;
                }
            }
            zBooleanValue = d1A.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f5985k = zBooleanValue;
        C7036y c7036y3 = x10.f86332b;
        int i38 = c7036y3.f86421b;
        L l13 = x10.f86331a;
        G1.c cVar8 = l13.f86291k;
        if (i38 == 4) {
            i10 = 2;
        } else if (i38 == 5) {
            i10 = 3;
        } else if (i38 == 1) {
            i10 = 0;
        } else if (i38 == 2) {
            i10 = 1;
        } else {
            if (i38 != 3 && i38 != 0) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((cVar8 == null || (locale = cVar8.f4538a.get(0).f4536a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i10 = 2;
            } else {
                i10 = 3;
            }
        }
        this.l = i10;
        c cVar9 = new c(this);
        K1.n nVar = c7036y3.f86428i;
        nVar = nVar == null ? K1.n.f9887c : nVar;
        gVar.setFlags(nVar.f9890b ? gVar.getFlags() | 128 : gVar.getFlags() & (-129));
        int i39 = nVar.f9889a;
        if (i39 == 1) {
            gVar.setFlags(gVar.getFlags() | 64);
            gVar.setHinting(0);
        } else if (i39 == 2) {
            gVar.getFlags();
            gVar.setHinting(1);
        } else if (i39 == 3) {
            gVar.getFlags();
            gVar.setHinting(0);
        } else {
            gVar.getFlags();
        }
        int size9 = ((Collection) list).size();
        int i40 = 0;
        while (true) {
            if (i40 >= size9) {
                obj = null;
                break;
            }
            obj = list.get(i40);
            if (((C7015c.d) obj).f86357a instanceof L) {
                break;
            } else {
                i40++;
            }
        }
        boolean z11 = obj != null;
        long jB6 = O1.p.b(l13.f86282b);
        boolean zA2 = r.a(jB6, 4294967296L);
        long j15 = l13.f86282b;
        if (zA2) {
            gVar.setTextSize(cVar.H0(j15));
        } else if (r.a(jB6, 8589934592L)) {
            gVar.setTextSize(O1.p.c(j15) * gVar.getTextSize());
        }
        D1.p pVar = l13.f86283c;
        D1.n nVar2 = l13.f86284d;
        D1.f fVar2 = l13.f86286f;
        if (fVar2 != null || nVar2 != null || pVar != null) {
            pVar = pVar == null ? D1.p.f2517d : pVar;
            int i41 = nVar2 != null ? nVar2.f2513a : 0;
            D1.o oVar = l13.f86285e;
            int i42 = oVar != null ? oVar.f2514a : 65535;
            d dVar3 = cVar9.f5974a;
            D1.A a10 = dVar3.f5979e.a(fVar2, pVar, i41, i42);
            if (a10 instanceof D1.A.a) {
                Object obj4 = ((D1.A.a) a10).f2492a;
                kotlin.jvm.internal.l.e(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj4;
            } else {
                o oVar2 = new o(a10, dVar3.f5984j);
                dVar3.f5984j = oVar2;
                Object obj5 = oVar2.f6009c;
                kotlin.jvm.internal.l.e(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj5;
            }
            gVar.setTypeface(typeface);
        }
        G1.c cVar10 = l13.f86291k;
        if (cVar10 != null) {
            G1.c cVar11 = G1.c.f4537c;
            if (!cVar10.equals(G1.d.f4540a.a())) {
                ArrayList arrayList4 = new ArrayList(p042bi.p.A(cVar10, 10));
                Iterator<G1.b> it = cVar10.f4538a.iterator();
                while (it.hasNext()) {
                    arrayList4.add(it.next().f4536a);
                }
                Locale[] localeArr = (Locale[]) arrayList4.toArray(new Locale[0]);
                gVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        String str2 = l13.f86287g;
        if (str2 != null && !str2.equals("")) {
            gVar.setFontFeatureSettings(str2);
        }
        K1.l lVar = l13.f86290j;
        if (lVar != null && !lVar.equals(K1.l.f9881c)) {
            gVar.setTextScaleX(gVar.getTextScaleX() * lVar.f9882a);
            gVar.setTextSkewX(gVar.getTextSkewX() + lVar.f9883b);
        }
        K1.k kVar = l13.f86281a;
        gVar.d(kVar.a());
        gVar.c(kVar.d(), 9205357640488583168L, kVar.getAlpha());
        gVar.f(l13.f86293n);
        gVar.g(l13.f86292m);
        gVar.e(l13.f86295p);
        long j16 = l13.f86288h;
        if (!r.a(O1.p.b(j16), 4294967296L) || O1.p.c(j16) == 0.0f) {
            cVar2 = cVar9;
            if (r.a(O1.p.b(j16), 8589934592L)) {
                gVar.setLetterSpacing(O1.p.c(j16));
            }
        } else {
            float textScaleX = gVar.getTextScaleX() * gVar.getTextSize();
            float fH0 = cVar.H0(j16);
            if (textScaleX != 0.0f) {
                gVar.setLetterSpacing(fH0 / textScaleX);
            }
            cVar2 = cVar9;
        }
        boolean z12 = z11 && r.a(O1.p.b(j16), 4294967296L) && O1.p.c(j16) != 0.0f;
        long j17 = C2558y.f23311i;
        long j18 = l13.l;
        boolean z13 = (C2558y.c(j18, j17) || C2558y.c(j18, C2558y.f23310h)) ? false : true;
        K1.a aVar3 = l13.f86289i;
        boolean z14 = (aVar3 == null || Float.compare(aVar3.f9856a, 0.0f) == 0) ? false : true;
        L l14 = (z12 || z13 || z14) ? new L(0L, 0L, (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, z12 ? j16 : O1.p.f14409c, z14 ? aVar3 : null, (K1.l) null, (G1.c) null, z13 ? j18 : j17, (K1.i) null, (e0) null, 63103) : null;
        if (l14 != null) {
            int size10 = this.f5977c.size() + 1;
            arrayList = new ArrayList(size10);
            int i43 = 0;
            while (i43 < size10) {
                arrayList.add(i43 == 0 ? new C7015c.d<>(0, this.f5975a.length(), l14) : this.f5977c.get(i43 - 1));
                i43++;
            }
        } else {
            arrayList = this.f5977c;
        }
        String str3 = this.f5975a;
        float textSize = this.f5981g.getTextSize();
        X x11 = this.f5976b;
        List<C7015c.d<A>> list3 = this.f5978d;
        O1.c cVar12 = this.f5980f;
        boolean z15 = this.f5985k;
        b.a aVar4 = b.f5973a;
        if (z15 && androidx.emoji2.text.c.d()) {
            D d10 = x11.f86333c;
            C7025m c7025m = (d10 == null || (b11 = d10.f86240b) == null) ? null : new C7025m(b11.f86237b);
            CharSequence charSequenceG = androidx.emoji2.text.c.a().g(0, str3.length(), (c7025m != null && c7025m.f86381a == 2) ? 1 : 0, str3);
            kotlin.jvm.internal.l.d(charSequenceG);
            spannableString = charSequenceG;
        } else {
            spannableString = str3;
        }
        if (arrayList.isEmpty() && list3.isEmpty()) {
            j10 = 0;
            if (!kotlin.jvm.internal.l.c(x11.f86332b.f86423d, K1.m.f9884c) || (x11.f86332b.f86422c & 1095216660480L) != 0) {
            }
            this.f5982h = spannableString;
            this.f5983i = new q(spannableString, this.f5981g, this.l);
        }
        j10 = 0;
        spannableString = spannableString instanceof Spannable ? (Spannable) spannableString : new SpannableString(spannableString);
        if (kotlin.jvm.internal.l.c(x11.f86331a.f86292m, K1.i.f9876c)) {
            I1.b.f(spannableString, b.f5973a, 0, str3.length());
        }
        D d11 = x11.f86333c;
        boolean z16 = (d11 == null || (b10 = d11.f86240b) == null) ? false : b10.f86236a;
        C7036y c7036y4 = x11.f86332b;
        if (!z16 || c7036y4.f86425f != null) {
            f10 = 0.0f;
            K1.f fVar3 = c7036y4.f86425f;
            fVar3 = fVar3 == null ? K1.f.f9864d : fVar3;
            float fB = I1.b.b(c7036y4.f86422c, textSize, cVar12);
            if (!Float.isNaN(fB)) {
                int length = (spannableString.length() == 0 || Gj.B.p0(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                int i44 = fVar3.f9866b;
                i11 = 0;
                spannableString.setSpan(new C1.h(fB, length, (i44 & 1) > 0, (i44 & 16) > 0, fVar3.f9865a, fVar3.f9867c), 0, spannableString.length(), 33);
            }
            mVar = c7036y4.f86423d;
            if (mVar != null) {
                long jK = O1.q.k(i11);
                j13 = mVar.f9885a;
                zA = O1.p.a(j13, jK);
                j14 = mVar.f9886b;
                if (zA) {
                    c7036y = c7036y4;
                    if (!O1.p.a(j14, O1.q.k(i11))) {
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    collection = (Collection) arrayList;
                    size = collection.size();
                    for (i12 = 0; i12 < size; i12++) {
                        dVar2 = (C7015c.d) arrayList.get(i12);
                        obj3 = dVar2.f86357a;
                        if (obj3 instanceof L) {
                            l12 = (L) obj3;
                            if (l12.f86286f == null || l12.f86284d != null || l12.f86283c != null || ((L) obj3).f86285e != null) {
                                arrayList2.add(dVar2);
                            }
                        }
                    }
                    l = x11.f86331a;
                    fVar = l.f86286f;
                    if (fVar != null && l.f86284d == null && l.f86283c == null && l.f86285e == null) {
                        l10 = null;
                    } else {
                        l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
                    }
                    final c cVar13 = cVar2;
                    qVar = new p308oi.q() { // from class: I1.a
                        @Override // p308oi.q
                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                            Typeface typeface2;
                            L l15 = (L) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            int iIntValue2 = ((Integer) obj8).intValue();
                            f fVar4 = l15.f86286f;
                            p pVar2 = l15.f86283c;
                            if (pVar2 == null) {
                                pVar2 = p.f2517d;
                            }
                            n nVar3 = l15.f86284d;
                            int i45 = nVar3 != null ? nVar3.f2513a : 0;
                            o oVar3 = l15.f86285e;
                            int i46 = oVar3 != null ? oVar3.f2514a : 65535;
                            d dVar4 = cVar13.f5974a;
                            D1.A a11 = dVar4.f5979e.a(fVar4, pVar2, i45, i46);
                            if (a11 instanceof D1.A.a) {
                                Object obj9 = ((D1.A.a) a11).f2492a;
                                l.e(obj9, "null cannot be cast to non-null type android.graphics.Typeface");
                                typeface2 = (Typeface) obj9;
                            } else {
                                H1.o oVar4 = new H1.o(a11, dVar4.f5984j);
                                dVar4.f5984j = oVar4;
                                Object obj10 = oVar4.f6009c;
                                l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                                typeface2 = (Typeface) obj10;
                            }
                            spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                            return Unit.f62964a;
                        }
                    };
                    if (arrayList2.size() <= 1) {
                        size2 = arrayList2.size();
                        i13 = size2 * 2;
                        iArr = new int[i13];
                        size3 = arrayList2.size();
                        i14 = 0;
                        while (i14 < size3) {
                            C7015c.d dVar4 = (C7015c.d) arrayList2.get(i14);
                            iArr[i14] = dVar4.f86358b;
                            iArr[i14 + size2] = dVar4.f86359c;
                            i14++;
                            l10 = l10;
                        }
                        l11 = l10;
                        if (i13 > 1) {
                            Arrays.sort(iArr);
                        }
                        if (i13 != 0) {
                            throw new NoSuchElementException("Array is empty.");
                        }
                        i15 = 0;
                        i16 = iArr[0];
                        i17 = 0;
                        while (i17 < i13) {
                            i18 = iArr[i17];
                            if (i18 == i16) {
                                arrayList3 = arrayList2;
                                collection2 = collection;
                                i19 = i17;
                            } else {
                                size4 = arrayList2.size();
                                lC = l11;
                                while (i15 < size4) {
                                    ArrayList arrayList5 = arrayList2;
                                    C7015c.d dVar5 = (C7015c.d) arrayList2.get(i15);
                                    Collection collection4 = collection;
                                    i20 = dVar5.f86358b;
                                    int i45 = i17;
                                    i21 = dVar5.f86359c;
                                    if (i20 == i21 && C7017e.b(i16, i18, i20, i21)) {
                                        L l15 = (L) dVar5.f86357a;
                                        lC = lC != null ? lC.c(l15) : l15;
                                    }
                                    i15++;
                                    i17 = i45;
                                    arrayList2 = arrayList5;
                                    collection = collection4;
                                }
                                arrayList3 = arrayList2;
                                collection2 = collection;
                                i19 = i17;
                                if (lC != null) {
                                    qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                                }
                                i16 = i18;
                            }
                            i17 = i19 + 1;
                            arrayList2 = arrayList3;
                            cVar12 = cVar12;
                            collection = collection2;
                            i15 = 0;
                        }
                    } else if (!arrayList2.isEmpty()) {
                        L l16 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
                        qVar.invoke(l10 != null ? l10.c(l16) : l16, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
                    }
                    cVar3 = cVar12;
                    collection3 = collection;
                    size5 = collection3.size();
                    z10 = false;
                    i22 = 0;
                    while (i22 < size5) {
                        dVar = (C7015c.d) arrayList.get(i22);
                        if ((dVar.f86357a instanceof L) || (i34 = dVar.f86358b) < 0 || i34 >= spannableString.length() || (i35 = dVar.f86359c) <= i34 || i35 > spannableString.length()) {
                            c7036y2 = c7036y;
                            i22 = i22;
                            cVar7 = cVar3;
                        } else {
                            L l17 = (L) dVar.f86357a;
                            K1.a aVar5 = l17.f86289i;
                            if (aVar5 != null) {
                                spannableString.setSpan(new C1.a(aVar5.f9856a), i34, i35, 33);
                            }
                            K1.k kVar2 = l17.f86281a;
                            I1.b.c(spannableString, kVar2.a(), i34, i35);
                            AbstractC2555v abstractC2555vD = kVar2.d();
                            float alpha = kVar2.getAlpha();
                            if (abstractC2555vD != null) {
                                if (abstractC2555vD instanceof i0) {
                                    I1.b.c(spannableString, ((i0) abstractC2555vD).f23277a, i34, i35);
                                } else {
                                    spannableString.setSpan(new J1.d((d0) abstractC2555vD, alpha), i34, i35, 33);
                                }
                            }
                            K1.i iVar3 = l17.f86292m;
                            if (iVar3 != null) {
                                int i46 = iVar3.f9878a;
                                spannableString.setSpan(new C1.l((i46 | 1) == i46, (i46 | 2) == i46), i34, i35, 33);
                            }
                            I1.b.d(spannableString, l17.f86282b, cVar3, i34, i35);
                            cVar7 = cVar3;
                            String str4 = l17.f86287g;
                            if (str4 != null) {
                                i36 = 33;
                                spannableString.setSpan(new C1.b(str4), i34, i35, 33);
                            } else {
                                i36 = 33;
                            }
                            K1.l lVar2 = l17.f86290j;
                            if (lVar2 != null) {
                                spannableString.setSpan(new ScaleXSpan(lVar2.f9882a), i34, i35, i36);
                                spannableString.setSpan(new C1.k(lVar2.f9883b), i34, i35, i36);
                            }
                            I1.b.e(spannableString, l17.f86291k, i34, i35);
                            long j19 = l17.l;
                            if (j19 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(F3.m.L(j19)), i34, i35, 33);
                            }
                            e0 e0Var = l17.f86293n;
                            if (e0Var != null) {
                                int iL = F3.m.L(e0Var.f23246a);
                                c7036y2 = c7036y;
                                long j20 = e0Var.f23247b;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j20 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j20 & 4294967295L));
                                float f14 = e0Var.f23248c;
                                C1.j jVar = new C1.j(iL, fIntBitsToFloat, fIntBitsToFloat2, f14 == f10 ? Float.MIN_VALUE : f14);
                                i37 = 33;
                                spannableString.setSpan(jVar, i34, i35, 33);
                            } else {
                                c7036y2 = c7036y;
                                i37 = 33;
                            }
                            X0.f fVar4 = l17.f86295p;
                            if (fVar4 != null) {
                                spannableString.setSpan(new J1.c(fVar4), i34, i35, i37);
                            }
                            long j21 = l17.f86288h;
                            if (r.a(O1.p.b(j21), 4294967296L) || r.a(O1.p.b(j21), 8589934592L)) {
                                z10 = true;
                            }
                        }
                        i22++;
                        cVar3 = cVar7;
                        size5 = size5;
                        c7036y = c7036y2;
                    }
                    C7036y c7036y5 = c7036y;
                    cVar4 = cVar3;
                    if (z10) {
                        i30 = 0;
                        for (size8 = collection3.size(); i30 < size8; size8 = i31) {
                            C7015c.d dVar6 = (C7015c.d) arrayList.get(i30);
                            aVar2 = (C7015c.a) dVar6.f86357a;
                            if ((aVar2 instanceof L) || (i32 = dVar6.f86358b) < 0 || i32 >= spannableString.length() || (i33 = dVar6.f86359c) <= i32 || i33 > spannableString.length()) {
                                i31 = size8;
                            } else {
                                long j22 = ((L) aVar2).f86288h;
                                long jB7 = O1.p.b(j22);
                                i31 = size8;
                                Object fVar5 = r.a(jB7, 4294967296L) ? new C1.f(cVar4.H0(j22)) : r.a(jB7, 8589934592L) ? new C1.e(O1.p.c(j22)) : null;
                                if (fVar5 != null) {
                                    spannableString.setSpan(fVar5, i32, i33, 33);
                                }
                            }
                            i30++;
                        }
                    }
                    mVar2 = c7036y5.f86423d;
                    if (mVar2 != null) {
                        j12 = mVar2.f9885a;
                        jB3 = O1.p.b(j12);
                        if (r.a(jB3, 4294967296L)) {
                            fC = cVar4.H0(j12);
                        } else if (r.a(jB3, 8589934592L)) {
                            fC = O1.p.c(j12) * f11;
                        } else {
                            fC = f10;
                        }
                        f12 = fC;
                    } else {
                        f12 = f10;
                    }
                    size6 = collection3.size();
                    i23 = 0;
                    while (i23 < size6) {
                        C7015c.d dVar7 = (C7015c.d) arrayList.get(i23);
                        obj2 = dVar7.f86357a;
                        if (obj2 instanceof C7021i) {
                            c7021i = (C7021i) obj2;
                        } else {
                            c7021i = null;
                        }
                        if (c7021i != null) {
                            f13 = f11;
                            fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                            float fA2 = I1.b.a(c7021i.f86372c, f13, cVar4);
                            float fA3 = I1.b.a(c7021i.f86373d, f13, cVar4);
                            if (!Float.isNaN(fA) || Float.isNaN(fA2) || Float.isNaN(fA3)) {
                                cVar6 = cVar4;
                            } else {
                                O1.c cVar14 = cVar4;
                                J1.b bVar = new J1.b(c7021i.f86370a, fA, fA2, fA3, c7021i.f86374e, c7021i.f86375f, cVar14, f12);
                                cVar6 = cVar14;
                                I1.b.f(spannableString, bVar, dVar7.f86358b, dVar7.f86359c);
                            }
                        } else {
                            cVar6 = cVar4;
                            f13 = f11;
                        }
                        i23++;
                        f11 = f13;
                        cVar4 = cVar6;
                    }
                    cVar5 = cVar4;
                    size7 = list3.size();
                    for (i24 = 0; i24 < size7; i24++) {
                        C7015c.d<A> dVar8 = list3.get(i24);
                        A a11 = dVar8.f86357a;
                        int i47 = dVar8.f86358b;
                        int i48 = dVar8.f86359c;
                        for (Object obj6 : spannableString.getSpans(i47, i48, R2.i.class)) {
                            spannableString.removeSpan((R2.i) obj6);
                        }
                        float fC4 = O1.p.c(a11.f86232a);
                        jB = O1.p.b(a11.f86232a);
                        if (r.a(jB, 4294967296L)) {
                            j11 = 8589934592L;
                            i26 = 0;
                        } else {
                            j11 = 8589934592L;
                            if (r.a(jB, 8589934592L)) {
                                i26 = 1;
                            } else {
                                i26 = 2;
                            }
                        }
                        long j23 = a11.f86233b;
                        O1.c cVar15 = cVar5;
                        float fC5 = O1.p.c(j23);
                        jB2 = O1.p.b(j23);
                        if (r.a(jB2, 4294967296L)) {
                            i27 = 0;
                        } else if (r.a(jB2, j11)) {
                            i27 = 1;
                        } else {
                            i27 = 2;
                        }
                        i28 = a11.f86234c;
                        if (i28 == 1) {
                            i29 = 0;
                        } else if (i28 == 2) {
                            i29 = 1;
                        } else if (i28 == 3) {
                            i29 = 2;
                        } else if (i28 == 4) {
                            i29 = 3;
                        } else if (i28 == 5) {
                            i29 = 4;
                        } else if (i28 == 6) {
                            i29 = 5;
                        } else {
                            if (i28 == 7) {
                                throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                            }
                            i29 = 6;
                        }
                        C1.i iVar4 = new C1.i(fC4, i26, fC5, i27, cVar15, i29);
                        cVar5 = cVar15;
                        spannableString.setSpan(iVar4, i47, i48, 33);
                    }
                    this.f5982h = spannableString;
                    this.f5983i = new q(spannableString, this.f5981g, this.l);
                }
                c7036y = c7036y4;
                if ((j13 & 1095216660480L) != j10 && (j14 & 1095216660480L) != j10) {
                    jB4 = O1.p.b(j13);
                    f11 = textSize;
                    if (r.a(jB4, 4294967296L)) {
                        fC2 = cVar12.H0(j13);
                    } else if (r.a(jB4, 8589934592L)) {
                        fC2 = O1.p.c(j13) * f11;
                    } else {
                        fC2 = f10;
                    }
                    jB5 = O1.p.b(j14);
                    if (r.a(jB5, 4294967296L)) {
                        fC3 = cVar12.H0(j14);
                    } else if (r.a(jB5, 8589934592L)) {
                        fC3 = O1.p.c(j14) * f11;
                    } else {
                        fC3 = f10;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
                arrayList2 = new ArrayList(arrayList.size());
                collection = (Collection) arrayList;
                size = collection.size();
                while (i12 < size) {
                    dVar2 = (C7015c.d) arrayList.get(i12);
                    obj3 = dVar2.f86357a;
                    if (obj3 instanceof L) {
                        l12 = (L) obj3;
                        if (l12.f86286f == null) {
                            arrayList2.add(dVar2);
                        } else {
                            arrayList2.add(dVar2);
                        }
                    }
                }
                l = x11.f86331a;
                fVar = l.f86286f;
                if (fVar != null) {
                    l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
                } else {
                    l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
                }
                final c cVar16 = cVar2;
                qVar = new p308oi.q() { // from class: I1.a
                    @Override // p308oi.q
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        Typeface typeface2;
                        L l18 = (L) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        int iIntValue2 = ((Integer) obj9).intValue();
                        f fVar6 = l18.f86286f;
                        p pVar2 = l18.f86283c;
                        if (pVar2 == null) {
                            pVar2 = p.f2517d;
                        }
                        n nVar3 = l18.f86284d;
                        int i49 = nVar3 != null ? nVar3.f2513a : 0;
                        o oVar3 = l18.f86285e;
                        int i410 = oVar3 != null ? oVar3.f2514a : 65535;
                        d dVar9 = cVar16.f5974a;
                        D1.A a12 = dVar9.f5979e.a(fVar6, pVar2, i49, i410);
                        if (a12 instanceof D1.A.a) {
                            Object obj10 = ((D1.A.a) a12).f2492a;
                            l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj10;
                        } else {
                            H1.o oVar4 = new H1.o(a12, dVar9.f5984j);
                            dVar9.f5984j = oVar4;
                            Object obj11 = oVar4.f6009c;
                            l.e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj11;
                        }
                        spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                        return Unit.f62964a;
                    }
                };
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i13 = size2 * 2;
                    iArr = new int[i13];
                    size3 = arrayList2.size();
                    i14 = 0;
                    while (i14 < size3) {
                        C7015c.d dVar9 = (C7015c.d) arrayList2.get(i14);
                        iArr[i14] = dVar9.f86358b;
                        iArr[i14 + size2] = dVar9.f86359c;
                        i14++;
                        l10 = l10;
                    }
                    l11 = l10;
                    if (i13 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i13 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    i15 = 0;
                    i16 = iArr[0];
                    i17 = 0;
                    while (i17 < i13) {
                        i18 = iArr[i17];
                        if (i18 == i16) {
                            arrayList3 = arrayList2;
                            collection2 = collection;
                            i19 = i17;
                        } else {
                            size4 = arrayList2.size();
                            lC = l11;
                            while (i15 < size4) {
                                ArrayList arrayList6 = arrayList2;
                                C7015c.d dVar10 = (C7015c.d) arrayList2.get(i15);
                                Collection collection5 = collection;
                                i20 = dVar10.f86358b;
                                int i49 = i17;
                                i21 = dVar10.f86359c;
                                if (i20 == i21) {
                                }
                                i15++;
                                i17 = i49;
                                arrayList2 = arrayList6;
                                collection = collection5;
                            }
                            arrayList3 = arrayList2;
                            collection2 = collection;
                            i19 = i17;
                            if (lC != null) {
                                qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                            }
                            i16 = i18;
                        }
                        i17 = i19 + 1;
                        arrayList2 = arrayList3;
                        cVar12 = cVar12;
                        collection = collection2;
                        i15 = 0;
                    }
                } else if (!arrayList2.isEmpty()) {
                    L l18 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
                    qVar.invoke(l10 != null ? l10.c(l18) : l18, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
                }
                cVar3 = cVar12;
                collection3 = collection;
                size5 = collection3.size();
                z10 = false;
                i22 = 0;
                while (i22 < size5) {
                    dVar = (C7015c.d) arrayList.get(i22);
                    if (dVar.f86357a instanceof L) {
                        c7036y2 = c7036y;
                        i22 = i22;
                        cVar7 = cVar3;
                    } else {
                        c7036y2 = c7036y;
                        i22 = i22;
                        cVar7 = cVar3;
                    }
                    i22++;
                    cVar3 = cVar7;
                    size5 = size5;
                    c7036y = c7036y2;
                }
                C7036y c7036y6 = c7036y;
                cVar4 = cVar3;
                if (z10) {
                    i30 = 0;
                    while (i30 < size8) {
                        C7015c.d dVar11 = (C7015c.d) arrayList.get(i30);
                        aVar2 = (C7015c.a) dVar11.f86357a;
                        if (aVar2 instanceof L) {
                            i31 = size8;
                        } else {
                            i31 = size8;
                        }
                        i30++;
                    }
                }
                mVar2 = c7036y6.f86423d;
                if (mVar2 != null) {
                    j12 = mVar2.f9885a;
                    jB3 = O1.p.b(j12);
                    if (r.a(jB3, 4294967296L)) {
                        fC = cVar4.H0(j12);
                    } else if (r.a(jB3, 8589934592L)) {
                        fC = O1.p.c(j12) * f11;
                    } else {
                        fC = f10;
                    }
                    f12 = fC;
                } else {
                    f12 = f10;
                }
                size6 = collection3.size();
                i23 = 0;
                while (i23 < size6) {
                    C7015c.d dVar12 = (C7015c.d) arrayList.get(i23);
                    obj2 = dVar12.f86357a;
                    if (obj2 instanceof C7021i) {
                        c7021i = (C7021i) obj2;
                    } else {
                        c7021i = null;
                    }
                    if (c7021i != null) {
                        f13 = f11;
                        fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                        float fA4 = I1.b.a(c7021i.f86372c, f13, cVar4);
                        float fA5 = I1.b.a(c7021i.f86373d, f13, cVar4);
                        if (Float.isNaN(fA)) {
                            cVar6 = cVar4;
                        } else {
                            cVar6 = cVar4;
                        }
                    } else {
                        cVar6 = cVar4;
                        f13 = f11;
                    }
                    i23++;
                    f11 = f13;
                    cVar4 = cVar6;
                }
                cVar5 = cVar4;
                size7 = list3.size();
                while (i24 < size7) {
                    C7015c.d<A> dVar13 = list3.get(i24);
                    A a12 = dVar13.f86357a;
                    int i410 = dVar13.f86358b;
                    int i411 = dVar13.f86359c;
                    while (i25 < r9) {
                        spannableString.removeSpan((R2.i) obj6);
                    }
                    float fC6 = O1.p.c(a12.f86232a);
                    jB = O1.p.b(a12.f86232a);
                    if (r.a(jB, 4294967296L)) {
                        j11 = 8589934592L;
                        i26 = 0;
                    } else {
                        j11 = 8589934592L;
                        if (r.a(jB, 8589934592L)) {
                            i26 = 1;
                        } else {
                            i26 = 2;
                        }
                    }
                    long j24 = a12.f86233b;
                    O1.c cVar17 = cVar5;
                    float fC7 = O1.p.c(j24);
                    jB2 = O1.p.b(j24);
                    if (r.a(jB2, 4294967296L)) {
                        i27 = 0;
                    } else if (r.a(jB2, j11)) {
                        i27 = 1;
                    } else {
                        i27 = 2;
                    }
                    i28 = a12.f86234c;
                    if (i28 == 1) {
                        i29 = 0;
                    } else if (i28 == 2) {
                        i29 = 1;
                    } else if (i28 == 3) {
                        i29 = 2;
                    } else if (i28 == 4) {
                        i29 = 3;
                    } else if (i28 == 5) {
                        i29 = 4;
                    } else if (i28 == 6) {
                        i29 = 5;
                    } else {
                        if (i28 == 7) {
                            throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                        }
                        i29 = 6;
                    }
                    C1.i iVar5 = new C1.i(fC6, i26, fC7, i27, cVar17, i29);
                    cVar5 = cVar17;
                    spannableString.setSpan(iVar5, i410, i411, 33);
                }
                this.f5982h = spannableString;
                this.f5983i = new q(spannableString, this.f5981g, this.l);
            }
            c7036y = c7036y4;
            f11 = textSize;
            arrayList2 = new ArrayList(arrayList.size());
            collection = (Collection) arrayList;
            size = collection.size();
            while (i12 < size) {
                dVar2 = (C7015c.d) arrayList.get(i12);
                obj3 = dVar2.f86357a;
                if (obj3 instanceof L) {
                    l12 = (L) obj3;
                    if (l12.f86286f == null) {
                        arrayList2.add(dVar2);
                    } else {
                        arrayList2.add(dVar2);
                    }
                }
            }
            l = x11.f86331a;
            fVar = l.f86286f;
            if (fVar != null) {
                l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
            } else {
                l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
            }
            final c cVar18 = cVar2;
            qVar = new p308oi.q() { // from class: I1.a
                @Override // p308oi.q
                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                    Typeface typeface2;
                    L l19 = (L) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    int iIntValue2 = ((Integer) obj9).intValue();
                    f fVar6 = l19.f86286f;
                    p pVar2 = l19.f86283c;
                    if (pVar2 == null) {
                        pVar2 = p.f2517d;
                    }
                    n nVar3 = l19.f86284d;
                    int i412 = nVar3 != null ? nVar3.f2513a : 0;
                    o oVar3 = l19.f86285e;
                    int i413 = oVar3 != null ? oVar3.f2514a : 65535;
                    d dVar14 = cVar18.f5974a;
                    D1.A a13 = dVar14.f5979e.a(fVar6, pVar2, i412, i413);
                    if (a13 instanceof D1.A.a) {
                        Object obj10 = ((D1.A.a) a13).f2492a;
                        l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj10;
                    } else {
                        H1.o oVar4 = new H1.o(a13, dVar14.f5984j);
                        dVar14.f5984j = oVar4;
                        Object obj11 = oVar4.f6009c;
                        l.e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj11;
                    }
                    spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                    return Unit.f62964a;
                }
            };
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i13 = size2 * 2;
                iArr = new int[i13];
                size3 = arrayList2.size();
                i14 = 0;
                while (i14 < size3) {
                    C7015c.d dVar14 = (C7015c.d) arrayList2.get(i14);
                    iArr[i14] = dVar14.f86358b;
                    iArr[i14 + size2] = dVar14.f86359c;
                    i14++;
                    l10 = l10;
                }
                l11 = l10;
                if (i13 > 1) {
                    Arrays.sort(iArr);
                }
                if (i13 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                i15 = 0;
                i16 = iArr[0];
                i17 = 0;
                while (i17 < i13) {
                    i18 = iArr[i17];
                    if (i18 == i16) {
                        arrayList3 = arrayList2;
                        collection2 = collection;
                        i19 = i17;
                    } else {
                        size4 = arrayList2.size();
                        lC = l11;
                        while (i15 < size4) {
                            ArrayList arrayList7 = arrayList2;
                            C7015c.d dVar15 = (C7015c.d) arrayList2.get(i15);
                            Collection collection6 = collection;
                            i20 = dVar15.f86358b;
                            int i412 = i17;
                            i21 = dVar15.f86359c;
                            if (i20 == i21) {
                            }
                            i15++;
                            i17 = i412;
                            arrayList2 = arrayList7;
                            collection = collection6;
                        }
                        arrayList3 = arrayList2;
                        collection2 = collection;
                        i19 = i17;
                        if (lC != null) {
                            qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                        }
                        i16 = i18;
                    }
                    i17 = i19 + 1;
                    arrayList2 = arrayList3;
                    cVar12 = cVar12;
                    collection = collection2;
                    i15 = 0;
                }
            } else if (!arrayList2.isEmpty()) {
                L l19 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
                qVar.invoke(l10 != null ? l10.c(l19) : l19, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
            }
            cVar3 = cVar12;
            collection3 = collection;
            size5 = collection3.size();
            z10 = false;
            i22 = 0;
            while (i22 < size5) {
                dVar = (C7015c.d) arrayList.get(i22);
                if (dVar.f86357a instanceof L) {
                    c7036y2 = c7036y;
                    i22 = i22;
                    cVar7 = cVar3;
                } else {
                    c7036y2 = c7036y;
                    i22 = i22;
                    cVar7 = cVar3;
                }
                i22++;
                cVar3 = cVar7;
                size5 = size5;
                c7036y = c7036y2;
            }
            C7036y c7036y7 = c7036y;
            cVar4 = cVar3;
            if (z10) {
                i30 = 0;
                while (i30 < size8) {
                    C7015c.d dVar16 = (C7015c.d) arrayList.get(i30);
                    aVar2 = (C7015c.a) dVar16.f86357a;
                    if (aVar2 instanceof L) {
                        i31 = size8;
                    } else {
                        i31 = size8;
                    }
                    i30++;
                }
            }
            mVar2 = c7036y7.f86423d;
            if (mVar2 != null) {
                j12 = mVar2.f9885a;
                jB3 = O1.p.b(j12);
                if (r.a(jB3, 4294967296L)) {
                    fC = cVar4.H0(j12);
                } else if (r.a(jB3, 8589934592L)) {
                    fC = O1.p.c(j12) * f11;
                } else {
                    fC = f10;
                }
                f12 = fC;
            } else {
                f12 = f10;
            }
            size6 = collection3.size();
            i23 = 0;
            while (i23 < size6) {
                C7015c.d dVar17 = (C7015c.d) arrayList.get(i23);
                obj2 = dVar17.f86357a;
                if (obj2 instanceof C7021i) {
                    c7021i = (C7021i) obj2;
                } else {
                    c7021i = null;
                }
                if (c7021i != null) {
                    f13 = f11;
                    fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                    float fA6 = I1.b.a(c7021i.f86372c, f13, cVar4);
                    float fA7 = I1.b.a(c7021i.f86373d, f13, cVar4);
                    if (Float.isNaN(fA)) {
                        cVar6 = cVar4;
                    } else {
                        cVar6 = cVar4;
                    }
                } else {
                    cVar6 = cVar4;
                    f13 = f11;
                }
                i23++;
                f11 = f13;
                cVar4 = cVar6;
            }
            cVar5 = cVar4;
            size7 = list3.size();
            while (i24 < size7) {
                C7015c.d<A> dVar18 = list3.get(i24);
                A a13 = dVar18.f86357a;
                int i413 = dVar18.f86358b;
                int i414 = dVar18.f86359c;
                while (i25 < r9) {
                    spannableString.removeSpan((R2.i) obj6);
                }
                float fC8 = O1.p.c(a13.f86232a);
                jB = O1.p.b(a13.f86232a);
                if (r.a(jB, 4294967296L)) {
                    j11 = 8589934592L;
                    i26 = 0;
                } else {
                    j11 = 8589934592L;
                    if (r.a(jB, 8589934592L)) {
                        i26 = 1;
                    } else {
                        i26 = 2;
                    }
                }
                long j25 = a13.f86233b;
                O1.c cVar19 = cVar5;
                float fC9 = O1.p.c(j25);
                jB2 = O1.p.b(j25);
                if (r.a(jB2, 4294967296L)) {
                    i27 = 0;
                } else if (r.a(jB2, j11)) {
                    i27 = 1;
                } else {
                    i27 = 2;
                }
                i28 = a13.f86234c;
                if (i28 == 1) {
                    i29 = 0;
                } else if (i28 == 2) {
                    i29 = 1;
                } else if (i28 == 3) {
                    i29 = 2;
                } else if (i28 == 4) {
                    i29 = 3;
                } else if (i28 == 5) {
                    i29 = 4;
                } else if (i28 == 6) {
                    i29 = 5;
                } else {
                    if (i28 == 7) {
                        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                    }
                    i29 = 6;
                }
                C1.i iVar6 = new C1.i(fC8, i26, fC9, i27, cVar19, i29);
                cVar5 = cVar19;
                spannableString.setSpan(iVar6, i413, i414, 33);
            }
            this.f5982h = spannableString;
            this.f5983i = new q(spannableString, this.f5981g, this.l);
        }
        f10 = 0.0f;
        float fB2 = I1.b.b(c7036y4.f86422c, textSize, cVar12);
        if (!Float.isNaN(fB2)) {
            spannableString.setSpan(new C1.g(fB2), 0, spannableString.length(), 33);
        }
        i11 = 0;
        mVar = c7036y4.f86423d;
        if (mVar != null) {
            long jK2 = O1.q.k(i11);
            j13 = mVar.f9885a;
            zA = O1.p.a(j13, jK2);
            j14 = mVar.f9886b;
            if (zA) {
                c7036y = c7036y4;
                if (!O1.p.a(j14, O1.q.k(i11))) {
                }
                arrayList2 = new ArrayList(arrayList.size());
                collection = (Collection) arrayList;
                size = collection.size();
                while (i12 < size) {
                    dVar2 = (C7015c.d) arrayList.get(i12);
                    obj3 = dVar2.f86357a;
                    if (obj3 instanceof L) {
                        l12 = (L) obj3;
                        if (l12.f86286f == null) {
                            arrayList2.add(dVar2);
                        } else {
                            arrayList2.add(dVar2);
                        }
                    }
                }
                l = x11.f86331a;
                fVar = l.f86286f;
                if (fVar != null) {
                    l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
                } else {
                    l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
                }
                final c cVar110 = cVar2;
                qVar = new p308oi.q() { // from class: I1.a
                    @Override // p308oi.q
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        Typeface typeface2;
                        L l110 = (L) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        int iIntValue2 = ((Integer) obj9).intValue();
                        f fVar6 = l110.f86286f;
                        p pVar2 = l110.f86283c;
                        if (pVar2 == null) {
                            pVar2 = p.f2517d;
                        }
                        n nVar3 = l110.f86284d;
                        int i415 = nVar3 != null ? nVar3.f2513a : 0;
                        o oVar3 = l110.f86285e;
                        int i416 = oVar3 != null ? oVar3.f2514a : 65535;
                        d dVar19 = cVar110.f5974a;
                        D1.A a14 = dVar19.f5979e.a(fVar6, pVar2, i415, i416);
                        if (a14 instanceof D1.A.a) {
                            Object obj10 = ((D1.A.a) a14).f2492a;
                            l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj10;
                        } else {
                            H1.o oVar4 = new H1.o(a14, dVar19.f5984j);
                            dVar19.f5984j = oVar4;
                            Object obj11 = oVar4.f6009c;
                            l.e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj11;
                        }
                        spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                        return Unit.f62964a;
                    }
                };
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i13 = size2 * 2;
                    iArr = new int[i13];
                    size3 = arrayList2.size();
                    i14 = 0;
                    while (i14 < size3) {
                        C7015c.d dVar19 = (C7015c.d) arrayList2.get(i14);
                        iArr[i14] = dVar19.f86358b;
                        iArr[i14 + size2] = dVar19.f86359c;
                        i14++;
                        l10 = l10;
                    }
                    l11 = l10;
                    if (i13 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i13 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    i15 = 0;
                    i16 = iArr[0];
                    i17 = 0;
                    while (i17 < i13) {
                        i18 = iArr[i17];
                        if (i18 == i16) {
                            arrayList3 = arrayList2;
                            collection2 = collection;
                            i19 = i17;
                        } else {
                            size4 = arrayList2.size();
                            lC = l11;
                            while (i15 < size4) {
                                ArrayList arrayList8 = arrayList2;
                                C7015c.d dVar110 = (C7015c.d) arrayList2.get(i15);
                                Collection collection7 = collection;
                                i20 = dVar110.f86358b;
                                int i415 = i17;
                                i21 = dVar110.f86359c;
                                if (i20 == i21) {
                                }
                                i15++;
                                i17 = i415;
                                arrayList2 = arrayList8;
                                collection = collection7;
                            }
                            arrayList3 = arrayList2;
                            collection2 = collection;
                            i19 = i17;
                            if (lC != null) {
                                qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                            }
                            i16 = i18;
                        }
                        i17 = i19 + 1;
                        arrayList2 = arrayList3;
                        cVar12 = cVar12;
                        collection = collection2;
                        i15 = 0;
                    }
                } else if (!arrayList2.isEmpty()) {
                    L l110 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
                    qVar.invoke(l10 != null ? l10.c(l110) : l110, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
                }
                cVar3 = cVar12;
                collection3 = collection;
                size5 = collection3.size();
                z10 = false;
                i22 = 0;
                while (i22 < size5) {
                    dVar = (C7015c.d) arrayList.get(i22);
                    if (dVar.f86357a instanceof L) {
                        c7036y2 = c7036y;
                        i22 = i22;
                        cVar7 = cVar3;
                    } else {
                        c7036y2 = c7036y;
                        i22 = i22;
                        cVar7 = cVar3;
                    }
                    i22++;
                    cVar3 = cVar7;
                    size5 = size5;
                    c7036y = c7036y2;
                }
                C7036y c7036y8 = c7036y;
                cVar4 = cVar3;
                if (z10) {
                    i30 = 0;
                    while (i30 < size8) {
                        C7015c.d dVar111 = (C7015c.d) arrayList.get(i30);
                        aVar2 = (C7015c.a) dVar111.f86357a;
                        if (aVar2 instanceof L) {
                            i31 = size8;
                        } else {
                            i31 = size8;
                        }
                        i30++;
                    }
                }
                mVar2 = c7036y8.f86423d;
                if (mVar2 != null) {
                    j12 = mVar2.f9885a;
                    jB3 = O1.p.b(j12);
                    if (r.a(jB3, 4294967296L)) {
                        fC = cVar4.H0(j12);
                    } else if (r.a(jB3, 8589934592L)) {
                        fC = O1.p.c(j12) * f11;
                    } else {
                        fC = f10;
                    }
                    f12 = fC;
                } else {
                    f12 = f10;
                }
                size6 = collection3.size();
                i23 = 0;
                while (i23 < size6) {
                    C7015c.d dVar112 = (C7015c.d) arrayList.get(i23);
                    obj2 = dVar112.f86357a;
                    if (obj2 instanceof C7021i) {
                        c7021i = (C7021i) obj2;
                    } else {
                        c7021i = null;
                    }
                    if (c7021i != null) {
                        f13 = f11;
                        fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                        float fA8 = I1.b.a(c7021i.f86372c, f13, cVar4);
                        float fA9 = I1.b.a(c7021i.f86373d, f13, cVar4);
                        if (Float.isNaN(fA)) {
                            cVar6 = cVar4;
                        } else {
                            cVar6 = cVar4;
                        }
                    } else {
                        cVar6 = cVar4;
                        f13 = f11;
                    }
                    i23++;
                    f11 = f13;
                    cVar4 = cVar6;
                }
                cVar5 = cVar4;
                size7 = list3.size();
                while (i24 < size7) {
                    C7015c.d<A> dVar113 = list3.get(i24);
                    A a14 = dVar113.f86357a;
                    int i416 = dVar113.f86358b;
                    int i417 = dVar113.f86359c;
                    while (i25 < r9) {
                        spannableString.removeSpan((R2.i) obj6);
                    }
                    float fC10 = O1.p.c(a14.f86232a);
                    jB = O1.p.b(a14.f86232a);
                    if (r.a(jB, 4294967296L)) {
                        j11 = 8589934592L;
                        i26 = 0;
                    } else {
                        j11 = 8589934592L;
                        if (r.a(jB, 8589934592L)) {
                            i26 = 1;
                        } else {
                            i26 = 2;
                        }
                    }
                    long j26 = a14.f86233b;
                    O1.c cVar111 = cVar5;
                    float fC11 = O1.p.c(j26);
                    jB2 = O1.p.b(j26);
                    if (r.a(jB2, 4294967296L)) {
                        i27 = 0;
                    } else if (r.a(jB2, j11)) {
                        i27 = 1;
                    } else {
                        i27 = 2;
                    }
                    i28 = a14.f86234c;
                    if (i28 == 1) {
                        i29 = 0;
                    } else if (i28 == 2) {
                        i29 = 1;
                    } else if (i28 == 3) {
                        i29 = 2;
                    } else if (i28 == 4) {
                        i29 = 3;
                    } else if (i28 == 5) {
                        i29 = 4;
                    } else if (i28 == 6) {
                        i29 = 5;
                    } else {
                        if (i28 == 7) {
                            throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                        }
                        i29 = 6;
                    }
                    C1.i iVar7 = new C1.i(fC10, i26, fC11, i27, cVar111, i29);
                    cVar5 = cVar111;
                    spannableString.setSpan(iVar7, i416, i417, 33);
                }
                this.f5982h = spannableString;
                this.f5983i = new q(spannableString, this.f5981g, this.l);
            }
            c7036y = c7036y4;
            if ((j13 & 1095216660480L) != j10) {
                jB4 = O1.p.b(j13);
                f11 = textSize;
                if (r.a(jB4, 4294967296L)) {
                    fC2 = cVar12.H0(j13);
                } else if (r.a(jB4, 8589934592L)) {
                    fC2 = O1.p.c(j13) * f11;
                } else {
                    fC2 = f10;
                }
                jB5 = O1.p.b(j14);
                if (r.a(jB5, 4294967296L)) {
                    fC3 = cVar12.H0(j14);
                } else if (r.a(jB5, 8589934592L)) {
                    fC3 = O1.p.c(j14) * f11;
                } else {
                    fC3 = f10;
                }
                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
            }
            arrayList2 = new ArrayList(arrayList.size());
            collection = (Collection) arrayList;
            size = collection.size();
            while (i12 < size) {
                dVar2 = (C7015c.d) arrayList.get(i12);
                obj3 = dVar2.f86357a;
                if (obj3 instanceof L) {
                    l12 = (L) obj3;
                    if (l12.f86286f == null) {
                        arrayList2.add(dVar2);
                    } else {
                        arrayList2.add(dVar2);
                    }
                }
            }
            l = x11.f86331a;
            fVar = l.f86286f;
            if (fVar != null) {
                l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
            } else {
                l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
            }
            final c cVar112 = cVar2;
            qVar = new p308oi.q() { // from class: I1.a
                @Override // p308oi.q
                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                    Typeface typeface2;
                    L l111 = (L) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    int iIntValue2 = ((Integer) obj9).intValue();
                    f fVar6 = l111.f86286f;
                    p pVar2 = l111.f86283c;
                    if (pVar2 == null) {
                        pVar2 = p.f2517d;
                    }
                    n nVar3 = l111.f86284d;
                    int i418 = nVar3 != null ? nVar3.f2513a : 0;
                    o oVar3 = l111.f86285e;
                    int i419 = oVar3 != null ? oVar3.f2514a : 65535;
                    d dVar114 = cVar112.f5974a;
                    D1.A a15 = dVar114.f5979e.a(fVar6, pVar2, i418, i419);
                    if (a15 instanceof D1.A.a) {
                        Object obj10 = ((D1.A.a) a15).f2492a;
                        l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj10;
                    } else {
                        H1.o oVar4 = new H1.o(a15, dVar114.f5984j);
                        dVar114.f5984j = oVar4;
                        Object obj11 = oVar4.f6009c;
                        l.e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj11;
                    }
                    spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                    return Unit.f62964a;
                }
            };
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i13 = size2 * 2;
                iArr = new int[i13];
                size3 = arrayList2.size();
                i14 = 0;
                while (i14 < size3) {
                    C7015c.d dVar114 = (C7015c.d) arrayList2.get(i14);
                    iArr[i14] = dVar114.f86358b;
                    iArr[i14 + size2] = dVar114.f86359c;
                    i14++;
                    l10 = l10;
                }
                l11 = l10;
                if (i13 > 1) {
                    Arrays.sort(iArr);
                }
                if (i13 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                i15 = 0;
                i16 = iArr[0];
                i17 = 0;
                while (i17 < i13) {
                    i18 = iArr[i17];
                    if (i18 == i16) {
                        arrayList3 = arrayList2;
                        collection2 = collection;
                        i19 = i17;
                    } else {
                        size4 = arrayList2.size();
                        lC = l11;
                        while (i15 < size4) {
                            ArrayList arrayList9 = arrayList2;
                            C7015c.d dVar115 = (C7015c.d) arrayList2.get(i15);
                            Collection collection8 = collection;
                            i20 = dVar115.f86358b;
                            int i418 = i17;
                            i21 = dVar115.f86359c;
                            if (i20 == i21) {
                            }
                            i15++;
                            i17 = i418;
                            arrayList2 = arrayList9;
                            collection = collection8;
                        }
                        arrayList3 = arrayList2;
                        collection2 = collection;
                        i19 = i17;
                        if (lC != null) {
                            qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                        }
                        i16 = i18;
                    }
                    i17 = i19 + 1;
                    arrayList2 = arrayList3;
                    cVar12 = cVar12;
                    collection = collection2;
                    i15 = 0;
                }
            } else if (!arrayList2.isEmpty()) {
                L l111 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
                qVar.invoke(l10 != null ? l10.c(l111) : l111, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
            }
            cVar3 = cVar12;
            collection3 = collection;
            size5 = collection3.size();
            z10 = false;
            i22 = 0;
            while (i22 < size5) {
                dVar = (C7015c.d) arrayList.get(i22);
                if (dVar.f86357a instanceof L) {
                    c7036y2 = c7036y;
                    i22 = i22;
                    cVar7 = cVar3;
                } else {
                    c7036y2 = c7036y;
                    i22 = i22;
                    cVar7 = cVar3;
                }
                i22++;
                cVar3 = cVar7;
                size5 = size5;
                c7036y = c7036y2;
            }
            C7036y c7036y9 = c7036y;
            cVar4 = cVar3;
            if (z10) {
                i30 = 0;
                while (i30 < size8) {
                    C7015c.d dVar116 = (C7015c.d) arrayList.get(i30);
                    aVar2 = (C7015c.a) dVar116.f86357a;
                    if (aVar2 instanceof L) {
                        i31 = size8;
                    } else {
                        i31 = size8;
                    }
                    i30++;
                }
            }
            mVar2 = c7036y9.f86423d;
            if (mVar2 != null) {
                j12 = mVar2.f9885a;
                jB3 = O1.p.b(j12);
                if (r.a(jB3, 4294967296L)) {
                    fC = cVar4.H0(j12);
                } else if (r.a(jB3, 8589934592L)) {
                    fC = O1.p.c(j12) * f11;
                } else {
                    fC = f10;
                }
                f12 = fC;
            } else {
                f12 = f10;
            }
            size6 = collection3.size();
            i23 = 0;
            while (i23 < size6) {
                C7015c.d dVar117 = (C7015c.d) arrayList.get(i23);
                obj2 = dVar117.f86357a;
                if (obj2 instanceof C7021i) {
                    c7021i = (C7021i) obj2;
                } else {
                    c7021i = null;
                }
                if (c7021i != null) {
                    f13 = f11;
                    fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                    float fA10 = I1.b.a(c7021i.f86372c, f13, cVar4);
                    float fA11 = I1.b.a(c7021i.f86373d, f13, cVar4);
                    if (Float.isNaN(fA)) {
                        cVar6 = cVar4;
                    } else {
                        cVar6 = cVar4;
                    }
                } else {
                    cVar6 = cVar4;
                    f13 = f11;
                }
                i23++;
                f11 = f13;
                cVar4 = cVar6;
            }
            cVar5 = cVar4;
            size7 = list3.size();
            while (i24 < size7) {
                C7015c.d<A> dVar118 = list3.get(i24);
                A a15 = dVar118.f86357a;
                int i419 = dVar118.f86358b;
                int i4110 = dVar118.f86359c;
                while (i25 < r9) {
                    spannableString.removeSpan((R2.i) obj6);
                }
                float fC12 = O1.p.c(a15.f86232a);
                jB = O1.p.b(a15.f86232a);
                if (r.a(jB, 4294967296L)) {
                    j11 = 8589934592L;
                    i26 = 0;
                } else {
                    j11 = 8589934592L;
                    if (r.a(jB, 8589934592L)) {
                        i26 = 1;
                    } else {
                        i26 = 2;
                    }
                }
                long j27 = a15.f86233b;
                O1.c cVar113 = cVar5;
                float fC13 = O1.p.c(j27);
                jB2 = O1.p.b(j27);
                if (r.a(jB2, 4294967296L)) {
                    i27 = 0;
                } else if (r.a(jB2, j11)) {
                    i27 = 1;
                } else {
                    i27 = 2;
                }
                i28 = a15.f86234c;
                if (i28 == 1) {
                    i29 = 0;
                } else if (i28 == 2) {
                    i29 = 1;
                } else if (i28 == 3) {
                    i29 = 2;
                } else if (i28 == 4) {
                    i29 = 3;
                } else if (i28 == 5) {
                    i29 = 4;
                } else if (i28 == 6) {
                    i29 = 5;
                } else {
                    if (i28 == 7) {
                        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                    }
                    i29 = 6;
                }
                C1.i iVar8 = new C1.i(fC12, i26, fC13, i27, cVar113, i29);
                cVar5 = cVar113;
                spannableString.setSpan(iVar8, i419, i4110, 33);
            }
            this.f5982h = spannableString;
            this.f5983i = new q(spannableString, this.f5981g, this.l);
        }
        c7036y = c7036y4;
        f11 = textSize;
        arrayList2 = new ArrayList(arrayList.size());
        collection = (Collection) arrayList;
        size = collection.size();
        while (i12 < size) {
            dVar2 = (C7015c.d) arrayList.get(i12);
            obj3 = dVar2.f86357a;
            if (obj3 instanceof L) {
                l12 = (L) obj3;
                if (l12.f86286f == null) {
                    arrayList2.add(dVar2);
                } else {
                    arrayList2.add(dVar2);
                }
            }
        }
        l = x11.f86331a;
        fVar = l.f86286f;
        if (fVar != null) {
            l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
        } else {
            l10 = new L(0L, 0L, l.f86283c, l.f86284d, l.f86285e, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65475);
        }
        final c cVar114 = cVar2;
        qVar = new p308oi.q() { // from class: I1.a
            @Override // p308oi.q
            public final Object invoke(Object obj7, Object obj8, Object obj9) {
                Typeface typeface2;
                L l112 = (L) obj7;
                int iIntValue = ((Integer) obj8).intValue();
                int iIntValue2 = ((Integer) obj9).intValue();
                f fVar6 = l112.f86286f;
                p pVar2 = l112.f86283c;
                if (pVar2 == null) {
                    pVar2 = p.f2517d;
                }
                n nVar3 = l112.f86284d;
                int i4111 = nVar3 != null ? nVar3.f2513a : 0;
                o oVar3 = l112.f86285e;
                int i4112 = oVar3 != null ? oVar3.f2514a : 65535;
                d dVar119 = cVar114.f5974a;
                D1.A a16 = dVar119.f5979e.a(fVar6, pVar2, i4111, i4112);
                if (a16 instanceof D1.A.a) {
                    Object obj10 = ((D1.A.a) a16).f2492a;
                    l.e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface2 = (Typeface) obj10;
                } else {
                    H1.o oVar4 = new H1.o(a16, dVar119.f5984j);
                    dVar119.f5984j = oVar4;
                    Object obj11 = oVar4.f6009c;
                    l.e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface2 = (Typeface) obj11;
                }
                spannableString.setSpan(new m(typeface2), iIntValue, iIntValue2, 33);
                return Unit.f62964a;
            }
        };
        if (arrayList2.size() <= 1) {
            size2 = arrayList2.size();
            i13 = size2 * 2;
            iArr = new int[i13];
            size3 = arrayList2.size();
            i14 = 0;
            while (i14 < size3) {
                C7015c.d dVar119 = (C7015c.d) arrayList2.get(i14);
                iArr[i14] = dVar119.f86358b;
                iArr[i14 + size2] = dVar119.f86359c;
                i14++;
                l10 = l10;
            }
            l11 = l10;
            if (i13 > 1) {
                Arrays.sort(iArr);
            }
            if (i13 != 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            i15 = 0;
            i16 = iArr[0];
            i17 = 0;
            while (i17 < i13) {
                i18 = iArr[i17];
                if (i18 == i16) {
                    arrayList3 = arrayList2;
                    collection2 = collection;
                    i19 = i17;
                } else {
                    size4 = arrayList2.size();
                    lC = l11;
                    while (i15 < size4) {
                        ArrayList arrayList10 = arrayList2;
                        C7015c.d dVar1110 = (C7015c.d) arrayList2.get(i15);
                        Collection collection9 = collection;
                        i20 = dVar1110.f86358b;
                        int i4111 = i17;
                        i21 = dVar1110.f86359c;
                        if (i20 == i21) {
                        }
                        i15++;
                        i17 = i4111;
                        arrayList2 = arrayList10;
                        collection = collection9;
                    }
                    arrayList3 = arrayList2;
                    collection2 = collection;
                    i19 = i17;
                    if (lC != null) {
                        qVar.invoke(lC, Integer.valueOf(i16), Integer.valueOf(i18));
                    }
                    i16 = i18;
                }
                i17 = i19 + 1;
                arrayList2 = arrayList3;
                cVar12 = cVar12;
                collection = collection2;
                i15 = 0;
            }
        } else if (!arrayList2.isEmpty()) {
            L l112 = (L) ((C7015c.d) arrayList2.get(0)).f86357a;
            qVar.invoke(l10 != null ? l10.c(l112) : l112, Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86358b), Integer.valueOf(((C7015c.d) arrayList2.get(0)).f86359c));
        }
        cVar3 = cVar12;
        collection3 = collection;
        size5 = collection3.size();
        z10 = false;
        i22 = 0;
        while (i22 < size5) {
            dVar = (C7015c.d) arrayList.get(i22);
            if (dVar.f86357a instanceof L) {
                c7036y2 = c7036y;
                i22 = i22;
                cVar7 = cVar3;
            } else {
                c7036y2 = c7036y;
                i22 = i22;
                cVar7 = cVar3;
            }
            i22++;
            cVar3 = cVar7;
            size5 = size5;
            c7036y = c7036y2;
        }
        C7036y c7036y10 = c7036y;
        cVar4 = cVar3;
        if (z10) {
            i30 = 0;
            while (i30 < size8) {
                C7015c.d dVar1111 = (C7015c.d) arrayList.get(i30);
                aVar2 = (C7015c.a) dVar1111.f86357a;
                if (aVar2 instanceof L) {
                    i31 = size8;
                } else {
                    i31 = size8;
                }
                i30++;
            }
        }
        mVar2 = c7036y10.f86423d;
        if (mVar2 != null) {
            j12 = mVar2.f9885a;
            jB3 = O1.p.b(j12);
            if (r.a(jB3, 4294967296L)) {
                fC = cVar4.H0(j12);
            } else if (r.a(jB3, 8589934592L)) {
                fC = O1.p.c(j12) * f11;
            } else {
                fC = f10;
            }
            f12 = fC;
        } else {
            f12 = f10;
        }
        size6 = collection3.size();
        i23 = 0;
        while (i23 < size6) {
            C7015c.d dVar1112 = (C7015c.d) arrayList.get(i23);
            obj2 = dVar1112.f86357a;
            if (obj2 instanceof C7021i) {
                c7021i = (C7021i) obj2;
            } else {
                c7021i = null;
            }
            if (c7021i != null) {
                f13 = f11;
                fA = I1.b.a(c7021i.f86371b, f13, cVar4);
                float fA12 = I1.b.a(c7021i.f86372c, f13, cVar4);
                float fA13 = I1.b.a(c7021i.f86373d, f13, cVar4);
                if (Float.isNaN(fA)) {
                    cVar6 = cVar4;
                } else {
                    cVar6 = cVar4;
                }
            } else {
                cVar6 = cVar4;
                f13 = f11;
            }
            i23++;
            f11 = f13;
            cVar4 = cVar6;
        }
        cVar5 = cVar4;
        size7 = list3.size();
        while (i24 < size7) {
            C7015c.d<A> dVar1113 = list3.get(i24);
            A a16 = dVar1113.f86357a;
            int i4112 = dVar1113.f86358b;
            int i4113 = dVar1113.f86359c;
            while (i25 < r9) {
                spannableString.removeSpan((R2.i) obj6);
            }
            float fC14 = O1.p.c(a16.f86232a);
            jB = O1.p.b(a16.f86232a);
            if (r.a(jB, 4294967296L)) {
                j11 = 8589934592L;
                i26 = 0;
            } else {
                j11 = 8589934592L;
                if (r.a(jB, 8589934592L)) {
                    i26 = 1;
                } else {
                    i26 = 2;
                }
            }
            long j28 = a16.f86233b;
            O1.c cVar115 = cVar5;
            float fC15 = O1.p.c(j28);
            jB2 = O1.p.b(j28);
            if (r.a(jB2, 4294967296L)) {
                i27 = 0;
            } else if (r.a(jB2, j11)) {
                i27 = 1;
            } else {
                i27 = 2;
            }
            i28 = a16.f86234c;
            if (i28 == 1) {
                i29 = 0;
            } else if (i28 == 2) {
                i29 = 1;
            } else if (i28 == 3) {
                i29 = 2;
            } else if (i28 == 4) {
                i29 = 3;
            } else if (i28 == 5) {
                i29 = 4;
            } else if (i28 == 6) {
                i29 = 5;
            } else {
                if (i28 == 7) {
                    throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                }
                i29 = 6;
            }
            C1.i iVar9 = new C1.i(fC14, i26, fC15, i27, cVar115, i29);
            cVar5 = cVar115;
            spannableString.setSpan(iVar9, i4112, i4113, 33);
        }
        this.f5982h = spannableString;
        this.f5983i = new q(spannableString, this.f5981g, this.l);
    }

    @Override // p507z1.InterfaceC7034w
    public final boolean a() {
        o oVar = this.f5984j;
        if (oVar != null ? oVar.a() : false) {
            return true;
        }
        if (!this.f5985k && e.a(this.f5976b)) {
            i iVar = k.f6002a;
            i iVar2 = k.f6002a;
            D1<Boolean> d1A = iVar2.f5998a;
            if (d1A == null) {
                if (androidx.emoji2.text.c.d()) {
                    d1A = iVar2.a();
                    iVar2.f5998a = d1A;
                } else {
                    d1A = l.f6003a;
                }
            }
            if (d1A.getValue().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p507z1.InterfaceC7034w
    public final float b() {
        return this.f5983i.c();
    }

    @Override // p507z1.InterfaceC7034w
    public final float c() {
        float f10;
        q qVar = this.f5983i;
        if (!Float.isNaN(qVar.f157e)) {
            return qVar.f157e;
        }
        TextPaint textPaint = qVar.f154b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = qVar.f153a;
        lineInstance.setText(new A1.l(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, new A1.p());
        int i10 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i10), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i10) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i10), Integer.valueOf(next)));
                }
            }
            i10 = next;
        }
        if (priorityQueue.isEmpty()) {
            f10 = 0.0f;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Pair pair2 = (Pair) it.next();
            float desiredWidth = Layout.getDesiredWidth(qVar.b(), ((Number) pair2.component1()).intValue(), ((Number) pair2.component2()).intValue(), textPaint);
            while (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(qVar.b(), ((Number) pair3.component1()).intValue(), ((Number) pair3.component2()).intValue(), textPaint));
            }
            f10 = desiredWidth;
        }
        qVar.f157e = f10;
        return f10;
    }
}
