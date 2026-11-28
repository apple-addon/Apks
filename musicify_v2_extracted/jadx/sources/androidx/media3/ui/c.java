package androidx.media3.ui;

import A6.m;
import B3.e;
import B3.i;
import C3.C1005x;
import C3.d0;
import F9.j;
import I3.C1283d;
import J3.C1344j;
import J3.C1358q;
import L4.g;
import L4.l;
import L4.o;
import L4.p;
import L4.r;
import Uf.m0;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.ui.a f32117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<B3.a> f32119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L4.b f32120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<String> f32121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32124h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32126k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f32127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f32128y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32129a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f32129a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32129a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32129a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public c(Context context) {
        super(context, null);
        this.f32128y = true;
        this.f32119c = Collections.EMPTY_LIST;
        this.f32120d = L4.b.f11570g;
        this.f32122f = 0.0533f;
        this.f32123g = 0.2f;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f32117a = aVar;
        r rVar = new r(context, null);
        this.f32118b = rVar;
        rVar.setBackgroundColor(0);
        rVar.getSettings().setJavaScriptEnabled(true);
        addView(aVar);
        addView(rVar);
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(List list, L4.b bVar, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        ArrayList arrayList;
        boolean z10 = this.f32128y || !Objects.equals(this.f32120d, bVar) || !Objects.equals(this.f32121e, list2) || Math.abs(this.f32122f - f10) > 1.0E-4f || Math.abs(this.f32123g - f11) > 1.0E-4f || Math.abs(this.f32124h - f12) > 1.0E-4f || Math.abs(this.f32125j - f13) > 1.0E-4f || Math.abs(this.f32126k - f14) > 1.0E-4f || Math.abs(this.l - f15) > 1.0E-4f || Math.abs(this.f32127x - f16) > 1.0E-4f;
        this.f32120d = bVar;
        this.f32121e = list2;
        this.f32122f = f10;
        this.f32123g = f11;
        this.f32124h = f12;
        this.f32125j = f13;
        this.f32126k = f14;
        this.l = f15;
        this.f32127x = f16;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i10 = 0;
        while (i10 < list.size()) {
            B3.a aVar = (B3.a) list.get(i10);
            boolean z11 = z10;
            if (aVar.f837d != null) {
                arrayList2.add(aVar);
            } else {
                arrayList3.add(aVar);
            }
            i10++;
            z10 = z11;
        }
        boolean z12 = z10;
        if (this.f32119c.isEmpty() && arrayList3.isEmpty()) {
            arrayList = arrayList2;
        } else {
            this.f32119c = arrayList3;
            if (z12) {
                this.f32128y = false;
                StringBuilder sb2 = new StringBuilder("<html><head><style>.default_bg{");
                Object[] objArr = {Float.valueOf(this.f32127x), Float.valueOf(this.f32126k), Float.valueOf(this.f32125j), Float.valueOf(this.l), Float.valueOf(this.f32124h), E.a.p(this.f32120d.f11572b)};
                int i11 = d0.f1720a;
                sb2.append(String.format(Locale.US, "border-radius:%.2fpx;padding: %.2fpx %.2fpx %.2fpx %.2fpx;background-color:%s;", objArr));
                sb2.append("}");
                List<String> list3 = this.f32121e;
                StringBuilder sb3 = new StringBuilder();
                if (list3 != null) {
                    for (String str : list3) {
                        ArrayList arrayList4 = arrayList2;
                        String strSubstring = str.substring(str.lastIndexOf(47) + 1, str.lastIndexOf(46));
                        sb3.append("@font-face { font-family: ");
                        sb3.append(strSubstring);
                        T1.a.a(sb3, "; src: url(\"", str, "\");}");
                        arrayList2 = arrayList4;
                    }
                }
                arrayList = arrayList2;
                sb2.append(sb3.toString());
                sb2.append("</style></head><body>");
                sb2.append(c());
                sb2.append("</body></html>");
                this.f32118b.loadDataWithBaseURL(null, sb2.toString(), "text/html", C.UTF8_NAME, null);
            } else {
                arrayList = arrayList2;
                d();
            }
        }
        this.f32117a.a(arrayList, bVar, list2, f10, f11, f12, f13, f14, f15, f16);
        invalidate();
    }

    public final String b(float f10, int i10) {
        float fB = l.b(i10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom(), f10);
        if (fB == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fB / getContext().getResources().getDisplayMetrics().density)};
        int i11 = d0.f1720a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0297  */
    /* JADX WARN: Code duplicated, block: B:103:0x029c  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:119:0x02da  */
    /* JADX WARN: Code duplicated, block: B:121:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f1 A[PHI: r14
      0x02f1: PHI (r14v14 java.lang.String) = (r14v11 java.lang.String), (r14v29 java.lang.String) binds: [B:135:0x02fd, B:129:0x02ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0302  */
    /* JADX WARN: Code duplicated, block: B:143:0x030b  */
    /* JADX WARN: Code duplicated, block: B:146:0x032a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0342  */
    /* JADX WARN: Code duplicated, block: B:150:0x0346  */
    /* JADX WARN: Code duplicated, block: B:151:0x0352  */
    /* JADX WARN: Code duplicated, block: B:153:0x0370 A[LOOP:1: B:152:0x036e->B:153:0x0370, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0395 A[LOOP:2: B:155:0x038f->B:157:0x0395, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:165:0x0407  */
    /* JADX WARN: Code duplicated, block: B:167:0x040d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0425  */
    /* JADX WARN: Code duplicated, block: B:170:0x042b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0441  */
    /* JADX WARN: Code duplicated, block: B:173:0x0447  */
    /* JADX WARN: Code duplicated, block: B:174:0x044a  */
    /* JADX WARN: Code duplicated, block: B:176:0x044e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0457  */
    /* JADX WARN: Code duplicated, block: B:179:0x045d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0477  */
    /* JADX WARN: Code duplicated, block: B:183:0x047b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0498  */
    /* JADX WARN: Code duplicated, block: B:186:0x049c  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:194:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:196:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:200:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:202:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:208:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:212:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:213:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:214:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:217:0x0503  */
    /* JADX WARN: Code duplicated, block: B:219:0x0507  */
    /* JADX WARN: Code duplicated, block: B:221:0x051a  */
    /* JADX WARN: Code duplicated, block: B:224:0x051e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0524  */
    /* JADX WARN: Code duplicated, block: B:227:0x052c  */
    /* JADX WARN: Code duplicated, block: B:229:0x052f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0531  */
    /* JADX WARN: Code duplicated, block: B:232:0x0534  */
    /* JADX WARN: Code duplicated, block: B:233:0x0538  */
    /* JADX WARN: Code duplicated, block: B:234:0x053e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0544  */
    /* JADX WARN: Code duplicated, block: B:236:0x054a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0558  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:240:0x055b  */
    /* JADX WARN: Code duplicated, block: B:244:0x056f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:261:0x0595 A[PHI: r7
      0x0595: PHI (r7v48 java.lang.String) = 
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v47 java.lang.String)
      (r7v68 java.lang.String)
     binds: [B:243:0x056d, B:245:0x0571, B:247:0x0575, B:249:0x0579, B:251:0x057d, B:253:0x0581, B:255:0x0585, B:260:0x0593, B:262:0x0597] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:281:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:284:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:289:0x0614  */
    /* JADX WARN: Code duplicated, block: B:295:0x064d  */
    /* JADX WARN: Code duplicated, block: B:298:0x0675 A[LOOP:5: B:296:0x066f->B:298:0x0675, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:302:0x0692 A[LOOP:6: B:300:0x068c->B:302:0x0692, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:307:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:309:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4 A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:28:0x00c0, B:30:0x00c4, B:32:0x00db, B:33:0x00e3, B:35:0x00e9), top: B:332:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:315:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:319:0x0709  */
    /* JADX WARN: Code duplicated, block: B:321:0x070d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0710  */
    /* JADX WARN: Code duplicated, block: B:324:0x071b  */
    /* JADX WARN: Code duplicated, block: B:326:0x071e  */
    /* JADX WARN: Code duplicated, block: B:327:0x0720  */
    /* JADX WARN: Code duplicated, block: B:328:0x0723  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:28:0x00c0, B:30:0x00c4, B:32:0x00db, B:33:0x00e3, B:35:0x00e9), top: B:332:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0621 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:? A[LOOP:8: B:42:0x0132->B:350:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9 A[Catch: Exception -> 0x0114, TRY_LEAVE, TryCatch #0 {Exception -> 0x0114, blocks: (B:28:0x00c0, B:30:0x00c4, B:32:0x00db, B:33:0x00e3, B:35:0x00e9), top: B:332:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:50:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:52:0x017d  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0206  */
    /* JADX WARN: Code duplicated, block: B:79:0x0209  */
    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
    /* JADX WARN: Code duplicated, block: B:81:0x020e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0217  */
    /* JADX WARN: Code duplicated, block: B:85:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x021f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0222  */
    /* JADX WARN: Code duplicated, block: B:89:0x0228  */
    /* JADX WARN: Code duplicated, block: B:91:0x0230  */
    /* JADX WARN: Code duplicated, block: B:93:0x0246  */
    /* JADX WARN: Code duplicated, block: B:94:0x025d  */
    /* JADX WARN: Code duplicated, block: B:97:0x027a  */
    /* JADX WARN: Code duplicated, block: B:98:0x027d  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x0395, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00e9, please report this as an issue */
    public final String c() {
        String strConcat;
        String str;
        Typeface typeface;
        List<String> list;
        float f10;
        Map<String, Typeface> map;
        Iterator<Map.Entry<String, Typeface>> it;
        Map.Entry<String, Typeface> next;
        String key;
        Map<String, Typeface> map2;
        String str2;
        String str3;
        String strC;
        List list2;
        int i10;
        B3.a aVar;
        int i11;
        int i12;
        float f11;
        float f12;
        int i13;
        float f13;
        int i14;
        int i15;
        int i16;
        String str4;
        String str5;
        boolean z10;
        float f14;
        float f15;
        String str6;
        int i17;
        boolean z11;
        int i18;
        Object obj;
        String str7;
        int i19;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        float f16;
        CharSequence charSequence;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i20;
        HashMap map3;
        Iterator it2;
        int i21;
        SparseArray sparseArray;
        int i22;
        Object[] spans;
        int length2;
        String str13;
        String str14;
        float f17;
        String str15;
        StringBuilder sb2;
        int i23;
        int i24;
        b.a aVar2;
        Iterator it3;
        Iterator it4;
        Object obj2;
        boolean z12;
        boolean z13;
        String str16;
        i iVar;
        int i25;
        StringBuilder sb3;
        int i26;
        int i27;
        String str17;
        String strC2;
        int i28;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size;
        String str18;
        int spanStart;
        int spanEnd;
        b.c cVar;
        b.c cVar2;
        float f18;
        String str19;
        Layout.Alignment alignment;
        int i29;
        String str20;
        String str21;
        int i30;
        int i31;
        final c cVar3 = this;
        int i32 = 1;
        boolean zAnyMatch = cVar3.f32119c.stream().anyMatch(new p());
        String str22 = zAnyMatch ? "0" : "5";
        float f19 = zAnyMatch ? 0.0533f : cVar3.f32122f;
        StringBuilder sb4 = new StringBuilder();
        String strE = C1283d.e(m.b("<div style='-webkit-user-select:none;position:fixed;top:", str22, "%%;bottom:", str22, "%%;left:"), str22, "%%;right:", str22, "%%;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;%s'>");
        String strP = E.a.p(cVar3.f32120d.f11571a);
        String strB = cVar3.b(f19, 0);
        Float fValueOf = Float.valueOf(1.2f);
        L4.b bVar = cVar3.f32120d;
        int i33 = bVar.f11574d;
        int i34 = 2;
        int i35 = bVar.f11575e;
        if (i33 == 1) {
            Object[] objArr = {E.a.p(i35)};
            int i36 = d0.f1720a;
            strConcat = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i33 == 2) {
            String strP2 = E.a.p(i35);
            int i37 = d0.f1720a;
            Locale locale = Locale.US;
            strConcat = "0.1em 0.12em 0.15em ".concat(strP2);
        } else {
            if (i33 != 3) {
                if (i33 != 4) {
                    str = "unset";
                } else {
                    String strP3 = E.a.p(i35);
                    int i38 = d0.f1720a;
                    Locale locale2 = Locale.US;
                    strConcat = "-0.05em -0.05em 0.15em ".concat(strP3);
                }
                typeface = cVar3.f32120d.f11576f;
                list = cVar3.f32121e;
                if (typeface == null) {
                    f10 = 1.2f;
                    if (Build.VERSION.SDK_INT >= 34) {
                        key = typeface.getSystemFontFamilyName();
                    } else {
                        try {
                            if (o.f11621a == null) {
                                Typeface typeface2 = Typeface.DEFAULT;
                                Field declaredField = Typeface.class.getDeclaredField("sSystemFontMap");
                                declaredField.setAccessible(true);
                                map2 = (Map) declaredField.get(typeface2);
                                o.f11621a = map2;
                                if (map2 != null) {
                                    for (Map.Entry<String, Typeface> entry : map2.entrySet()) {
                                        C1005x.b(entry.getKey() + " -> " + entry.getValue());
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            C1005x.b("Error getting system font map via reflection " + e10);
                        }
                        map = o.f11621a;
                        if (map != null) {
                            it = map.entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next.getValue().equals(typeface)) {
                                        key = next.getKey();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    str2 = ";";
                    str3 = "";
                    if (key != null) {
                        strC = j.c("font-family: ", key, ";");
                    } else if (list != null) {
                        strC = j.c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                String str23 = (String) obj3;
                                this.f11622a.getClass();
                                return str23.substring(str23.lastIndexOf(47) + 1, str23.lastIndexOf(46));
                            }
                        }).collect(Collectors.joining(",")), ";");
                    } else {
                        strC = "";
                    }
                    Object[] objArr2 = {strP, strB, fValueOf, str, strC};
                    int i39 = d0.f1720a;
                    sb4.append(String.format(Locale.US, strE, objArr2));
                    list2 = (List) g.a(cVar3.f32119c).stream().map(new L4.c()).collect(Collectors.toList());
                    i10 = 0;
                    while (i10 < list2.size()) {
                        aVar = (B3.a) list2.get(i10);
                        i11 = aVar.f842i;
                        if (i11 == i34) {
                            i12 = i32;
                        } else {
                            i12 = 0;
                        }
                        f11 = aVar.f841h;
                        if (f11 != -3.4028235E38f) {
                            f12 = f11 * 100.0f;
                        } else {
                            f12 = 50.0f;
                        }
                        if (i12 != 0) {
                            f12 = 100.0f - f12;
                        }
                        if (i11 != i32) {
                            i13 = 0;
                        } else {
                            i13 = -50;
                        }
                        f13 = aVar.f838e;
                        i14 = -100;
                        i15 = aVar.f848p;
                        if (f13 != -3.4028235E38f) {
                            if (aVar.f839f != i32) {
                                str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                                i30 = aVar.f840g;
                                if (i15 == i32) {
                                    if (i30 != i32) {
                                        i31 = -50;
                                    } else if (i30 != 2) {
                                        i31 = 0;
                                    } else {
                                        i31 = -100;
                                    }
                                    i16 = i10;
                                    i14 = -i31;
                                } else {
                                    i16 = i10;
                                    if (i30 != i32) {
                                        i14 = -50;
                                    } else if (i30 != 2) {
                                        i14 = 0;
                                    }
                                }
                            } else {
                                i16 = i10;
                                if (f13 >= 0.0f) {
                                    str5 = String.format(Locale.US, "%.2fem", Float.valueOf(f13 * f10));
                                    z10 = false;
                                } else {
                                    str5 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f13) - 1.0f) * f10));
                                    z10 = true;
                                }
                                i14 = 0;
                            }
                            f14 = aVar.f843j;
                            if (f14 != -3.4028235E38f) {
                                f15 = f14 * 100.0f;
                            } else {
                                f15 = 100.0f;
                            }
                            String str23 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                            str6 = TtmlNode.END;
                            i17 = aVar.f842i;
                            if (i17 != 0) {
                                z11 = z10;
                                i18 = 2;
                                if (i17 != 2) {
                                    obj = TtmlNode.CENTER;
                                } else {
                                    obj = TtmlNode.END;
                                }
                            } else {
                                z11 = z10;
                                i18 = 2;
                                obj = TtmlNode.START;
                            }
                            if (i15 != 1) {
                                str7 = "vertical-rl";
                            } else if (i15 != i18) {
                                str7 = "horizontal-tb";
                            } else {
                                str7 = "vertical-lr";
                            }
                            String str24 = str7;
                            String strB2 = cVar3.b(aVar.f847o, aVar.f846n);
                            if (aVar.l) {
                                i19 = aVar.f845m;
                            } else {
                                i19 = cVar3.f32120d.f11573c;
                            }
                            String strP4 = E.a.p(i19);
                            str8 = "top";
                            str9 = TtmlNode.LEFT;
                            if (i15 != 1) {
                                if (!z11) {
                                    str9 = TtmlNode.RIGHT;
                                }
                                if (i12 != 0) {
                                    str8 = "bottom";
                                }
                                str10 = str8;
                                str11 = str9;
                            } else if (i15 != 2) {
                                str8 = z11 ? "bottom" : "top";
                                if (i12 != 0) {
                                    str9 = TtmlNode.RIGHT;
                                }
                                str11 = str8;
                                str10 = str9;
                            } else {
                                if (z11) {
                                    str9 = TtmlNode.RIGHT;
                                }
                                if (i12 != 0) {
                                    str8 = "bottom";
                                }
                                str10 = str8;
                                str11 = str9;
                            }
                            if (i15 != 2 || i15 == 1) {
                                str12 = "height";
                                int i40 = i14;
                                i14 = i13;
                                i13 = i40;
                            } else {
                                str12 = "width";
                            }
                            String str25 = str12;
                            f16 = getContext().getResources().getDisplayMetrics().density;
                            Pattern pattern = b.f32106a;
                            charSequence = aVar.f834a;
                            if (charSequence == null) {
                                aVar2 = new b.a(str3, m0.f22823g);
                            } else {
                                if (charSequence instanceof Spanned) {
                                    spanned = (Spanned) charSequence;
                                    hashSet = new HashSet();
                                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                                    length = backgroundColorSpanArr.length;
                                    i20 = 0;
                                    while (i20 < length) {
                                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                                        i20++;
                                        backgroundColorSpanArr = backgroundColorSpanArr;
                                    }
                                    map3 = new HashMap();
                                    it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        int iIntValue = ((Integer) it2.next()).intValue();
                                        String strA = F9.c.a(iIntValue, "bg_");
                                        Iterator it5 = it2;
                                        int i41 = i13;
                                        String strE2 = C1344j.e(".", strA, ",.", strA, " *");
                                        String strP5 = E.a.p(iIntValue);
                                        int i42 = d0.f1720a;
                                        Locale locale3 = Locale.US;
                                        map3.put(strE2, "background-color:" + strP5 + str2);
                                        it2 = it5;
                                        i13 = i41;
                                    }
                                    i21 = i13;
                                    sparseArray = new SparseArray();
                                    i22 = 0;
                                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                                    length2 = spans.length;
                                    while (i22 < length2) {
                                        Object[] objArr3 = spans;
                                        obj2 = objArr3[i22];
                                        String str26 = str2;
                                        z12 = obj2 instanceof StrikethroughSpan;
                                        if (z12) {
                                            z13 = z12;
                                            strC2 = "<span style='text-decoration:line-through;'>";
                                        } else {
                                            z13 = z12;
                                            if (obj2 instanceof ForegroundColorSpan) {
                                                String strP6 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                                int i43 = d0.f1720a;
                                                Locale locale4 = Locale.US;
                                                strC2 = j.c("<span style='color:", strP6, ";'>");
                                            } else {
                                                length2 = length2;
                                                if (obj2 instanceof BackgroundColorSpan) {
                                                    int backgroundColor = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                    int i44 = d0.f1720a;
                                                    Locale locale5 = Locale.US;
                                                    str16 = str3;
                                                    strC2 = C1358q.d(backgroundColor, "<span class='bg_", "'>");
                                                } else {
                                                    str16 = str3;
                                                    if (obj2 instanceof e) {
                                                        strC2 = "<span style='text-combine-upright:all;'>";
                                                    } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                        if (absoluteSizeSpan.getDip()) {
                                                            size = absoluteSizeSpan.getSize();
                                                        } else {
                                                            size = absoluteSizeSpan.getSize() / f16;
                                                        }
                                                        Object[] objArr4 = {Float.valueOf(size)};
                                                        int i45 = d0.f1720a;
                                                        strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr4);
                                                    } else if (obj2 instanceof RelativeSizeSpan) {
                                                        Object[] objArr5 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                        int i46 = d0.f1720a;
                                                        strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr5);
                                                    } else if (obj2 instanceof TypefaceSpan) {
                                                        family = ((TypefaceSpan) obj2).getFamily();
                                                        if (family != null) {
                                                            int i47 = d0.f1720a;
                                                            Locale locale6 = Locale.US;
                                                            strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                                        } else {
                                                            strC2 = null;
                                                        }
                                                    } else if (obj2 instanceof StyleSpan) {
                                                        style = ((StyleSpan) obj2).getStyle();
                                                        if (style != 1) {
                                                            strC2 = "<b>";
                                                        } else if (style != 2) {
                                                            strC2 = "<i>";
                                                        } else if (style != 3) {
                                                            strC2 = null;
                                                        } else {
                                                            strC2 = "<b><i>";
                                                        }
                                                    } else if (obj2 instanceof B3.g) {
                                                        i28 = ((B3.g) obj2).f882b;
                                                        if (i28 != -1) {
                                                            strC2 = "<ruby style='ruby-position:unset;'>";
                                                        } else if (i28 != 1) {
                                                            strC2 = "<ruby style='ruby-position:over;'>";
                                                        } else if (i28 != 2) {
                                                            strC2 = null;
                                                        } else {
                                                            strC2 = "<ruby style='ruby-position:under;'>";
                                                        }
                                                    } else if (obj2 instanceof UnderlineSpan) {
                                                        strC2 = "<u>";
                                                    } else if (obj2 instanceof i) {
                                                        iVar = (i) obj2;
                                                        i25 = iVar.f886a;
                                                        sb3 = new StringBuilder();
                                                        i26 = iVar.f887b;
                                                        if (i26 != 1) {
                                                            i27 = 2;
                                                            if (i26 == 2) {
                                                                sb3.append("open ");
                                                            }
                                                        } else {
                                                            i27 = 2;
                                                            sb3.append("filled ");
                                                        }
                                                        if (i25 != 0) {
                                                            sb3.append("none");
                                                        } else if (i25 != 1) {
                                                            sb3.append("circle");
                                                        } else if (i25 != i27) {
                                                            sb3.append("dot");
                                                        } else if (i25 != 3) {
                                                            sb3.append("unset");
                                                        } else {
                                                            sb3.append("sesame");
                                                        }
                                                        String string = sb3.toString();
                                                        if (iVar.f888c != 2) {
                                                            str17 = "over right";
                                                        } else {
                                                            str17 = "under left";
                                                        }
                                                        Object[] objArr6 = {string, str17};
                                                        int i48 = d0.f1720a;
                                                        strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr6);
                                                    } else {
                                                        strC2 = null;
                                                    }
                                                }
                                            }
                                            str18 = "</span>";
                                            if (z13 && !(obj2 instanceof ForegroundColorSpan) && !(obj2 instanceof BackgroundColorSpan) && !(obj2 instanceof e) && !(obj2 instanceof AbsoluteSizeSpan) && !(obj2 instanceof RelativeSizeSpan) && !(obj2 instanceof i)) {
                                                if (obj2 instanceof TypefaceSpan) {
                                                    if (((TypefaceSpan) obj2).getFamily() == null) {
                                                        str18 = null;
                                                    }
                                                } else if (obj2 instanceof StyleSpan) {
                                                    int style2 = ((StyleSpan) obj2).getStyle();
                                                    if (style2 == 1) {
                                                        str18 = "</b>";
                                                    } else if (style2 == 2) {
                                                        str18 = "</i>";
                                                    } else if (style2 != 3) {
                                                        str18 = null;
                                                    } else {
                                                        str18 = "</i></b>";
                                                    }
                                                } else if (obj2 instanceof B3.g) {
                                                    str18 = "<rt>" + b.a(((B3.g) obj2).f881a) + "</rt></ruby>";
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    str18 = "</u>";
                                                } else {
                                                    str18 = null;
                                                }
                                            }
                                            spanStart = spanned.getSpanStart(obj2);
                                            spanEnd = spanned.getSpanEnd(obj2);
                                            if (strC2 != null) {
                                                str18.getClass();
                                                b.C0378b c0378b = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                                cVar = (b.c) sparseArray.get(spanStart);
                                                if (cVar == null) {
                                                    cVar = new b.c();
                                                    sparseArray.put(spanStart, cVar);
                                                }
                                                cVar.f32115a.add(c0378b);
                                                cVar2 = (b.c) sparseArray.get(spanEnd);
                                                if (cVar2 == null) {
                                                    cVar2 = new b.c();
                                                    sparseArray.put(spanEnd, cVar2);
                                                }
                                                cVar2.f32116b.add(c0378b);
                                            }
                                            i22++;
                                            spans = objArr3;
                                            length2 = length2;
                                            f12 = f12;
                                            str2 = str26;
                                            str3 = str16;
                                            str6 = str6;
                                        }
                                        str16 = str3;
                                        str18 = "</span>";
                                        if (z13) {
                                        }
                                        spanStart = spanned.getSpanStart(obj2);
                                        spanEnd = spanned.getSpanEnd(obj2);
                                        if (strC2 != null) {
                                            str18.getClass();
                                            b.C0378b c0378b2 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                            cVar = (b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32115a.add(c0378b2);
                                            cVar2 = (b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32116b.add(c0378b2);
                                        }
                                        i22++;
                                        spans = objArr3;
                                        length2 = length2;
                                        f12 = f12;
                                        str2 = str26;
                                        str3 = str16;
                                        str6 = str6;
                                    }
                                    str13 = str2;
                                    str14 = str3;
                                    f17 = f12;
                                    str15 = str6;
                                    sb2 = new StringBuilder(spanned.length());
                                    i23 = 0;
                                    i24 = 0;
                                    while (i23 < sparseArray.size()) {
                                        int iKeyAt = sparseArray.keyAt(i23);
                                        sb2.append(b.a(spanned.subSequence(i24, iKeyAt)));
                                        b.c cVar4 = (b.c) sparseArray.get(iKeyAt);
                                        Collections.sort(cVar4.f32116b, b.C0378b.f32110f);
                                        it3 = cVar4.f32116b.iterator();
                                        while (it3.hasNext()) {
                                            sb2.append(((b.C0378b) it3.next()).f32114d);
                                        }
                                        ArrayList arrayList = cVar4.f32115a;
                                        Collections.sort(arrayList, b.C0378b.f32109e);
                                        it4 = arrayList.iterator();
                                        while (it4.hasNext()) {
                                            sb2.append(((b.C0378b) it4.next()).f32113c);
                                        }
                                        i23++;
                                        i24 = iKeyAt;
                                    }
                                    sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                                    aVar2 = new b.a(sb2.toString(), map3);
                                } else {
                                    aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                                }
                                Integer numValueOf = Integer.valueOf(i16);
                                Float fValueOf2 = Float.valueOf(f17);
                                Integer numValueOf2 = Integer.valueOf(i21);
                                Integer numValueOf3 = Integer.valueOf(i14);
                                f18 = aVar.f849q;
                                if (f18 != 0.0f) {
                                    if (i15 != 2 || i15 == 1) {
                                        str21 = "skewY";
                                    } else {
                                        str21 = "skewX";
                                    }
                                    Object[] objArr7 = {str21, Float.valueOf(f18)};
                                    int i49 = d0.f1720a;
                                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                                } else {
                                    str19 = str14;
                                }
                                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, str10, fValueOf2, str11, str5, str25, str23, obj, str24, strB2, strP4, numValueOf2, numValueOf3, str19));
                                alignment = aVar.f836c;
                                if (alignment == null) {
                                    alignment = aVar.f835b;
                                }
                                if (alignment == null) {
                                    str20 = TtmlNode.CENTER;
                                    i34 = 2;
                                } else {
                                    i29 = a.f32129a[alignment.ordinal()];
                                    if (i29 != 1) {
                                        i34 = 2;
                                        if (i29 != 2) {
                                            str20 = TtmlNode.CENTER;
                                        } else {
                                            str20 = str15;
                                        }
                                    } else {
                                        i34 = 2;
                                        str20 = TtmlNode.START;
                                    }
                                }
                                sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                                sb4.append(aVar2.f32107a);
                                sb4.append("</span></div>");
                                i10 = i16 + 1;
                                cVar3 = this;
                                list2 = list2;
                                i32 = 1;
                                str2 = str13;
                                str3 = str14;
                            }
                            str13 = str2;
                            i21 = i13;
                            str14 = str3;
                            f17 = f12;
                            str15 = TtmlNode.END;
                            Integer numValueOf4 = Integer.valueOf(i16);
                            Float fValueOf3 = Float.valueOf(f17);
                            Integer numValueOf5 = Integer.valueOf(i21);
                            Integer numValueOf6 = Integer.valueOf(i14);
                            f18 = aVar.f849q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr8 = {str21, Float.valueOf(f18)};
                                int i410 = d0.f1720a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr8);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, str10, fValueOf3, str11, str5, str25, str23, obj, str24, strB2, strP4, numValueOf5, numValueOf6, str19));
                            alignment = aVar.f836c;
                            if (alignment == null) {
                                alignment = aVar.f835b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32129a[alignment.ordinal()];
                                if (i29 != 1) {
                                    i34 = 2;
                                    if (i29 != 2) {
                                        str20 = TtmlNode.CENTER;
                                    } else {
                                        str20 = str15;
                                    }
                                } else {
                                    i34 = 2;
                                    str20 = TtmlNode.START;
                                }
                            }
                            sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                            sb4.append(aVar2.f32107a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            cVar3 = this;
                            list2 = list2;
                            i32 = 1;
                            str2 = str13;
                            str3 = str14;
                        } else {
                            i16 = i10;
                            str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - cVar3.f32123g) * 100.0f));
                        }
                        str5 = str4;
                        z10 = false;
                        f14 = aVar.f843j;
                        if (f14 != -3.4028235E38f) {
                            f15 = f14 * 100.0f;
                        } else {
                            f15 = 100.0f;
                        }
                        String str27 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                        str6 = TtmlNode.END;
                        i17 = aVar.f842i;
                        if (i17 != 0) {
                            z11 = z10;
                            i18 = 2;
                            if (i17 != 2) {
                                obj = TtmlNode.CENTER;
                            } else {
                                obj = TtmlNode.END;
                            }
                        } else {
                            z11 = z10;
                            i18 = 2;
                            obj = TtmlNode.START;
                        }
                        if (i15 != 1) {
                            str7 = "vertical-rl";
                        } else if (i15 != i18) {
                            str7 = "horizontal-tb";
                        } else {
                            str7 = "vertical-lr";
                        }
                        String str28 = str7;
                        String strB3 = cVar3.b(aVar.f847o, aVar.f846n);
                        if (aVar.l) {
                            i19 = aVar.f845m;
                        } else {
                            i19 = cVar3.f32120d.f11573c;
                        }
                        String strP7 = E.a.p(i19);
                        str8 = "top";
                        str9 = TtmlNode.LEFT;
                        if (i15 != 1) {
                            if (!z11) {
                                str9 = TtmlNode.RIGHT;
                            }
                            if (i12 != 0) {
                                str8 = "bottom";
                            }
                            str10 = str8;
                            str11 = str9;
                        } else if (i15 != 2) {
                            if (z11) {
                            }
                            if (i12 != 0) {
                                str9 = TtmlNode.RIGHT;
                            }
                            str11 = str8;
                            str10 = str9;
                        } else {
                            if (z11) {
                                str9 = TtmlNode.RIGHT;
                            }
                            if (i12 != 0) {
                                str8 = "bottom";
                            }
                            str10 = str8;
                            str11 = str9;
                        }
                        if (i15 != 2) {
                            str12 = "height";
                            int i411 = i14;
                            i14 = i13;
                            i13 = i411;
                        } else {
                            str12 = "height";
                            int i412 = i14;
                            i14 = i13;
                            i13 = i412;
                        }
                        String str29 = str12;
                        f16 = getContext().getResources().getDisplayMetrics().density;
                        Pattern pattern2 = b.f32106a;
                        charSequence = aVar.f834a;
                        if (charSequence == null) {
                            aVar2 = new b.a(str3, m0.f22823g);
                        } else {
                            if (charSequence instanceof Spanned) {
                                aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                            } else {
                                spanned = (Spanned) charSequence;
                                hashSet = new HashSet();
                                backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                                length = backgroundColorSpanArr.length;
                                i20 = 0;
                                while (i20 < length) {
                                    hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                                    i20++;
                                    backgroundColorSpanArr = backgroundColorSpanArr;
                                }
                                map3 = new HashMap();
                                it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    int iIntValue2 = ((Integer) it2.next()).intValue();
                                    String strA2 = F9.c.a(iIntValue2, "bg_");
                                    Iterator it6 = it2;
                                    int i413 = i13;
                                    String strE3 = C1344j.e(".", strA2, ",.", strA2, " *");
                                    String strP8 = E.a.p(iIntValue2);
                                    int i414 = d0.f1720a;
                                    Locale locale7 = Locale.US;
                                    map3.put(strE3, "background-color:" + strP8 + str2);
                                    it2 = it6;
                                    i13 = i413;
                                }
                                i21 = i13;
                                sparseArray = new SparseArray();
                                i22 = 0;
                                spans = spanned.getSpans(0, spanned.length(), Object.class);
                                length2 = spans.length;
                                while (i22 < length2) {
                                    Object[] objArr9 = spans;
                                    obj2 = objArr9[i22];
                                    String str210 = str2;
                                    z12 = obj2 instanceof StrikethroughSpan;
                                    if (z12) {
                                        z13 = z12;
                                        strC2 = "<span style='text-decoration:line-through;'>";
                                    } else {
                                        z13 = z12;
                                        if (obj2 instanceof ForegroundColorSpan) {
                                            String strP9 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                            int i415 = d0.f1720a;
                                            Locale locale8 = Locale.US;
                                            strC2 = j.c("<span style='color:", strP9, ";'>");
                                        } else {
                                            length2 = length2;
                                            if (obj2 instanceof BackgroundColorSpan) {
                                                int backgroundColor2 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                int i416 = d0.f1720a;
                                                Locale locale9 = Locale.US;
                                                str16 = str3;
                                                strC2 = C1358q.d(backgroundColor2, "<span class='bg_", "'>");
                                            } else {
                                                str16 = str3;
                                                if (obj2 instanceof e) {
                                                    strC2 = "<span style='text-combine-upright:all;'>";
                                                } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                    absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                    if (absoluteSizeSpan.getDip()) {
                                                        size = absoluteSizeSpan.getSize();
                                                    } else {
                                                        size = absoluteSizeSpan.getSize() / f16;
                                                    }
                                                    Object[] objArr10 = {Float.valueOf(size)};
                                                    int i417 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr10);
                                                } else if (obj2 instanceof RelativeSizeSpan) {
                                                    Object[] objArr11 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                    int i418 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11);
                                                } else if (obj2 instanceof TypefaceSpan) {
                                                    family = ((TypefaceSpan) obj2).getFamily();
                                                    if (family != null) {
                                                        int i419 = d0.f1720a;
                                                        Locale locale10 = Locale.US;
                                                        strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                                    } else {
                                                        strC2 = null;
                                                    }
                                                } else if (obj2 instanceof StyleSpan) {
                                                    style = ((StyleSpan) obj2).getStyle();
                                                    if (style != 1) {
                                                        strC2 = "<b>";
                                                    } else if (style != 2) {
                                                        strC2 = "<i>";
                                                    } else if (style != 3) {
                                                        strC2 = null;
                                                    } else {
                                                        strC2 = "<b><i>";
                                                    }
                                                } else if (obj2 instanceof B3.g) {
                                                    i28 = ((B3.g) obj2).f882b;
                                                    if (i28 != -1) {
                                                        strC2 = "<ruby style='ruby-position:unset;'>";
                                                    } else if (i28 != 1) {
                                                        strC2 = "<ruby style='ruby-position:over;'>";
                                                    } else if (i28 != 2) {
                                                        strC2 = null;
                                                    } else {
                                                        strC2 = "<ruby style='ruby-position:under;'>";
                                                    }
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    strC2 = "<u>";
                                                } else if (obj2 instanceof i) {
                                                    iVar = (i) obj2;
                                                    i25 = iVar.f886a;
                                                    sb3 = new StringBuilder();
                                                    i26 = iVar.f887b;
                                                    if (i26 != 1) {
                                                        i27 = 2;
                                                        if (i26 == 2) {
                                                            sb3.append("open ");
                                                        }
                                                    } else {
                                                        i27 = 2;
                                                        sb3.append("filled ");
                                                    }
                                                    if (i25 != 0) {
                                                        sb3.append("none");
                                                    } else if (i25 != 1) {
                                                        sb3.append("circle");
                                                    } else if (i25 != i27) {
                                                        sb3.append("dot");
                                                    } else if (i25 != 3) {
                                                        sb3.append("unset");
                                                    } else {
                                                        sb3.append("sesame");
                                                    }
                                                    String string2 = sb3.toString();
                                                    if (iVar.f888c != 2) {
                                                        str17 = "over right";
                                                    } else {
                                                        str17 = "under left";
                                                    }
                                                    Object[] objArr12 = {string2, str17};
                                                    int i420 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr12);
                                                } else {
                                                    strC2 = null;
                                                }
                                            }
                                        }
                                        str18 = "</span>";
                                        if (z13) {
                                        }
                                        spanStart = spanned.getSpanStart(obj2);
                                        spanEnd = spanned.getSpanEnd(obj2);
                                        if (strC2 != null) {
                                            str18.getClass();
                                            b.C0378b c0378b3 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                            cVar = (b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32115a.add(c0378b3);
                                            cVar2 = (b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32116b.add(c0378b3);
                                        }
                                        i22++;
                                        spans = objArr9;
                                        length2 = length2;
                                        f12 = f12;
                                        str2 = str210;
                                        str3 = str16;
                                        str6 = str6;
                                    }
                                    str16 = str3;
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strC2 != null) {
                                        str18.getClass();
                                        b.C0378b c0378b4 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                        cVar = (b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32115a.add(c0378b4);
                                        cVar2 = (b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32116b.add(c0378b4);
                                    }
                                    i22++;
                                    spans = objArr9;
                                    length2 = length2;
                                    f12 = f12;
                                    str2 = str210;
                                    str3 = str16;
                                    str6 = str6;
                                }
                                str13 = str2;
                                str14 = str3;
                                f17 = f12;
                                str15 = str6;
                                sb2 = new StringBuilder(spanned.length());
                                i23 = 0;
                                i24 = 0;
                                while (i23 < sparseArray.size()) {
                                    int iKeyAt2 = sparseArray.keyAt(i23);
                                    sb2.append(b.a(spanned.subSequence(i24, iKeyAt2)));
                                    b.c cVar5 = (b.c) sparseArray.get(iKeyAt2);
                                    Collections.sort(cVar5.f32116b, b.C0378b.f32110f);
                                    it3 = cVar5.f32116b.iterator();
                                    while (it3.hasNext()) {
                                        sb2.append(((b.C0378b) it3.next()).f32114d);
                                    }
                                    ArrayList arrayList2 = cVar5.f32115a;
                                    Collections.sort(arrayList2, b.C0378b.f32109e);
                                    it4 = arrayList2.iterator();
                                    while (it4.hasNext()) {
                                        sb2.append(((b.C0378b) it4.next()).f32113c);
                                    }
                                    i23++;
                                    i24 = iKeyAt2;
                                }
                                sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                                aVar2 = new b.a(sb2.toString(), map3);
                            }
                            Integer numValueOf7 = Integer.valueOf(i16);
                            Float fValueOf4 = Float.valueOf(f17);
                            Integer numValueOf8 = Integer.valueOf(i21);
                            Integer numValueOf9 = Integer.valueOf(i14);
                            f18 = aVar.f849q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr13 = {str21, Float.valueOf(f18)};
                                int i4110 = d0.f1720a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr13);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, str10, fValueOf4, str11, str5, str29, str27, obj, str28, strB3, strP7, numValueOf8, numValueOf9, str19));
                            alignment = aVar.f836c;
                            if (alignment == null) {
                                alignment = aVar.f835b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32129a[alignment.ordinal()];
                                if (i29 != 1) {
                                    i34 = 2;
                                    if (i29 != 2) {
                                        str20 = TtmlNode.CENTER;
                                    } else {
                                        str20 = str15;
                                    }
                                } else {
                                    i34 = 2;
                                    str20 = TtmlNode.START;
                                }
                            }
                            sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                            sb4.append(aVar2.f32107a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            cVar3 = this;
                            list2 = list2;
                            i32 = 1;
                            str2 = str13;
                            str3 = str14;
                        }
                        str13 = str2;
                        i21 = i13;
                        str14 = str3;
                        f17 = f12;
                        str15 = TtmlNode.END;
                        Integer numValueOf10 = Integer.valueOf(i16);
                        Float fValueOf5 = Float.valueOf(f17);
                        Integer numValueOf11 = Integer.valueOf(i21);
                        Integer numValueOf12 = Integer.valueOf(i14);
                        f18 = aVar.f849q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr14 = {str21, Float.valueOf(f18)};
                            int i4111 = d0.f1720a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr14);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, str10, fValueOf5, str11, str5, str29, str27, obj, str28, strB3, strP7, numValueOf11, numValueOf12, str19));
                        alignment = aVar.f836c;
                        if (alignment == null) {
                            alignment = aVar.f835b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32129a[alignment.ordinal()];
                            if (i29 != 1) {
                                i34 = 2;
                                if (i29 != 2) {
                                    str20 = TtmlNode.CENTER;
                                } else {
                                    str20 = str15;
                                }
                            } else {
                                i34 = 2;
                                str20 = TtmlNode.START;
                            }
                        }
                        sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                        sb4.append(aVar2.f32107a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        cVar3 = this;
                        list2 = list2;
                        i32 = 1;
                        str2 = str13;
                        str3 = str14;
                    }
                    sb4.append("</div>");
                    return sb4.toString();
                }
                f10 = 1.2f;
                key = null;
                str2 = ";";
                str3 = "";
                if (key != null) {
                    strC = j.c("font-family: ", key, ";");
                } else if (list != null) {
                    strC = j.c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            String str211 = (String) obj3;
                            this.f11622a.getClass();
                            return str211.substring(str211.lastIndexOf(47) + 1, str211.lastIndexOf(46));
                        }
                    }).collect(Collectors.joining(",")), ";");
                } else {
                    strC = "";
                }
                Object[] objArr15 = {strP, strB, fValueOf, str, strC};
                int i310 = d0.f1720a;
                sb4.append(String.format(Locale.US, strE, objArr15));
                list2 = (List) g.a(cVar3.f32119c).stream().map(new L4.c()).collect(Collectors.toList());
                i10 = 0;
                while (i10 < list2.size()) {
                    aVar = (B3.a) list2.get(i10);
                    i11 = aVar.f842i;
                    if (i11 == i34) {
                        i12 = i32;
                    } else {
                        i12 = 0;
                    }
                    f11 = aVar.f841h;
                    if (f11 != -3.4028235E38f) {
                        f12 = f11 * 100.0f;
                    } else {
                        f12 = 50.0f;
                    }
                    if (i12 != 0) {
                        f12 = 100.0f - f12;
                    }
                    if (i11 != i32) {
                        i13 = 0;
                    } else {
                        i13 = -50;
                    }
                    f13 = aVar.f838e;
                    i14 = -100;
                    i15 = aVar.f848p;
                    if (f13 != -3.4028235E38f) {
                        if (aVar.f839f != i32) {
                            str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                            i30 = aVar.f840g;
                            if (i15 == i32) {
                                if (i30 != i32) {
                                    i31 = -50;
                                } else if (i30 != 2) {
                                    i31 = 0;
                                } else {
                                    i31 = -100;
                                }
                                i16 = i10;
                                i14 = -i31;
                            } else {
                                i16 = i10;
                                if (i30 != i32) {
                                    i14 = -50;
                                } else if (i30 != 2) {
                                    i14 = 0;
                                }
                            }
                        } else {
                            i16 = i10;
                            if (f13 >= 0.0f) {
                                str5 = String.format(Locale.US, "%.2fem", Float.valueOf(f13 * f10));
                                z10 = false;
                            } else {
                                str5 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f13) - 1.0f) * f10));
                                z10 = true;
                            }
                            i14 = 0;
                        }
                        f14 = aVar.f843j;
                        if (f14 != -3.4028235E38f) {
                            f15 = f14 * 100.0f;
                        } else {
                            f15 = 100.0f;
                        }
                        String str211 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                        str6 = TtmlNode.END;
                        i17 = aVar.f842i;
                        if (i17 != 0) {
                            z11 = z10;
                            i18 = 2;
                            if (i17 != 2) {
                                obj = TtmlNode.CENTER;
                            } else {
                                obj = TtmlNode.END;
                            }
                        } else {
                            z11 = z10;
                            i18 = 2;
                            obj = TtmlNode.START;
                        }
                        if (i15 != 1) {
                            str7 = "vertical-rl";
                        } else if (i15 != i18) {
                            str7 = "horizontal-tb";
                        } else {
                            str7 = "vertical-lr";
                        }
                        String str212 = str7;
                        String strB4 = cVar3.b(aVar.f847o, aVar.f846n);
                        if (aVar.l) {
                            i19 = aVar.f845m;
                        } else {
                            i19 = cVar3.f32120d.f11573c;
                        }
                        String strP10 = E.a.p(i19);
                        str8 = "top";
                        str9 = TtmlNode.LEFT;
                        if (i15 != 1) {
                            if (!z11) {
                                str9 = TtmlNode.RIGHT;
                            }
                            if (i12 != 0) {
                                str8 = "bottom";
                            }
                            str10 = str8;
                            str11 = str9;
                        } else if (i15 != 2) {
                            if (z11) {
                            }
                            if (i12 != 0) {
                                str9 = TtmlNode.RIGHT;
                            }
                            str11 = str8;
                            str10 = str9;
                        } else {
                            if (z11) {
                                str9 = TtmlNode.RIGHT;
                            }
                            if (i12 != 0) {
                                str8 = "bottom";
                            }
                            str10 = str8;
                            str11 = str9;
                        }
                        if (i15 != 2) {
                            str12 = "height";
                            int i4112 = i14;
                            i14 = i13;
                            i13 = i4112;
                        } else {
                            str12 = "height";
                            int i4113 = i14;
                            i14 = i13;
                            i13 = i4113;
                        }
                        String str213 = str12;
                        f16 = getContext().getResources().getDisplayMetrics().density;
                        Pattern pattern3 = b.f32106a;
                        charSequence = aVar.f834a;
                        if (charSequence == null) {
                            aVar2 = new b.a(str3, m0.f22823g);
                        } else {
                            if (charSequence instanceof Spanned) {
                                aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                            } else {
                                spanned = (Spanned) charSequence;
                                hashSet = new HashSet();
                                backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                                length = backgroundColorSpanArr.length;
                                i20 = 0;
                                while (i20 < length) {
                                    hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                                    i20++;
                                    backgroundColorSpanArr = backgroundColorSpanArr;
                                }
                                map3 = new HashMap();
                                it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    int iIntValue3 = ((Integer) it2.next()).intValue();
                                    String strA3 = F9.c.a(iIntValue3, "bg_");
                                    Iterator it7 = it2;
                                    int i4114 = i13;
                                    String strE4 = C1344j.e(".", strA3, ",.", strA3, " *");
                                    String strP11 = E.a.p(iIntValue3);
                                    int i4115 = d0.f1720a;
                                    Locale locale11 = Locale.US;
                                    map3.put(strE4, "background-color:" + strP11 + str2);
                                    it2 = it7;
                                    i13 = i4114;
                                }
                                i21 = i13;
                                sparseArray = new SparseArray();
                                i22 = 0;
                                spans = spanned.getSpans(0, spanned.length(), Object.class);
                                length2 = spans.length;
                                while (i22 < length2) {
                                    Object[] objArr16 = spans;
                                    obj2 = objArr16[i22];
                                    String str214 = str2;
                                    z12 = obj2 instanceof StrikethroughSpan;
                                    if (z12) {
                                        z13 = z12;
                                        strC2 = "<span style='text-decoration:line-through;'>";
                                    } else {
                                        z13 = z12;
                                        if (obj2 instanceof ForegroundColorSpan) {
                                            String strP12 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                            int i4116 = d0.f1720a;
                                            Locale locale12 = Locale.US;
                                            strC2 = j.c("<span style='color:", strP12, ";'>");
                                        } else {
                                            length2 = length2;
                                            if (obj2 instanceof BackgroundColorSpan) {
                                                int backgroundColor3 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                int i4117 = d0.f1720a;
                                                Locale locale13 = Locale.US;
                                                str16 = str3;
                                                strC2 = C1358q.d(backgroundColor3, "<span class='bg_", "'>");
                                            } else {
                                                str16 = str3;
                                                if (obj2 instanceof e) {
                                                    strC2 = "<span style='text-combine-upright:all;'>";
                                                } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                    absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                    if (absoluteSizeSpan.getDip()) {
                                                        size = absoluteSizeSpan.getSize();
                                                    } else {
                                                        size = absoluteSizeSpan.getSize() / f16;
                                                    }
                                                    Object[] objArr17 = {Float.valueOf(size)};
                                                    int i4118 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr17);
                                                } else if (obj2 instanceof RelativeSizeSpan) {
                                                    Object[] objArr18 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                    int i4119 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr18);
                                                } else if (obj2 instanceof TypefaceSpan) {
                                                    family = ((TypefaceSpan) obj2).getFamily();
                                                    if (family != null) {
                                                        int i4120 = d0.f1720a;
                                                        Locale locale14 = Locale.US;
                                                        strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                                    } else {
                                                        strC2 = null;
                                                    }
                                                } else if (obj2 instanceof StyleSpan) {
                                                    style = ((StyleSpan) obj2).getStyle();
                                                    if (style != 1) {
                                                        strC2 = "<b>";
                                                    } else if (style != 2) {
                                                        strC2 = "<i>";
                                                    } else if (style != 3) {
                                                        strC2 = null;
                                                    } else {
                                                        strC2 = "<b><i>";
                                                    }
                                                } else if (obj2 instanceof B3.g) {
                                                    i28 = ((B3.g) obj2).f882b;
                                                    if (i28 != -1) {
                                                        strC2 = "<ruby style='ruby-position:unset;'>";
                                                    } else if (i28 != 1) {
                                                        strC2 = "<ruby style='ruby-position:over;'>";
                                                    } else if (i28 != 2) {
                                                        strC2 = null;
                                                    } else {
                                                        strC2 = "<ruby style='ruby-position:under;'>";
                                                    }
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    strC2 = "<u>";
                                                } else if (obj2 instanceof i) {
                                                    iVar = (i) obj2;
                                                    i25 = iVar.f886a;
                                                    sb3 = new StringBuilder();
                                                    i26 = iVar.f887b;
                                                    if (i26 != 1) {
                                                        i27 = 2;
                                                        if (i26 == 2) {
                                                            sb3.append("open ");
                                                        }
                                                    } else {
                                                        i27 = 2;
                                                        sb3.append("filled ");
                                                    }
                                                    if (i25 != 0) {
                                                        sb3.append("none");
                                                    } else if (i25 != 1) {
                                                        sb3.append("circle");
                                                    } else if (i25 != i27) {
                                                        sb3.append("dot");
                                                    } else if (i25 != 3) {
                                                        sb3.append("unset");
                                                    } else {
                                                        sb3.append("sesame");
                                                    }
                                                    String string3 = sb3.toString();
                                                    if (iVar.f888c != 2) {
                                                        str17 = "over right";
                                                    } else {
                                                        str17 = "under left";
                                                    }
                                                    Object[] objArr19 = {string3, str17};
                                                    int i421 = d0.f1720a;
                                                    strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr19);
                                                } else {
                                                    strC2 = null;
                                                }
                                            }
                                        }
                                        str18 = "</span>";
                                        if (z13) {
                                        }
                                        spanStart = spanned.getSpanStart(obj2);
                                        spanEnd = spanned.getSpanEnd(obj2);
                                        if (strC2 != null) {
                                            str18.getClass();
                                            b.C0378b c0378b5 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                            cVar = (b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32115a.add(c0378b5);
                                            cVar2 = (b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32116b.add(c0378b5);
                                        }
                                        i22++;
                                        spans = objArr16;
                                        length2 = length2;
                                        f12 = f12;
                                        str2 = str214;
                                        str3 = str16;
                                        str6 = str6;
                                    }
                                    str16 = str3;
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strC2 != null) {
                                        str18.getClass();
                                        b.C0378b c0378b6 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                        cVar = (b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32115a.add(c0378b6);
                                        cVar2 = (b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32116b.add(c0378b6);
                                    }
                                    i22++;
                                    spans = objArr16;
                                    length2 = length2;
                                    f12 = f12;
                                    str2 = str214;
                                    str3 = str16;
                                    str6 = str6;
                                }
                                str13 = str2;
                                str14 = str3;
                                f17 = f12;
                                str15 = str6;
                                sb2 = new StringBuilder(spanned.length());
                                i23 = 0;
                                i24 = 0;
                                while (i23 < sparseArray.size()) {
                                    int iKeyAt3 = sparseArray.keyAt(i23);
                                    sb2.append(b.a(spanned.subSequence(i24, iKeyAt3)));
                                    b.c cVar6 = (b.c) sparseArray.get(iKeyAt3);
                                    Collections.sort(cVar6.f32116b, b.C0378b.f32110f);
                                    it3 = cVar6.f32116b.iterator();
                                    while (it3.hasNext()) {
                                        sb2.append(((b.C0378b) it3.next()).f32114d);
                                    }
                                    ArrayList arrayList3 = cVar6.f32115a;
                                    Collections.sort(arrayList3, b.C0378b.f32109e);
                                    it4 = arrayList3.iterator();
                                    while (it4.hasNext()) {
                                        sb2.append(((b.C0378b) it4.next()).f32113c);
                                    }
                                    i23++;
                                    i24 = iKeyAt3;
                                }
                                sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                                aVar2 = new b.a(sb2.toString(), map3);
                            }
                            Integer numValueOf13 = Integer.valueOf(i16);
                            Float fValueOf6 = Float.valueOf(f17);
                            Integer numValueOf14 = Integer.valueOf(i21);
                            Integer numValueOf15 = Integer.valueOf(i14);
                            f18 = aVar.f849q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr110 = {str21, Float.valueOf(f18)};
                                int i41110 = d0.f1720a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr110);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf13, str10, fValueOf6, str11, str5, str213, str211, obj, str212, strB4, strP10, numValueOf14, numValueOf15, str19));
                            alignment = aVar.f836c;
                            if (alignment == null) {
                                alignment = aVar.f835b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32129a[alignment.ordinal()];
                                if (i29 != 1) {
                                    i34 = 2;
                                    if (i29 != 2) {
                                        str20 = TtmlNode.CENTER;
                                    } else {
                                        str20 = str15;
                                    }
                                } else {
                                    i34 = 2;
                                    str20 = TtmlNode.START;
                                }
                            }
                            sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                            sb4.append(aVar2.f32107a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            cVar3 = this;
                            list2 = list2;
                            i32 = 1;
                            str2 = str13;
                            str3 = str14;
                        }
                        str13 = str2;
                        i21 = i13;
                        str14 = str3;
                        f17 = f12;
                        str15 = TtmlNode.END;
                        Integer numValueOf16 = Integer.valueOf(i16);
                        Float fValueOf7 = Float.valueOf(f17);
                        Integer numValueOf17 = Integer.valueOf(i21);
                        Integer numValueOf18 = Integer.valueOf(i14);
                        f18 = aVar.f849q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr111 = {str21, Float.valueOf(f18)};
                            int i41111 = d0.f1720a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf16, str10, fValueOf7, str11, str5, str213, str211, obj, str212, strB4, strP10, numValueOf17, numValueOf18, str19));
                        alignment = aVar.f836c;
                        if (alignment == null) {
                            alignment = aVar.f835b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32129a[alignment.ordinal()];
                            if (i29 != 1) {
                                i34 = 2;
                                if (i29 != 2) {
                                    str20 = TtmlNode.CENTER;
                                } else {
                                    str20 = str15;
                                }
                            } else {
                                i34 = 2;
                                str20 = TtmlNode.START;
                            }
                        }
                        sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                        sb4.append(aVar2.f32107a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        cVar3 = this;
                        list2 = list2;
                        i32 = 1;
                        str2 = str13;
                        str3 = str14;
                    } else {
                        i16 = i10;
                        str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - cVar3.f32123g) * 100.0f));
                    }
                    str5 = str4;
                    z10 = false;
                    f14 = aVar.f843j;
                    if (f14 != -3.4028235E38f) {
                        f15 = f14 * 100.0f;
                    } else {
                        f15 = 100.0f;
                    }
                    String str215 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                    str6 = TtmlNode.END;
                    i17 = aVar.f842i;
                    if (i17 != 0) {
                        z11 = z10;
                        i18 = 2;
                        if (i17 != 2) {
                            obj = TtmlNode.CENTER;
                        } else {
                            obj = TtmlNode.END;
                        }
                    } else {
                        z11 = z10;
                        i18 = 2;
                        obj = TtmlNode.START;
                    }
                    if (i15 != 1) {
                        str7 = "vertical-rl";
                    } else if (i15 != i18) {
                        str7 = "horizontal-tb";
                    } else {
                        str7 = "vertical-lr";
                    }
                    String str216 = str7;
                    String strB5 = cVar3.b(aVar.f847o, aVar.f846n);
                    if (aVar.l) {
                        i19 = aVar.f845m;
                    } else {
                        i19 = cVar3.f32120d.f11573c;
                    }
                    String strP13 = E.a.p(i19);
                    str8 = "top";
                    str9 = TtmlNode.LEFT;
                    if (i15 != 1) {
                        if (!z11) {
                            str9 = TtmlNode.RIGHT;
                        }
                        if (i12 != 0) {
                            str8 = "bottom";
                        }
                        str10 = str8;
                        str11 = str9;
                    } else if (i15 != 2) {
                        if (z11) {
                        }
                        if (i12 != 0) {
                            str9 = TtmlNode.RIGHT;
                        }
                        str11 = str8;
                        str10 = str9;
                    } else {
                        if (z11) {
                            str9 = TtmlNode.RIGHT;
                        }
                        if (i12 != 0) {
                            str8 = "bottom";
                        }
                        str10 = str8;
                        str11 = str9;
                    }
                    if (i15 != 2) {
                        str12 = "height";
                        int i41112 = i14;
                        i14 = i13;
                        i13 = i41112;
                    } else {
                        str12 = "height";
                        int i41113 = i14;
                        i14 = i13;
                        i13 = i41113;
                    }
                    String str217 = str12;
                    f16 = getContext().getResources().getDisplayMetrics().density;
                    Pattern pattern4 = b.f32106a;
                    charSequence = aVar.f834a;
                    if (charSequence == null) {
                        aVar2 = new b.a(str3, m0.f22823g);
                    } else {
                        if (charSequence instanceof Spanned) {
                            aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                        } else {
                            spanned = (Spanned) charSequence;
                            hashSet = new HashSet();
                            backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                            length = backgroundColorSpanArr.length;
                            i20 = 0;
                            while (i20 < length) {
                                hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                                i20++;
                                backgroundColorSpanArr = backgroundColorSpanArr;
                            }
                            map3 = new HashMap();
                            it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                int iIntValue4 = ((Integer) it2.next()).intValue();
                                String strA4 = F9.c.a(iIntValue4, "bg_");
                                Iterator it8 = it2;
                                int i41114 = i13;
                                String strE5 = C1344j.e(".", strA4, ",.", strA4, " *");
                                String strP14 = E.a.p(iIntValue4);
                                int i41115 = d0.f1720a;
                                Locale locale15 = Locale.US;
                                map3.put(strE5, "background-color:" + strP14 + str2);
                                it2 = it8;
                                i13 = i41114;
                            }
                            i21 = i13;
                            sparseArray = new SparseArray();
                            i22 = 0;
                            spans = spanned.getSpans(0, spanned.length(), Object.class);
                            length2 = spans.length;
                            while (i22 < length2) {
                                Object[] objArr112 = spans;
                                obj2 = objArr112[i22];
                                String str218 = str2;
                                z12 = obj2 instanceof StrikethroughSpan;
                                if (z12) {
                                    z13 = z12;
                                    strC2 = "<span style='text-decoration:line-through;'>";
                                } else {
                                    z13 = z12;
                                    if (obj2 instanceof ForegroundColorSpan) {
                                        String strP15 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                        int i41116 = d0.f1720a;
                                        Locale locale16 = Locale.US;
                                        strC2 = j.c("<span style='color:", strP15, ";'>");
                                    } else {
                                        length2 = length2;
                                        if (obj2 instanceof BackgroundColorSpan) {
                                            int backgroundColor4 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                            int i41117 = d0.f1720a;
                                            Locale locale17 = Locale.US;
                                            str16 = str3;
                                            strC2 = C1358q.d(backgroundColor4, "<span class='bg_", "'>");
                                        } else {
                                            str16 = str3;
                                            if (obj2 instanceof e) {
                                                strC2 = "<span style='text-combine-upright:all;'>";
                                            } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                if (absoluteSizeSpan.getDip()) {
                                                    size = absoluteSizeSpan.getSize();
                                                } else {
                                                    size = absoluteSizeSpan.getSize() / f16;
                                                }
                                                Object[] objArr113 = {Float.valueOf(size)};
                                                int i41118 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr113);
                                            } else if (obj2 instanceof RelativeSizeSpan) {
                                                Object[] objArr114 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                int i41119 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr114);
                                            } else if (obj2 instanceof TypefaceSpan) {
                                                family = ((TypefaceSpan) obj2).getFamily();
                                                if (family != null) {
                                                    int i4121 = d0.f1720a;
                                                    Locale locale18 = Locale.US;
                                                    strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                                } else {
                                                    strC2 = null;
                                                }
                                            } else if (obj2 instanceof StyleSpan) {
                                                style = ((StyleSpan) obj2).getStyle();
                                                if (style != 1) {
                                                    strC2 = "<b>";
                                                } else if (style != 2) {
                                                    strC2 = "<i>";
                                                } else if (style != 3) {
                                                    strC2 = null;
                                                } else {
                                                    strC2 = "<b><i>";
                                                }
                                            } else if (obj2 instanceof B3.g) {
                                                i28 = ((B3.g) obj2).f882b;
                                                if (i28 != -1) {
                                                    strC2 = "<ruby style='ruby-position:unset;'>";
                                                } else if (i28 != 1) {
                                                    strC2 = "<ruby style='ruby-position:over;'>";
                                                } else if (i28 != 2) {
                                                    strC2 = null;
                                                } else {
                                                    strC2 = "<ruby style='ruby-position:under;'>";
                                                }
                                            } else if (obj2 instanceof UnderlineSpan) {
                                                strC2 = "<u>";
                                            } else if (obj2 instanceof i) {
                                                iVar = (i) obj2;
                                                i25 = iVar.f886a;
                                                sb3 = new StringBuilder();
                                                i26 = iVar.f887b;
                                                if (i26 != 1) {
                                                    i27 = 2;
                                                    if (i26 == 2) {
                                                        sb3.append("open ");
                                                    }
                                                } else {
                                                    i27 = 2;
                                                    sb3.append("filled ");
                                                }
                                                if (i25 != 0) {
                                                    sb3.append("none");
                                                } else if (i25 != 1) {
                                                    sb3.append("circle");
                                                } else if (i25 != i27) {
                                                    sb3.append("dot");
                                                } else if (i25 != 3) {
                                                    sb3.append("unset");
                                                } else {
                                                    sb3.append("sesame");
                                                }
                                                String string4 = sb3.toString();
                                                if (iVar.f888c != 2) {
                                                    str17 = "over right";
                                                } else {
                                                    str17 = "under left";
                                                }
                                                Object[] objArr115 = {string4, str17};
                                                int i422 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr115);
                                            } else {
                                                strC2 = null;
                                            }
                                        }
                                    }
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strC2 != null) {
                                        str18.getClass();
                                        b.C0378b c0378b7 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                        cVar = (b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32115a.add(c0378b7);
                                        cVar2 = (b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32116b.add(c0378b7);
                                    }
                                    i22++;
                                    spans = objArr112;
                                    length2 = length2;
                                    f12 = f12;
                                    str2 = str218;
                                    str3 = str16;
                                    str6 = str6;
                                }
                                str16 = str3;
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strC2 != null) {
                                    str18.getClass();
                                    b.C0378b c0378b8 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                    cVar = (b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32115a.add(c0378b8);
                                    cVar2 = (b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32116b.add(c0378b8);
                                }
                                i22++;
                                spans = objArr112;
                                length2 = length2;
                                f12 = f12;
                                str2 = str218;
                                str3 = str16;
                                str6 = str6;
                            }
                            str13 = str2;
                            str14 = str3;
                            f17 = f12;
                            str15 = str6;
                            sb2 = new StringBuilder(spanned.length());
                            i23 = 0;
                            i24 = 0;
                            while (i23 < sparseArray.size()) {
                                int iKeyAt4 = sparseArray.keyAt(i23);
                                sb2.append(b.a(spanned.subSequence(i24, iKeyAt4)));
                                b.c cVar7 = (b.c) sparseArray.get(iKeyAt4);
                                Collections.sort(cVar7.f32116b, b.C0378b.f32110f);
                                it3 = cVar7.f32116b.iterator();
                                while (it3.hasNext()) {
                                    sb2.append(((b.C0378b) it3.next()).f32114d);
                                }
                                ArrayList arrayList4 = cVar7.f32115a;
                                Collections.sort(arrayList4, b.C0378b.f32109e);
                                it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    sb2.append(((b.C0378b) it4.next()).f32113c);
                                }
                                i23++;
                                i24 = iKeyAt4;
                            }
                            sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                            aVar2 = new b.a(sb2.toString(), map3);
                        }
                        Integer numValueOf19 = Integer.valueOf(i16);
                        Float fValueOf8 = Float.valueOf(f17);
                        Integer numValueOf110 = Integer.valueOf(i21);
                        Integer numValueOf111 = Integer.valueOf(i14);
                        f18 = aVar.f849q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr116 = {str21, Float.valueOf(f18)};
                            int i411110 = d0.f1720a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr116);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf19, str10, fValueOf8, str11, str5, str217, str215, obj, str216, strB5, strP13, numValueOf110, numValueOf111, str19));
                        alignment = aVar.f836c;
                        if (alignment == null) {
                            alignment = aVar.f835b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32129a[alignment.ordinal()];
                            if (i29 != 1) {
                                i34 = 2;
                                if (i29 != 2) {
                                    str20 = TtmlNode.CENTER;
                                } else {
                                    str20 = str15;
                                }
                            } else {
                                i34 = 2;
                                str20 = TtmlNode.START;
                            }
                        }
                        sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                        sb4.append(aVar2.f32107a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        cVar3 = this;
                        list2 = list2;
                        i32 = 1;
                        str2 = str13;
                        str3 = str14;
                    }
                    str13 = str2;
                    i21 = i13;
                    str14 = str3;
                    f17 = f12;
                    str15 = TtmlNode.END;
                    Integer numValueOf112 = Integer.valueOf(i16);
                    Float fValueOf9 = Float.valueOf(f17);
                    Integer numValueOf113 = Integer.valueOf(i21);
                    Integer numValueOf114 = Integer.valueOf(i14);
                    f18 = aVar.f849q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr117 = {str21, Float.valueOf(f18)};
                        int i411111 = d0.f1720a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr117);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf112, str10, fValueOf9, str11, str5, str217, str215, obj, str216, strB5, strP13, numValueOf113, numValueOf114, str19));
                    alignment = aVar.f836c;
                    if (alignment == null) {
                        alignment = aVar.f835b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32129a[alignment.ordinal()];
                        if (i29 != 1) {
                            i34 = 2;
                            if (i29 != 2) {
                                str20 = TtmlNode.CENTER;
                            } else {
                                str20 = str15;
                            }
                        } else {
                            i34 = 2;
                            str20 = TtmlNode.START;
                        }
                    }
                    sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                    sb4.append(aVar2.f32107a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    cVar3 = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                }
                sb4.append("</div>");
                return sb4.toString();
            }
            String strP16 = E.a.p(i35);
            int i50 = d0.f1720a;
            Locale locale19 = Locale.US;
            strConcat = "0.06em 0.08em 0.15em ".concat(strP16);
        }
        str = strConcat;
        typeface = cVar3.f32120d.f11576f;
        list = cVar3.f32121e;
        if (typeface == null) {
            f10 = 1.2f;
            if (Build.VERSION.SDK_INT >= 34) {
                key = typeface.getSystemFontFamilyName();
            } else {
                if (o.f11621a == null) {
                    Typeface typeface3 = Typeface.DEFAULT;
                    Field declaredField2 = Typeface.class.getDeclaredField("sSystemFontMap");
                    declaredField2.setAccessible(true);
                    map2 = (Map) declaredField2.get(typeface3);
                    o.f11621a = map2;
                    if (map2 != null) {
                        while (r0.hasNext()) {
                            C1005x.b(entry.getKey() + " -> " + entry.getValue());
                        }
                    }
                }
                map = o.f11621a;
                if (map != null) {
                    it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.getValue().equals(typeface)) {
                                key = next.getKey();
                                break;
                            }
                        }
                    }
                }
            }
            str2 = ";";
            str3 = "";
            if (key != null) {
                strC = j.c("font-family: ", key, ";");
            } else if (list != null) {
                strC = j.c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        String str219 = (String) obj3;
                        this.f11622a.getClass();
                        return str219.substring(str219.lastIndexOf(47) + 1, str219.lastIndexOf(46));
                    }
                }).collect(Collectors.joining(",")), ";");
            } else {
                strC = "";
            }
            Object[] objArr118 = {strP, strB, fValueOf, str, strC};
            int i311 = d0.f1720a;
            sb4.append(String.format(Locale.US, strE, objArr118));
            list2 = (List) g.a(cVar3.f32119c).stream().map(new L4.c()).collect(Collectors.toList());
            i10 = 0;
            while (i10 < list2.size()) {
                aVar = (B3.a) list2.get(i10);
                i11 = aVar.f842i;
                if (i11 == i34) {
                    i12 = i32;
                } else {
                    i12 = 0;
                }
                f11 = aVar.f841h;
                if (f11 != -3.4028235E38f) {
                    f12 = f11 * 100.0f;
                } else {
                    f12 = 50.0f;
                }
                if (i12 != 0) {
                    f12 = 100.0f - f12;
                }
                if (i11 != i32) {
                    i13 = 0;
                } else {
                    i13 = -50;
                }
                f13 = aVar.f838e;
                i14 = -100;
                i15 = aVar.f848p;
                if (f13 != -3.4028235E38f) {
                    if (aVar.f839f != i32) {
                        str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                        i30 = aVar.f840g;
                        if (i15 == i32) {
                            if (i30 != i32) {
                                i31 = -50;
                            } else if (i30 != 2) {
                                i31 = 0;
                            } else {
                                i31 = -100;
                            }
                            i16 = i10;
                            i14 = -i31;
                        } else {
                            i16 = i10;
                            if (i30 != i32) {
                                i14 = -50;
                            } else if (i30 != 2) {
                                i14 = 0;
                            }
                        }
                    } else {
                        i16 = i10;
                        if (f13 >= 0.0f) {
                            str5 = String.format(Locale.US, "%.2fem", Float.valueOf(f13 * f10));
                            z10 = false;
                        } else {
                            str5 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f13) - 1.0f) * f10));
                            z10 = true;
                        }
                        i14 = 0;
                    }
                    f14 = aVar.f843j;
                    if (f14 != -3.4028235E38f) {
                        f15 = f14 * 100.0f;
                    } else {
                        f15 = 100.0f;
                    }
                    String str219 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                    str6 = TtmlNode.END;
                    i17 = aVar.f842i;
                    if (i17 != 0) {
                        z11 = z10;
                        i18 = 2;
                        if (i17 != 2) {
                            obj = TtmlNode.CENTER;
                        } else {
                            obj = TtmlNode.END;
                        }
                    } else {
                        z11 = z10;
                        i18 = 2;
                        obj = TtmlNode.START;
                    }
                    if (i15 != 1) {
                        str7 = "vertical-rl";
                    } else if (i15 != i18) {
                        str7 = "horizontal-tb";
                    } else {
                        str7 = "vertical-lr";
                    }
                    String str2110 = str7;
                    String strB6 = cVar3.b(aVar.f847o, aVar.f846n);
                    if (aVar.l) {
                        i19 = aVar.f845m;
                    } else {
                        i19 = cVar3.f32120d.f11573c;
                    }
                    String strP17 = E.a.p(i19);
                    str8 = "top";
                    str9 = TtmlNode.LEFT;
                    if (i15 != 1) {
                        if (!z11) {
                            str9 = TtmlNode.RIGHT;
                        }
                        if (i12 != 0) {
                            str8 = "bottom";
                        }
                        str10 = str8;
                        str11 = str9;
                    } else if (i15 != 2) {
                        if (z11) {
                        }
                        if (i12 != 0) {
                            str9 = TtmlNode.RIGHT;
                        }
                        str11 = str8;
                        str10 = str9;
                    } else {
                        if (z11) {
                            str9 = TtmlNode.RIGHT;
                        }
                        if (i12 != 0) {
                            str8 = "bottom";
                        }
                        str10 = str8;
                        str11 = str9;
                    }
                    if (i15 != 2) {
                        str12 = "height";
                        int i411112 = i14;
                        i14 = i13;
                        i13 = i411112;
                    } else {
                        str12 = "height";
                        int i411113 = i14;
                        i14 = i13;
                        i13 = i411113;
                    }
                    String str2111 = str12;
                    f16 = getContext().getResources().getDisplayMetrics().density;
                    Pattern pattern5 = b.f32106a;
                    charSequence = aVar.f834a;
                    if (charSequence == null) {
                        aVar2 = new b.a(str3, m0.f22823g);
                    } else {
                        if (charSequence instanceof Spanned) {
                            aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                        } else {
                            spanned = (Spanned) charSequence;
                            hashSet = new HashSet();
                            backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                            length = backgroundColorSpanArr.length;
                            i20 = 0;
                            while (i20 < length) {
                                hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                                i20++;
                                backgroundColorSpanArr = backgroundColorSpanArr;
                            }
                            map3 = new HashMap();
                            it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                int iIntValue5 = ((Integer) it2.next()).intValue();
                                String strA5 = F9.c.a(iIntValue5, "bg_");
                                Iterator it9 = it2;
                                int i411114 = i13;
                                String strE6 = C1344j.e(".", strA5, ",.", strA5, " *");
                                String strP18 = E.a.p(iIntValue5);
                                int i411115 = d0.f1720a;
                                Locale locale110 = Locale.US;
                                map3.put(strE6, "background-color:" + strP18 + str2);
                                it2 = it9;
                                i13 = i411114;
                            }
                            i21 = i13;
                            sparseArray = new SparseArray();
                            i22 = 0;
                            spans = spanned.getSpans(0, spanned.length(), Object.class);
                            length2 = spans.length;
                            while (i22 < length2) {
                                Object[] objArr119 = spans;
                                obj2 = objArr119[i22];
                                String str2112 = str2;
                                z12 = obj2 instanceof StrikethroughSpan;
                                if (z12) {
                                    z13 = z12;
                                    strC2 = "<span style='text-decoration:line-through;'>";
                                } else {
                                    z13 = z12;
                                    if (obj2 instanceof ForegroundColorSpan) {
                                        String strP19 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                        int i411116 = d0.f1720a;
                                        Locale locale111 = Locale.US;
                                        strC2 = j.c("<span style='color:", strP19, ";'>");
                                    } else {
                                        length2 = length2;
                                        if (obj2 instanceof BackgroundColorSpan) {
                                            int backgroundColor5 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                            int i411117 = d0.f1720a;
                                            Locale locale112 = Locale.US;
                                            str16 = str3;
                                            strC2 = C1358q.d(backgroundColor5, "<span class='bg_", "'>");
                                        } else {
                                            str16 = str3;
                                            if (obj2 instanceof e) {
                                                strC2 = "<span style='text-combine-upright:all;'>";
                                            } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                if (absoluteSizeSpan.getDip()) {
                                                    size = absoluteSizeSpan.getSize();
                                                } else {
                                                    size = absoluteSizeSpan.getSize() / f16;
                                                }
                                                Object[] objArr1110 = {Float.valueOf(size)};
                                                int i411118 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr1110);
                                            } else if (obj2 instanceof RelativeSizeSpan) {
                                                Object[] objArr1111 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                int i411119 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr1111);
                                            } else if (obj2 instanceof TypefaceSpan) {
                                                family = ((TypefaceSpan) obj2).getFamily();
                                                if (family != null) {
                                                    int i4122 = d0.f1720a;
                                                    Locale locale113 = Locale.US;
                                                    strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                                } else {
                                                    strC2 = null;
                                                }
                                            } else if (obj2 instanceof StyleSpan) {
                                                style = ((StyleSpan) obj2).getStyle();
                                                if (style != 1) {
                                                    strC2 = "<b>";
                                                } else if (style != 2) {
                                                    strC2 = "<i>";
                                                } else if (style != 3) {
                                                    strC2 = null;
                                                } else {
                                                    strC2 = "<b><i>";
                                                }
                                            } else if (obj2 instanceof B3.g) {
                                                i28 = ((B3.g) obj2).f882b;
                                                if (i28 != -1) {
                                                    strC2 = "<ruby style='ruby-position:unset;'>";
                                                } else if (i28 != 1) {
                                                    strC2 = "<ruby style='ruby-position:over;'>";
                                                } else if (i28 != 2) {
                                                    strC2 = null;
                                                } else {
                                                    strC2 = "<ruby style='ruby-position:under;'>";
                                                }
                                            } else if (obj2 instanceof UnderlineSpan) {
                                                strC2 = "<u>";
                                            } else if (obj2 instanceof i) {
                                                iVar = (i) obj2;
                                                i25 = iVar.f886a;
                                                sb3 = new StringBuilder();
                                                i26 = iVar.f887b;
                                                if (i26 != 1) {
                                                    i27 = 2;
                                                    if (i26 == 2) {
                                                        sb3.append("open ");
                                                    }
                                                } else {
                                                    i27 = 2;
                                                    sb3.append("filled ");
                                                }
                                                if (i25 != 0) {
                                                    sb3.append("none");
                                                } else if (i25 != 1) {
                                                    sb3.append("circle");
                                                } else if (i25 != i27) {
                                                    sb3.append("dot");
                                                } else if (i25 != 3) {
                                                    sb3.append("unset");
                                                } else {
                                                    sb3.append("sesame");
                                                }
                                                String string5 = sb3.toString();
                                                if (iVar.f888c != 2) {
                                                    str17 = "over right";
                                                } else {
                                                    str17 = "under left";
                                                }
                                                Object[] objArr1112 = {string5, str17};
                                                int i423 = d0.f1720a;
                                                strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr1112);
                                            } else {
                                                strC2 = null;
                                            }
                                        }
                                    }
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strC2 != null) {
                                        str18.getClass();
                                        b.C0378b c0378b9 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                        cVar = (b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32115a.add(c0378b9);
                                        cVar2 = (b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32116b.add(c0378b9);
                                    }
                                    i22++;
                                    spans = objArr119;
                                    length2 = length2;
                                    f12 = f12;
                                    str2 = str2112;
                                    str3 = str16;
                                    str6 = str6;
                                }
                                str16 = str3;
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strC2 != null) {
                                    str18.getClass();
                                    b.C0378b c0378b10 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                    cVar = (b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32115a.add(c0378b10);
                                    cVar2 = (b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32116b.add(c0378b10);
                                }
                                i22++;
                                spans = objArr119;
                                length2 = length2;
                                f12 = f12;
                                str2 = str2112;
                                str3 = str16;
                                str6 = str6;
                            }
                            str13 = str2;
                            str14 = str3;
                            f17 = f12;
                            str15 = str6;
                            sb2 = new StringBuilder(spanned.length());
                            i23 = 0;
                            i24 = 0;
                            while (i23 < sparseArray.size()) {
                                int iKeyAt5 = sparseArray.keyAt(i23);
                                sb2.append(b.a(spanned.subSequence(i24, iKeyAt5)));
                                b.c cVar8 = (b.c) sparseArray.get(iKeyAt5);
                                Collections.sort(cVar8.f32116b, b.C0378b.f32110f);
                                it3 = cVar8.f32116b.iterator();
                                while (it3.hasNext()) {
                                    sb2.append(((b.C0378b) it3.next()).f32114d);
                                }
                                ArrayList arrayList5 = cVar8.f32115a;
                                Collections.sort(arrayList5, b.C0378b.f32109e);
                                it4 = arrayList5.iterator();
                                while (it4.hasNext()) {
                                    sb2.append(((b.C0378b) it4.next()).f32113c);
                                }
                                i23++;
                                i24 = iKeyAt5;
                            }
                            sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                            aVar2 = new b.a(sb2.toString(), map3);
                        }
                        Integer numValueOf115 = Integer.valueOf(i16);
                        Float fValueOf10 = Float.valueOf(f17);
                        Integer numValueOf116 = Integer.valueOf(i21);
                        Integer numValueOf117 = Integer.valueOf(i14);
                        f18 = aVar.f849q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr1113 = {str21, Float.valueOf(f18)};
                            int i4111110 = d0.f1720a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1113);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf115, str10, fValueOf10, str11, str5, str2111, str219, obj, str2110, strB6, strP17, numValueOf116, numValueOf117, str19));
                        alignment = aVar.f836c;
                        if (alignment == null) {
                            alignment = aVar.f835b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32129a[alignment.ordinal()];
                            if (i29 != 1) {
                                i34 = 2;
                                if (i29 != 2) {
                                    str20 = TtmlNode.CENTER;
                                } else {
                                    str20 = str15;
                                }
                            } else {
                                i34 = 2;
                                str20 = TtmlNode.START;
                            }
                        }
                        sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                        sb4.append(aVar2.f32107a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        cVar3 = this;
                        list2 = list2;
                        i32 = 1;
                        str2 = str13;
                        str3 = str14;
                    }
                    str13 = str2;
                    i21 = i13;
                    str14 = str3;
                    f17 = f12;
                    str15 = TtmlNode.END;
                    Integer numValueOf118 = Integer.valueOf(i16);
                    Float fValueOf11 = Float.valueOf(f17);
                    Integer numValueOf119 = Integer.valueOf(i21);
                    Integer numValueOf1110 = Integer.valueOf(i14);
                    f18 = aVar.f849q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr1114 = {str21, Float.valueOf(f18)};
                        int i4111111 = d0.f1720a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1114);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf118, str10, fValueOf11, str11, str5, str2111, str219, obj, str2110, strB6, strP17, numValueOf119, numValueOf1110, str19));
                    alignment = aVar.f836c;
                    if (alignment == null) {
                        alignment = aVar.f835b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32129a[alignment.ordinal()];
                        if (i29 != 1) {
                            i34 = 2;
                            if (i29 != 2) {
                                str20 = TtmlNode.CENTER;
                            } else {
                                str20 = str15;
                            }
                        } else {
                            i34 = 2;
                            str20 = TtmlNode.START;
                        }
                    }
                    sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                    sb4.append(aVar2.f32107a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    cVar3 = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                } else {
                    i16 = i10;
                    str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - cVar3.f32123g) * 100.0f));
                }
                str5 = str4;
                z10 = false;
                f14 = aVar.f843j;
                if (f14 != -3.4028235E38f) {
                    f15 = f14 * 100.0f;
                } else {
                    f15 = 100.0f;
                }
                String str2113 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                str6 = TtmlNode.END;
                i17 = aVar.f842i;
                if (i17 != 0) {
                    z11 = z10;
                    i18 = 2;
                    if (i17 != 2) {
                        obj = TtmlNode.CENTER;
                    } else {
                        obj = TtmlNode.END;
                    }
                } else {
                    z11 = z10;
                    i18 = 2;
                    obj = TtmlNode.START;
                }
                if (i15 != 1) {
                    str7 = "vertical-rl";
                } else if (i15 != i18) {
                    str7 = "horizontal-tb";
                } else {
                    str7 = "vertical-lr";
                }
                String str2114 = str7;
                String strB7 = cVar3.b(aVar.f847o, aVar.f846n);
                if (aVar.l) {
                    i19 = aVar.f845m;
                } else {
                    i19 = cVar3.f32120d.f11573c;
                }
                String strP110 = E.a.p(i19);
                str8 = "top";
                str9 = TtmlNode.LEFT;
                if (i15 != 1) {
                    if (!z11) {
                        str9 = TtmlNode.RIGHT;
                    }
                    if (i12 != 0) {
                        str8 = "bottom";
                    }
                    str10 = str8;
                    str11 = str9;
                } else if (i15 != 2) {
                    if (z11) {
                    }
                    if (i12 != 0) {
                        str9 = TtmlNode.RIGHT;
                    }
                    str11 = str8;
                    str10 = str9;
                } else {
                    if (z11) {
                        str9 = TtmlNode.RIGHT;
                    }
                    if (i12 != 0) {
                        str8 = "bottom";
                    }
                    str10 = str8;
                    str11 = str9;
                }
                if (i15 != 2) {
                    str12 = "height";
                    int i4111112 = i14;
                    i14 = i13;
                    i13 = i4111112;
                } else {
                    str12 = "height";
                    int i4111113 = i14;
                    i14 = i13;
                    i13 = i4111113;
                }
                String str2115 = str12;
                f16 = getContext().getResources().getDisplayMetrics().density;
                Pattern pattern6 = b.f32106a;
                charSequence = aVar.f834a;
                if (charSequence == null) {
                    aVar2 = new b.a(str3, m0.f22823g);
                } else {
                    if (charSequence instanceof Spanned) {
                        aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                    } else {
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i20 = 0;
                        while (i20 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                            i20++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map3 = new HashMap();
                        it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            int iIntValue6 = ((Integer) it2.next()).intValue();
                            String strA6 = F9.c.a(iIntValue6, "bg_");
                            Iterator it10 = it2;
                            int i4111114 = i13;
                            String strE7 = C1344j.e(".", strA6, ",.", strA6, " *");
                            String strP111 = E.a.p(iIntValue6);
                            int i4111115 = d0.f1720a;
                            Locale locale114 = Locale.US;
                            map3.put(strE7, "background-color:" + strP111 + str2);
                            it2 = it10;
                            i13 = i4111114;
                        }
                        i21 = i13;
                        sparseArray = new SparseArray();
                        i22 = 0;
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        length2 = spans.length;
                        while (i22 < length2) {
                            Object[] objArr1115 = spans;
                            obj2 = objArr1115[i22];
                            String str2116 = str2;
                            z12 = obj2 instanceof StrikethroughSpan;
                            if (z12) {
                                z13 = z12;
                                strC2 = "<span style='text-decoration:line-through;'>";
                            } else {
                                z13 = z12;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    String strP112 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                    int i4111116 = d0.f1720a;
                                    Locale locale115 = Locale.US;
                                    strC2 = j.c("<span style='color:", strP112, ";'>");
                                } else {
                                    length2 = length2;
                                    if (obj2 instanceof BackgroundColorSpan) {
                                        int backgroundColor6 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                        int i4111117 = d0.f1720a;
                                        Locale locale116 = Locale.US;
                                        str16 = str3;
                                        strC2 = C1358q.d(backgroundColor6, "<span class='bg_", "'>");
                                    } else {
                                        str16 = str3;
                                        if (obj2 instanceof e) {
                                            strC2 = "<span style='text-combine-upright:all;'>";
                                        } else if (obj2 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f16;
                                            }
                                            Object[] objArr1116 = {Float.valueOf(size)};
                                            int i4111118 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr1116);
                                        } else if (obj2 instanceof RelativeSizeSpan) {
                                            Object[] objArr1117 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                            int i4111119 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr1117);
                                        } else if (obj2 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj2).getFamily();
                                            if (family != null) {
                                                int i4123 = d0.f1720a;
                                                Locale locale117 = Locale.US;
                                                strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strC2 = null;
                                            }
                                        } else if (obj2 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj2).getStyle();
                                            if (style != 1) {
                                                strC2 = "<b>";
                                            } else if (style != 2) {
                                                strC2 = "<i>";
                                            } else if (style != 3) {
                                                strC2 = null;
                                            } else {
                                                strC2 = "<b><i>";
                                            }
                                        } else if (obj2 instanceof B3.g) {
                                            i28 = ((B3.g) obj2).f882b;
                                            if (i28 != -1) {
                                                strC2 = "<ruby style='ruby-position:unset;'>";
                                            } else if (i28 != 1) {
                                                strC2 = "<ruby style='ruby-position:over;'>";
                                            } else if (i28 != 2) {
                                                strC2 = null;
                                            } else {
                                                strC2 = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj2 instanceof UnderlineSpan) {
                                            strC2 = "<u>";
                                        } else if (obj2 instanceof i) {
                                            iVar = (i) obj2;
                                            i25 = iVar.f886a;
                                            sb3 = new StringBuilder();
                                            i26 = iVar.f887b;
                                            if (i26 != 1) {
                                                i27 = 2;
                                                if (i26 == 2) {
                                                    sb3.append("open ");
                                                }
                                            } else {
                                                i27 = 2;
                                                sb3.append("filled ");
                                            }
                                            if (i25 != 0) {
                                                sb3.append("none");
                                            } else if (i25 != 1) {
                                                sb3.append("circle");
                                            } else if (i25 != i27) {
                                                sb3.append("dot");
                                            } else if (i25 != 3) {
                                                sb3.append("unset");
                                            } else {
                                                sb3.append("sesame");
                                            }
                                            String string6 = sb3.toString();
                                            if (iVar.f888c != 2) {
                                                str17 = "over right";
                                            } else {
                                                str17 = "under left";
                                            }
                                            Object[] objArr1118 = {string6, str17};
                                            int i424 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr1118);
                                        } else {
                                            strC2 = null;
                                        }
                                    }
                                }
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strC2 != null) {
                                    str18.getClass();
                                    b.C0378b c0378b11 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                    cVar = (b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32115a.add(c0378b11);
                                    cVar2 = (b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32116b.add(c0378b11);
                                }
                                i22++;
                                spans = objArr1115;
                                length2 = length2;
                                f12 = f12;
                                str2 = str2116;
                                str3 = str16;
                                str6 = str6;
                            }
                            str16 = str3;
                            str18 = "</span>";
                            if (z13) {
                            }
                            spanStart = spanned.getSpanStart(obj2);
                            spanEnd = spanned.getSpanEnd(obj2);
                            if (strC2 != null) {
                                str18.getClass();
                                b.C0378b c0378b12 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                cVar = (b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32115a.add(c0378b12);
                                cVar2 = (b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32116b.add(c0378b12);
                            }
                            i22++;
                            spans = objArr1115;
                            length2 = length2;
                            f12 = f12;
                            str2 = str2116;
                            str3 = str16;
                            str6 = str6;
                        }
                        str13 = str2;
                        str14 = str3;
                        f17 = f12;
                        str15 = str6;
                        sb2 = new StringBuilder(spanned.length());
                        i23 = 0;
                        i24 = 0;
                        while (i23 < sparseArray.size()) {
                            int iKeyAt6 = sparseArray.keyAt(i23);
                            sb2.append(b.a(spanned.subSequence(i24, iKeyAt6)));
                            b.c cVar9 = (b.c) sparseArray.get(iKeyAt6);
                            Collections.sort(cVar9.f32116b, b.C0378b.f32110f);
                            it3 = cVar9.f32116b.iterator();
                            while (it3.hasNext()) {
                                sb2.append(((b.C0378b) it3.next()).f32114d);
                            }
                            ArrayList arrayList6 = cVar9.f32115a;
                            Collections.sort(arrayList6, b.C0378b.f32109e);
                            it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                sb2.append(((b.C0378b) it4.next()).f32113c);
                            }
                            i23++;
                            i24 = iKeyAt6;
                        }
                        sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                        aVar2 = new b.a(sb2.toString(), map3);
                    }
                    Integer numValueOf1111 = Integer.valueOf(i16);
                    Float fValueOf12 = Float.valueOf(f17);
                    Integer numValueOf1112 = Integer.valueOf(i21);
                    Integer numValueOf1113 = Integer.valueOf(i14);
                    f18 = aVar.f849q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr1119 = {str21, Float.valueOf(f18)};
                        int i41111110 = d0.f1720a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1119);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1111, str10, fValueOf12, str11, str5, str2115, str2113, obj, str2114, strB7, strP110, numValueOf1112, numValueOf1113, str19));
                    alignment = aVar.f836c;
                    if (alignment == null) {
                        alignment = aVar.f835b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32129a[alignment.ordinal()];
                        if (i29 != 1) {
                            i34 = 2;
                            if (i29 != 2) {
                                str20 = TtmlNode.CENTER;
                            } else {
                                str20 = str15;
                            }
                        } else {
                            i34 = 2;
                            str20 = TtmlNode.START;
                        }
                    }
                    sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                    sb4.append(aVar2.f32107a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    cVar3 = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                }
                str13 = str2;
                i21 = i13;
                str14 = str3;
                f17 = f12;
                str15 = TtmlNode.END;
                Integer numValueOf1114 = Integer.valueOf(i16);
                Float fValueOf13 = Float.valueOf(f17);
                Integer numValueOf1115 = Integer.valueOf(i21);
                Integer numValueOf1116 = Integer.valueOf(i14);
                f18 = aVar.f849q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr11110 = {str21, Float.valueOf(f18)};
                    int i41111111 = d0.f1720a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11110);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1114, str10, fValueOf13, str11, str5, str2115, str2113, obj, str2114, strB7, strP110, numValueOf1115, numValueOf1116, str19));
                alignment = aVar.f836c;
                if (alignment == null) {
                    alignment = aVar.f835b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32129a[alignment.ordinal()];
                    if (i29 != 1) {
                        i34 = 2;
                        if (i29 != 2) {
                            str20 = TtmlNode.CENTER;
                        } else {
                            str20 = str15;
                        }
                    } else {
                        i34 = 2;
                        str20 = TtmlNode.START;
                    }
                }
                sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                sb4.append(aVar2.f32107a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                cVar3 = this;
                list2 = list2;
                i32 = 1;
                str2 = str13;
                str3 = str14;
            }
            sb4.append("</div>");
            return sb4.toString();
        }
        f10 = 1.2f;
        key = null;
        str2 = ";";
        str3 = "";
        if (key != null) {
            strC = j.c("font-family: ", key, ";");
        } else if (list != null) {
            strC = j.c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    String str2117 = (String) obj3;
                    this.f11622a.getClass();
                    return str2117.substring(str2117.lastIndexOf(47) + 1, str2117.lastIndexOf(46));
                }
            }).collect(Collectors.joining(",")), ";");
        } else {
            strC = "";
        }
        Object[] objArr1120 = {strP, strB, fValueOf, str, strC};
        int i312 = d0.f1720a;
        sb4.append(String.format(Locale.US, strE, objArr1120));
        list2 = (List) g.a(cVar3.f32119c).stream().map(new L4.c()).collect(Collectors.toList());
        i10 = 0;
        while (i10 < list2.size()) {
            aVar = (B3.a) list2.get(i10);
            i11 = aVar.f842i;
            if (i11 == i34) {
                i12 = i32;
            } else {
                i12 = 0;
            }
            f11 = aVar.f841h;
            if (f11 != -3.4028235E38f) {
                f12 = f11 * 100.0f;
            } else {
                f12 = 50.0f;
            }
            if (i12 != 0) {
                f12 = 100.0f - f12;
            }
            if (i11 != i32) {
                i13 = 0;
            } else {
                i13 = -50;
            }
            f13 = aVar.f838e;
            i14 = -100;
            i15 = aVar.f848p;
            if (f13 != -3.4028235E38f) {
                if (aVar.f839f != i32) {
                    str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                    i30 = aVar.f840g;
                    if (i15 == i32) {
                        if (i30 != i32) {
                            i31 = -50;
                        } else if (i30 != 2) {
                            i31 = 0;
                        } else {
                            i31 = -100;
                        }
                        i16 = i10;
                        i14 = -i31;
                    } else {
                        i16 = i10;
                        if (i30 != i32) {
                            i14 = -50;
                        } else if (i30 != 2) {
                            i14 = 0;
                        }
                    }
                } else {
                    i16 = i10;
                    if (f13 >= 0.0f) {
                        str5 = String.format(Locale.US, "%.2fem", Float.valueOf(f13 * f10));
                        z10 = false;
                    } else {
                        str5 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f13) - 1.0f) * f10));
                        z10 = true;
                    }
                    i14 = 0;
                }
                f14 = aVar.f843j;
                if (f14 != -3.4028235E38f) {
                    f15 = f14 * 100.0f;
                } else {
                    f15 = 100.0f;
                }
                String str2117 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                str6 = TtmlNode.END;
                i17 = aVar.f842i;
                if (i17 != 0) {
                    z11 = z10;
                    i18 = 2;
                    if (i17 != 2) {
                        obj = TtmlNode.CENTER;
                    } else {
                        obj = TtmlNode.END;
                    }
                } else {
                    z11 = z10;
                    i18 = 2;
                    obj = TtmlNode.START;
                }
                if (i15 != 1) {
                    str7 = "vertical-rl";
                } else if (i15 != i18) {
                    str7 = "horizontal-tb";
                } else {
                    str7 = "vertical-lr";
                }
                String str2118 = str7;
                String strB8 = cVar3.b(aVar.f847o, aVar.f846n);
                if (aVar.l) {
                    i19 = aVar.f845m;
                } else {
                    i19 = cVar3.f32120d.f11573c;
                }
                String strP113 = E.a.p(i19);
                str8 = "top";
                str9 = TtmlNode.LEFT;
                if (i15 != 1) {
                    if (!z11) {
                        str9 = TtmlNode.RIGHT;
                    }
                    if (i12 != 0) {
                        str8 = "bottom";
                    }
                    str10 = str8;
                    str11 = str9;
                } else if (i15 != 2) {
                    if (z11) {
                    }
                    if (i12 != 0) {
                        str9 = TtmlNode.RIGHT;
                    }
                    str11 = str8;
                    str10 = str9;
                } else {
                    if (z11) {
                        str9 = TtmlNode.RIGHT;
                    }
                    if (i12 != 0) {
                        str8 = "bottom";
                    }
                    str10 = str8;
                    str11 = str9;
                }
                if (i15 != 2) {
                    str12 = "height";
                    int i41111112 = i14;
                    i14 = i13;
                    i13 = i41111112;
                } else {
                    str12 = "height";
                    int i41111113 = i14;
                    i14 = i13;
                    i13 = i41111113;
                }
                String str2119 = str12;
                f16 = getContext().getResources().getDisplayMetrics().density;
                Pattern pattern7 = b.f32106a;
                charSequence = aVar.f834a;
                if (charSequence == null) {
                    aVar2 = new b.a(str3, m0.f22823g);
                } else {
                    if (charSequence instanceof Spanned) {
                        aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                    } else {
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i20 = 0;
                        while (i20 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                            i20++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map3 = new HashMap();
                        it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            int iIntValue7 = ((Integer) it2.next()).intValue();
                            String strA7 = F9.c.a(iIntValue7, "bg_");
                            Iterator it11 = it2;
                            int i41111114 = i13;
                            String strE8 = C1344j.e(".", strA7, ",.", strA7, " *");
                            String strP114 = E.a.p(iIntValue7);
                            int i41111115 = d0.f1720a;
                            Locale locale118 = Locale.US;
                            map3.put(strE8, "background-color:" + strP114 + str2);
                            it2 = it11;
                            i13 = i41111114;
                        }
                        i21 = i13;
                        sparseArray = new SparseArray();
                        i22 = 0;
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        length2 = spans.length;
                        while (i22 < length2) {
                            Object[] objArr11111 = spans;
                            obj2 = objArr11111[i22];
                            String str21110 = str2;
                            z12 = obj2 instanceof StrikethroughSpan;
                            if (z12) {
                                z13 = z12;
                                strC2 = "<span style='text-decoration:line-through;'>";
                            } else {
                                z13 = z12;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    String strP115 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                    int i41111116 = d0.f1720a;
                                    Locale locale119 = Locale.US;
                                    strC2 = j.c("<span style='color:", strP115, ";'>");
                                } else {
                                    length2 = length2;
                                    if (obj2 instanceof BackgroundColorSpan) {
                                        int backgroundColor7 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                        int i41111117 = d0.f1720a;
                                        Locale locale1110 = Locale.US;
                                        str16 = str3;
                                        strC2 = C1358q.d(backgroundColor7, "<span class='bg_", "'>");
                                    } else {
                                        str16 = str3;
                                        if (obj2 instanceof e) {
                                            strC2 = "<span style='text-combine-upright:all;'>";
                                        } else if (obj2 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f16;
                                            }
                                            Object[] objArr11112 = {Float.valueOf(size)};
                                            int i41111118 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr11112);
                                        } else if (obj2 instanceof RelativeSizeSpan) {
                                            Object[] objArr11113 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                            int i41111119 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11113);
                                        } else if (obj2 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj2).getFamily();
                                            if (family != null) {
                                                int i4124 = d0.f1720a;
                                                Locale locale1111 = Locale.US;
                                                strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strC2 = null;
                                            }
                                        } else if (obj2 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj2).getStyle();
                                            if (style != 1) {
                                                strC2 = "<b>";
                                            } else if (style != 2) {
                                                strC2 = "<i>";
                                            } else if (style != 3) {
                                                strC2 = null;
                                            } else {
                                                strC2 = "<b><i>";
                                            }
                                        } else if (obj2 instanceof B3.g) {
                                            i28 = ((B3.g) obj2).f882b;
                                            if (i28 != -1) {
                                                strC2 = "<ruby style='ruby-position:unset;'>";
                                            } else if (i28 != 1) {
                                                strC2 = "<ruby style='ruby-position:over;'>";
                                            } else if (i28 != 2) {
                                                strC2 = null;
                                            } else {
                                                strC2 = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj2 instanceof UnderlineSpan) {
                                            strC2 = "<u>";
                                        } else if (obj2 instanceof i) {
                                            iVar = (i) obj2;
                                            i25 = iVar.f886a;
                                            sb3 = new StringBuilder();
                                            i26 = iVar.f887b;
                                            if (i26 != 1) {
                                                i27 = 2;
                                                if (i26 == 2) {
                                                    sb3.append("open ");
                                                }
                                            } else {
                                                i27 = 2;
                                                sb3.append("filled ");
                                            }
                                            if (i25 != 0) {
                                                sb3.append("none");
                                            } else if (i25 != 1) {
                                                sb3.append("circle");
                                            } else if (i25 != i27) {
                                                sb3.append("dot");
                                            } else if (i25 != 3) {
                                                sb3.append("unset");
                                            } else {
                                                sb3.append("sesame");
                                            }
                                            String string7 = sb3.toString();
                                            if (iVar.f888c != 2) {
                                                str17 = "over right";
                                            } else {
                                                str17 = "under left";
                                            }
                                            Object[] objArr11114 = {string7, str17};
                                            int i425 = d0.f1720a;
                                            strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr11114);
                                        } else {
                                            strC2 = null;
                                        }
                                    }
                                }
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strC2 != null) {
                                    str18.getClass();
                                    b.C0378b c0378b13 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                    cVar = (b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32115a.add(c0378b13);
                                    cVar2 = (b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32116b.add(c0378b13);
                                }
                                i22++;
                                spans = objArr11111;
                                length2 = length2;
                                f12 = f12;
                                str2 = str21110;
                                str3 = str16;
                                str6 = str6;
                            }
                            str16 = str3;
                            str18 = "</span>";
                            if (z13) {
                            }
                            spanStart = spanned.getSpanStart(obj2);
                            spanEnd = spanned.getSpanEnd(obj2);
                            if (strC2 != null) {
                                str18.getClass();
                                b.C0378b c0378b14 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                cVar = (b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32115a.add(c0378b14);
                                cVar2 = (b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32116b.add(c0378b14);
                            }
                            i22++;
                            spans = objArr11111;
                            length2 = length2;
                            f12 = f12;
                            str2 = str21110;
                            str3 = str16;
                            str6 = str6;
                        }
                        str13 = str2;
                        str14 = str3;
                        f17 = f12;
                        str15 = str6;
                        sb2 = new StringBuilder(spanned.length());
                        i23 = 0;
                        i24 = 0;
                        while (i23 < sparseArray.size()) {
                            int iKeyAt7 = sparseArray.keyAt(i23);
                            sb2.append(b.a(spanned.subSequence(i24, iKeyAt7)));
                            b.c cVar10 = (b.c) sparseArray.get(iKeyAt7);
                            Collections.sort(cVar10.f32116b, b.C0378b.f32110f);
                            it3 = cVar10.f32116b.iterator();
                            while (it3.hasNext()) {
                                sb2.append(((b.C0378b) it3.next()).f32114d);
                            }
                            ArrayList arrayList7 = cVar10.f32115a;
                            Collections.sort(arrayList7, b.C0378b.f32109e);
                            it4 = arrayList7.iterator();
                            while (it4.hasNext()) {
                                sb2.append(((b.C0378b) it4.next()).f32113c);
                            }
                            i23++;
                            i24 = iKeyAt7;
                        }
                        sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                        aVar2 = new b.a(sb2.toString(), map3);
                    }
                    Integer numValueOf1117 = Integer.valueOf(i16);
                    Float fValueOf14 = Float.valueOf(f17);
                    Integer numValueOf1118 = Integer.valueOf(i21);
                    Integer numValueOf1119 = Integer.valueOf(i14);
                    f18 = aVar.f849q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr11115 = {str21, Float.valueOf(f18)};
                        int i411111110 = d0.f1720a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11115);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1117, str10, fValueOf14, str11, str5, str2119, str2117, obj, str2118, strB8, strP113, numValueOf1118, numValueOf1119, str19));
                    alignment = aVar.f836c;
                    if (alignment == null) {
                        alignment = aVar.f835b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32129a[alignment.ordinal()];
                        if (i29 != 1) {
                            i34 = 2;
                            if (i29 != 2) {
                                str20 = TtmlNode.CENTER;
                            } else {
                                str20 = str15;
                            }
                        } else {
                            i34 = 2;
                            str20 = TtmlNode.START;
                        }
                    }
                    sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                    sb4.append(aVar2.f32107a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    cVar3 = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                }
                str13 = str2;
                i21 = i13;
                str14 = str3;
                f17 = f12;
                str15 = TtmlNode.END;
                Integer numValueOf11110 = Integer.valueOf(i16);
                Float fValueOf15 = Float.valueOf(f17);
                Integer numValueOf11111 = Integer.valueOf(i21);
                Integer numValueOf11112 = Integer.valueOf(i14);
                f18 = aVar.f849q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr11116 = {str21, Float.valueOf(f18)};
                    int i411111111 = d0.f1720a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11116);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11110, str10, fValueOf15, str11, str5, str2119, str2117, obj, str2118, strB8, strP113, numValueOf11111, numValueOf11112, str19));
                alignment = aVar.f836c;
                if (alignment == null) {
                    alignment = aVar.f835b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32129a[alignment.ordinal()];
                    if (i29 != 1) {
                        i34 = 2;
                        if (i29 != 2) {
                            str20 = TtmlNode.CENTER;
                        } else {
                            str20 = str15;
                        }
                    } else {
                        i34 = 2;
                        str20 = TtmlNode.START;
                    }
                }
                sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                sb4.append(aVar2.f32107a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                cVar3 = this;
                list2 = list2;
                i32 = 1;
                str2 = str13;
                str3 = str14;
            } else {
                i16 = i10;
                str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - cVar3.f32123g) * 100.0f));
            }
            str5 = str4;
            z10 = false;
            f14 = aVar.f843j;
            if (f14 != -3.4028235E38f) {
                f15 = f14 * 100.0f;
            } else {
                f15 = 100.0f;
            }
            String str21111 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
            str6 = TtmlNode.END;
            i17 = aVar.f842i;
            if (i17 != 0) {
                z11 = z10;
                i18 = 2;
                if (i17 != 2) {
                    obj = TtmlNode.CENTER;
                } else {
                    obj = TtmlNode.END;
                }
            } else {
                z11 = z10;
                i18 = 2;
                obj = TtmlNode.START;
            }
            if (i15 != 1) {
                str7 = "vertical-rl";
            } else if (i15 != i18) {
                str7 = "horizontal-tb";
            } else {
                str7 = "vertical-lr";
            }
            String str21112 = str7;
            String strB9 = cVar3.b(aVar.f847o, aVar.f846n);
            if (aVar.l) {
                i19 = aVar.f845m;
            } else {
                i19 = cVar3.f32120d.f11573c;
            }
            String strP116 = E.a.p(i19);
            str8 = "top";
            str9 = TtmlNode.LEFT;
            if (i15 != 1) {
                if (!z11) {
                    str9 = TtmlNode.RIGHT;
                }
                if (i12 != 0) {
                    str8 = "bottom";
                }
                str10 = str8;
                str11 = str9;
            } else if (i15 != 2) {
                if (z11) {
                }
                if (i12 != 0) {
                    str9 = TtmlNode.RIGHT;
                }
                str11 = str8;
                str10 = str9;
            } else {
                if (z11) {
                    str9 = TtmlNode.RIGHT;
                }
                if (i12 != 0) {
                    str8 = "bottom";
                }
                str10 = str8;
                str11 = str9;
            }
            if (i15 != 2) {
                str12 = "height";
                int i411111112 = i14;
                i14 = i13;
                i13 = i411111112;
            } else {
                str12 = "height";
                int i411111113 = i14;
                i14 = i13;
                i13 = i411111113;
            }
            String str21113 = str12;
            f16 = getContext().getResources().getDisplayMetrics().density;
            Pattern pattern8 = b.f32106a;
            charSequence = aVar.f834a;
            if (charSequence == null) {
                aVar2 = new b.a(str3, m0.f22823g);
            } else {
                if (charSequence instanceof Spanned) {
                    aVar2 = new b.a(b.a(charSequence), m0.f22823g);
                } else {
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    length = backgroundColorSpanArr.length;
                    i20 = 0;
                    while (i20 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i20].getBackgroundColor()));
                        i20++;
                        backgroundColorSpanArr = backgroundColorSpanArr;
                    }
                    map3 = new HashMap();
                    it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        int iIntValue8 = ((Integer) it2.next()).intValue();
                        String strA8 = F9.c.a(iIntValue8, "bg_");
                        Iterator it12 = it2;
                        int i411111114 = i13;
                        String strE9 = C1344j.e(".", strA8, ",.", strA8, " *");
                        String strP117 = E.a.p(iIntValue8);
                        int i411111115 = d0.f1720a;
                        Locale locale1112 = Locale.US;
                        map3.put(strE9, "background-color:" + strP117 + str2);
                        it2 = it12;
                        i13 = i411111114;
                    }
                    i21 = i13;
                    sparseArray = new SparseArray();
                    i22 = 0;
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    length2 = spans.length;
                    while (i22 < length2) {
                        Object[] objArr11117 = spans;
                        obj2 = objArr11117[i22];
                        String str21114 = str2;
                        z12 = obj2 instanceof StrikethroughSpan;
                        if (z12) {
                            z13 = z12;
                            strC2 = "<span style='text-decoration:line-through;'>";
                        } else {
                            z13 = z12;
                            if (obj2 instanceof ForegroundColorSpan) {
                                String strP118 = E.a.p(((ForegroundColorSpan) obj2).getForegroundColor());
                                int i411111116 = d0.f1720a;
                                Locale locale1113 = Locale.US;
                                strC2 = j.c("<span style='color:", strP118, ";'>");
                            } else {
                                length2 = length2;
                                if (obj2 instanceof BackgroundColorSpan) {
                                    int backgroundColor8 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                    int i411111117 = d0.f1720a;
                                    Locale locale1114 = Locale.US;
                                    str16 = str3;
                                    strC2 = C1358q.d(backgroundColor8, "<span class='bg_", "'>");
                                } else {
                                    str16 = str3;
                                    if (obj2 instanceof e) {
                                        strC2 = "<span style='text-combine-upright:all;'>";
                                    } else if (obj2 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f16;
                                        }
                                        Object[] objArr11118 = {Float.valueOf(size)};
                                        int i411111118 = d0.f1720a;
                                        strC2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr11118);
                                    } else if (obj2 instanceof RelativeSizeSpan) {
                                        Object[] objArr11119 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                        int i411111119 = d0.f1720a;
                                        strC2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11119);
                                    } else if (obj2 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj2).getFamily();
                                        if (family != null) {
                                            int i4125 = d0.f1720a;
                                            Locale locale1115 = Locale.US;
                                            strC2 = j.c("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strC2 = null;
                                        }
                                    } else if (obj2 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj2).getStyle();
                                        if (style != 1) {
                                            strC2 = "<b>";
                                        } else if (style != 2) {
                                            strC2 = "<i>";
                                        } else if (style != 3) {
                                            strC2 = null;
                                        } else {
                                            strC2 = "<b><i>";
                                        }
                                    } else if (obj2 instanceof B3.g) {
                                        i28 = ((B3.g) obj2).f882b;
                                        if (i28 != -1) {
                                            strC2 = "<ruby style='ruby-position:unset;'>";
                                        } else if (i28 != 1) {
                                            strC2 = "<ruby style='ruby-position:over;'>";
                                        } else if (i28 != 2) {
                                            strC2 = null;
                                        } else {
                                            strC2 = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj2 instanceof UnderlineSpan) {
                                        strC2 = "<u>";
                                    } else if (obj2 instanceof i) {
                                        iVar = (i) obj2;
                                        i25 = iVar.f886a;
                                        sb3 = new StringBuilder();
                                        i26 = iVar.f887b;
                                        if (i26 != 1) {
                                            i27 = 2;
                                            if (i26 == 2) {
                                                sb3.append("open ");
                                            }
                                        } else {
                                            i27 = 2;
                                            sb3.append("filled ");
                                        }
                                        if (i25 != 0) {
                                            sb3.append("none");
                                        } else if (i25 != 1) {
                                            sb3.append("circle");
                                        } else if (i25 != i27) {
                                            sb3.append("dot");
                                        } else if (i25 != 3) {
                                            sb3.append("unset");
                                        } else {
                                            sb3.append("sesame");
                                        }
                                        String string8 = sb3.toString();
                                        if (iVar.f888c != 2) {
                                            str17 = "over right";
                                        } else {
                                            str17 = "under left";
                                        }
                                        Object[] objArr111110 = {string8, str17};
                                        int i426 = d0.f1720a;
                                        strC2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr111110);
                                    } else {
                                        strC2 = null;
                                    }
                                }
                            }
                            str18 = "</span>";
                            if (z13) {
                            }
                            spanStart = spanned.getSpanStart(obj2);
                            spanEnd = spanned.getSpanEnd(obj2);
                            if (strC2 != null) {
                                str18.getClass();
                                b.C0378b c0378b15 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                                cVar = (b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32115a.add(c0378b15);
                                cVar2 = (b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32116b.add(c0378b15);
                            }
                            i22++;
                            spans = objArr11117;
                            length2 = length2;
                            f12 = f12;
                            str2 = str21114;
                            str3 = str16;
                            str6 = str6;
                        }
                        str16 = str3;
                        str18 = "</span>";
                        if (z13) {
                        }
                        spanStart = spanned.getSpanStart(obj2);
                        spanEnd = spanned.getSpanEnd(obj2);
                        if (strC2 != null) {
                            str18.getClass();
                            b.C0378b c0378b16 = new b.C0378b(spanStart, spanEnd, strC2, str18);
                            cVar = (b.c) sparseArray.get(spanStart);
                            if (cVar == null) {
                                cVar = new b.c();
                                sparseArray.put(spanStart, cVar);
                            }
                            cVar.f32115a.add(c0378b16);
                            cVar2 = (b.c) sparseArray.get(spanEnd);
                            if (cVar2 == null) {
                                cVar2 = new b.c();
                                sparseArray.put(spanEnd, cVar2);
                            }
                            cVar2.f32116b.add(c0378b16);
                        }
                        i22++;
                        spans = objArr11117;
                        length2 = length2;
                        f12 = f12;
                        str2 = str21114;
                        str3 = str16;
                        str6 = str6;
                    }
                    str13 = str2;
                    str14 = str3;
                    f17 = f12;
                    str15 = str6;
                    sb2 = new StringBuilder(spanned.length());
                    i23 = 0;
                    i24 = 0;
                    while (i23 < sparseArray.size()) {
                        int iKeyAt8 = sparseArray.keyAt(i23);
                        sb2.append(b.a(spanned.subSequence(i24, iKeyAt8)));
                        b.c cVar11 = (b.c) sparseArray.get(iKeyAt8);
                        Collections.sort(cVar11.f32116b, b.C0378b.f32110f);
                        it3 = cVar11.f32116b.iterator();
                        while (it3.hasNext()) {
                            sb2.append(((b.C0378b) it3.next()).f32114d);
                        }
                        ArrayList arrayList8 = cVar11.f32115a;
                        Collections.sort(arrayList8, b.C0378b.f32109e);
                        it4 = arrayList8.iterator();
                        while (it4.hasNext()) {
                            sb2.append(((b.C0378b) it4.next()).f32113c);
                        }
                        i23++;
                        i24 = iKeyAt8;
                    }
                    sb2.append(b.a(spanned.subSequence(i24, spanned.length())));
                    aVar2 = new b.a(sb2.toString(), map3);
                }
                Integer numValueOf11113 = Integer.valueOf(i16);
                Float fValueOf16 = Float.valueOf(f17);
                Integer numValueOf11114 = Integer.valueOf(i21);
                Integer numValueOf11115 = Integer.valueOf(i14);
                f18 = aVar.f849q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr111111 = {str21, Float.valueOf(f18)};
                    int i4111111110 = d0.f1720a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111111);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11113, str10, fValueOf16, str11, str5, str21113, str21111, obj, str21112, strB9, strP116, numValueOf11114, numValueOf11115, str19));
                alignment = aVar.f836c;
                if (alignment == null) {
                    alignment = aVar.f835b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32129a[alignment.ordinal()];
                    if (i29 != 1) {
                        i34 = 2;
                        if (i29 != 2) {
                            str20 = TtmlNode.CENTER;
                        } else {
                            str20 = str15;
                        }
                    } else {
                        i34 = 2;
                        str20 = TtmlNode.START;
                    }
                }
                sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
                sb4.append(aVar2.f32107a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                cVar3 = this;
                list2 = list2;
                i32 = 1;
                str2 = str13;
                str3 = str14;
            }
            str13 = str2;
            i21 = i13;
            str14 = str3;
            f17 = f12;
            str15 = TtmlNode.END;
            Integer numValueOf11116 = Integer.valueOf(i16);
            Float fValueOf17 = Float.valueOf(f17);
            Integer numValueOf11117 = Integer.valueOf(i21);
            Integer numValueOf11118 = Integer.valueOf(i14);
            f18 = aVar.f849q;
            if (f18 != 0.0f) {
                if (i15 != 2) {
                    str21 = "skewY";
                } else {
                    str21 = "skewY";
                }
                Object[] objArr111112 = {str21, Float.valueOf(f18)};
                int i4111111111 = d0.f1720a;
                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111112);
            } else {
                str19 = str14;
            }
            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11116, str10, fValueOf17, str11, str5, str21113, str21111, obj, str21112, strB9, strP116, numValueOf11117, numValueOf11118, str19));
            alignment = aVar.f836c;
            if (alignment == null) {
                alignment = aVar.f835b;
            }
            if (alignment == null) {
                str20 = TtmlNode.CENTER;
                i34 = 2;
            } else {
                i29 = a.f32129a[alignment.ordinal()];
                if (i29 != 1) {
                    i34 = 2;
                    if (i29 != 2) {
                        str20 = TtmlNode.CENTER;
                    } else {
                        str20 = str15;
                    }
                } else {
                    i34 = 2;
                    str20 = TtmlNode.START;
                }
            }
            sb4.append("<span class='default_bg' style='display:inline-block;text-align:" + str20 + ";'>");
            sb4.append(aVar2.f32107a);
            sb4.append("</span></div>");
            i10 = i16 + 1;
            cVar3 = this;
            list2 = list2;
            i32 = 1;
            str2 = str13;
            str3 = str14;
        }
        sb4.append("</div>");
        return sb4.toString();
    }

    public final void d() {
        this.f32118b.evaluateJavascript("(function() { document.body.innerHTML = '" + c().replace("\\", "\\\\").replace("'", "\\'").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r") + "';})()", null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f32119c.isEmpty()) {
            return;
        }
        d();
    }
}
