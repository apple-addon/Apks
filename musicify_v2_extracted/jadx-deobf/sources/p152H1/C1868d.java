package p152H1;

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
import androidx.emoji2.text.C8975c;
import bi.C10077p;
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
import kotlin.jvm.internal.C19981l;
import p002A1.C0031l;
import p002A1.C0035p;
import p002A1.C0036q;
import p045C1.C0462a;
import p045C1.C0463b;
import p045C1.C0466e;
import p045C1.C0467f;
import p045C1.C0468g;
import p045C1.C0469h;
import p045C1.C0470i;
import p045C1.C0471j;
import p045C1.C0472k;
import p045C1.C0473l;
import p045C1.C0474m;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.InterfaceC0745A;
import p112F3.C1255m;
import p131G1.C1482b;
import p131G1.C1483c;
import p131G1.C1484d;
import p149Gj.C1709B;
import p152H1.C1868d;
import p152H1.C1879o;
import p172I1.C2172b;
import p193J1.C2440b;
import p193J1.C2441c;
import p193J1.C2442d;
import p214K1.C3069a;
import p214K1.C3074f;
import p214K1.C3077i;
import p214K1.C3080l;
import p214K1.C3081m;
import p214K1.C3082n;
import p214K1.InterfaceC3079k;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;
import p295O1.InterfaceC4289c;
import p359R2.AbstractC4949i;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C6997i0;
import p438V0.C7017y;
import p478X0.AbstractC7569f;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25516D1;
import p985z1.C25643A;
import p985z1.C25644B;
import p985z1.C25646D;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25672c;
import p985z1.C25674e;
import p985z1.C25678i;
import p985z1.C25682m;
import p985z1.C25694y;
import p985z1.InterfaceC25692w;

