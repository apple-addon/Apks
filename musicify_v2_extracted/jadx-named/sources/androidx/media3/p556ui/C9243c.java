package androidx.media3.p556ui;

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
import com.google.android.exoplayer2.C16311C;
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
import p006A6.C0087m;
import p025B3.C0229a;
import p025B3.C0233e;
import p025B3.C0235g;
import p025B3.C0237i;
import p047C3.C0519d0;
import p047C3.C0550x;
import p087E.C0911a;
import p118F9.C1357c;
import p118F9.C1364j;
import p174I3.C2212d;
import p195J3.C2505j;
import p195J3.C2519q;
import p238L4.C3460b;
import p238L4.C3461c;
import p238L4.C3465g;
import p238L4.C3470l;
import p238L4.C3473o;
import p238L4.C3474p;
import p238L4.C3476r;
import p399T1.C6263a;
import p434Uf.C6811m0;

/* JADX INFO: renamed from: androidx.media3.ui.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9243c extends FrameLayout implements SubtitleView.InterfaceC9238a {

    /* JADX INFO: renamed from: a */
    public final C9241a f32600a;

    /* JADX INFO: renamed from: b */
    public final C3476r f32601b;

    /* JADX INFO: renamed from: c */
    public List<C0229a> f32602c;

    /* JADX INFO: renamed from: d */
    public C3460b f32603d;

    /* JADX INFO: renamed from: e */
    public List<String> f32604e;

    /* JADX INFO: renamed from: f */
    public float f32605f;

    /* JADX INFO: renamed from: g */
    public float f32606g;

    /* JADX INFO: renamed from: h */
    public float f32607h;

    /* JADX INFO: renamed from: j */
    public float f32608j;

    /* JADX INFO: renamed from: k */
    public float f32609k;

    /* JADX INFO: renamed from: l */
    public float f32610l;

    /* JADX INFO: renamed from: x */
    public float f32611x;

    /* JADX INFO: renamed from: y */
    public boolean f32612y;

    /* JADX INFO: renamed from: androidx.media3.ui.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32613a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f32613a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32613a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32613a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C9243c(Context context) {
        super(context, null);
        this.f32612y = true;
        this.f32602c = Collections.EMPTY_LIST;
        this.f32603d = C3460b.f11702g;
        this.f32605f = 0.0533f;
        this.f32606g = 0.2f;
        C9241a c9241a = new C9241a(context);
        this.f32600a = c9241a;
        C3476r c3476r = new C3476r(context, null);
        this.f32601b = c3476r;
        c3476r.setBackgroundColor(0);
        c3476r.getSettings().setJavaScriptEnabled(true);
        addView(c9241a);
        addView(c3476r);
    }

    @Override // androidx.media3.p556ui.SubtitleView.InterfaceC9238a
    /* JADX INFO: renamed from: a */
    public final void mo13042a(List list, C3460b c3460b, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        ArrayList arrayList;
        boolean z10 = this.f32612y || !Objects.equals(this.f32603d, c3460b) || !Objects.equals(this.f32604e, list2) || Math.abs(this.f32605f - f10) > 1.0E-4f || Math.abs(this.f32606g - f11) > 1.0E-4f || Math.abs(this.f32607h - f12) > 1.0E-4f || Math.abs(this.f32608j - f13) > 1.0E-4f || Math.abs(this.f32609k - f14) > 1.0E-4f || Math.abs(this.f32610l - f15) > 1.0E-4f || Math.abs(this.f32611x - f16) > 1.0E-4f;
        this.f32603d = c3460b;
        this.f32604e = list2;
        this.f32605f = f10;
        this.f32606g = f11;
        this.f32607h = f12;
        this.f32608j = f13;
        this.f32609k = f14;
        this.f32610l = f15;
        this.f32611x = f16;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i10 = 0;
        while (i10 < list.size()) {
            C0229a c0229a = (C0229a) list.get(i10);
            boolean z11 = z10;
            if (c0229a.f816d != null) {
                arrayList2.add(c0229a);
            } else {
                arrayList3.add(c0229a);
            }
            i10++;
            z10 = z11;
        }
        boolean z12 = z10;
        if (this.f32602c.isEmpty() && arrayList3.isEmpty()) {
            arrayList = arrayList2;
        } else {
            this.f32602c = arrayList3;
            if (z12) {
                this.f32612y = false;
                StringBuilder sb2 = new StringBuilder("<html><head><style>.default_bg{");
                Object[] objArr = {Float.valueOf(this.f32611x), Float.valueOf(this.f32609k), Float.valueOf(this.f32608j), Float.valueOf(this.f32610l), Float.valueOf(this.f32607h), C0911a.m1583p(this.f32603d.f11704b)};
                int i11 = C0519d0.f1713a;
                sb2.append(String.format(Locale.US, "border-radius:%.2fpx;padding: %.2fpx %.2fpx %.2fpx %.2fpx;background-color:%s;", objArr));
                sb2.append("}");
                List<String> list3 = this.f32604e;
                StringBuilder sb3 = new StringBuilder();
                if (list3 != null) {
                    for (String str : list3) {
                        ArrayList arrayList4 = arrayList2;
                        String strSubstring = str.substring(str.lastIndexOf(47) + 1, str.lastIndexOf(46));
                        sb3.append("@font-face { font-family: ");
                        sb3.append(strSubstring);
                        C6263a.m8587a(sb3, "; src: url(\"", str, "\");}");
                        arrayList2 = arrayList4;
                    }
                }
                arrayList = arrayList2;
                sb2.append(sb3.toString());
                sb2.append("</style></head><body>");
                sb2.append(m13047c());
                sb2.append("</body></html>");
                this.f32601b.loadDataWithBaseURL(null, sb2.toString(), "text/html", C16311C.UTF8_NAME, null);
            } else {
                arrayList = arrayList2;
                m13048d();
            }
        }
        this.f32600a.mo13042a(arrayList, c3460b, list2, f10, f11, f12, f13, f14, f15, f16);
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public final String m13046b(float f10, int i10) {
        float fM5398b = C3470l.m5398b(i10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom(), f10);
        if (fM5398b == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fM5398b / getContext().getResources().getDisplayMetrics().density)};
        int i11 = C0519d0.f1713a;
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
    /* JADX INFO: renamed from: c */
    public final String m13047c() {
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
        String strM2297c;
        List list2;
        int i10;
        C0229a c0229a;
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
        C9242b.a aVar;
        Iterator it3;
        Iterator it4;
        Object obj2;
        boolean z12;
        boolean z13;
        String str16;
        C0237i c0237i;
        int i25;
        StringBuilder sb3;
        int i26;
        int i27;
        String str17;
        String strM2297c2;
        int i28;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size;
        String str18;
        int spanStart;
        int spanEnd;
        C9242b.c cVar;
        C9242b.c cVar2;
        float f18;
        String str19;
        Layout.Alignment alignment;
        int i29;
        String str20;
        String str21;
        int i30;
        int i31;
        final C9243c c9243c = this;
        int i32 = 1;
        boolean zAnyMatch = c9243c.f32602c.stream().anyMatch(new C3474p());
        String str22 = zAnyMatch ? "0" : "5";
        float f19 = zAnyMatch ? 0.0533f : c9243c.f32605f;
        StringBuilder sb4 = new StringBuilder();
        String strM3578e = C2212d.m3578e(C0087m.m226b("<div style='-webkit-user-select:none;position:fixed;top:", str22, "%%;bottom:", str22, "%%;left:"), str22, "%%;right:", str22, "%%;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;%s'>");
        String strM1583p = C0911a.m1583p(c9243c.f32603d.f11703a);
        String strM13046b = c9243c.m13046b(f19, 0);
        Float fValueOf = Float.valueOf(1.2f);
        C3460b c3460b = c9243c.f32603d;
        int i33 = c3460b.f11706d;
        int i34 = 2;
        int i35 = c3460b.f11707e;
        if (i33 == 1) {
            Object[] objArr = {C0911a.m1583p(i35)};
            int i36 = C0519d0.f1713a;
            strConcat = String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i33 == 2) {
            String strM1583p2 = C0911a.m1583p(i35);
            int i37 = C0519d0.f1713a;
            Locale locale = Locale.US;
            strConcat = "0.1em 0.12em 0.15em ".concat(strM1583p2);
        } else {
            if (i33 != 3) {
                if (i33 != 4) {
                    str = "unset";
                } else {
                    String strM1583p3 = C0911a.m1583p(i35);
                    int i38 = C0519d0.f1713a;
                    Locale locale2 = Locale.US;
                    strConcat = "-0.05em -0.05em 0.15em ".concat(strM1583p3);
                }
                typeface = c9243c.f32603d.f11708f;
                list = c9243c.f32604e;
                if (typeface == null) {
                    f10 = 1.2f;
                    if (Build.VERSION.SDK_INT >= 34) {
                        key = typeface.getSystemFontFamilyName();
                    } else {
                        try {
                            if (C3473o.f11755a == null) {
                                Typeface typeface2 = Typeface.DEFAULT;
                                Field declaredField = Typeface.class.getDeclaredField("sSystemFontMap");
                                declaredField.setAccessible(true);
                                map2 = (Map) declaredField.get(typeface2);
                                C3473o.f11755a = map2;
                                if (map2 != null) {
                                    for (Map.Entry<String, Typeface> entry : map2.entrySet()) {
                                        C0550x.m1057b(entry.getKey() + " -> " + entry.getValue());
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            C0550x.m1057b("Error getting system font map via reflection " + e10);
                        }
                        map = C3473o.f11755a;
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
                        strM2297c = C1364j.m2297c("font-family: ", key, ";");
                    } else if (list != null) {
                        strM2297c = C1364j.m2297c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                String str23 = (String) obj3;
                                this.f11756a.getClass();
                                return str23.substring(str23.lastIndexOf(47) + 1, str23.lastIndexOf(46));
                            }
                        }).collect(Collectors.joining(",")), ";");
                    } else {
                        strM2297c = "";
                    }
                    Object[] objArr2 = {strM1583p, strM13046b, fValueOf, str, strM2297c};
                    int i39 = C0519d0.f1713a;
                    sb4.append(String.format(Locale.US, strM3578e, objArr2));
                    list2 = (List) C3465g.m5390a(c9243c.f32602c).stream().map(new C3461c()).collect(Collectors.toList());
                    i10 = 0;
                    while (i10 < list2.size()) {
                        c0229a = (C0229a) list2.get(i10);
                        i11 = c0229a.f821i;
                        if (i11 == i34) {
                            i12 = i32;
                        } else {
                            i12 = 0;
                        }
                        f11 = c0229a.f820h;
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
                        f13 = c0229a.f817e;
                        i14 = -100;
                        i15 = c0229a.f828p;
                        if (f13 != -3.4028235E38f) {
                            if (c0229a.f818f != i32) {
                                str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                                i30 = c0229a.f819g;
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
                            f14 = c0229a.f822j;
                            if (f14 != -3.4028235E38f) {
                                f15 = f14 * 100.0f;
                            } else {
                                f15 = 100.0f;
                            }
                            String str23 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                            str6 = TtmlNode.END;
                            i17 = c0229a.f821i;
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
                            String strM13046b2 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                            if (c0229a.f824l) {
                                i19 = c0229a.f825m;
                            } else {
                                i19 = c9243c.f32603d.f11705c;
                            }
                            String strM1583p4 = C0911a.m1583p(i19);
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
                            Pattern pattern = C9242b.f32589a;
                            charSequence = c0229a.f813a;
                            if (charSequence == null) {
                                aVar = new C9242b.a(str3, C6811m0.f23115g);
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
                                        String strM2282a = C1357c.m2282a(iIntValue, "bg_");
                                        Iterator it5 = it2;
                                        int i41 = i13;
                                        String strM3999e = C2505j.m3999e(".", strM2282a, ",.", strM2282a, " *");
                                        String strM1583p5 = C0911a.m1583p(iIntValue);
                                        int i42 = C0519d0.f1713a;
                                        Locale locale3 = Locale.US;
                                        map3.put(strM3999e, "background-color:" + strM1583p5 + str2);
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
                                            strM2297c2 = "<span style='text-decoration:line-through;'>";
                                        } else {
                                            z13 = z12;
                                            if (obj2 instanceof ForegroundColorSpan) {
                                                String strM1583p6 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                                int i43 = C0519d0.f1713a;
                                                Locale locale4 = Locale.US;
                                                strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p6, ";'>");
                                            } else {
                                                length2 = length2;
                                                if (obj2 instanceof BackgroundColorSpan) {
                                                    int backgroundColor = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                    int i44 = C0519d0.f1713a;
                                                    Locale locale5 = Locale.US;
                                                    str16 = str3;
                                                    strM2297c2 = C2519q.m4021d(backgroundColor, "<span class='bg_", "'>");
                                                } else {
                                                    str16 = str3;
                                                    if (obj2 instanceof C0233e) {
                                                        strM2297c2 = "<span style='text-combine-upright:all;'>";
                                                    } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                        if (absoluteSizeSpan.getDip()) {
                                                            size = absoluteSizeSpan.getSize();
                                                        } else {
                                                            size = absoluteSizeSpan.getSize() / f16;
                                                        }
                                                        Object[] objArr4 = {Float.valueOf(size)};
                                                        int i45 = C0519d0.f1713a;
                                                        strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr4);
                                                    } else if (obj2 instanceof RelativeSizeSpan) {
                                                        Object[] objArr5 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                        int i46 = C0519d0.f1713a;
                                                        strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr5);
                                                    } else if (obj2 instanceof TypefaceSpan) {
                                                        family = ((TypefaceSpan) obj2).getFamily();
                                                        if (family != null) {
                                                            int i47 = C0519d0.f1713a;
                                                            Locale locale6 = Locale.US;
                                                            strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                                        } else {
                                                            strM2297c2 = null;
                                                        }
                                                    } else if (obj2 instanceof StyleSpan) {
                                                        style = ((StyleSpan) obj2).getStyle();
                                                        if (style != 1) {
                                                            strM2297c2 = "<b>";
                                                        } else if (style != 2) {
                                                            strM2297c2 = "<i>";
                                                        } else if (style != 3) {
                                                            strM2297c2 = null;
                                                        } else {
                                                            strM2297c2 = "<b><i>";
                                                        }
                                                    } else if (obj2 instanceof C0235g) {
                                                        i28 = ((C0235g) obj2).f863b;
                                                        if (i28 != -1) {
                                                            strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                                        } else if (i28 != 1) {
                                                            strM2297c2 = "<ruby style='ruby-position:over;'>";
                                                        } else if (i28 != 2) {
                                                            strM2297c2 = null;
                                                        } else {
                                                            strM2297c2 = "<ruby style='ruby-position:under;'>";
                                                        }
                                                    } else if (obj2 instanceof UnderlineSpan) {
                                                        strM2297c2 = "<u>";
                                                    } else if (obj2 instanceof C0237i) {
                                                        c0237i = (C0237i) obj2;
                                                        i25 = c0237i.f867a;
                                                        sb3 = new StringBuilder();
                                                        i26 = c0237i.f868b;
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
                                                        if (c0237i.f869c != 2) {
                                                            str17 = "over right";
                                                        } else {
                                                            str17 = "under left";
                                                        }
                                                        Object[] objArr6 = {string, str17};
                                                        int i48 = C0519d0.f1713a;
                                                        strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr6);
                                                    } else {
                                                        strM2297c2 = null;
                                                    }
                                                }
                                            }
                                            str18 = "</span>";
                                            if (z13 && !(obj2 instanceof ForegroundColorSpan) && !(obj2 instanceof BackgroundColorSpan) && !(obj2 instanceof C0233e) && !(obj2 instanceof AbsoluteSizeSpan) && !(obj2 instanceof RelativeSizeSpan) && !(obj2 instanceof C0237i)) {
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
                                                } else if (obj2 instanceof C0235g) {
                                                    str18 = "<rt>" + C9242b.m13045a(((C0235g) obj2).f862a) + "</rt></ruby>";
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    str18 = "</u>";
                                                } else {
                                                    str18 = null;
                                                }
                                            }
                                            spanStart = spanned.getSpanStart(obj2);
                                            spanEnd = spanned.getSpanEnd(obj2);
                                            if (strM2297c2 != null) {
                                                str18.getClass();
                                                C9242b.b bVar = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                                cVar = (C9242b.c) sparseArray.get(spanStart);
                                                if (cVar == null) {
                                                    cVar = new C9242b.c();
                                                    sparseArray.put(spanStart, cVar);
                                                }
                                                cVar.f32598a.add(bVar);
                                                cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                                if (cVar2 == null) {
                                                    cVar2 = new C9242b.c();
                                                    sparseArray.put(spanEnd, cVar2);
                                                }
                                                cVar2.f32599b.add(bVar);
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
                                        if (strM2297c2 != null) {
                                            str18.getClass();
                                            C9242b.b bVar2 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                            cVar = (C9242b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new C9242b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32598a.add(bVar2);
                                            cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new C9242b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32599b.add(bVar2);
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
                                        sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt)));
                                        C9242b.c cVar3 = (C9242b.c) sparseArray.get(iKeyAt);
                                        Collections.sort(cVar3.f32599b, C9242b.b.f32593f);
                                        it3 = cVar3.f32599b.iterator();
                                        while (it3.hasNext()) {
                                            sb2.append(((C9242b.b) it3.next()).f32597d);
                                        }
                                        ArrayList arrayList = cVar3.f32598a;
                                        Collections.sort(arrayList, C9242b.b.f32592e);
                                        it4 = arrayList.iterator();
                                        while (it4.hasNext()) {
                                            sb2.append(((C9242b.b) it4.next()).f32596c);
                                        }
                                        i23++;
                                        i24 = iKeyAt;
                                    }
                                    sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                                    aVar = new C9242b.a(sb2.toString(), map3);
                                } else {
                                    aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
                                }
                                Integer numValueOf = Integer.valueOf(i16);
                                Float fValueOf2 = Float.valueOf(f17);
                                Integer numValueOf2 = Integer.valueOf(i21);
                                Integer numValueOf3 = Integer.valueOf(i14);
                                f18 = c0229a.f829q;
                                if (f18 != 0.0f) {
                                    if (i15 != 2 || i15 == 1) {
                                        str21 = "skewY";
                                    } else {
                                        str21 = "skewX";
                                    }
                                    Object[] objArr7 = {str21, Float.valueOf(f18)};
                                    int i49 = C0519d0.f1713a;
                                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                                } else {
                                    str19 = str14;
                                }
                                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, str10, fValueOf2, str11, str5, str25, str23, obj, str24, strM13046b2, strM1583p4, numValueOf2, numValueOf3, str19));
                                alignment = c0229a.f815c;
                                if (alignment == null) {
                                    alignment = c0229a.f814b;
                                }
                                if (alignment == null) {
                                    str20 = TtmlNode.CENTER;
                                    i34 = 2;
                                } else {
                                    i29 = a.f32613a[alignment.ordinal()];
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
                                sb4.append(aVar.f32590a);
                                sb4.append("</span></div>");
                                i10 = i16 + 1;
                                c9243c = this;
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
                            f18 = c0229a.f829q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr8 = {str21, Float.valueOf(f18)};
                                int i410 = C0519d0.f1713a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr8);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, str10, fValueOf3, str11, str5, str25, str23, obj, str24, strM13046b2, strM1583p4, numValueOf5, numValueOf6, str19));
                            alignment = c0229a.f815c;
                            if (alignment == null) {
                                alignment = c0229a.f814b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32613a[alignment.ordinal()];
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
                            sb4.append(aVar.f32590a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            c9243c = this;
                            list2 = list2;
                            i32 = 1;
                            str2 = str13;
                            str3 = str14;
                        } else {
                            i16 = i10;
                            str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - c9243c.f32606g) * 100.0f));
                        }
                        str5 = str4;
                        z10 = false;
                        f14 = c0229a.f822j;
                        if (f14 != -3.4028235E38f) {
                            f15 = f14 * 100.0f;
                        } else {
                            f15 = 100.0f;
                        }
                        String str27 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                        str6 = TtmlNode.END;
                        i17 = c0229a.f821i;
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
                        String strM13046b3 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                        if (c0229a.f824l) {
                            i19 = c0229a.f825m;
                        } else {
                            i19 = c9243c.f32603d.f11705c;
                        }
                        String strM1583p7 = C0911a.m1583p(i19);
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
                        Pattern pattern2 = C9242b.f32589a;
                        charSequence = c0229a.f813a;
                        if (charSequence == null) {
                            aVar = new C9242b.a(str3, C6811m0.f23115g);
                        } else {
                            if (charSequence instanceof Spanned) {
                                aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                                    String strM2282a2 = C1357c.m2282a(iIntValue2, "bg_");
                                    Iterator it6 = it2;
                                    int i413 = i13;
                                    String strM3999e2 = C2505j.m3999e(".", strM2282a2, ",.", strM2282a2, " *");
                                    String strM1583p8 = C0911a.m1583p(iIntValue2);
                                    int i414 = C0519d0.f1713a;
                                    Locale locale7 = Locale.US;
                                    map3.put(strM3999e2, "background-color:" + strM1583p8 + str2);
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
                                        strM2297c2 = "<span style='text-decoration:line-through;'>";
                                    } else {
                                        z13 = z12;
                                        if (obj2 instanceof ForegroundColorSpan) {
                                            String strM1583p9 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                            int i415 = C0519d0.f1713a;
                                            Locale locale8 = Locale.US;
                                            strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p9, ";'>");
                                        } else {
                                            length2 = length2;
                                            if (obj2 instanceof BackgroundColorSpan) {
                                                int backgroundColor2 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                int i416 = C0519d0.f1713a;
                                                Locale locale9 = Locale.US;
                                                str16 = str3;
                                                strM2297c2 = C2519q.m4021d(backgroundColor2, "<span class='bg_", "'>");
                                            } else {
                                                str16 = str3;
                                                if (obj2 instanceof C0233e) {
                                                    strM2297c2 = "<span style='text-combine-upright:all;'>";
                                                } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                    absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                    if (absoluteSizeSpan.getDip()) {
                                                        size = absoluteSizeSpan.getSize();
                                                    } else {
                                                        size = absoluteSizeSpan.getSize() / f16;
                                                    }
                                                    Object[] objArr10 = {Float.valueOf(size)};
                                                    int i417 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr10);
                                                } else if (obj2 instanceof RelativeSizeSpan) {
                                                    Object[] objArr11 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                    int i418 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11);
                                                } else if (obj2 instanceof TypefaceSpan) {
                                                    family = ((TypefaceSpan) obj2).getFamily();
                                                    if (family != null) {
                                                        int i419 = C0519d0.f1713a;
                                                        Locale locale10 = Locale.US;
                                                        strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                                    } else {
                                                        strM2297c2 = null;
                                                    }
                                                } else if (obj2 instanceof StyleSpan) {
                                                    style = ((StyleSpan) obj2).getStyle();
                                                    if (style != 1) {
                                                        strM2297c2 = "<b>";
                                                    } else if (style != 2) {
                                                        strM2297c2 = "<i>";
                                                    } else if (style != 3) {
                                                        strM2297c2 = null;
                                                    } else {
                                                        strM2297c2 = "<b><i>";
                                                    }
                                                } else if (obj2 instanceof C0235g) {
                                                    i28 = ((C0235g) obj2).f863b;
                                                    if (i28 != -1) {
                                                        strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                                    } else if (i28 != 1) {
                                                        strM2297c2 = "<ruby style='ruby-position:over;'>";
                                                    } else if (i28 != 2) {
                                                        strM2297c2 = null;
                                                    } else {
                                                        strM2297c2 = "<ruby style='ruby-position:under;'>";
                                                    }
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    strM2297c2 = "<u>";
                                                } else if (obj2 instanceof C0237i) {
                                                    c0237i = (C0237i) obj2;
                                                    i25 = c0237i.f867a;
                                                    sb3 = new StringBuilder();
                                                    i26 = c0237i.f868b;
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
                                                    if (c0237i.f869c != 2) {
                                                        str17 = "over right";
                                                    } else {
                                                        str17 = "under left";
                                                    }
                                                    Object[] objArr12 = {string2, str17};
                                                    int i420 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr12);
                                                } else {
                                                    strM2297c2 = null;
                                                }
                                            }
                                        }
                                        str18 = "</span>";
                                        if (z13) {
                                        }
                                        spanStart = spanned.getSpanStart(obj2);
                                        spanEnd = spanned.getSpanEnd(obj2);
                                        if (strM2297c2 != null) {
                                            str18.getClass();
                                            C9242b.b bVar3 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                            cVar = (C9242b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new C9242b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32598a.add(bVar3);
                                            cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new C9242b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32599b.add(bVar3);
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
                                    if (strM2297c2 != null) {
                                        str18.getClass();
                                        C9242b.b bVar4 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                        cVar = (C9242b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new C9242b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32598a.add(bVar4);
                                        cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new C9242b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32599b.add(bVar4);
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
                                    sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt2)));
                                    C9242b.c cVar4 = (C9242b.c) sparseArray.get(iKeyAt2);
                                    Collections.sort(cVar4.f32599b, C9242b.b.f32593f);
                                    it3 = cVar4.f32599b.iterator();
                                    while (it3.hasNext()) {
                                        sb2.append(((C9242b.b) it3.next()).f32597d);
                                    }
                                    ArrayList arrayList2 = cVar4.f32598a;
                                    Collections.sort(arrayList2, C9242b.b.f32592e);
                                    it4 = arrayList2.iterator();
                                    while (it4.hasNext()) {
                                        sb2.append(((C9242b.b) it4.next()).f32596c);
                                    }
                                    i23++;
                                    i24 = iKeyAt2;
                                }
                                sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                                aVar = new C9242b.a(sb2.toString(), map3);
                            }
                            Integer numValueOf7 = Integer.valueOf(i16);
                            Float fValueOf4 = Float.valueOf(f17);
                            Integer numValueOf8 = Integer.valueOf(i21);
                            Integer numValueOf9 = Integer.valueOf(i14);
                            f18 = c0229a.f829q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr13 = {str21, Float.valueOf(f18)};
                                int i4110 = C0519d0.f1713a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr13);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, str10, fValueOf4, str11, str5, str29, str27, obj, str28, strM13046b3, strM1583p7, numValueOf8, numValueOf9, str19));
                            alignment = c0229a.f815c;
                            if (alignment == null) {
                                alignment = c0229a.f814b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32613a[alignment.ordinal()];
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
                            sb4.append(aVar.f32590a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            c9243c = this;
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
                        f18 = c0229a.f829q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr14 = {str21, Float.valueOf(f18)};
                            int i4111 = C0519d0.f1713a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr14);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, str10, fValueOf5, str11, str5, str29, str27, obj, str28, strM13046b3, strM1583p7, numValueOf11, numValueOf12, str19));
                        alignment = c0229a.f815c;
                        if (alignment == null) {
                            alignment = c0229a.f814b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32613a[alignment.ordinal()];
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
                        sb4.append(aVar.f32590a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        c9243c = this;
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
                    strM2297c = C1364j.m2297c("font-family: ", key, ";");
                } else if (list != null) {
                    strM2297c = C1364j.m2297c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            String str211 = (String) obj3;
                            this.f11756a.getClass();
                            return str211.substring(str211.lastIndexOf(47) + 1, str211.lastIndexOf(46));
                        }
                    }).collect(Collectors.joining(",")), ";");
                } else {
                    strM2297c = "";
                }
                Object[] objArr15 = {strM1583p, strM13046b, fValueOf, str, strM2297c};
                int i310 = C0519d0.f1713a;
                sb4.append(String.format(Locale.US, strM3578e, objArr15));
                list2 = (List) C3465g.m5390a(c9243c.f32602c).stream().map(new C3461c()).collect(Collectors.toList());
                i10 = 0;
                while (i10 < list2.size()) {
                    c0229a = (C0229a) list2.get(i10);
                    i11 = c0229a.f821i;
                    if (i11 == i34) {
                        i12 = i32;
                    } else {
                        i12 = 0;
                    }
                    f11 = c0229a.f820h;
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
                    f13 = c0229a.f817e;
                    i14 = -100;
                    i15 = c0229a.f828p;
                    if (f13 != -3.4028235E38f) {
                        if (c0229a.f818f != i32) {
                            str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                            i30 = c0229a.f819g;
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
                        f14 = c0229a.f822j;
                        if (f14 != -3.4028235E38f) {
                            f15 = f14 * 100.0f;
                        } else {
                            f15 = 100.0f;
                        }
                        String str211 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                        str6 = TtmlNode.END;
                        i17 = c0229a.f821i;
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
                        String strM13046b4 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                        if (c0229a.f824l) {
                            i19 = c0229a.f825m;
                        } else {
                            i19 = c9243c.f32603d.f11705c;
                        }
                        String strM1583p10 = C0911a.m1583p(i19);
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
                        Pattern pattern3 = C9242b.f32589a;
                        charSequence = c0229a.f813a;
                        if (charSequence == null) {
                            aVar = new C9242b.a(str3, C6811m0.f23115g);
                        } else {
                            if (charSequence instanceof Spanned) {
                                aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                                    String strM2282a3 = C1357c.m2282a(iIntValue3, "bg_");
                                    Iterator it7 = it2;
                                    int i4114 = i13;
                                    String strM3999e3 = C2505j.m3999e(".", strM2282a3, ",.", strM2282a3, " *");
                                    String strM1583p11 = C0911a.m1583p(iIntValue3);
                                    int i4115 = C0519d0.f1713a;
                                    Locale locale11 = Locale.US;
                                    map3.put(strM3999e3, "background-color:" + strM1583p11 + str2);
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
                                        strM2297c2 = "<span style='text-decoration:line-through;'>";
                                    } else {
                                        z13 = z12;
                                        if (obj2 instanceof ForegroundColorSpan) {
                                            String strM1583p12 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                            int i4116 = C0519d0.f1713a;
                                            Locale locale12 = Locale.US;
                                            strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p12, ";'>");
                                        } else {
                                            length2 = length2;
                                            if (obj2 instanceof BackgroundColorSpan) {
                                                int backgroundColor3 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                                int i4117 = C0519d0.f1713a;
                                                Locale locale13 = Locale.US;
                                                str16 = str3;
                                                strM2297c2 = C2519q.m4021d(backgroundColor3, "<span class='bg_", "'>");
                                            } else {
                                                str16 = str3;
                                                if (obj2 instanceof C0233e) {
                                                    strM2297c2 = "<span style='text-combine-upright:all;'>";
                                                } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                    absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                    if (absoluteSizeSpan.getDip()) {
                                                        size = absoluteSizeSpan.getSize();
                                                    } else {
                                                        size = absoluteSizeSpan.getSize() / f16;
                                                    }
                                                    Object[] objArr17 = {Float.valueOf(size)};
                                                    int i4118 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr17);
                                                } else if (obj2 instanceof RelativeSizeSpan) {
                                                    Object[] objArr18 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                    int i4119 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr18);
                                                } else if (obj2 instanceof TypefaceSpan) {
                                                    family = ((TypefaceSpan) obj2).getFamily();
                                                    if (family != null) {
                                                        int i4120 = C0519d0.f1713a;
                                                        Locale locale14 = Locale.US;
                                                        strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                                    } else {
                                                        strM2297c2 = null;
                                                    }
                                                } else if (obj2 instanceof StyleSpan) {
                                                    style = ((StyleSpan) obj2).getStyle();
                                                    if (style != 1) {
                                                        strM2297c2 = "<b>";
                                                    } else if (style != 2) {
                                                        strM2297c2 = "<i>";
                                                    } else if (style != 3) {
                                                        strM2297c2 = null;
                                                    } else {
                                                        strM2297c2 = "<b><i>";
                                                    }
                                                } else if (obj2 instanceof C0235g) {
                                                    i28 = ((C0235g) obj2).f863b;
                                                    if (i28 != -1) {
                                                        strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                                    } else if (i28 != 1) {
                                                        strM2297c2 = "<ruby style='ruby-position:over;'>";
                                                    } else if (i28 != 2) {
                                                        strM2297c2 = null;
                                                    } else {
                                                        strM2297c2 = "<ruby style='ruby-position:under;'>";
                                                    }
                                                } else if (obj2 instanceof UnderlineSpan) {
                                                    strM2297c2 = "<u>";
                                                } else if (obj2 instanceof C0237i) {
                                                    c0237i = (C0237i) obj2;
                                                    i25 = c0237i.f867a;
                                                    sb3 = new StringBuilder();
                                                    i26 = c0237i.f868b;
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
                                                    if (c0237i.f869c != 2) {
                                                        str17 = "over right";
                                                    } else {
                                                        str17 = "under left";
                                                    }
                                                    Object[] objArr19 = {string3, str17};
                                                    int i421 = C0519d0.f1713a;
                                                    strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr19);
                                                } else {
                                                    strM2297c2 = null;
                                                }
                                            }
                                        }
                                        str18 = "</span>";
                                        if (z13) {
                                        }
                                        spanStart = spanned.getSpanStart(obj2);
                                        spanEnd = spanned.getSpanEnd(obj2);
                                        if (strM2297c2 != null) {
                                            str18.getClass();
                                            C9242b.b bVar5 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                            cVar = (C9242b.c) sparseArray.get(spanStart);
                                            if (cVar == null) {
                                                cVar = new C9242b.c();
                                                sparseArray.put(spanStart, cVar);
                                            }
                                            cVar.f32598a.add(bVar5);
                                            cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                            if (cVar2 == null) {
                                                cVar2 = new C9242b.c();
                                                sparseArray.put(spanEnd, cVar2);
                                            }
                                            cVar2.f32599b.add(bVar5);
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
                                    if (strM2297c2 != null) {
                                        str18.getClass();
                                        C9242b.b bVar6 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                        cVar = (C9242b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new C9242b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32598a.add(bVar6);
                                        cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new C9242b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32599b.add(bVar6);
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
                                    sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt3)));
                                    C9242b.c cVar5 = (C9242b.c) sparseArray.get(iKeyAt3);
                                    Collections.sort(cVar5.f32599b, C9242b.b.f32593f);
                                    it3 = cVar5.f32599b.iterator();
                                    while (it3.hasNext()) {
                                        sb2.append(((C9242b.b) it3.next()).f32597d);
                                    }
                                    ArrayList arrayList3 = cVar5.f32598a;
                                    Collections.sort(arrayList3, C9242b.b.f32592e);
                                    it4 = arrayList3.iterator();
                                    while (it4.hasNext()) {
                                        sb2.append(((C9242b.b) it4.next()).f32596c);
                                    }
                                    i23++;
                                    i24 = iKeyAt3;
                                }
                                sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                                aVar = new C9242b.a(sb2.toString(), map3);
                            }
                            Integer numValueOf13 = Integer.valueOf(i16);
                            Float fValueOf6 = Float.valueOf(f17);
                            Integer numValueOf14 = Integer.valueOf(i21);
                            Integer numValueOf15 = Integer.valueOf(i14);
                            f18 = c0229a.f829q;
                            if (f18 != 0.0f) {
                                if (i15 != 2) {
                                    str21 = "skewY";
                                } else {
                                    str21 = "skewY";
                                }
                                Object[] objArr110 = {str21, Float.valueOf(f18)};
                                int i41110 = C0519d0.f1713a;
                                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr110);
                            } else {
                                str19 = str14;
                            }
                            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf13, str10, fValueOf6, str11, str5, str213, str211, obj, str212, strM13046b4, strM1583p10, numValueOf14, numValueOf15, str19));
                            alignment = c0229a.f815c;
                            if (alignment == null) {
                                alignment = c0229a.f814b;
                            }
                            if (alignment == null) {
                                str20 = TtmlNode.CENTER;
                                i34 = 2;
                            } else {
                                i29 = a.f32613a[alignment.ordinal()];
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
                            sb4.append(aVar.f32590a);
                            sb4.append("</span></div>");
                            i10 = i16 + 1;
                            c9243c = this;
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
                        f18 = c0229a.f829q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr111 = {str21, Float.valueOf(f18)};
                            int i41111 = C0519d0.f1713a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf16, str10, fValueOf7, str11, str5, str213, str211, obj, str212, strM13046b4, strM1583p10, numValueOf17, numValueOf18, str19));
                        alignment = c0229a.f815c;
                        if (alignment == null) {
                            alignment = c0229a.f814b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32613a[alignment.ordinal()];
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
                        sb4.append(aVar.f32590a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        c9243c = this;
                        list2 = list2;
                        i32 = 1;
                        str2 = str13;
                        str3 = str14;
                    } else {
                        i16 = i10;
                        str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - c9243c.f32606g) * 100.0f));
                    }
                    str5 = str4;
                    z10 = false;
                    f14 = c0229a.f822j;
                    if (f14 != -3.4028235E38f) {
                        f15 = f14 * 100.0f;
                    } else {
                        f15 = 100.0f;
                    }
                    String str215 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                    str6 = TtmlNode.END;
                    i17 = c0229a.f821i;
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
                    String strM13046b5 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                    if (c0229a.f824l) {
                        i19 = c0229a.f825m;
                    } else {
                        i19 = c9243c.f32603d.f11705c;
                    }
                    String strM1583p13 = C0911a.m1583p(i19);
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
                    Pattern pattern4 = C9242b.f32589a;
                    charSequence = c0229a.f813a;
                    if (charSequence == null) {
                        aVar = new C9242b.a(str3, C6811m0.f23115g);
                    } else {
                        if (charSequence instanceof Spanned) {
                            aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                                String strM2282a4 = C1357c.m2282a(iIntValue4, "bg_");
                                Iterator it8 = it2;
                                int i41114 = i13;
                                String strM3999e4 = C2505j.m3999e(".", strM2282a4, ",.", strM2282a4, " *");
                                String strM1583p14 = C0911a.m1583p(iIntValue4);
                                int i41115 = C0519d0.f1713a;
                                Locale locale15 = Locale.US;
                                map3.put(strM3999e4, "background-color:" + strM1583p14 + str2);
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
                                    strM2297c2 = "<span style='text-decoration:line-through;'>";
                                } else {
                                    z13 = z12;
                                    if (obj2 instanceof ForegroundColorSpan) {
                                        String strM1583p15 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                        int i41116 = C0519d0.f1713a;
                                        Locale locale16 = Locale.US;
                                        strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p15, ";'>");
                                    } else {
                                        length2 = length2;
                                        if (obj2 instanceof BackgroundColorSpan) {
                                            int backgroundColor4 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                            int i41117 = C0519d0.f1713a;
                                            Locale locale17 = Locale.US;
                                            str16 = str3;
                                            strM2297c2 = C2519q.m4021d(backgroundColor4, "<span class='bg_", "'>");
                                        } else {
                                            str16 = str3;
                                            if (obj2 instanceof C0233e) {
                                                strM2297c2 = "<span style='text-combine-upright:all;'>";
                                            } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                if (absoluteSizeSpan.getDip()) {
                                                    size = absoluteSizeSpan.getSize();
                                                } else {
                                                    size = absoluteSizeSpan.getSize() / f16;
                                                }
                                                Object[] objArr113 = {Float.valueOf(size)};
                                                int i41118 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr113);
                                            } else if (obj2 instanceof RelativeSizeSpan) {
                                                Object[] objArr114 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                int i41119 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr114);
                                            } else if (obj2 instanceof TypefaceSpan) {
                                                family = ((TypefaceSpan) obj2).getFamily();
                                                if (family != null) {
                                                    int i4121 = C0519d0.f1713a;
                                                    Locale locale18 = Locale.US;
                                                    strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                                } else {
                                                    strM2297c2 = null;
                                                }
                                            } else if (obj2 instanceof StyleSpan) {
                                                style = ((StyleSpan) obj2).getStyle();
                                                if (style != 1) {
                                                    strM2297c2 = "<b>";
                                                } else if (style != 2) {
                                                    strM2297c2 = "<i>";
                                                } else if (style != 3) {
                                                    strM2297c2 = null;
                                                } else {
                                                    strM2297c2 = "<b><i>";
                                                }
                                            } else if (obj2 instanceof C0235g) {
                                                i28 = ((C0235g) obj2).f863b;
                                                if (i28 != -1) {
                                                    strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                                } else if (i28 != 1) {
                                                    strM2297c2 = "<ruby style='ruby-position:over;'>";
                                                } else if (i28 != 2) {
                                                    strM2297c2 = null;
                                                } else {
                                                    strM2297c2 = "<ruby style='ruby-position:under;'>";
                                                }
                                            } else if (obj2 instanceof UnderlineSpan) {
                                                strM2297c2 = "<u>";
                                            } else if (obj2 instanceof C0237i) {
                                                c0237i = (C0237i) obj2;
                                                i25 = c0237i.f867a;
                                                sb3 = new StringBuilder();
                                                i26 = c0237i.f868b;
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
                                                if (c0237i.f869c != 2) {
                                                    str17 = "over right";
                                                } else {
                                                    str17 = "under left";
                                                }
                                                Object[] objArr115 = {string4, str17};
                                                int i422 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr115);
                                            } else {
                                                strM2297c2 = null;
                                            }
                                        }
                                    }
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strM2297c2 != null) {
                                        str18.getClass();
                                        C9242b.b bVar7 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                        cVar = (C9242b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new C9242b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32598a.add(bVar7);
                                        cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new C9242b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32599b.add(bVar7);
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
                                if (strM2297c2 != null) {
                                    str18.getClass();
                                    C9242b.b bVar8 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                    cVar = (C9242b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new C9242b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32598a.add(bVar8);
                                    cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new C9242b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32599b.add(bVar8);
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
                                sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt4)));
                                C9242b.c cVar6 = (C9242b.c) sparseArray.get(iKeyAt4);
                                Collections.sort(cVar6.f32599b, C9242b.b.f32593f);
                                it3 = cVar6.f32599b.iterator();
                                while (it3.hasNext()) {
                                    sb2.append(((C9242b.b) it3.next()).f32597d);
                                }
                                ArrayList arrayList4 = cVar6.f32598a;
                                Collections.sort(arrayList4, C9242b.b.f32592e);
                                it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    sb2.append(((C9242b.b) it4.next()).f32596c);
                                }
                                i23++;
                                i24 = iKeyAt4;
                            }
                            sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                            aVar = new C9242b.a(sb2.toString(), map3);
                        }
                        Integer numValueOf19 = Integer.valueOf(i16);
                        Float fValueOf8 = Float.valueOf(f17);
                        Integer numValueOf110 = Integer.valueOf(i21);
                        Integer numValueOf111 = Integer.valueOf(i14);
                        f18 = c0229a.f829q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr116 = {str21, Float.valueOf(f18)};
                            int i411110 = C0519d0.f1713a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr116);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf19, str10, fValueOf8, str11, str5, str217, str215, obj, str216, strM13046b5, strM1583p13, numValueOf110, numValueOf111, str19));
                        alignment = c0229a.f815c;
                        if (alignment == null) {
                            alignment = c0229a.f814b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32613a[alignment.ordinal()];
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
                        sb4.append(aVar.f32590a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        c9243c = this;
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
                    f18 = c0229a.f829q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr117 = {str21, Float.valueOf(f18)};
                        int i411111 = C0519d0.f1713a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr117);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf112, str10, fValueOf9, str11, str5, str217, str215, obj, str216, strM13046b5, strM1583p13, numValueOf113, numValueOf114, str19));
                    alignment = c0229a.f815c;
                    if (alignment == null) {
                        alignment = c0229a.f814b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32613a[alignment.ordinal()];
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
                    sb4.append(aVar.f32590a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    c9243c = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                }
                sb4.append("</div>");
                return sb4.toString();
            }
            String strM1583p16 = C0911a.m1583p(i35);
            int i50 = C0519d0.f1713a;
            Locale locale19 = Locale.US;
            strConcat = "0.06em 0.08em 0.15em ".concat(strM1583p16);
        }
        str = strConcat;
        typeface = c9243c.f32603d.f11708f;
        list = c9243c.f32604e;
        if (typeface == null) {
            f10 = 1.2f;
            if (Build.VERSION.SDK_INT >= 34) {
                key = typeface.getSystemFontFamilyName();
            } else {
                if (C3473o.f11755a == null) {
                    Typeface typeface3 = Typeface.DEFAULT;
                    Field declaredField2 = Typeface.class.getDeclaredField("sSystemFontMap");
                    declaredField2.setAccessible(true);
                    map2 = (Map) declaredField2.get(typeface3);
                    C3473o.f11755a = map2;
                    if (map2 != null) {
                        while (r0.hasNext()) {
                            C0550x.m1057b(entry.getKey() + " -> " + entry.getValue());
                        }
                    }
                }
                map = C3473o.f11755a;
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
                strM2297c = C1364j.m2297c("font-family: ", key, ";");
            } else if (list != null) {
                strM2297c = C1364j.m2297c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        String str219 = (String) obj3;
                        this.f11756a.getClass();
                        return str219.substring(str219.lastIndexOf(47) + 1, str219.lastIndexOf(46));
                    }
                }).collect(Collectors.joining(",")), ";");
            } else {
                strM2297c = "";
            }
            Object[] objArr118 = {strM1583p, strM13046b, fValueOf, str, strM2297c};
            int i311 = C0519d0.f1713a;
            sb4.append(String.format(Locale.US, strM3578e, objArr118));
            list2 = (List) C3465g.m5390a(c9243c.f32602c).stream().map(new C3461c()).collect(Collectors.toList());
            i10 = 0;
            while (i10 < list2.size()) {
                c0229a = (C0229a) list2.get(i10);
                i11 = c0229a.f821i;
                if (i11 == i34) {
                    i12 = i32;
                } else {
                    i12 = 0;
                }
                f11 = c0229a.f820h;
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
                f13 = c0229a.f817e;
                i14 = -100;
                i15 = c0229a.f828p;
                if (f13 != -3.4028235E38f) {
                    if (c0229a.f818f != i32) {
                        str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                        i30 = c0229a.f819g;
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
                    f14 = c0229a.f822j;
                    if (f14 != -3.4028235E38f) {
                        f15 = f14 * 100.0f;
                    } else {
                        f15 = 100.0f;
                    }
                    String str219 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                    str6 = TtmlNode.END;
                    i17 = c0229a.f821i;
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
                    String strM13046b6 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                    if (c0229a.f824l) {
                        i19 = c0229a.f825m;
                    } else {
                        i19 = c9243c.f32603d.f11705c;
                    }
                    String strM1583p17 = C0911a.m1583p(i19);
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
                    Pattern pattern5 = C9242b.f32589a;
                    charSequence = c0229a.f813a;
                    if (charSequence == null) {
                        aVar = new C9242b.a(str3, C6811m0.f23115g);
                    } else {
                        if (charSequence instanceof Spanned) {
                            aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                                String strM2282a5 = C1357c.m2282a(iIntValue5, "bg_");
                                Iterator it9 = it2;
                                int i411114 = i13;
                                String strM3999e5 = C2505j.m3999e(".", strM2282a5, ",.", strM2282a5, " *");
                                String strM1583p18 = C0911a.m1583p(iIntValue5);
                                int i411115 = C0519d0.f1713a;
                                Locale locale110 = Locale.US;
                                map3.put(strM3999e5, "background-color:" + strM1583p18 + str2);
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
                                    strM2297c2 = "<span style='text-decoration:line-through;'>";
                                } else {
                                    z13 = z12;
                                    if (obj2 instanceof ForegroundColorSpan) {
                                        String strM1583p19 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                        int i411116 = C0519d0.f1713a;
                                        Locale locale111 = Locale.US;
                                        strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p19, ";'>");
                                    } else {
                                        length2 = length2;
                                        if (obj2 instanceof BackgroundColorSpan) {
                                            int backgroundColor5 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                            int i411117 = C0519d0.f1713a;
                                            Locale locale112 = Locale.US;
                                            str16 = str3;
                                            strM2297c2 = C2519q.m4021d(backgroundColor5, "<span class='bg_", "'>");
                                        } else {
                                            str16 = str3;
                                            if (obj2 instanceof C0233e) {
                                                strM2297c2 = "<span style='text-combine-upright:all;'>";
                                            } else if (obj2 instanceof AbsoluteSizeSpan) {
                                                absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                                if (absoluteSizeSpan.getDip()) {
                                                    size = absoluteSizeSpan.getSize();
                                                } else {
                                                    size = absoluteSizeSpan.getSize() / f16;
                                                }
                                                Object[] objArr1110 = {Float.valueOf(size)};
                                                int i411118 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr1110);
                                            } else if (obj2 instanceof RelativeSizeSpan) {
                                                Object[] objArr1111 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                                int i411119 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr1111);
                                            } else if (obj2 instanceof TypefaceSpan) {
                                                family = ((TypefaceSpan) obj2).getFamily();
                                                if (family != null) {
                                                    int i4122 = C0519d0.f1713a;
                                                    Locale locale113 = Locale.US;
                                                    strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                                } else {
                                                    strM2297c2 = null;
                                                }
                                            } else if (obj2 instanceof StyleSpan) {
                                                style = ((StyleSpan) obj2).getStyle();
                                                if (style != 1) {
                                                    strM2297c2 = "<b>";
                                                } else if (style != 2) {
                                                    strM2297c2 = "<i>";
                                                } else if (style != 3) {
                                                    strM2297c2 = null;
                                                } else {
                                                    strM2297c2 = "<b><i>";
                                                }
                                            } else if (obj2 instanceof C0235g) {
                                                i28 = ((C0235g) obj2).f863b;
                                                if (i28 != -1) {
                                                    strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                                } else if (i28 != 1) {
                                                    strM2297c2 = "<ruby style='ruby-position:over;'>";
                                                } else if (i28 != 2) {
                                                    strM2297c2 = null;
                                                } else {
                                                    strM2297c2 = "<ruby style='ruby-position:under;'>";
                                                }
                                            } else if (obj2 instanceof UnderlineSpan) {
                                                strM2297c2 = "<u>";
                                            } else if (obj2 instanceof C0237i) {
                                                c0237i = (C0237i) obj2;
                                                i25 = c0237i.f867a;
                                                sb3 = new StringBuilder();
                                                i26 = c0237i.f868b;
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
                                                if (c0237i.f869c != 2) {
                                                    str17 = "over right";
                                                } else {
                                                    str17 = "under left";
                                                }
                                                Object[] objArr1112 = {string5, str17};
                                                int i423 = C0519d0.f1713a;
                                                strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr1112);
                                            } else {
                                                strM2297c2 = null;
                                            }
                                        }
                                    }
                                    str18 = "</span>";
                                    if (z13) {
                                    }
                                    spanStart = spanned.getSpanStart(obj2);
                                    spanEnd = spanned.getSpanEnd(obj2);
                                    if (strM2297c2 != null) {
                                        str18.getClass();
                                        C9242b.b bVar9 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                        cVar = (C9242b.c) sparseArray.get(spanStart);
                                        if (cVar == null) {
                                            cVar = new C9242b.c();
                                            sparseArray.put(spanStart, cVar);
                                        }
                                        cVar.f32598a.add(bVar9);
                                        cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                        if (cVar2 == null) {
                                            cVar2 = new C9242b.c();
                                            sparseArray.put(spanEnd, cVar2);
                                        }
                                        cVar2.f32599b.add(bVar9);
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
                                if (strM2297c2 != null) {
                                    str18.getClass();
                                    C9242b.b bVar10 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                    cVar = (C9242b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new C9242b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32598a.add(bVar10);
                                    cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new C9242b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32599b.add(bVar10);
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
                                sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt5)));
                                C9242b.c cVar7 = (C9242b.c) sparseArray.get(iKeyAt5);
                                Collections.sort(cVar7.f32599b, C9242b.b.f32593f);
                                it3 = cVar7.f32599b.iterator();
                                while (it3.hasNext()) {
                                    sb2.append(((C9242b.b) it3.next()).f32597d);
                                }
                                ArrayList arrayList5 = cVar7.f32598a;
                                Collections.sort(arrayList5, C9242b.b.f32592e);
                                it4 = arrayList5.iterator();
                                while (it4.hasNext()) {
                                    sb2.append(((C9242b.b) it4.next()).f32596c);
                                }
                                i23++;
                                i24 = iKeyAt5;
                            }
                            sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                            aVar = new C9242b.a(sb2.toString(), map3);
                        }
                        Integer numValueOf115 = Integer.valueOf(i16);
                        Float fValueOf10 = Float.valueOf(f17);
                        Integer numValueOf116 = Integer.valueOf(i21);
                        Integer numValueOf117 = Integer.valueOf(i14);
                        f18 = c0229a.f829q;
                        if (f18 != 0.0f) {
                            if (i15 != 2) {
                                str21 = "skewY";
                            } else {
                                str21 = "skewY";
                            }
                            Object[] objArr1113 = {str21, Float.valueOf(f18)};
                            int i4111110 = C0519d0.f1713a;
                            str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1113);
                        } else {
                            str19 = str14;
                        }
                        sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf115, str10, fValueOf10, str11, str5, str2111, str219, obj, str2110, strM13046b6, strM1583p17, numValueOf116, numValueOf117, str19));
                        alignment = c0229a.f815c;
                        if (alignment == null) {
                            alignment = c0229a.f814b;
                        }
                        if (alignment == null) {
                            str20 = TtmlNode.CENTER;
                            i34 = 2;
                        } else {
                            i29 = a.f32613a[alignment.ordinal()];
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
                        sb4.append(aVar.f32590a);
                        sb4.append("</span></div>");
                        i10 = i16 + 1;
                        c9243c = this;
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
                    f18 = c0229a.f829q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr1114 = {str21, Float.valueOf(f18)};
                        int i4111111 = C0519d0.f1713a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1114);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf118, str10, fValueOf11, str11, str5, str2111, str219, obj, str2110, strM13046b6, strM1583p17, numValueOf119, numValueOf1110, str19));
                    alignment = c0229a.f815c;
                    if (alignment == null) {
                        alignment = c0229a.f814b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32613a[alignment.ordinal()];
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
                    sb4.append(aVar.f32590a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    c9243c = this;
                    list2 = list2;
                    i32 = 1;
                    str2 = str13;
                    str3 = str14;
                } else {
                    i16 = i10;
                    str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - c9243c.f32606g) * 100.0f));
                }
                str5 = str4;
                z10 = false;
                f14 = c0229a.f822j;
                if (f14 != -3.4028235E38f) {
                    f15 = f14 * 100.0f;
                } else {
                    f15 = 100.0f;
                }
                String str2113 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                str6 = TtmlNode.END;
                i17 = c0229a.f821i;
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
                String strM13046b7 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                if (c0229a.f824l) {
                    i19 = c0229a.f825m;
                } else {
                    i19 = c9243c.f32603d.f11705c;
                }
                String strM1583p110 = C0911a.m1583p(i19);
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
                Pattern pattern6 = C9242b.f32589a;
                charSequence = c0229a.f813a;
                if (charSequence == null) {
                    aVar = new C9242b.a(str3, C6811m0.f23115g);
                } else {
                    if (charSequence instanceof Spanned) {
                        aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                            String strM2282a6 = C1357c.m2282a(iIntValue6, "bg_");
                            Iterator it10 = it2;
                            int i4111114 = i13;
                            String strM3999e6 = C2505j.m3999e(".", strM2282a6, ",.", strM2282a6, " *");
                            String strM1583p111 = C0911a.m1583p(iIntValue6);
                            int i4111115 = C0519d0.f1713a;
                            Locale locale114 = Locale.US;
                            map3.put(strM3999e6, "background-color:" + strM1583p111 + str2);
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
                                strM2297c2 = "<span style='text-decoration:line-through;'>";
                            } else {
                                z13 = z12;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    String strM1583p112 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                    int i4111116 = C0519d0.f1713a;
                                    Locale locale115 = Locale.US;
                                    strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p112, ";'>");
                                } else {
                                    length2 = length2;
                                    if (obj2 instanceof BackgroundColorSpan) {
                                        int backgroundColor6 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                        int i4111117 = C0519d0.f1713a;
                                        Locale locale116 = Locale.US;
                                        str16 = str3;
                                        strM2297c2 = C2519q.m4021d(backgroundColor6, "<span class='bg_", "'>");
                                    } else {
                                        str16 = str3;
                                        if (obj2 instanceof C0233e) {
                                            strM2297c2 = "<span style='text-combine-upright:all;'>";
                                        } else if (obj2 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f16;
                                            }
                                            Object[] objArr1116 = {Float.valueOf(size)};
                                            int i4111118 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr1116);
                                        } else if (obj2 instanceof RelativeSizeSpan) {
                                            Object[] objArr1117 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                            int i4111119 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr1117);
                                        } else if (obj2 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj2).getFamily();
                                            if (family != null) {
                                                int i4123 = C0519d0.f1713a;
                                                Locale locale117 = Locale.US;
                                                strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strM2297c2 = null;
                                            }
                                        } else if (obj2 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj2).getStyle();
                                            if (style != 1) {
                                                strM2297c2 = "<b>";
                                            } else if (style != 2) {
                                                strM2297c2 = "<i>";
                                            } else if (style != 3) {
                                                strM2297c2 = null;
                                            } else {
                                                strM2297c2 = "<b><i>";
                                            }
                                        } else if (obj2 instanceof C0235g) {
                                            i28 = ((C0235g) obj2).f863b;
                                            if (i28 != -1) {
                                                strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                            } else if (i28 != 1) {
                                                strM2297c2 = "<ruby style='ruby-position:over;'>";
                                            } else if (i28 != 2) {
                                                strM2297c2 = null;
                                            } else {
                                                strM2297c2 = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj2 instanceof UnderlineSpan) {
                                            strM2297c2 = "<u>";
                                        } else if (obj2 instanceof C0237i) {
                                            c0237i = (C0237i) obj2;
                                            i25 = c0237i.f867a;
                                            sb3 = new StringBuilder();
                                            i26 = c0237i.f868b;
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
                                            if (c0237i.f869c != 2) {
                                                str17 = "over right";
                                            } else {
                                                str17 = "under left";
                                            }
                                            Object[] objArr1118 = {string6, str17};
                                            int i424 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr1118);
                                        } else {
                                            strM2297c2 = null;
                                        }
                                    }
                                }
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strM2297c2 != null) {
                                    str18.getClass();
                                    C9242b.b bVar11 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                    cVar = (C9242b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new C9242b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32598a.add(bVar11);
                                    cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new C9242b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32599b.add(bVar11);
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
                            if (strM2297c2 != null) {
                                str18.getClass();
                                C9242b.b bVar12 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                cVar = (C9242b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new C9242b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32598a.add(bVar12);
                                cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new C9242b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32599b.add(bVar12);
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
                            sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt6)));
                            C9242b.c cVar8 = (C9242b.c) sparseArray.get(iKeyAt6);
                            Collections.sort(cVar8.f32599b, C9242b.b.f32593f);
                            it3 = cVar8.f32599b.iterator();
                            while (it3.hasNext()) {
                                sb2.append(((C9242b.b) it3.next()).f32597d);
                            }
                            ArrayList arrayList6 = cVar8.f32598a;
                            Collections.sort(arrayList6, C9242b.b.f32592e);
                            it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                sb2.append(((C9242b.b) it4.next()).f32596c);
                            }
                            i23++;
                            i24 = iKeyAt6;
                        }
                        sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                        aVar = new C9242b.a(sb2.toString(), map3);
                    }
                    Integer numValueOf1111 = Integer.valueOf(i16);
                    Float fValueOf12 = Float.valueOf(f17);
                    Integer numValueOf1112 = Integer.valueOf(i21);
                    Integer numValueOf1113 = Integer.valueOf(i14);
                    f18 = c0229a.f829q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr1119 = {str21, Float.valueOf(f18)};
                        int i41111110 = C0519d0.f1713a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr1119);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1111, str10, fValueOf12, str11, str5, str2115, str2113, obj, str2114, strM13046b7, strM1583p110, numValueOf1112, numValueOf1113, str19));
                    alignment = c0229a.f815c;
                    if (alignment == null) {
                        alignment = c0229a.f814b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32613a[alignment.ordinal()];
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
                    sb4.append(aVar.f32590a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    c9243c = this;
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
                f18 = c0229a.f829q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr11110 = {str21, Float.valueOf(f18)};
                    int i41111111 = C0519d0.f1713a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11110);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1114, str10, fValueOf13, str11, str5, str2115, str2113, obj, str2114, strM13046b7, strM1583p110, numValueOf1115, numValueOf1116, str19));
                alignment = c0229a.f815c;
                if (alignment == null) {
                    alignment = c0229a.f814b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32613a[alignment.ordinal()];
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
                sb4.append(aVar.f32590a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                c9243c = this;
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
            strM2297c = C1364j.m2297c("font-family: ", key, ";");
        } else if (list != null) {
            strM2297c = C1364j.m2297c("font-family: ", (String) list.stream().map(new Function() { // from class: L4.q
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    String str2117 = (String) obj3;
                    this.f11756a.getClass();
                    return str2117.substring(str2117.lastIndexOf(47) + 1, str2117.lastIndexOf(46));
                }
            }).collect(Collectors.joining(",")), ";");
        } else {
            strM2297c = "";
        }
        Object[] objArr1120 = {strM1583p, strM13046b, fValueOf, str, strM2297c};
        int i312 = C0519d0.f1713a;
        sb4.append(String.format(Locale.US, strM3578e, objArr1120));
        list2 = (List) C3465g.m5390a(c9243c.f32602c).stream().map(new C3461c()).collect(Collectors.toList());
        i10 = 0;
        while (i10 < list2.size()) {
            c0229a = (C0229a) list2.get(i10);
            i11 = c0229a.f821i;
            if (i11 == i34) {
                i12 = i32;
            } else {
                i12 = 0;
            }
            f11 = c0229a.f820h;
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
            f13 = c0229a.f817e;
            i14 = -100;
            i15 = c0229a.f828p;
            if (f13 != -3.4028235E38f) {
                if (c0229a.f818f != i32) {
                    str4 = String.format(Locale.US, "%.2f%%", Float.valueOf(f13 * 100.0f));
                    i30 = c0229a.f819g;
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
                f14 = c0229a.f822j;
                if (f14 != -3.4028235E38f) {
                    f15 = f14 * 100.0f;
                } else {
                    f15 = 100.0f;
                }
                String str2117 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
                str6 = TtmlNode.END;
                i17 = c0229a.f821i;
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
                String strM13046b8 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
                if (c0229a.f824l) {
                    i19 = c0229a.f825m;
                } else {
                    i19 = c9243c.f32603d.f11705c;
                }
                String strM1583p113 = C0911a.m1583p(i19);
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
                Pattern pattern7 = C9242b.f32589a;
                charSequence = c0229a.f813a;
                if (charSequence == null) {
                    aVar = new C9242b.a(str3, C6811m0.f23115g);
                } else {
                    if (charSequence instanceof Spanned) {
                        aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                            String strM2282a7 = C1357c.m2282a(iIntValue7, "bg_");
                            Iterator it11 = it2;
                            int i41111114 = i13;
                            String strM3999e7 = C2505j.m3999e(".", strM2282a7, ",.", strM2282a7, " *");
                            String strM1583p114 = C0911a.m1583p(iIntValue7);
                            int i41111115 = C0519d0.f1713a;
                            Locale locale118 = Locale.US;
                            map3.put(strM3999e7, "background-color:" + strM1583p114 + str2);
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
                                strM2297c2 = "<span style='text-decoration:line-through;'>";
                            } else {
                                z13 = z12;
                                if (obj2 instanceof ForegroundColorSpan) {
                                    String strM1583p115 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                    int i41111116 = C0519d0.f1713a;
                                    Locale locale119 = Locale.US;
                                    strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p115, ";'>");
                                } else {
                                    length2 = length2;
                                    if (obj2 instanceof BackgroundColorSpan) {
                                        int backgroundColor7 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                        int i41111117 = C0519d0.f1713a;
                                        Locale locale1110 = Locale.US;
                                        str16 = str3;
                                        strM2297c2 = C2519q.m4021d(backgroundColor7, "<span class='bg_", "'>");
                                    } else {
                                        str16 = str3;
                                        if (obj2 instanceof C0233e) {
                                            strM2297c2 = "<span style='text-combine-upright:all;'>";
                                        } else if (obj2 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f16;
                                            }
                                            Object[] objArr11112 = {Float.valueOf(size)};
                                            int i41111118 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr11112);
                                        } else if (obj2 instanceof RelativeSizeSpan) {
                                            Object[] objArr11113 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                            int i41111119 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11113);
                                        } else if (obj2 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj2).getFamily();
                                            if (family != null) {
                                                int i4124 = C0519d0.f1713a;
                                                Locale locale1111 = Locale.US;
                                                strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strM2297c2 = null;
                                            }
                                        } else if (obj2 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj2).getStyle();
                                            if (style != 1) {
                                                strM2297c2 = "<b>";
                                            } else if (style != 2) {
                                                strM2297c2 = "<i>";
                                            } else if (style != 3) {
                                                strM2297c2 = null;
                                            } else {
                                                strM2297c2 = "<b><i>";
                                            }
                                        } else if (obj2 instanceof C0235g) {
                                            i28 = ((C0235g) obj2).f863b;
                                            if (i28 != -1) {
                                                strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                            } else if (i28 != 1) {
                                                strM2297c2 = "<ruby style='ruby-position:over;'>";
                                            } else if (i28 != 2) {
                                                strM2297c2 = null;
                                            } else {
                                                strM2297c2 = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj2 instanceof UnderlineSpan) {
                                            strM2297c2 = "<u>";
                                        } else if (obj2 instanceof C0237i) {
                                            c0237i = (C0237i) obj2;
                                            i25 = c0237i.f867a;
                                            sb3 = new StringBuilder();
                                            i26 = c0237i.f868b;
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
                                            if (c0237i.f869c != 2) {
                                                str17 = "over right";
                                            } else {
                                                str17 = "under left";
                                            }
                                            Object[] objArr11114 = {string7, str17};
                                            int i425 = C0519d0.f1713a;
                                            strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr11114);
                                        } else {
                                            strM2297c2 = null;
                                        }
                                    }
                                }
                                str18 = "</span>";
                                if (z13) {
                                }
                                spanStart = spanned.getSpanStart(obj2);
                                spanEnd = spanned.getSpanEnd(obj2);
                                if (strM2297c2 != null) {
                                    str18.getClass();
                                    C9242b.b bVar13 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                    cVar = (C9242b.c) sparseArray.get(spanStart);
                                    if (cVar == null) {
                                        cVar = new C9242b.c();
                                        sparseArray.put(spanStart, cVar);
                                    }
                                    cVar.f32598a.add(bVar13);
                                    cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                    if (cVar2 == null) {
                                        cVar2 = new C9242b.c();
                                        sparseArray.put(spanEnd, cVar2);
                                    }
                                    cVar2.f32599b.add(bVar13);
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
                            if (strM2297c2 != null) {
                                str18.getClass();
                                C9242b.b bVar14 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                cVar = (C9242b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new C9242b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32598a.add(bVar14);
                                cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new C9242b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32599b.add(bVar14);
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
                            sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt7)));
                            C9242b.c cVar9 = (C9242b.c) sparseArray.get(iKeyAt7);
                            Collections.sort(cVar9.f32599b, C9242b.b.f32593f);
                            it3 = cVar9.f32599b.iterator();
                            while (it3.hasNext()) {
                                sb2.append(((C9242b.b) it3.next()).f32597d);
                            }
                            ArrayList arrayList7 = cVar9.f32598a;
                            Collections.sort(arrayList7, C9242b.b.f32592e);
                            it4 = arrayList7.iterator();
                            while (it4.hasNext()) {
                                sb2.append(((C9242b.b) it4.next()).f32596c);
                            }
                            i23++;
                            i24 = iKeyAt7;
                        }
                        sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                        aVar = new C9242b.a(sb2.toString(), map3);
                    }
                    Integer numValueOf1117 = Integer.valueOf(i16);
                    Float fValueOf14 = Float.valueOf(f17);
                    Integer numValueOf1118 = Integer.valueOf(i21);
                    Integer numValueOf1119 = Integer.valueOf(i14);
                    f18 = c0229a.f829q;
                    if (f18 != 0.0f) {
                        if (i15 != 2) {
                            str21 = "skewY";
                        } else {
                            str21 = "skewY";
                        }
                        Object[] objArr11115 = {str21, Float.valueOf(f18)};
                        int i411111110 = C0519d0.f1713a;
                        str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11115);
                    } else {
                        str19 = str14;
                    }
                    sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf1117, str10, fValueOf14, str11, str5, str2119, str2117, obj, str2118, strM13046b8, strM1583p113, numValueOf1118, numValueOf1119, str19));
                    alignment = c0229a.f815c;
                    if (alignment == null) {
                        alignment = c0229a.f814b;
                    }
                    if (alignment == null) {
                        str20 = TtmlNode.CENTER;
                        i34 = 2;
                    } else {
                        i29 = a.f32613a[alignment.ordinal()];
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
                    sb4.append(aVar.f32590a);
                    sb4.append("</span></div>");
                    i10 = i16 + 1;
                    c9243c = this;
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
                f18 = c0229a.f829q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr11116 = {str21, Float.valueOf(f18)};
                    int i411111111 = C0519d0.f1713a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr11116);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11110, str10, fValueOf15, str11, str5, str2119, str2117, obj, str2118, strM13046b8, strM1583p113, numValueOf11111, numValueOf11112, str19));
                alignment = c0229a.f815c;
                if (alignment == null) {
                    alignment = c0229a.f814b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32613a[alignment.ordinal()];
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
                sb4.append(aVar.f32590a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                c9243c = this;
                list2 = list2;
                i32 = 1;
                str2 = str13;
                str3 = str14;
            } else {
                i16 = i10;
                str4 = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - c9243c.f32606g) * 100.0f));
            }
            str5 = str4;
            z10 = false;
            f14 = c0229a.f822j;
            if (f14 != -3.4028235E38f) {
                f15 = f14 * 100.0f;
            } else {
                f15 = 100.0f;
            }
            String str21111 = String.format(Locale.US, "%.2f%%", Float.valueOf(f15));
            str6 = TtmlNode.END;
            i17 = c0229a.f821i;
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
            String strM13046b9 = c9243c.m13046b(c0229a.f827o, c0229a.f826n);
            if (c0229a.f824l) {
                i19 = c0229a.f825m;
            } else {
                i19 = c9243c.f32603d.f11705c;
            }
            String strM1583p116 = C0911a.m1583p(i19);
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
            Pattern pattern8 = C9242b.f32589a;
            charSequence = c0229a.f813a;
            if (charSequence == null) {
                aVar = new C9242b.a(str3, C6811m0.f23115g);
            } else {
                if (charSequence instanceof Spanned) {
                    aVar = new C9242b.a(C9242b.m13045a(charSequence), C6811m0.f23115g);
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
                        String strM2282a8 = C1357c.m2282a(iIntValue8, "bg_");
                        Iterator it12 = it2;
                        int i411111114 = i13;
                        String strM3999e8 = C2505j.m3999e(".", strM2282a8, ",.", strM2282a8, " *");
                        String strM1583p117 = C0911a.m1583p(iIntValue8);
                        int i411111115 = C0519d0.f1713a;
                        Locale locale1112 = Locale.US;
                        map3.put(strM3999e8, "background-color:" + strM1583p117 + str2);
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
                            strM2297c2 = "<span style='text-decoration:line-through;'>";
                        } else {
                            z13 = z12;
                            if (obj2 instanceof ForegroundColorSpan) {
                                String strM1583p118 = C0911a.m1583p(((ForegroundColorSpan) obj2).getForegroundColor());
                                int i411111116 = C0519d0.f1713a;
                                Locale locale1113 = Locale.US;
                                strM2297c2 = C1364j.m2297c("<span style='color:", strM1583p118, ";'>");
                            } else {
                                length2 = length2;
                                if (obj2 instanceof BackgroundColorSpan) {
                                    int backgroundColor8 = ((BackgroundColorSpan) obj2).getBackgroundColor();
                                    int i411111117 = C0519d0.f1713a;
                                    Locale locale1114 = Locale.US;
                                    str16 = str3;
                                    strM2297c2 = C2519q.m4021d(backgroundColor8, "<span class='bg_", "'>");
                                } else {
                                    str16 = str3;
                                    if (obj2 instanceof C0233e) {
                                        strM2297c2 = "<span style='text-combine-upright:all;'>";
                                    } else if (obj2 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj2;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f16;
                                        }
                                        Object[] objArr11118 = {Float.valueOf(size)};
                                        int i411111118 = C0519d0.f1713a;
                                        strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr11118);
                                    } else if (obj2 instanceof RelativeSizeSpan) {
                                        Object[] objArr11119 = {Float.valueOf(((RelativeSizeSpan) obj2).getSizeChange() * 100.0f)};
                                        int i411111119 = C0519d0.f1713a;
                                        strM2297c2 = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr11119);
                                    } else if (obj2 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj2).getFamily();
                                        if (family != null) {
                                            int i4125 = C0519d0.f1713a;
                                            Locale locale1115 = Locale.US;
                                            strM2297c2 = C1364j.m2297c("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strM2297c2 = null;
                                        }
                                    } else if (obj2 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj2).getStyle();
                                        if (style != 1) {
                                            strM2297c2 = "<b>";
                                        } else if (style != 2) {
                                            strM2297c2 = "<i>";
                                        } else if (style != 3) {
                                            strM2297c2 = null;
                                        } else {
                                            strM2297c2 = "<b><i>";
                                        }
                                    } else if (obj2 instanceof C0235g) {
                                        i28 = ((C0235g) obj2).f863b;
                                        if (i28 != -1) {
                                            strM2297c2 = "<ruby style='ruby-position:unset;'>";
                                        } else if (i28 != 1) {
                                            strM2297c2 = "<ruby style='ruby-position:over;'>";
                                        } else if (i28 != 2) {
                                            strM2297c2 = null;
                                        } else {
                                            strM2297c2 = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj2 instanceof UnderlineSpan) {
                                        strM2297c2 = "<u>";
                                    } else if (obj2 instanceof C0237i) {
                                        c0237i = (C0237i) obj2;
                                        i25 = c0237i.f867a;
                                        sb3 = new StringBuilder();
                                        i26 = c0237i.f868b;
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
                                        if (c0237i.f869c != 2) {
                                            str17 = "over right";
                                        } else {
                                            str17 = "under left";
                                        }
                                        Object[] objArr111110 = {string8, str17};
                                        int i426 = C0519d0.f1713a;
                                        strM2297c2 = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr111110);
                                    } else {
                                        strM2297c2 = null;
                                    }
                                }
                            }
                            str18 = "</span>";
                            if (z13) {
                            }
                            spanStart = spanned.getSpanStart(obj2);
                            spanEnd = spanned.getSpanEnd(obj2);
                            if (strM2297c2 != null) {
                                str18.getClass();
                                C9242b.b bVar15 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                                cVar = (C9242b.c) sparseArray.get(spanStart);
                                if (cVar == null) {
                                    cVar = new C9242b.c();
                                    sparseArray.put(spanStart, cVar);
                                }
                                cVar.f32598a.add(bVar15);
                                cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                                if (cVar2 == null) {
                                    cVar2 = new C9242b.c();
                                    sparseArray.put(spanEnd, cVar2);
                                }
                                cVar2.f32599b.add(bVar15);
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
                        if (strM2297c2 != null) {
                            str18.getClass();
                            C9242b.b bVar16 = new C9242b.b(spanStart, spanEnd, strM2297c2, str18);
                            cVar = (C9242b.c) sparseArray.get(spanStart);
                            if (cVar == null) {
                                cVar = new C9242b.c();
                                sparseArray.put(spanStart, cVar);
                            }
                            cVar.f32598a.add(bVar16);
                            cVar2 = (C9242b.c) sparseArray.get(spanEnd);
                            if (cVar2 == null) {
                                cVar2 = new C9242b.c();
                                sparseArray.put(spanEnd, cVar2);
                            }
                            cVar2.f32599b.add(bVar16);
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
                        sb2.append(C9242b.m13045a(spanned.subSequence(i24, iKeyAt8)));
                        C9242b.c cVar10 = (C9242b.c) sparseArray.get(iKeyAt8);
                        Collections.sort(cVar10.f32599b, C9242b.b.f32593f);
                        it3 = cVar10.f32599b.iterator();
                        while (it3.hasNext()) {
                            sb2.append(((C9242b.b) it3.next()).f32597d);
                        }
                        ArrayList arrayList8 = cVar10.f32598a;
                        Collections.sort(arrayList8, C9242b.b.f32592e);
                        it4 = arrayList8.iterator();
                        while (it4.hasNext()) {
                            sb2.append(((C9242b.b) it4.next()).f32596c);
                        }
                        i23++;
                        i24 = iKeyAt8;
                    }
                    sb2.append(C9242b.m13045a(spanned.subSequence(i24, spanned.length())));
                    aVar = new C9242b.a(sb2.toString(), map3);
                }
                Integer numValueOf11113 = Integer.valueOf(i16);
                Float fValueOf16 = Float.valueOf(f17);
                Integer numValueOf11114 = Integer.valueOf(i21);
                Integer numValueOf11115 = Integer.valueOf(i14);
                f18 = c0229a.f829q;
                if (f18 != 0.0f) {
                    if (i15 != 2) {
                        str21 = "skewY";
                    } else {
                        str21 = "skewY";
                    }
                    Object[] objArr111111 = {str21, Float.valueOf(f18)};
                    int i4111111110 = C0519d0.f1713a;
                    str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111111);
                } else {
                    str19 = str14;
                }
                sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11113, str10, fValueOf16, str11, str5, str21113, str21111, obj, str21112, strM13046b9, strM1583p116, numValueOf11114, numValueOf11115, str19));
                alignment = c0229a.f815c;
                if (alignment == null) {
                    alignment = c0229a.f814b;
                }
                if (alignment == null) {
                    str20 = TtmlNode.CENTER;
                    i34 = 2;
                } else {
                    i29 = a.f32613a[alignment.ordinal()];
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
                sb4.append(aVar.f32590a);
                sb4.append("</span></div>");
                i10 = i16 + 1;
                c9243c = this;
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
            f18 = c0229a.f829q;
            if (f18 != 0.0f) {
                if (i15 != 2) {
                    str21 = "skewY";
                } else {
                    str21 = "skewY";
                }
                Object[] objArr111112 = {str21, Float.valueOf(f18)};
                int i4111111111 = C0519d0.f1713a;
                str19 = String.format(Locale.US, "%s(%.2fdeg)", objArr111112);
            } else {
                str19 = str14;
            }
            sb4.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf11116, str10, fValueOf17, str11, str5, str21113, str21111, obj, str21112, strM13046b9, strM1583p116, numValueOf11117, numValueOf11118, str19));
            alignment = c0229a.f815c;
            if (alignment == null) {
                alignment = c0229a.f814b;
            }
            if (alignment == null) {
                str20 = TtmlNode.CENTER;
                i34 = 2;
            } else {
                i29 = a.f32613a[alignment.ordinal()];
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
            sb4.append(aVar.f32590a);
            sb4.append("</span></div>");
            i10 = i16 + 1;
            c9243c = this;
            list2 = list2;
            i32 = 1;
            str2 = str13;
            str3 = str14;
        }
        sb4.append("</div>");
        return sb4.toString();
    }

    /* JADX INFO: renamed from: d */
    public final void m13048d() {
        this.f32601b.evaluateJavascript("(function() { document.body.innerHTML = '" + m13047c().replace("\\", "\\\\").replace("'", "\\'").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r") + "';})()", null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f32602c.isEmpty()) {
            return;
        }
        m13048d();
    }
}