/* JADX INFO: renamed from: H1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1868d implements InterfaceC25692w {

    /* JADX INFO: renamed from: a */
    public final String f6021a;

    /* JADX INFO: renamed from: b */
    public final C25665X f6022b;

    /* JADX INFO: renamed from: c */
    public final List<C25672c.d<? extends C25672c.a>> f6023c;

    /* JADX INFO: renamed from: d */
    public final List<C25672c.d<C25643A>> f6024d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0751f.a f6025e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4289c f6026f;

    /* JADX INFO: renamed from: g */
    public final C1871g f6027g;

    /* JADX INFO: renamed from: h */
    public final CharSequence f6028h;

    /* JADX INFO: renamed from: i */
    public final C0036q f6029i;

    /* JADX INFO: renamed from: j */
    public C1879o f6030j;

    /* JADX INFO: renamed from: k */
    public final boolean f6031k;

    /* JADX INFO: renamed from: l */
    public final int f6032l;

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
    public C1868d(String str, C25665X c25665x, List<? extends C25672c.d<? extends C25672c.a>> list, List<C25672c.d<C25643A>> list2, AbstractC0751f.a aVar, InterfaceC4289c interfaceC4289c) {
        boolean zBooleanValue;
        Locale locale;
        int i10;
        Object obj;
        Typeface typeface;
        C1867c c1867c;
        ?? arrayList;
        final ?? spannableString;
        long j10;
        float f10;
        int i11;
        C3081m c3081m;
        C25694y c25694y;
        float f11;
        ArrayList arrayList2;
        Collection collection;
        int size;
        int i12;
        C25654L c25654l;
        AbstractC0751f abstractC0751f;
        C25654L c25654l2;
        InterfaceC21238q interfaceC21238q;
        int size2;
        int i13;
        int[] iArr;
        int size3;
        int i14;
        C25654L c25654l3;
        int i15;
        int i16;
        int i17;
        int i18;
        int size4;
        C25654L c25654lM31966c;
        ArrayList arrayList3;
        Collection collection2;
        int i19;
        int i20;
        int i21;
        InterfaceC4289c interfaceC4289c2;
        Collection collection3;
        int size5;
        boolean z10;
        int i22;
        InterfaceC4289c interfaceC4289c3;
        C3081m c3081m2;
        float f12;
        int size6;
        int i23;
        InterfaceC4289c interfaceC4289c4;
        int size7;
        int i24;
        int i25;
        long jM6499b;
        long j11;
        int i26;
        long jM6499b2;
        int i27;
        int i28;
        int i29;
        Object obj2;
        C25678i c25678i;
        InterfaceC4289c interfaceC4289c5;
        float f13;
        float fM3541a;
        long j12;
        long jM6499b3;
        float fM6500c;
        int size8;
        int i30;
        C25672c.a aVar2;
        int i31;
        int i32;
        int i33;
        C25672c.d dVar;
        C25694y c25694y2;
        InterfaceC4289c interfaceC4289c6;
        int i34;
        int i35;
        int i36;
        int i37;
        C25672c.d dVar2;
        Object obj3;
        C25654L c25654l4;
        long j13;
        boolean zM6498a;
        long j14;
        long jM6499b4;
        float fM6500c2;
        long jM6499b5;
        float fM6500c3;
        C25644B c25644b;
        C25644B c25644b2;
        this.f6021a = str;
        this.f6022b = c25665x;
        this.f6023c = list;
        this.f6024d = list2;
        this.f6025e = aVar;
        this.f6026f = interfaceC4289c;
        float density = interfaceC4289c.getDensity();
        C1871g c1871g = new C1871g(1);
        ((TextPaint) c1871g).density = density;
        c1871g.f6036b = C3077i.f9987b;
        c1871g.f6037c = 3;
        c1871g.f6038d = C6989e0.f23546d;
        this.f6027g = c1871g;
        if (C1869e.m3109a(c25665x)) {
            C1873i c1873i = C1875k.f6049a;
            C1873i c1873i2 = C1875k.f6049a;
            InterfaceC25516D1<Boolean> interfaceC25516D1M3117a = c1873i2.f6045a;
            if (interfaceC25516D1M3117a == null) {
                if (C8975c.m12122d()) {
                    interfaceC25516D1M3117a = c1873i2.m3117a();
                    c1873i2.f6045a = interfaceC25516D1M3117a;
                } else {
                    interfaceC25516D1M3117a = C1876l.f6050a;
                }
            }
            zBooleanValue = interfaceC25516D1M3117a.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f6031k = zBooleanValue;
        C25694y c25694y3 = c25665x.f88250b;
        int i38 = c25694y3.f88339b;
        C25654L c25654l5 = c25665x.f88249a;
        C1483c c1483c = c25654l5.f88208k;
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
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((c1483c == null || (locale = c1483c.f4558a.get(0).f4556a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i10 = 2;
            } else {
                i10 = 3;
            }
        }
        this.f6032l = i10;
        C1867c c1867c2 = new C1867c(this);
        C3082n c3082n = c25694y3.f88346i;
        c3082n = c3082n == null ? C3082n.f9999c : c3082n;
        c1871g.setFlags(c3082n.f10002b ? c1871g.getFlags() | 128 : c1871g.getFlags() & (-129));
        int i39 = c3082n.f10001a;
        if (i39 == 1) {
            c1871g.setFlags(c1871g.getFlags() | 64);
            c1871g.setHinting(0);
        } else if (i39 == 2) {
            c1871g.getFlags();
            c1871g.setHinting(1);
        } else if (i39 == 3) {
            c1871g.getFlags();
            c1871g.setHinting(0);
        } else {
            c1871g.getFlags();
        }
        int size9 = ((Collection) list).size();
        int i40 = 0;
        while (true) {
            if (i40 >= size9) {
                obj = null;
                break;
            }
            obj = list.get(i40);
            if (((C25672c.d) obj).f88275a instanceof C25654L) {
                break;
            } else {
                i40++;
            }
        }
        boolean z11 = obj != null;
        long jM6499b6 = C4302p.m6499b(c25654l5.f88199b);
        boolean zM6523a = C4304r.m6523a(jM6499b6, 4294967296L);
        long j15 = c25654l5.f88199b;
        if (zM6523a) {
            c1871g.setTextSize(interfaceC4289c.mo6315H0(j15));
        } else if (C4304r.m6523a(jM6499b6, 8589934592L)) {
            c1871g.setTextSize(C4302p.m6500c(j15) * c1871g.getTextSize());
        }
        C0761p c0761p = c25654l5.f88200c;
        C0759n c0759n = c25654l5.f88201d;
        AbstractC0751f abstractC0751f2 = c25654l5.f88203f;
        if (abstractC0751f2 != null || c0759n != null || c0761p != null) {
            c0761p = c0761p == null ? C0761p.f2516d : c0761p;
            int i41 = c0759n != null ? c0759n.f2512a : 0;
            C0760o c0760o = c25654l5.f88202e;
            int i42 = c0760o != null ? c0760o.f2513a : 65535;
            C1868d c1868d = c1867c2.f6020a;
            InterfaceC0745A interfaceC0745AMo1387a = c1868d.f6025e.mo1387a(abstractC0751f2, c0761p, i41, i42);
            if (interfaceC0745AMo1387a instanceof InterfaceC0745A.a) {
                Object obj4 = ((InterfaceC0745A.a) interfaceC0745AMo1387a).f2491a;
                C19981l.m26523e(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj4;
            } else {
                C1879o c1879o = new C1879o(interfaceC0745AMo1387a, c1868d.f6030j);
                c1868d.f6030j = c1879o;
                Object obj5 = c1879o.f6056c;
                C19981l.m26523e(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj5;
            }
            c1871g.setTypeface(typeface);
        }
        C1483c c1483c2 = c25654l5.f88208k;
        if (c1483c2 != null) {
            C1483c c1483c3 = C1483c.f4557c;
            if (!c1483c2.equals(C1484d.f4560a.m2543a())) {
                ArrayList arrayList4 = new ArrayList(C10077p.m14397A(c1483c2, 10));
                Iterator<C1482b> it = c1483c2.f4558a.iterator();
                while (it.hasNext()) {
                    arrayList4.add(it.next().f4556a);
                }
                Locale[] localeArr = (Locale[]) arrayList4.toArray(new Locale[0]);
                c1871g.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        String str2 = c25654l5.f88204g;
        if (str2 != null && !str2.equals("")) {
            c1871g.setFontFeatureSettings(str2);
        }
        C3080l c3080l = c25654l5.f88207j;
        if (c3080l != null && !c3080l.equals(C3080l.f9993c)) {
            c1871g.setTextScaleX(c1871g.getTextScaleX() * c3080l.f9994a);
            c1871g.setTextSkewX(c1871g.getTextSkewX() + c3080l.f9995b);
        }
        InterfaceC3079k interfaceC3079k = c25654l5.f88198a;
        c1871g.m3113d(interfaceC3079k.mo4889a());
        c1871g.m3112c(interfaceC3079k.mo4890d(), 9205357640488583168L, interfaceC3079k.getAlpha());
        c1871g.m3115f(c25654l5.f88211n);
        c1871g.m3116g(c25654l5.f88210m);
        c1871g.m3114e(c25654l5.f88213p);
        long j16 = c25654l5.f88205h;
        if (!C4304r.m6523a(C4302p.m6499b(j16), 4294967296L) || C4302p.m6500c(j16) == 0.0f) {
            c1867c = c1867c2;
            if (C4304r.m6523a(C4302p.m6499b(j16), 8589934592L)) {
                c1871g.setLetterSpacing(C4302p.m6500c(j16));
            }
        } else {
            float textScaleX = c1871g.getTextScaleX() * c1871g.getTextSize();
            float fMo6315H0 = interfaceC4289c.mo6315H0(j16);
            if (textScaleX != 0.0f) {
                c1871g.setLetterSpacing(fMo6315H0 / textScaleX);
            }
            c1867c = c1867c2;
        }
        boolean z12 = z11 && C4304r.m6523a(C4302p.m6499b(j16), 4294967296L) && C4302p.m6500c(j16) != 0.0f;
        long j17 = C7017y.f23612i;
        long j18 = c25654l5.f88209l;
        boolean z13 = (C7017y.m9470c(j18, j17) || C7017y.m9470c(j18, C7017y.f23611h)) ? false : true;
        C3069a c3069a = c25654l5.f88206i;
        boolean z14 = (c3069a == null || Float.compare(c3069a.f9968a, 0.0f) == 0) ? false : true;
        C25654L c25654l6 = (z12 || z13 || z14) ? new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, z12 ? j16 : C4302p.f14592c, z14 ? c3069a : null, (C3080l) null, (C1483c) null, z13 ? j18 : j17, (C3077i) null, (C6989e0) null, 63103) : null;
        if (c25654l6 != null) {
            int size10 = this.f6023c.size() + 1;
            arrayList = new ArrayList(size10);
            int i43 = 0;
            while (i43 < size10) {
                arrayList.add(i43 == 0 ? new C25672c.d<>(0, this.f6021a.length(), c25654l6) : this.f6023c.get(i43 - 1));
                i43++;
            }
        } else {
            arrayList = this.f6023c;
        }
        String str3 = this.f6021a;
        float textSize = this.f6027g.getTextSize();
        C25665X c25665x2 = this.f6022b;
        List<C25672c.d<C25643A>> list3 = this.f6024d;
        InterfaceC4289c interfaceC4289c7 = this.f6026f;
        boolean z15 = this.f6031k;
        C1866b.a aVar3 = C1866b.f6019a;
        if (z15 && C8975c.m12122d()) {
            C25646D c25646d = c25665x2.f88251c;
            C25682m c25682m = (c25646d == null || (c25644b2 = c25646d.f88155b) == null) ? null : new C25682m(c25644b2.f88152b);
            CharSequence charSequenceM12127g = C8975c.m12121a().m12127g(0, str3.length(), (c25682m != null && c25682m.f88299a == 2) ? 1 : 0, str3);
            C19981l.m26522d(charSequenceM12127g);
            spannableString = charSequenceM12127g;
        } else {
            spannableString = str3;
        }
        if (arrayList.isEmpty() && list3.isEmpty()) {
            j10 = 0;
            if (!C19981l.m26521c(c25665x2.f88250b.f88341d, C3081m.f9996c) || (c25665x2.f88250b.f88340c & 1095216660480L) != 0) {
            }
            this.f6028h = spannableString;
            this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
        }
        j10 = 0;
        spannableString = spannableString instanceof Spannable ? (Spannable) spannableString : new SpannableString(spannableString);
        if (C19981l.m26521c(c25665x2.f88249a.f88210m, C3077i.f9988c)) {
            C2172b.m3546f(spannableString, C1866b.f6019a, 0, str3.length());
        }
        C25646D c25646d2 = c25665x2.f88251c;
        boolean z16 = (c25646d2 == null || (c25644b = c25646d2.f88155b) == null) ? false : c25644b.f88151a;
        C25694y c25694y4 = c25665x2.f88250b;
        if (!z16 || c25694y4.f88343f != null) {
            f10 = 0.0f;
            C3074f c3074f = c25694y4.f88343f;
            c3074f = c3074f == null ? C3074f.f9976d : c3074f;
            float fM3542b = C2172b.m3542b(c25694y4.f88340c, textSize, interfaceC4289c7);
            if (!Float.isNaN(fM3542b)) {
                int length = (spannableString.length() == 0 || C1709B.m2885p0(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                int i44 = c3074f.f9978b;
                i11 = 0;
                spannableString.setSpan(new C0469h(fM3542b, length, (i44 & 1) > 0, (i44 & 16) > 0, c3074f.f9977a, c3074f.f9979c), 0, spannableString.length(), 33);
            }
            c3081m = c25694y4.f88341d;
            if (c3081m != null) {
                long jM6512k = C4303q.m6512k(i11);
                j13 = c3081m.f9997a;
                zM6498a = C4302p.m6498a(j13, jM6512k);
                j14 = c3081m.f9998b;
                if (zM6498a) {
                    c25694y = c25694y4;
                    if (!C4302p.m6498a(j14, C4303q.m6512k(i11))) {
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    collection = (Collection) arrayList;
                    size = collection.size();
                    for (i12 = 0; i12 < size; i12++) {
                        dVar2 = (C25672c.d) arrayList.get(i12);
                        obj3 = dVar2.f88275a;
                        if (obj3 instanceof C25654L) {
                            c25654l4 = (C25654L) obj3;
                            if (c25654l4.f88203f == null || c25654l4.f88201d != null || c25654l4.f88200c != null || ((C25654L) obj3).f88202e != null) {
                                arrayList2.add(dVar2);
                            }
                        }
                    }
                    c25654l = c25665x2.f88249a;
                    abstractC0751f = c25654l.f88203f;
                    if (abstractC0751f != null && c25654l.f88201d == null && c25654l.f88200c == null && c25654l.f88202e == null) {
                        c25654l2 = null;
                    } else {
                        c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
                    }
                    final C1867c c1867c3 = c1867c;
                    interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
                        @Override // p803oi.InterfaceC21238q
                        public final Object invoke(Object obj6, Object obj7, Object obj8) {
                            Typeface typeface2;
                            C25654L c25654l7 = (C25654L) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            int iIntValue2 = ((Integer) obj8).intValue();
                            AbstractC0751f abstractC0751f3 = c25654l7.f88203f;
                            C0761p c0761p2 = c25654l7.f88200c;
                            if (c0761p2 == null) {
                                c0761p2 = C0761p.f2516d;
                            }
                            C0759n c0759n2 = c25654l7.f88201d;
                            int i45 = c0759n2 != null ? c0759n2.f2512a : 0;
                            C0760o c0760o2 = c25654l7.f88202e;
                            int i46 = c0760o2 != null ? c0760o2.f2513a : 65535;
                            C1868d c1868d2 = c1867c3.f6020a;
                            InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i45, i46);
                            if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                                Object obj9 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                                C19981l.m26523e(obj9, "null cannot be cast to non-null type android.graphics.Typeface");
                                typeface2 = (Typeface) obj9;
                            } else {
                                C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                                c1868d2.f6030j = c1879o2;
                                Object obj10 = c1879o2.f6056c;
                                C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                                typeface2 = (Typeface) obj10;
                            }
                            spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                            return Unit.f64582a;
                        }
                    };
                    if (arrayList2.size() <= 1) {
                        size2 = arrayList2.size();
                        i13 = size2 * 2;
                        iArr = new int[i13];
                        size3 = arrayList2.size();
                        i14 = 0;
                        while (i14 < size3) {
                            C25672c.d dVar3 = (C25672c.d) arrayList2.get(i14);
                            iArr[i14] = dVar3.f88276b;
                            iArr[i14 + size2] = dVar3.f88277c;
                            i14++;
                            c25654l2 = c25654l2;
                        }
                        c25654l3 = c25654l2;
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
                                c25654lM31966c = c25654l3;
                                while (i15 < size4) {
                                    ArrayList arrayList5 = arrayList2;
                                    C25672c.d dVar4 = (C25672c.d) arrayList2.get(i15);
                                    Collection collection4 = collection;
                                    i20 = dVar4.f88276b;
                                    int i45 = i17;
                                    i21 = dVar4.f88277c;
                                    if (i20 == i21 && C25674e.m32028b(i16, i18, i20, i21)) {
                                        C25654L c25654l7 = (C25654L) dVar4.f88275a;
                                        c25654lM31966c = c25654lM31966c != null ? c25654lM31966c.m31966c(c25654l7) : c25654l7;
                                    }
                                    i15++;
                                    i17 = i45;
                                    arrayList2 = arrayList5;
                                    collection = collection4;
                                }
                                arrayList3 = arrayList2;
                                collection2 = collection;
                                i19 = i17;
                                if (c25654lM31966c != null) {
                                    interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                                }
                                i16 = i18;
                            }
                            i17 = i19 + 1;
                            arrayList2 = arrayList3;
                            interfaceC4289c7 = interfaceC4289c7;
                            collection = collection2;
                            i15 = 0;
                        }
                    } else if (!arrayList2.isEmpty()) {
                        C25654L c25654l8 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
                        interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l8) : c25654l8, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
                    }
                    interfaceC4289c2 = interfaceC4289c7;
                    collection3 = collection;
                    size5 = collection3.size();
                    z10 = false;
                    i22 = 0;
                    while (i22 < size5) {
                        dVar = (C25672c.d) arrayList.get(i22);
                        if ((dVar.f88275a instanceof C25654L) || (i34 = dVar.f88276b) < 0 || i34 >= spannableString.length() || (i35 = dVar.f88277c) <= i34 || i35 > spannableString.length()) {
                            c25694y2 = c25694y;
                            i22 = i22;
                            interfaceC4289c6 = interfaceC4289c2;
                        } else {
                            C25654L c25654l9 = (C25654L) dVar.f88275a;
                            C3069a c3069a2 = c25654l9.f88206i;
                            if (c3069a2 != null) {
                                spannableString.setSpan(new C0462a(c3069a2.f9968a), i34, i35, 33);
                            }
                            InterfaceC3079k interfaceC3079k2 = c25654l9.f88198a;
                            C2172b.m3543c(spannableString, interfaceC3079k2.mo4889a(), i34, i35);
                            AbstractC7014v abstractC7014vMo4890d = interfaceC3079k2.mo4890d();
                            float alpha = interfaceC3079k2.getAlpha();
                            if (abstractC7014vMo4890d != null) {
                                if (abstractC7014vMo4890d instanceof C6997i0) {
                                    C2172b.m3543c(spannableString, ((C6997i0) abstractC7014vMo4890d).f23578a, i34, i35);
                                } else {
                                    spannableString.setSpan(new C2442d((AbstractC6987d0) abstractC7014vMo4890d, alpha), i34, i35, 33);
                                }
                            }
                            C3077i c3077i = c25654l9.f88210m;
                            if (c3077i != null) {
                                int i46 = c3077i.f9990a;
                                spannableString.setSpan(new C0473l((i46 | 1) == i46, (i46 | 2) == i46), i34, i35, 33);
                            }
                            C2172b.m3544d(spannableString, c25654l9.f88199b, interfaceC4289c2, i34, i35);
                            interfaceC4289c6 = interfaceC4289c2;
                            String str4 = c25654l9.f88204g;
                            if (str4 != null) {
                                i36 = 33;
                                spannableString.setSpan(new C0463b(str4), i34, i35, 33);
                            } else {
                                i36 = 33;
                            }
                            C3080l c3080l2 = c25654l9.f88207j;
                            if (c3080l2 != null) {
                                spannableString.setSpan(new ScaleXSpan(c3080l2.f9994a), i34, i35, i36);
                                spannableString.setSpan(new C0472k(c3080l2.f9995b), i34, i35, i36);
                            }
                            C2172b.m3545e(spannableString, c25654l9.f88208k, i34, i35);
                            long j19 = c25654l9.f88209l;
                            if (j19 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(C1255m.m2187L(j19)), i34, i35, 33);
                            }
                            C6989e0 c6989e0 = c25654l9.f88211n;
                            if (c6989e0 != null) {
                                int iM2187L = C1255m.m2187L(c6989e0.f23547a);
                                c25694y2 = c25694y;
                                long j20 = c6989e0.f23548b;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j20 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j20 & 4294967295L));
                                float f14 = c6989e0.f23549c;
                                C0471j c0471j = new C0471j(iM2187L, fIntBitsToFloat, fIntBitsToFloat2, f14 == f10 ? Float.MIN_VALUE : f14);
                                i37 = 33;
                                spannableString.setSpan(c0471j, i34, i35, 33);
                            } else {
                                c25694y2 = c25694y;
                                i37 = 33;
                            }
                            AbstractC7569f abstractC7569f = c25654l9.f88213p;
                            if (abstractC7569f != null) {
                                spannableString.setSpan(new C2441c(abstractC7569f), i34, i35, i37);
                            }
                            long j21 = c25654l9.f88205h;
                            if (C4304r.m6523a(C4302p.m6499b(j21), 4294967296L) || C4304r.m6523a(C4302p.m6499b(j21), 8589934592L)) {
                                z10 = true;
                            }
                        }
                        i22++;
                        interfaceC4289c2 = interfaceC4289c6;
                        size5 = size5;
                        c25694y = c25694y2;
                    }
                    C25694y c25694y5 = c25694y;
                    interfaceC4289c3 = interfaceC4289c2;
                    if (z10) {
                        i30 = 0;
                        for (size8 = collection3.size(); i30 < size8; size8 = i31) {
                            C25672c.d dVar5 = (C25672c.d) arrayList.get(i30);
                            aVar2 = (C25672c.a) dVar5.f88275a;
                            if ((aVar2 instanceof C25654L) || (i32 = dVar5.f88276b) < 0 || i32 >= spannableString.length() || (i33 = dVar5.f88277c) <= i32 || i33 > spannableString.length()) {
                                i31 = size8;
                            } else {
                                long j22 = ((C25654L) aVar2).f88205h;
                                long jM6499b7 = C4302p.m6499b(j22);
                                i31 = size8;
                                Object c0467f = C4304r.m6523a(jM6499b7, 4294967296L) ? new C0467f(interfaceC4289c3.mo6315H0(j22)) : C4304r.m6523a(jM6499b7, 8589934592L) ? new C0466e(C4302p.m6500c(j22)) : null;
                                if (c0467f != null) {
                                    spannableString.setSpan(c0467f, i32, i33, 33);
                                }
                            }
                            i30++;
                        }
                    }
                    c3081m2 = c25694y5.f88341d;
                    if (c3081m2 != null) {
                        j12 = c3081m2.f9997a;
                        jM6499b3 = C4302p.m6499b(j12);
                        if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                            fM6500c = interfaceC4289c3.mo6315H0(j12);
                        } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                            fM6500c = C4302p.m6500c(j12) * f11;
                        } else {
                            fM6500c = f10;
                        }
                        f12 = fM6500c;
                    } else {
                        f12 = f10;
                    }
                    size6 = collection3.size();
                    i23 = 0;
                    while (i23 < size6) {
                        C25672c.d dVar6 = (C25672c.d) arrayList.get(i23);
                        obj2 = dVar6.f88275a;
                        if (obj2 instanceof C25678i) {
                            c25678i = (C25678i) obj2;
                        } else {
                            c25678i = null;
                        }
                        if (c25678i != null) {
                            f13 = f11;
                            fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                            float fM3541a2 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                            float fM3541a3 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                            if (!Float.isNaN(fM3541a) || Float.isNaN(fM3541a2) || Float.isNaN(fM3541a3)) {
                                interfaceC4289c5 = interfaceC4289c3;
                            } else {
                                InterfaceC4289c interfaceC4289c8 = interfaceC4289c3;
                                C2440b c2440b = new C2440b(c25678i.f88288a, fM3541a, fM3541a2, fM3541a3, c25678i.f88292e, c25678i.f88293f, interfaceC4289c8, f12);
                                interfaceC4289c5 = interfaceC4289c8;
                                C2172b.m3546f(spannableString, c2440b, dVar6.f88276b, dVar6.f88277c);
                            }
                        } else {
                            interfaceC4289c5 = interfaceC4289c3;
                            f13 = f11;
                        }
                        i23++;
                        f11 = f13;
                        interfaceC4289c3 = interfaceC4289c5;
                    }
                    interfaceC4289c4 = interfaceC4289c3;
                    size7 = list3.size();
                    for (i24 = 0; i24 < size7; i24++) {
                        C25672c.d<C25643A> dVar7 = list3.get(i24);
                        C25643A c25643a = dVar7.f88275a;
                        int i47 = dVar7.f88276b;
                        int i48 = dVar7.f88277c;
                        for (Object obj6 : spannableString.getSpans(i47, i48, AbstractC4949i.class)) {
                            spannableString.removeSpan((AbstractC4949i) obj6);
                        }
                        float fM6500c4 = C4302p.m6500c(c25643a.f88147a);
                        jM6499b = C4302p.m6499b(c25643a.f88147a);
                        if (C4304r.m6523a(jM6499b, 4294967296L)) {
                            j11 = 8589934592L;
                            i26 = 0;
                        } else {
                            j11 = 8589934592L;
                            if (C4304r.m6523a(jM6499b, 8589934592L)) {
                                i26 = 1;
                            } else {
                                i26 = 2;
                            }
                        }
                        long j23 = c25643a.f88148b;
                        InterfaceC4289c interfaceC4289c9 = interfaceC4289c4;
                        float fM6500c5 = C4302p.m6500c(j23);
                        jM6499b2 = C4302p.m6499b(j23);
                        if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                            i27 = 0;
                        } else if (C4304r.m6523a(jM6499b2, j11)) {
                            i27 = 1;
                        } else {
                            i27 = 2;
                        }
                        i28 = c25643a.f88149c;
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
                        C0470i c0470i = new C0470i(fM6500c4, i26, fM6500c5, i27, interfaceC4289c9, i29);
                        interfaceC4289c4 = interfaceC4289c9;
                        spannableString.setSpan(c0470i, i47, i48, 33);
                    }
                    this.f6028h = spannableString;
                    this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
                }
                c25694y = c25694y4;
                if ((j13 & 1095216660480L) != j10 && (j14 & 1095216660480L) != j10) {
                    jM6499b4 = C4302p.m6499b(j13);
                    f11 = textSize;
                    if (C4304r.m6523a(jM6499b4, 4294967296L)) {
                        fM6500c2 = interfaceC4289c7.mo6315H0(j13);
                    } else if (C4304r.m6523a(jM6499b4, 8589934592L)) {
                        fM6500c2 = C4302p.m6500c(j13) * f11;
                    } else {
                        fM6500c2 = f10;
                    }
                    jM6499b5 = C4302p.m6499b(j14);
                    if (C4304r.m6523a(jM6499b5, 4294967296L)) {
                        fM6500c3 = interfaceC4289c7.mo6315H0(j14);
                    } else if (C4304r.m6523a(jM6499b5, 8589934592L)) {
                        fM6500c3 = C4302p.m6500c(j14) * f11;
                    } else {
                        fM6500c3 = f10;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM6500c2), (int) Math.ceil(fM6500c3)), 0, spannableString.length(), 33);
                }
                arrayList2 = new ArrayList(arrayList.size());
                collection = (Collection) arrayList;
                size = collection.size();
                while (i12 < size) {
                    dVar2 = (C25672c.d) arrayList.get(i12);
                    obj3 = dVar2.f88275a;
                    if (obj3 instanceof C25654L) {
                        c25654l4 = (C25654L) obj3;
                        if (c25654l4.f88203f == null) {
                            arrayList2.add(dVar2);
                        } else {
                            arrayList2.add(dVar2);
                        }
                    }
                }
                c25654l = c25665x2.f88249a;
                abstractC0751f = c25654l.f88203f;
                if (abstractC0751f != null) {
                    c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
                } else {
                    c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
                }
                final C1867c c1867c4 = c1867c;
                interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        Typeface typeface2;
                        C25654L c25654l10 = (C25654L) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        int iIntValue2 = ((Integer) obj9).intValue();
                        AbstractC0751f abstractC0751f3 = c25654l10.f88203f;
                        C0761p c0761p2 = c25654l10.f88200c;
                        if (c0761p2 == null) {
                            c0761p2 = C0761p.f2516d;
                        }
                        C0759n c0759n2 = c25654l10.f88201d;
                        int i49 = c0759n2 != null ? c0759n2.f2512a : 0;
                        C0760o c0760o2 = c25654l10.f88202e;
                        int i410 = c0760o2 != null ? c0760o2.f2513a : 65535;
                        C1868d c1868d2 = c1867c4.f6020a;
                        InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i49, i410);
                        if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                            Object obj10 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                            C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj10;
                        } else {
                            C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                            c1868d2.f6030j = c1879o2;
                            Object obj11 = c1879o2.f6056c;
                            C19981l.m26523e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj11;
                        }
                        spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                        return Unit.f64582a;
                    }
                };
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i13 = size2 * 2;
                    iArr = new int[i13];
                    size3 = arrayList2.size();
                    i14 = 0;
                    while (i14 < size3) {
                        C25672c.d dVar8 = (C25672c.d) arrayList2.get(i14);
                        iArr[i14] = dVar8.f88276b;
                        iArr[i14 + size2] = dVar8.f88277c;
                        i14++;
                        c25654l2 = c25654l2;
                    }
                    c25654l3 = c25654l2;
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
                            c25654lM31966c = c25654l3;
                            while (i15 < size4) {
                                ArrayList arrayList6 = arrayList2;
                                C25672c.d dVar9 = (C25672c.d) arrayList2.get(i15);
                                Collection collection5 = collection;
                                i20 = dVar9.f88276b;
                                int i49 = i17;
                                i21 = dVar9.f88277c;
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
                            if (c25654lM31966c != null) {
                                interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                            }
                            i16 = i18;
                        }
                        i17 = i19 + 1;
                        arrayList2 = arrayList3;
                        interfaceC4289c7 = interfaceC4289c7;
                        collection = collection2;
                        i15 = 0;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C25654L c25654l10 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
                    interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l10) : c25654l10, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
                }
                interfaceC4289c2 = interfaceC4289c7;
                collection3 = collection;
                size5 = collection3.size();
                z10 = false;
                i22 = 0;
                while (i22 < size5) {
                    dVar = (C25672c.d) arrayList.get(i22);
                    if (dVar.f88275a instanceof C25654L) {
                        c25694y2 = c25694y;
                        i22 = i22;
                        interfaceC4289c6 = interfaceC4289c2;
                    } else {
                        c25694y2 = c25694y;
                        i22 = i22;
                        interfaceC4289c6 = interfaceC4289c2;
                    }
                    i22++;
                    interfaceC4289c2 = interfaceC4289c6;
                    size5 = size5;
                    c25694y = c25694y2;
                }
                C25694y c25694y6 = c25694y;
                interfaceC4289c3 = interfaceC4289c2;
                if (z10) {
                    i30 = 0;
                    while (i30 < size8) {
                        C25672c.d dVar10 = (C25672c.d) arrayList.get(i30);
                        aVar2 = (C25672c.a) dVar10.f88275a;
                        if (aVar2 instanceof C25654L) {
                            i31 = size8;
                        } else {
                            i31 = size8;
                        }
                        i30++;
                    }
                }
                c3081m2 = c25694y6.f88341d;
                if (c3081m2 != null) {
                    j12 = c3081m2.f9997a;
                    jM6499b3 = C4302p.m6499b(j12);
                    if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                        fM6500c = interfaceC4289c3.mo6315H0(j12);
                    } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                        fM6500c = C4302p.m6500c(j12) * f11;
                    } else {
                        fM6500c = f10;
                    }
                    f12 = fM6500c;
                } else {
                    f12 = f10;
                }
                size6 = collection3.size();
                i23 = 0;
                while (i23 < size6) {
                    C25672c.d dVar11 = (C25672c.d) arrayList.get(i23);
                    obj2 = dVar11.f88275a;
                    if (obj2 instanceof C25678i) {
                        c25678i = (C25678i) obj2;
                    } else {
                        c25678i = null;
                    }
                    if (c25678i != null) {
                        f13 = f11;
                        fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                        float fM3541a4 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                        float fM3541a5 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                        if (Float.isNaN(fM3541a)) {
                            interfaceC4289c5 = interfaceC4289c3;
                        } else {
                            interfaceC4289c5 = interfaceC4289c3;
                        }
                    } else {
                        interfaceC4289c5 = interfaceC4289c3;
                        f13 = f11;
                    }
                    i23++;
                    f11 = f13;
                    interfaceC4289c3 = interfaceC4289c5;
                }
                interfaceC4289c4 = interfaceC4289c3;
                size7 = list3.size();
                while (i24 < size7) {
                    C25672c.d<C25643A> dVar12 = list3.get(i24);
                    C25643A c25643a2 = dVar12.f88275a;
                    int i410 = dVar12.f88276b;
                    int i411 = dVar12.f88277c;
                    while (i25 < r9) {
                        spannableString.removeSpan((AbstractC4949i) obj6);
                    }
                    float fM6500c6 = C4302p.m6500c(c25643a2.f88147a);
                    jM6499b = C4302p.m6499b(c25643a2.f88147a);
                    if (C4304r.m6523a(jM6499b, 4294967296L)) {
                        j11 = 8589934592L;
                        i26 = 0;
                    } else {
                        j11 = 8589934592L;
                        if (C4304r.m6523a(jM6499b, 8589934592L)) {
                            i26 = 1;
                        } else {
                            i26 = 2;
                        }
                    }
                    long j24 = c25643a2.f88148b;
                    InterfaceC4289c interfaceC4289c10 = interfaceC4289c4;
                    float fM6500c7 = C4302p.m6500c(j24);
                    jM6499b2 = C4302p.m6499b(j24);
                    if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                        i27 = 0;
                    } else if (C4304r.m6523a(jM6499b2, j11)) {
                        i27 = 1;
                    } else {
                        i27 = 2;
                    }
                    i28 = c25643a2.f88149c;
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
                    C0470i c0470i2 = new C0470i(fM6500c6, i26, fM6500c7, i27, interfaceC4289c10, i29);
                    interfaceC4289c4 = interfaceC4289c10;
                    spannableString.setSpan(c0470i2, i410, i411, 33);
                }
                this.f6028h = spannableString;
                this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
            }
            c25694y = c25694y4;
            f11 = textSize;
            arrayList2 = new ArrayList(arrayList.size());
            collection = (Collection) arrayList;
            size = collection.size();
            while (i12 < size) {
                dVar2 = (C25672c.d) arrayList.get(i12);
                obj3 = dVar2.f88275a;
                if (obj3 instanceof C25654L) {
                    c25654l4 = (C25654L) obj3;
                    if (c25654l4.f88203f == null) {
                        arrayList2.add(dVar2);
                    } else {
                        arrayList2.add(dVar2);
                    }
                }
            }
            c25654l = c25665x2.f88249a;
            abstractC0751f = c25654l.f88203f;
            if (abstractC0751f != null) {
                c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
            } else {
                c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
            }
            final C1867c c1867c5 = c1867c;
            interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                    Typeface typeface2;
                    C25654L c25654l11 = (C25654L) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    int iIntValue2 = ((Integer) obj9).intValue();
                    AbstractC0751f abstractC0751f3 = c25654l11.f88203f;
                    C0761p c0761p2 = c25654l11.f88200c;
                    if (c0761p2 == null) {
                        c0761p2 = C0761p.f2516d;
                    }
                    C0759n c0759n2 = c25654l11.f88201d;
                    int i412 = c0759n2 != null ? c0759n2.f2512a : 0;
                    C0760o c0760o2 = c25654l11.f88202e;
                    int i413 = c0760o2 != null ? c0760o2.f2513a : 65535;
                    C1868d c1868d2 = c1867c5.f6020a;
                    InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i412, i413);
                    if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                        Object obj10 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                        C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj10;
                    } else {
                        C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                        c1868d2.f6030j = c1879o2;
                        Object obj11 = c1879o2.f6056c;
                        C19981l.m26523e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj11;
                    }
                    spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                    return Unit.f64582a;
                }
            };
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i13 = size2 * 2;
                iArr = new int[i13];
                size3 = arrayList2.size();
                i14 = 0;
                while (i14 < size3) {
                    C25672c.d dVar13 = (C25672c.d) arrayList2.get(i14);
                    iArr[i14] = dVar13.f88276b;
                    iArr[i14 + size2] = dVar13.f88277c;
                    i14++;
                    c25654l2 = c25654l2;
                }
                c25654l3 = c25654l2;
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
                        c25654lM31966c = c25654l3;
                        while (i15 < size4) {
                            ArrayList arrayList7 = arrayList2;
                            C25672c.d dVar14 = (C25672c.d) arrayList2.get(i15);
                            Collection collection6 = collection;
                            i20 = dVar14.f88276b;
                            int i412 = i17;
                            i21 = dVar14.f88277c;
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
                        if (c25654lM31966c != null) {
                            interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                        }
                        i16 = i18;
                    }
                    i17 = i19 + 1;
                    arrayList2 = arrayList3;
                    interfaceC4289c7 = interfaceC4289c7;
                    collection = collection2;
                    i15 = 0;
                }
            } else if (!arrayList2.isEmpty()) {
                C25654L c25654l11 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
                interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l11) : c25654l11, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
            }
            interfaceC4289c2 = interfaceC4289c7;
            collection3 = collection;
            size5 = collection3.size();
            z10 = false;
            i22 = 0;
            while (i22 < size5) {
                dVar = (C25672c.d) arrayList.get(i22);
                if (dVar.f88275a instanceof C25654L) {
                    c25694y2 = c25694y;
                    i22 = i22;
                    interfaceC4289c6 = interfaceC4289c2;
                } else {
                    c25694y2 = c25694y;
                    i22 = i22;
                    interfaceC4289c6 = interfaceC4289c2;
                }
                i22++;
                interfaceC4289c2 = interfaceC4289c6;
                size5 = size5;
                c25694y = c25694y2;
            }
            C25694y c25694y7 = c25694y;
            interfaceC4289c3 = interfaceC4289c2;
            if (z10) {
                i30 = 0;
                while (i30 < size8) {
                    C25672c.d dVar15 = (C25672c.d) arrayList.get(i30);
                    aVar2 = (C25672c.a) dVar15.f88275a;
                    if (aVar2 instanceof C25654L) {
                        i31 = size8;
                    } else {
                        i31 = size8;
                    }
                    i30++;
                }
            }
            c3081m2 = c25694y7.f88341d;
            if (c3081m2 != null) {
                j12 = c3081m2.f9997a;
                jM6499b3 = C4302p.m6499b(j12);
                if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                    fM6500c = interfaceC4289c3.mo6315H0(j12);
                } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                    fM6500c = C4302p.m6500c(j12) * f11;
                } else {
                    fM6500c = f10;
                }
                f12 = fM6500c;
            } else {
                f12 = f10;
            }
            size6 = collection3.size();
            i23 = 0;
            while (i23 < size6) {
                C25672c.d dVar16 = (C25672c.d) arrayList.get(i23);
                obj2 = dVar16.f88275a;
                if (obj2 instanceof C25678i) {
                    c25678i = (C25678i) obj2;
                } else {
                    c25678i = null;
                }
                if (c25678i != null) {
                    f13 = f11;
                    fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                    float fM3541a6 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                    float fM3541a7 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                    if (Float.isNaN(fM3541a)) {
                        interfaceC4289c5 = interfaceC4289c3;
                    } else {
                        interfaceC4289c5 = interfaceC4289c3;
                    }
                } else {
                    interfaceC4289c5 = interfaceC4289c3;
                    f13 = f11;
                }
                i23++;
                f11 = f13;
                interfaceC4289c3 = interfaceC4289c5;
            }
            interfaceC4289c4 = interfaceC4289c3;
            size7 = list3.size();
            while (i24 < size7) {
                C25672c.d<C25643A> dVar17 = list3.get(i24);
                C25643A c25643a3 = dVar17.f88275a;
                int i413 = dVar17.f88276b;
                int i414 = dVar17.f88277c;
                while (i25 < r9) {
                    spannableString.removeSpan((AbstractC4949i) obj6);
                }
                float fM6500c8 = C4302p.m6500c(c25643a3.f88147a);
                jM6499b = C4302p.m6499b(c25643a3.f88147a);
                if (C4304r.m6523a(jM6499b, 4294967296L)) {
                    j11 = 8589934592L;
                    i26 = 0;
                } else {
                    j11 = 8589934592L;
                    if (C4304r.m6523a(jM6499b, 8589934592L)) {
                        i26 = 1;
                    } else {
                        i26 = 2;
                    }
                }
                long j25 = c25643a3.f88148b;
                InterfaceC4289c interfaceC4289c11 = interfaceC4289c4;
                float fM6500c9 = C4302p.m6500c(j25);
                jM6499b2 = C4302p.m6499b(j25);
                if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                    i27 = 0;
                } else if (C4304r.m6523a(jM6499b2, j11)) {
                    i27 = 1;
                } else {
                    i27 = 2;
                }
                i28 = c25643a3.f88149c;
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
                C0470i c0470i3 = new C0470i(fM6500c8, i26, fM6500c9, i27, interfaceC4289c11, i29);
                interfaceC4289c4 = interfaceC4289c11;
                spannableString.setSpan(c0470i3, i413, i414, 33);
            }
            this.f6028h = spannableString;
            this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
        }
        f10 = 0.0f;
        float fM3542b2 = C2172b.m3542b(c25694y4.f88340c, textSize, interfaceC4289c7);
        if (!Float.isNaN(fM3542b2)) {
            spannableString.setSpan(new C0468g(fM3542b2), 0, spannableString.length(), 33);
        }
        i11 = 0;
        c3081m = c25694y4.f88341d;
        if (c3081m != null) {
            long jM6512k2 = C4303q.m6512k(i11);
            j13 = c3081m.f9997a;
            zM6498a = C4302p.m6498a(j13, jM6512k2);
            j14 = c3081m.f9998b;
            if (zM6498a) {
                c25694y = c25694y4;
                if (!C4302p.m6498a(j14, C4303q.m6512k(i11))) {
                }
                arrayList2 = new ArrayList(arrayList.size());
                collection = (Collection) arrayList;
                size = collection.size();
                while (i12 < size) {
                    dVar2 = (C25672c.d) arrayList.get(i12);
                    obj3 = dVar2.f88275a;
                    if (obj3 instanceof C25654L) {
                        c25654l4 = (C25654L) obj3;
                        if (c25654l4.f88203f == null) {
                            arrayList2.add(dVar2);
                        } else {
                            arrayList2.add(dVar2);
                        }
                    }
                }
                c25654l = c25665x2.f88249a;
                abstractC0751f = c25654l.f88203f;
                if (abstractC0751f != null) {
                    c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
                } else {
                    c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
                }
                final C1867c c1867c6 = c1867c;
                interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        Typeface typeface2;
                        C25654L c25654l12 = (C25654L) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        int iIntValue2 = ((Integer) obj9).intValue();
                        AbstractC0751f abstractC0751f3 = c25654l12.f88203f;
                        C0761p c0761p2 = c25654l12.f88200c;
                        if (c0761p2 == null) {
                            c0761p2 = C0761p.f2516d;
                        }
                        C0759n c0759n2 = c25654l12.f88201d;
                        int i415 = c0759n2 != null ? c0759n2.f2512a : 0;
                        C0760o c0760o2 = c25654l12.f88202e;
                        int i416 = c0760o2 != null ? c0760o2.f2513a : 65535;
                        C1868d c1868d2 = c1867c6.f6020a;
                        InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i415, i416);
                        if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                            Object obj10 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                            C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj10;
                        } else {
                            C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                            c1868d2.f6030j = c1879o2;
                            Object obj11 = c1879o2.f6056c;
                            C19981l.m26523e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                            typeface2 = (Typeface) obj11;
                        }
                        spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                        return Unit.f64582a;
                    }
                };
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i13 = size2 * 2;
                    iArr = new int[i13];
                    size3 = arrayList2.size();
                    i14 = 0;
                    while (i14 < size3) {
                        C25672c.d dVar18 = (C25672c.d) arrayList2.get(i14);
                        iArr[i14] = dVar18.f88276b;
                        iArr[i14 + size2] = dVar18.f88277c;
                        i14++;
                        c25654l2 = c25654l2;
                    }
                    c25654l3 = c25654l2;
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
                            c25654lM31966c = c25654l3;
                            while (i15 < size4) {
                                ArrayList arrayList8 = arrayList2;
                                C25672c.d dVar19 = (C25672c.d) arrayList2.get(i15);
                                Collection collection7 = collection;
                                i20 = dVar19.f88276b;
                                int i415 = i17;
                                i21 = dVar19.f88277c;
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
                            if (c25654lM31966c != null) {
                                interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                            }
                            i16 = i18;
                        }
                        i17 = i19 + 1;
                        arrayList2 = arrayList3;
                        interfaceC4289c7 = interfaceC4289c7;
                        collection = collection2;
                        i15 = 0;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C25654L c25654l12 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
                    interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l12) : c25654l12, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
                }
                interfaceC4289c2 = interfaceC4289c7;
                collection3 = collection;
                size5 = collection3.size();
                z10 = false;
                i22 = 0;
                while (i22 < size5) {
                    dVar = (C25672c.d) arrayList.get(i22);
                    if (dVar.f88275a instanceof C25654L) {
                        c25694y2 = c25694y;
                        i22 = i22;
                        interfaceC4289c6 = interfaceC4289c2;
                    } else {
                        c25694y2 = c25694y;
                        i22 = i22;
                        interfaceC4289c6 = interfaceC4289c2;
                    }
                    i22++;
                    interfaceC4289c2 = interfaceC4289c6;
                    size5 = size5;
                    c25694y = c25694y2;
                }
                C25694y c25694y8 = c25694y;
                interfaceC4289c3 = interfaceC4289c2;
                if (z10) {
                    i30 = 0;
                    while (i30 < size8) {
                        C25672c.d dVar110 = (C25672c.d) arrayList.get(i30);
                        aVar2 = (C25672c.a) dVar110.f88275a;
                        if (aVar2 instanceof C25654L) {
                            i31 = size8;
                        } else {
                            i31 = size8;
                        }
                        i30++;
                    }
                }
                c3081m2 = c25694y8.f88341d;
                if (c3081m2 != null) {
                    j12 = c3081m2.f9997a;
                    jM6499b3 = C4302p.m6499b(j12);
                    if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                        fM6500c = interfaceC4289c3.mo6315H0(j12);
                    } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                        fM6500c = C4302p.m6500c(j12) * f11;
                    } else {
                        fM6500c = f10;
                    }
                    f12 = fM6500c;
                } else {
                    f12 = f10;
                }
                size6 = collection3.size();
                i23 = 0;
                while (i23 < size6) {
                    C25672c.d dVar111 = (C25672c.d) arrayList.get(i23);
                    obj2 = dVar111.f88275a;
                    if (obj2 instanceof C25678i) {
                        c25678i = (C25678i) obj2;
                    } else {
                        c25678i = null;
                    }
                    if (c25678i != null) {
                        f13 = f11;
                        fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                        float fM3541a8 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                        float fM3541a9 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                        if (Float.isNaN(fM3541a)) {
                            interfaceC4289c5 = interfaceC4289c3;
                        } else {
                            interfaceC4289c5 = interfaceC4289c3;
                        }
                    } else {
                        interfaceC4289c5 = interfaceC4289c3;
                        f13 = f11;
                    }
                    i23++;
                    f11 = f13;
                    interfaceC4289c3 = interfaceC4289c5;
                }
                interfaceC4289c4 = interfaceC4289c3;
                size7 = list3.size();
                while (i24 < size7) {
                    C25672c.d<C25643A> dVar112 = list3.get(i24);
                    C25643A c25643a4 = dVar112.f88275a;
                    int i416 = dVar112.f88276b;
                    int i417 = dVar112.f88277c;
                    while (i25 < r9) {
                        spannableString.removeSpan((AbstractC4949i) obj6);
                    }
                    float fM6500c10 = C4302p.m6500c(c25643a4.f88147a);
                    jM6499b = C4302p.m6499b(c25643a4.f88147a);
                    if (C4304r.m6523a(jM6499b, 4294967296L)) {
                        j11 = 8589934592L;
                        i26 = 0;
                    } else {
                        j11 = 8589934592L;
                        if (C4304r.m6523a(jM6499b, 8589934592L)) {
                            i26 = 1;
                        } else {
                            i26 = 2;
                        }
                    }
                    long j26 = c25643a4.f88148b;
                    InterfaceC4289c interfaceC4289c12 = interfaceC4289c4;
                    float fM6500c11 = C4302p.m6500c(j26);
                    jM6499b2 = C4302p.m6499b(j26);
                    if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                        i27 = 0;
                    } else if (C4304r.m6523a(jM6499b2, j11)) {
                        i27 = 1;
                    } else {
                        i27 = 2;
                    }
                    i28 = c25643a4.f88149c;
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
                    C0470i c0470i4 = new C0470i(fM6500c10, i26, fM6500c11, i27, interfaceC4289c12, i29);
                    interfaceC4289c4 = interfaceC4289c12;
                    spannableString.setSpan(c0470i4, i416, i417, 33);
                }
                this.f6028h = spannableString;
                this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
            }
            c25694y = c25694y4;
            if ((j13 & 1095216660480L) != j10) {
                jM6499b4 = C4302p.m6499b(j13);
                f11 = textSize;
                if (C4304r.m6523a(jM6499b4, 4294967296L)) {
                    fM6500c2 = interfaceC4289c7.mo6315H0(j13);
                } else if (C4304r.m6523a(jM6499b4, 8589934592L)) {
                    fM6500c2 = C4302p.m6500c(j13) * f11;
                } else {
                    fM6500c2 = f10;
                }
                jM6499b5 = C4302p.m6499b(j14);
                if (C4304r.m6523a(jM6499b5, 4294967296L)) {
                    fM6500c3 = interfaceC4289c7.mo6315H0(j14);
                } else if (C4304r.m6523a(jM6499b5, 8589934592L)) {
                    fM6500c3 = C4302p.m6500c(j14) * f11;
                } else {
                    fM6500c3 = f10;
                }
                spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM6500c2), (int) Math.ceil(fM6500c3)), 0, spannableString.length(), 33);
            }
            arrayList2 = new ArrayList(arrayList.size());
            collection = (Collection) arrayList;
            size = collection.size();
            while (i12 < size) {
                dVar2 = (C25672c.d) arrayList.get(i12);
                obj3 = dVar2.f88275a;
                if (obj3 instanceof C25654L) {
                    c25654l4 = (C25654L) obj3;
                    if (c25654l4.f88203f == null) {
                        arrayList2.add(dVar2);
                    } else {
                        arrayList2.add(dVar2);
                    }
                }
            }
            c25654l = c25665x2.f88249a;
            abstractC0751f = c25654l.f88203f;
            if (abstractC0751f != null) {
                c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
            } else {
                c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
            }
            final C1867c c1867c7 = c1867c;
            interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                    Typeface typeface2;
                    C25654L c25654l13 = (C25654L) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    int iIntValue2 = ((Integer) obj9).intValue();
                    AbstractC0751f abstractC0751f3 = c25654l13.f88203f;
                    C0761p c0761p2 = c25654l13.f88200c;
                    if (c0761p2 == null) {
                        c0761p2 = C0761p.f2516d;
                    }
                    C0759n c0759n2 = c25654l13.f88201d;
                    int i418 = c0759n2 != null ? c0759n2.f2512a : 0;
                    C0760o c0760o2 = c25654l13.f88202e;
                    int i419 = c0760o2 != null ? c0760o2.f2513a : 65535;
                    C1868d c1868d2 = c1867c7.f6020a;
                    InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i418, i419);
                    if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                        Object obj10 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                        C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj10;
                    } else {
                        C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                        c1868d2.f6030j = c1879o2;
                        Object obj11 = c1879o2.f6056c;
                        C19981l.m26523e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                        typeface2 = (Typeface) obj11;
                    }
                    spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                    return Unit.f64582a;
                }
            };
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i13 = size2 * 2;
                iArr = new int[i13];
                size3 = arrayList2.size();
                i14 = 0;
                while (i14 < size3) {
                    C25672c.d dVar113 = (C25672c.d) arrayList2.get(i14);
                    iArr[i14] = dVar113.f88276b;
                    iArr[i14 + size2] = dVar113.f88277c;
                    i14++;
                    c25654l2 = c25654l2;
                }
                c25654l3 = c25654l2;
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
                        c25654lM31966c = c25654l3;
                        while (i15 < size4) {
                            ArrayList arrayList9 = arrayList2;
                            C25672c.d dVar114 = (C25672c.d) arrayList2.get(i15);
                            Collection collection8 = collection;
                            i20 = dVar114.f88276b;
                            int i418 = i17;
                            i21 = dVar114.f88277c;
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
                        if (c25654lM31966c != null) {
                            interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                        }
                        i16 = i18;
                    }
                    i17 = i19 + 1;
                    arrayList2 = arrayList3;
                    interfaceC4289c7 = interfaceC4289c7;
                    collection = collection2;
                    i15 = 0;
                }
            } else if (!arrayList2.isEmpty()) {
                C25654L c25654l13 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
                interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l13) : c25654l13, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
            }
            interfaceC4289c2 = interfaceC4289c7;
            collection3 = collection;
            size5 = collection3.size();
            z10 = false;
            i22 = 0;
            while (i22 < size5) {
                dVar = (C25672c.d) arrayList.get(i22);
                if (dVar.f88275a instanceof C25654L) {
                    c25694y2 = c25694y;
                    i22 = i22;
                    interfaceC4289c6 = interfaceC4289c2;
                } else {
                    c25694y2 = c25694y;
                    i22 = i22;
                    interfaceC4289c6 = interfaceC4289c2;
                }
                i22++;
                interfaceC4289c2 = interfaceC4289c6;
                size5 = size5;
                c25694y = c25694y2;
            }
            C25694y c25694y9 = c25694y;
            interfaceC4289c3 = interfaceC4289c2;
            if (z10) {
                i30 = 0;
                while (i30 < size8) {
                    C25672c.d dVar115 = (C25672c.d) arrayList.get(i30);
                    aVar2 = (C25672c.a) dVar115.f88275a;
                    if (aVar2 instanceof C25654L) {
                        i31 = size8;
                    } else {
                        i31 = size8;
                    }
                    i30++;
                }
            }
            c3081m2 = c25694y9.f88341d;
            if (c3081m2 != null) {
                j12 = c3081m2.f9997a;
                jM6499b3 = C4302p.m6499b(j12);
                if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                    fM6500c = interfaceC4289c3.mo6315H0(j12);
                } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                    fM6500c = C4302p.m6500c(j12) * f11;
                } else {
                    fM6500c = f10;
                }
                f12 = fM6500c;
            } else {
                f12 = f10;
            }
            size6 = collection3.size();
            i23 = 0;
            while (i23 < size6) {
                C25672c.d dVar116 = (C25672c.d) arrayList.get(i23);
                obj2 = dVar116.f88275a;
                if (obj2 instanceof C25678i) {
                    c25678i = (C25678i) obj2;
                } else {
                    c25678i = null;
                }
                if (c25678i != null) {
                    f13 = f11;
                    fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                    float fM3541a10 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                    float fM3541a11 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                    if (Float.isNaN(fM3541a)) {
                        interfaceC4289c5 = interfaceC4289c3;
                    } else {
                        interfaceC4289c5 = interfaceC4289c3;
                    }
                } else {
                    interfaceC4289c5 = interfaceC4289c3;
                    f13 = f11;
                }
                i23++;
                f11 = f13;
                interfaceC4289c3 = interfaceC4289c5;
            }
            interfaceC4289c4 = interfaceC4289c3;
            size7 = list3.size();
            while (i24 < size7) {
                C25672c.d<C25643A> dVar117 = list3.get(i24);
                C25643A c25643a5 = dVar117.f88275a;
                int i419 = dVar117.f88276b;
                int i4110 = dVar117.f88277c;
                while (i25 < r9) {
                    spannableString.removeSpan((AbstractC4949i) obj6);
                }
                float fM6500c12 = C4302p.m6500c(c25643a5.f88147a);
                jM6499b = C4302p.m6499b(c25643a5.f88147a);
                if (C4304r.m6523a(jM6499b, 4294967296L)) {
                    j11 = 8589934592L;
                    i26 = 0;
                } else {
                    j11 = 8589934592L;
                    if (C4304r.m6523a(jM6499b, 8589934592L)) {
                        i26 = 1;
                    } else {
                        i26 = 2;
                    }
                }
                long j27 = c25643a5.f88148b;
                InterfaceC4289c interfaceC4289c13 = interfaceC4289c4;
                float fM6500c13 = C4302p.m6500c(j27);
                jM6499b2 = C4302p.m6499b(j27);
                if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                    i27 = 0;
                } else if (C4304r.m6523a(jM6499b2, j11)) {
                    i27 = 1;
                } else {
                    i27 = 2;
                }
                i28 = c25643a5.f88149c;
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
                C0470i c0470i5 = new C0470i(fM6500c12, i26, fM6500c13, i27, interfaceC4289c13, i29);
                interfaceC4289c4 = interfaceC4289c13;
                spannableString.setSpan(c0470i5, i419, i4110, 33);
            }
            this.f6028h = spannableString;
            this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
        }
        c25694y = c25694y4;
        f11 = textSize;
        arrayList2 = new ArrayList(arrayList.size());
        collection = (Collection) arrayList;
        size = collection.size();
        while (i12 < size) {
            dVar2 = (C25672c.d) arrayList.get(i12);
            obj3 = dVar2.f88275a;
            if (obj3 instanceof C25654L) {
                c25654l4 = (C25654L) obj3;
                if (c25654l4.f88203f == null) {
                    arrayList2.add(dVar2);
                } else {
                    arrayList2.add(dVar2);
                }
            }
        }
        c25654l = c25665x2.f88249a;
        abstractC0751f = c25654l.f88203f;
        if (abstractC0751f != null) {
            c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
        } else {
            c25654l2 = new C25654L(0L, 0L, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65475);
        }
        final C1867c c1867c8 = c1867c;
        interfaceC21238q = new InterfaceC21238q() { // from class: I1.a
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj7, Object obj8, Object obj9) {
                Typeface typeface2;
                C25654L c25654l14 = (C25654L) obj7;
                int iIntValue = ((Integer) obj8).intValue();
                int iIntValue2 = ((Integer) obj9).intValue();
                AbstractC0751f abstractC0751f3 = c25654l14.f88203f;
                C0761p c0761p2 = c25654l14.f88200c;
                if (c0761p2 == null) {
                    c0761p2 = C0761p.f2516d;
                }
                C0759n c0759n2 = c25654l14.f88201d;
                int i4111 = c0759n2 != null ? c0759n2.f2512a : 0;
                C0760o c0760o2 = c25654l14.f88202e;
                int i4112 = c0760o2 != null ? c0760o2.f2513a : 65535;
                C1868d c1868d2 = c1867c8.f6020a;
                InterfaceC0745A interfaceC0745AMo1387a2 = c1868d2.f6025e.mo1387a(abstractC0751f3, c0761p2, i4111, i4112);
                if (interfaceC0745AMo1387a2 instanceof InterfaceC0745A.a) {
                    Object obj10 = ((InterfaceC0745A.a) interfaceC0745AMo1387a2).f2491a;
                    C19981l.m26523e(obj10, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface2 = (Typeface) obj10;
                } else {
                    C1879o c1879o2 = new C1879o(interfaceC0745AMo1387a2, c1868d2.f6030j);
                    c1868d2.f6030j = c1879o2;
                    Object obj11 = c1879o2.f6056c;
                    C19981l.m26523e(obj11, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface2 = (Typeface) obj11;
                }
                spannableString.setSpan(new C0474m(typeface2), iIntValue, iIntValue2, 33);
                return Unit.f64582a;
            }
        };
        if (arrayList2.size() <= 1) {
            size2 = arrayList2.size();
            i13 = size2 * 2;
            iArr = new int[i13];
            size3 = arrayList2.size();
            i14 = 0;
            while (i14 < size3) {
                C25672c.d dVar118 = (C25672c.d) arrayList2.get(i14);
                iArr[i14] = dVar118.f88276b;
                iArr[i14 + size2] = dVar118.f88277c;
                i14++;
                c25654l2 = c25654l2;
            }
            c25654l3 = c25654l2;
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
                    c25654lM31966c = c25654l3;
                    while (i15 < size4) {
                        ArrayList arrayList10 = arrayList2;
                        C25672c.d dVar119 = (C25672c.d) arrayList2.get(i15);
                        Collection collection9 = collection;
                        i20 = dVar119.f88276b;
                        int i4111 = i17;
                        i21 = dVar119.f88277c;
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
                    if (c25654lM31966c != null) {
                        interfaceC21238q.invoke(c25654lM31966c, Integer.valueOf(i16), Integer.valueOf(i18));
                    }
                    i16 = i18;
                }
                i17 = i19 + 1;
                arrayList2 = arrayList3;
                interfaceC4289c7 = interfaceC4289c7;
                collection = collection2;
                i15 = 0;
            }
        } else if (!arrayList2.isEmpty()) {
            C25654L c25654l14 = (C25654L) ((C25672c.d) arrayList2.get(0)).f88275a;
            interfaceC21238q.invoke(c25654l2 != null ? c25654l2.m31966c(c25654l14) : c25654l14, Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88276b), Integer.valueOf(((C25672c.d) arrayList2.get(0)).f88277c));
        }
        interfaceC4289c2 = interfaceC4289c7;
        collection3 = collection;
        size5 = collection3.size();
        z10 = false;
        i22 = 0;
        while (i22 < size5) {
            dVar = (C25672c.d) arrayList.get(i22);
            if (dVar.f88275a instanceof C25654L) {
                c25694y2 = c25694y;
                i22 = i22;
                interfaceC4289c6 = interfaceC4289c2;
            } else {
                c25694y2 = c25694y;
                i22 = i22;
                interfaceC4289c6 = interfaceC4289c2;
            }
            i22++;
            interfaceC4289c2 = interfaceC4289c6;
            size5 = size5;
            c25694y = c25694y2;
        }
        C25694y c25694y10 = c25694y;
        interfaceC4289c3 = interfaceC4289c2;
        if (z10) {
            i30 = 0;
            while (i30 < size8) {
                C25672c.d dVar1110 = (C25672c.d) arrayList.get(i30);
                aVar2 = (C25672c.a) dVar1110.f88275a;
                if (aVar2 instanceof C25654L) {
                    i31 = size8;
                } else {
                    i31 = size8;
                }
                i30++;
            }
        }
        c3081m2 = c25694y10.f88341d;
        if (c3081m2 != null) {
            j12 = c3081m2.f9997a;
            jM6499b3 = C4302p.m6499b(j12);
            if (C4304r.m6523a(jM6499b3, 4294967296L)) {
                fM6500c = interfaceC4289c3.mo6315H0(j12);
            } else if (C4304r.m6523a(jM6499b3, 8589934592L)) {
                fM6500c = C4302p.m6500c(j12) * f11;
            } else {
                fM6500c = f10;
            }
            f12 = fM6500c;
        } else {
            f12 = f10;
        }
        size6 = collection3.size();
        i23 = 0;
        while (i23 < size6) {
            C25672c.d dVar1111 = (C25672c.d) arrayList.get(i23);
            obj2 = dVar1111.f88275a;
            if (obj2 instanceof C25678i) {
                c25678i = (C25678i) obj2;
            } else {
                c25678i = null;
            }
            if (c25678i != null) {
                f13 = f11;
                fM3541a = C2172b.m3541a(c25678i.f88289b, f13, interfaceC4289c3);
                float fM3541a12 = C2172b.m3541a(c25678i.f88290c, f13, interfaceC4289c3);
                float fM3541a13 = C2172b.m3541a(c25678i.f88291d, f13, interfaceC4289c3);
                if (Float.isNaN(fM3541a)) {
                    interfaceC4289c5 = interfaceC4289c3;
                } else {
                    interfaceC4289c5 = interfaceC4289c3;
                }
            } else {
                interfaceC4289c5 = interfaceC4289c3;
                f13 = f11;
            }
            i23++;
            f11 = f13;
            interfaceC4289c3 = interfaceC4289c5;
        }
        interfaceC4289c4 = interfaceC4289c3;
        size7 = list3.size();
        while (i24 < size7) {
            C25672c.d<C25643A> dVar1112 = list3.get(i24);
            C25643A c25643a6 = dVar1112.f88275a;
            int i4112 = dVar1112.f88276b;
            int i4113 = dVar1112.f88277c;
            while (i25 < r9) {
                spannableString.removeSpan((AbstractC4949i) obj6);
            }
            float fM6500c14 = C4302p.m6500c(c25643a6.f88147a);
            jM6499b = C4302p.m6499b(c25643a6.f88147a);
            if (C4304r.m6523a(jM6499b, 4294967296L)) {
                j11 = 8589934592L;
                i26 = 0;
            } else {
                j11 = 8589934592L;
                if (C4304r.m6523a(jM6499b, 8589934592L)) {
                    i26 = 1;
                } else {
                    i26 = 2;
                }
            }
            long j28 = c25643a6.f88148b;
            InterfaceC4289c interfaceC4289c14 = interfaceC4289c4;
            float fM6500c15 = C4302p.m6500c(j28);
            jM6499b2 = C4302p.m6499b(j28);
            if (C4304r.m6523a(jM6499b2, 4294967296L)) {
                i27 = 0;
            } else if (C4304r.m6523a(jM6499b2, j11)) {
                i27 = 1;
            } else {
                i27 = 2;
            }
            i28 = c25643a6.f88149c;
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
            C0470i c0470i6 = new C0470i(fM6500c14, i26, fM6500c15, i27, interfaceC4289c14, i29);
            interfaceC4289c4 = interfaceC4289c14;
            spannableString.setSpan(c0470i6, i4112, i4113, 33);
        }
        this.f6028h = spannableString;
        this.f6029i = new C0036q(spannableString, this.f6027g, this.f6032l);
    }

    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: a */
    public final boolean mo3106a() {
        C1879o c1879o = this.f6030j;
        if (c1879o != null ? c1879o.m3128a() : false) {
            return true;
        }
        if (!this.f6031k && C1869e.m3109a(this.f6022b)) {
            C1873i c1873i = C1875k.f6049a;
            C1873i c1873i2 = C1875k.f6049a;
            InterfaceC25516D1<Boolean> interfaceC25516D1M3117a = c1873i2.f6045a;
            if (interfaceC25516D1M3117a == null) {
                if (C8975c.m12122d()) {
                    interfaceC25516D1M3117a = c1873i2.m3117a();
                    c1873i2.f6045a = interfaceC25516D1M3117a;
                } else {
                    interfaceC25516D1M3117a = C1876l.f6050a;
                }
            }
            if (interfaceC25516D1M3117a.getValue().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: b */
    public final float mo3107b() {
        return this.f6029i.m119c();
    }

    @Override // p985z1.InterfaceC25692w
    /* JADX INFO: renamed from: c */
    public final float mo3108c() {
        float f10;
        C0036q c0036q = this.f6029i;
        if (!Float.isNaN(c0036q.f118e)) {
            return c0036q.f118e;
        }
        TextPaint textPaint = c0036q.f115b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c0036q.f114a;
        lineInstance.setText(new C0031l(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, new C0035p());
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
            float desiredWidth = Layout.getDesiredWidth(c0036q.m118b(), ((Number) pair2.component1()).intValue(), ((Number) pair2.component2()).intValue(), textPaint);
            while (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(c0036q.m118b(), ((Number) pair3.component1()).intValue(), ((Number) pair3.component2()).intValue(), textPaint));
            }
            f10 = desiredWidth;
        }
        c0036q.f118e = f10;
        return f10;
    }
}
