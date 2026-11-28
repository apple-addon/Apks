package androidx.media3.p556ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.BidiFormatter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import p000A.C0004e;
import p025B3.C0229a;
import p047C3.C0550x;
import p238L4.C3459a;
import p238L4.C3460b;
import p238L4.C3461c;
import p238L4.C3465g;
import p238L4.C3469k;
import p238L4.C3470l;
import p413Tf.C6464f;
import p413Tf.C6475q;

/* JADX INFO: renamed from: androidx.media3.ui.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9241a extends View implements SubtitleView.InterfaceC9238a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f32578a;

    /* JADX INFO: renamed from: b */
    public List<C0229a> f32579b;

    /* JADX INFO: renamed from: c */
    public float f32580c;

    /* JADX INFO: renamed from: d */
    public C3460b f32581d;

    /* JADX INFO: renamed from: e */
    public float f32582e;

    /* JADX INFO: renamed from: f */
    public float f32583f;

    /* JADX INFO: renamed from: g */
    public float f32584g;

    /* JADX INFO: renamed from: h */
    public float f32585h;

    /* JADX INFO: renamed from: j */
    public float f32586j;

    /* JADX INFO: renamed from: k */
    public float f32587k;

    /* JADX INFO: renamed from: l */
    public final float f32588l;

    public C9241a(Context context) {
        super(context, null);
        this.f32578a = new ArrayList();
        this.f32579b = Collections.EMPTY_LIST;
        this.f32580c = 0.0533f;
        this.f32581d = C3460b.f11702g;
        this.f32582e = 0.2f;
        this.f32588l = context.getResources().getDisplayMetrics().density;
    }

    @Override // androidx.media3.p556ui.SubtitleView.InterfaceC9238a
    /* JADX INFO: renamed from: a */
    public final void mo13042a(List list, C3460b c3460b, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f32579b = (List) C3465g.m5390a(list).stream().map(new C3461c()).collect(Collectors.toList());
        this.f32581d = c3460b;
        this.f32580c = f10;
        this.f32582e = f11;
        float f17 = this.f32588l;
        this.f32583f = f12 * f17;
        this.f32584g = f13 * f17;
        this.f32585h = f14 * f17;
        this.f32586j = f15 * f17;
        this.f32587k = f16 * f17;
        while (true) {
            ArrayList arrayList = this.f32578a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new C3469k(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:263:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:280:0x068c  */
    /* JADX WARN: Code duplicated, block: B:282:0x068f  */
    /* JADX WARN: Code duplicated, block: B:284:0x0692  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v29, types: [Tf.q] */
    /* JADX WARN: Type inference failed for: r9v9, types: [Tf.q] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        float f10;
        int i13;
        int i14;
        float f11;
        Object[] objArr;
        Spanned spanned;
        int[] iArr;
        int[] iArr2;
        List<String> listM8704b;
        int i15;
        int i16;
        int i17;
        float f12;
        int i18;
        float f13;
        int i19;
        int iMax;
        int iMin;
        int iRound;
        float f14;
        C9241a c9241a = this;
        Canvas canvas2 = canvas;
        List<C0229a> list = c9241a.f32579b;
        if (list.isEmpty()) {
            return;
        }
        int height = c9241a.getHeight();
        int paddingLeft = c9241a.getPaddingLeft();
        int paddingTop = c9241a.getPaddingTop();
        int width = c9241a.getWidth() - c9241a.getPaddingRight();
        int paddingBottom = height - c9241a.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i20 = paddingBottom - paddingTop;
        float fM5398b = C3470l.m5398b(0, height, i20, c9241a.f32580c);
        float f15 = 0.0f;
        if (fM5398b <= 0.0f) {
            return;
        }
        int size = list.size();
        int i21 = 0;
        while (i21 < size) {
            float f16 = f15;
            C0229a c0229aM477a = list.get(i21);
            if (c0229aM477a.f828p != Integer.MIN_VALUE) {
                C0229a.a aVarM475a = c0229aM477a.m475a();
                aVarM475a.f838h = -3.4028235E38f;
                aVarM475a.f839i = Integer.MIN_VALUE;
                aVarM475a.f833c = null;
                int i22 = c0229aM477a.f818f;
                float f17 = c0229aM477a.f817e;
                if (i22 == 0) {
                    aVarM475a.f835e = 1.0f - f17;
                    aVarM475a.f836f = 0;
                } else {
                    aVarM475a.f835e = (-f17) - 1.0f;
                    aVarM475a.f836f = 1;
                }
                int i23 = c0229aM477a.f819g;
                if (i23 == 0) {
                    aVarM475a.f837g = 2;
                } else if (i23 == 2) {
                    aVarM475a.f837g = 0;
                }
                c0229aM477a = aVarM475a.m477a();
            }
            float fM5398b2 = C3470l.m5398b(c0229aM477a.f826n, height, i20, c0229aM477a.f827o);
            float f18 = c0229aM477a.f817e;
            List<C0229a> list2 = list;
            int i24 = c0229aM477a.f818f;
            if (f18 == r3 || i24 != 1) {
                i10 = paddingLeft;
                i11 = (int) (((double) i20) * 0.05d);
                i12 = (int) (((double) (width - i10)) * 0.05d);
            } else {
                i10 = paddingLeft;
                i12 = 0;
                i11 = 0;
            }
            C3469k c3469k = (C3469k) c9241a.f32578a.get(i21);
            int i25 = i12;
            C3460b c3460b = c9241a.f32581d;
            int i26 = paddingTop;
            float f19 = c9241a.f32582e;
            int i27 = width;
            float f20 = c9241a.f32583f;
            int i28 = paddingBottom;
            float f21 = c9241a.f32584g;
            int i29 = i20;
            float f22 = c9241a.f32585h;
            int i30 = height;
            float f23 = c9241a.f32586j;
            int i31 = size;
            float f24 = c9241a.f32587k;
            int i32 = i10 + i11;
            int i33 = i21;
            int i34 = i26 + i25;
            int i35 = i27 - i11;
            int i36 = i28 - i11;
            c3469k.getClass();
            Bitmap bitmap = c0229aM477a.f816d;
            boolean z10 = bitmap == null;
            ?? spannableStringBuilder = c0229aM477a.f813a;
            if (z10) {
                if (TextUtils.isEmpty(spannableStringBuilder)) {
                    f11 = fM5398b;
                } else {
                    f10 = f19;
                    i13 = c0229aM477a.f824l ? c0229aM477a.f825m : c3460b.f11705c;
                }
                i21 = i33 + 1;
                fM5398b = f11;
                f15 = f16;
                list = list2;
                paddingLeft = i10;
                paddingTop = i26;
                width = i27;
                paddingBottom = i28;
                i20 = i29;
                height = i30;
                size = i31;
                canvas2 = canvas2;
                c9241a = this;
            } else {
                f10 = f19;
                i13 = -16777216;
            }
            ?? r10 = c3469k.f11738j;
            float f25 = fM5398b;
            TextPaint textPaint = c3469k.f11734f;
            float f26 = c0229aM477a.f823k;
            float f27 = c0229aM477a.f822j;
            int i37 = c0229aM477a.f821i;
            float f28 = c0229aM477a.f820h;
            int i38 = c0229aM477a.f819g;
            Layout.Alignment alignment = c0229aM477a.f814b;
            if ((r10 == spannableStringBuilder || (r10 != 0 && r10.equals(spannableStringBuilder))) && Objects.equals(c3469k.f11739k, alignment) && c3469k.f11740l == bitmap && c3469k.f11741m == f18 && c3469k.f11742n == i24) {
                i14 = i38;
                if (Integer.valueOf(c3469k.f11743o).equals(Integer.valueOf(i14)) && c3469k.f11744p == f28 && Integer.valueOf(c3469k.f11745q).equals(Integer.valueOf(i37)) && c3469k.f11746r == f27 && c3469k.f11747s == f26 && c3469k.f11748t == c3460b.f11703a && c3469k.f11749u == c3460b.f11704b && c3469k.f11750v == i13 && c3469k.f11752x == c3460b.f11706d && c3469k.f11751w == c3460b.f11707e && Objects.equals(textPaint.getTypeface(), c3460b.f11708f) && c3469k.f11753y == f25 && c3469k.f11754z == fM5398b2) {
                    float f29 = c3469k.f11712A;
                    if (f29 == f10 && Math.abs(f29 - f10) < 1.0E-4f && Math.abs(c3469k.f11713B - f20) < 1.0E-4f && Math.abs(c3469k.f11714C - f21) < 1.0E-4f && Math.abs(c3469k.f11715D - f22) < 1.0E-4f && Math.abs(c3469k.f11716E - f23) < 1.0E-4f && Math.abs(c3469k.f11717F - f24) < 1.0E-4f && c3469k.f11718G == i32 && c3469k.f11719H == i34 && c3469k.f11720I == i35 && c3469k.f11721J == i36) {
                        c3469k.m5396a(canvas2, z10);
                        f11 = f25;
                    }
                    i21 = i33 + 1;
                    fM5398b = f11;
                    f15 = f16;
                    list = list2;
                    paddingLeft = i10;
                    paddingTop = i26;
                    width = i27;
                    paddingBottom = i28;
                    i20 = i29;
                    height = i30;
                    size = i31;
                    canvas2 = canvas2;
                    c9241a = this;
                }
            } else {
                i14 = i38;
            }
            C6475q c6475q = C3459a.f11699a;
            if (spannableStringBuilder == 0) {
                z10 = z10;
                i36 = i36;
                i16 = i35;
            } else {
                int length = spannableStringBuilder.length();
                int iCharCount = 0;
                while (true) {
                    if (iCharCount < length) {
                        int iCodePointAt = Character.codePointAt((CharSequence) spannableStringBuilder, iCharCount);
                        int i39 = length;
                        byte directionality = Character.getDirectionality(iCodePointAt);
                        int i40 = iCharCount;
                        if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                            BidiFormatter bidiFormatter = BidiFormatter.getInstance();
                            if (spannableStringBuilder instanceof Spanned) {
                                spanned = (Spanned) spannableStringBuilder;
                                Object[] spans = spanned.getSpans(0, spannableStringBuilder.length(), Object.class);
                                int[] iArr3 = new int[spans.length];
                                iArr = new int[spans.length];
                                Arrays.fill(iArr3, -1);
                                Arrays.fill(iArr, -1);
                                objArr = spans;
                                iArr2 = iArr3;
                            } else {
                                objArr = null;
                                spanned = null;
                                iArr = null;
                                iArr2 = null;
                            }
                            int[] iArr4 = iArr;
                            if (spannableStringBuilder.toString().contains("\r\n")) {
                                listM8704b = C3459a.f11700b.m8704b(spannableStringBuilder);
                                i15 = 2;
                            } else {
                                listM8704b = C3459a.f11699a.m8704b(spannableStringBuilder);
                                i15 = 1;
                            }
                            List<String> list3 = listM8704b;
                            ArrayList arrayList = new ArrayList(list3.size());
                            int i41 = 0;
                            int i42 = 0;
                            for (String str : list3) {
                                int i43 = i15;
                                int i44 = i35;
                                String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
                                if (objArr != null) {
                                    spanned.getClass();
                                    iArr2.getClass();
                                    iArr4.getClass();
                                    int length2 = strUnicodeWrap.length() - str.length();
                                    if (length2 > 0) {
                                        i42++;
                                    }
                                    for (int i45 = 0; i45 < objArr.length; i45 = i17 + 1) {
                                        if (iArr2[i45] >= 0 || spanned.getSpanStart(objArr[i45]) < i41) {
                                            i17 = i45;
                                        } else {
                                            i17 = i45;
                                            if (spanned.getSpanStart(objArr[i45]) < str.length() + i41) {
                                                iArr2[i17] = i42;
                                            }
                                        }
                                        if (iArr4[i17] < 0 && spanned.getSpanEnd(objArr[i17]) - 1 >= i41 && spanned.getSpanEnd(objArr[i17]) - 1 < str.length() + i41) {
                                            iArr4[i17] = i42;
                                        }
                                    }
                                    int length3 = str.length() + i43 + i41;
                                    if (length2 > 0) {
                                        i42++;
                                    }
                                    i41 = length3;
                                }
                                arrayList.add(strUnicodeWrap);
                                i35 = i44;
                                i15 = i43;
                                bidiFormatter = bidiFormatter;
                            }
                            i16 = i35;
                            C6464f c6464f = C3459a.f11701c;
                            c6464f.getClass();
                            Iterator it = arrayList.iterator();
                            StringBuilder sb2 = new StringBuilder();
                            c6464f.m8697a(sb2, it);
                            spannableStringBuilder = new SpannableStringBuilder(sb2.toString());
                            if (objArr != null) {
                                spanned.getClass();
                                iArr2.getClass();
                                iArr4.getClass();
                                int i46 = 0;
                                while (i46 < objArr.length) {
                                    int spanStart = spanned.getSpanStart(objArr[i46]) + iArr2[i46];
                                    int spanEnd = spanned.getSpanEnd(objArr[i46]) + iArr4[i46];
                                    int spanFlags = spanned.getSpanFlags(objArr[i46]);
                                    Object[] objArr2 = objArr;
                                    if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                                        StringBuilder sbM31d = C0004e.m31d("Span out of bounds: start=", spanStart, ",end=", spanEnd, ",len=");
                                        sbM31d.append(spannableStringBuilder.length());
                                        C0550x.m1062g(sbM31d.toString());
                                    } else {
                                        spannableStringBuilder.setSpan(objArr2[i46], spanStart, spanEnd, spanFlags);
                                    }
                                    i46++;
                                    objArr = objArr2;
                                }
                            }
                        } else {
                            iCharCount = Character.charCount(iCodePointAt) + i40;
                            length = i39;
                        }
                    } else {
                        z10 = z10;
                        i36 = i36;
                        i16 = i35;
                    }
                }
            }
            c3469k.f11738j = spannableStringBuilder;
            c3469k.f11739k = alignment;
            c3469k.f11740l = bitmap;
            c3469k.f11741m = f18;
            c3469k.f11742n = i24;
            c3469k.f11743o = i14;
            c3469k.f11744p = f28;
            c3469k.f11745q = i37;
            c3469k.f11746r = f27;
            c3469k.f11747s = f26;
            c3469k.f11748t = c3460b.f11703a;
            c3469k.f11749u = c3460b.f11704b;
            c3469k.f11750v = i13;
            c3469k.f11752x = c3460b.f11706d;
            c3469k.f11751w = c3460b.f11707e;
            textPaint.setTypeface(c3460b.f11708f);
            f11 = f25;
            c3469k.f11753y = f11;
            c3469k.f11754z = fM5398b2;
            c3469k.f11712A = f10;
            c3469k.f11713B = f20;
            c3469k.f11714C = f21;
            c3469k.f11715D = f22;
            c3469k.f11716E = f23;
            c3469k.f11717F = f24;
            c3469k.f11718G = i32;
            c3469k.f11719H = i34;
            c3469k.f11720I = i16;
            c3469k.f11721J = i36;
            if (z10) {
                c3469k.f11738j.getClass();
                CharSequence charSequence = c3469k.f11738j;
                SpannableStringBuilder spannableStringBuilder2 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(c3469k.f11738j);
                int i47 = c3469k.f11720I - c3469k.f11718G;
                int i48 = c3469k.f11721J - c3469k.f11719H;
                textPaint.setTextSize(c3469k.f11753y);
                int i49 = (int) ((c3469k.f11753y * 0.125f) + 0.5f);
                int i50 = i49 * 2;
                int i51 = ((i47 - i50) - ((int) c3469k.f11713B)) - ((int) c3469k.f11714C);
                float f30 = c3469k.f11746r;
                if (f30 != r3) {
                    i51 = (int) (i51 * f30);
                }
                int i52 = i51;
                if (i52 <= 0) {
                    C0550x.m1062g("Skipped drawing subtitle cue (insufficient space)");
                } else {
                    if (c3469k.f11754z > f16) {
                        i19 = 0;
                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) c3469k.f11754z), 0, spannableStringBuilder2.length(), 16711680);
                    } else {
                        i19 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder2);
                    if (c3469k.f11752x == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder3.getSpans(i19, spannableStringBuilder3.length(), ForegroundColorSpan.class);
                        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                            spannableStringBuilder3.removeSpan(foregroundColorSpan);
                        }
                    }
                    Layout.Alignment alignment2 = c3469k.f11739k;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, i52, alignment3, c3469k.f11732d, c3469k.f11733e, true);
                    c3469k.f11722K = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = c3469k.f11722K.getLineCount();
                    int iMax2 = 0;
                    for (int i53 = 0; i53 < lineCount; i53++) {
                        iMax2 = Math.max((int) Math.ceil(c3469k.f11722K.getLineWidth(i53)), iMax2);
                    }
                    int i54 = iMax2 + i50;
                    float f31 = i54;
                    float f32 = c3469k.f11744p;
                    if (f32 != r3) {
                        int iRound2 = Math.round(i47 * f32);
                        int i55 = c3469k.f11718G;
                        int i56 = iRound2 + i55;
                        int i57 = c3469k.f11745q;
                        if (i57 == 1) {
                            i56 = ((i56 * 2) - i54) / 2;
                        } else if (i57 == 2) {
                            i56 -= i54;
                        }
                        iMax = Math.max(i56, i55);
                        iMin = Math.min(i54 + iMax, c3469k.f11720I);
                    } else {
                        iMax = ((i47 - i54) / 2) + c3469k.f11718G;
                        iMin = iMax + i54;
                    }
                    int i58 = iMin - iMax;
                    if (i58 <= 0) {
                        C0550x.m1062g("Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f33 = c3469k.f11741m;
                        if (f33 != -8388609) {
                            if (c3469k.f11742n == 0) {
                                iRound = Math.round(i48 * f33) + c3469k.f11719H;
                                int i59 = c3469k.f11743o;
                                if (i59 == 2) {
                                    iRound -= height2;
                                } else if (i59 == 1) {
                                    iRound = ((iRound * 2) - height2) / 2;
                                }
                            } else {
                                int lineBottom = c3469k.f11722K.getLineBottom(0) - c3469k.f11722K.getLineTop(0);
                                float f34 = c3469k.f11741m;
                                iRound = f34 >= f16 ? Math.round(f34 * lineBottom) + c3469k.f11719H : (Math.round((f34 + 1.0f) * lineBottom) + c3469k.f11721J) - height2;
                            }
                            int i60 = iRound + height2;
                            int i61 = c3469k.f11721J;
                            if (i60 > i61) {
                                iRound = i61 - height2;
                            } else {
                                int i62 = c3469k.f11719H;
                                if (iRound < i62) {
                                    iRound = i62;
                                }
                            }
                        } else {
                            iRound = (c3469k.f11721J - height2) - ((int) (i48 * c3469k.f11712A));
                        }
                        float f35 = i58;
                        if (f31 >= f35) {
                            f14 = f16;
                        } else if (alignment3 == Layout.Alignment.ALIGN_CENTER) {
                            f14 = (f35 - f31) / 2.0f;
                        } else if (alignment3 == Layout.Alignment.ALIGN_OPPOSITE) {
                            f14 = f35 - f31;
                        } else {
                            f14 = f16;
                        }
                        c3469k.f11722K = new StaticLayout(spannableStringBuilder4, textPaint, i58, alignment3, c3469k.f11732d, c3469k.f11733e, true);
                        c3469k.f11723L = new StaticLayout(spannableStringBuilder3, textPaint, i58, alignment3, c3469k.f11732d, c3469k.f11733e, true);
                        c3469k.f11724M = iMax;
                        c3469k.f11725N = iRound;
                        c3469k.f11726O = i49;
                        c3469k.f11728Q.set(f14 - c3469k.f11713B, -c3469k.f11715D, f14 + f31 + c3469k.f11714C, height2 + c3469k.f11716E);
                    }
                }
            } else {
                c3469k.f11740l.getClass();
                Bitmap bitmap2 = c3469k.f11740l;
                int i63 = c3469k.f11720I;
                int i64 = c3469k.f11718G;
                int i65 = c3469k.f11721J;
                int i66 = c3469k.f11719H;
                float f36 = i63 - i64;
                float f37 = (c3469k.f11744p * f36) + i64;
                float f38 = i65 - i66;
                float f39 = (c3469k.f11741m * f38) + i66;
                int iRound3 = Math.round(f36 * c3469k.f11746r);
                float f40 = c3469k.f11747s;
                int iRound4 = f40 != r3 ? Math.round(f38 * f40) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i67 = c3469k.f11745q;
                if (i67 == 2) {
                    f12 = iRound3;
                } else {
                    if (i67 == 1) {
                        f12 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f37);
                    i18 = c3469k.f11743o;
                    if (i18 == 2) {
                        f13 = iRound4;
                    } else {
                        if (i18 == 1) {
                            f13 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f39);
                        c3469k.f11727P = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f39 -= f13;
                    int iRound7 = Math.round(f39);
                    c3469k.f11727P = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f37 -= f12;
                int iRound8 = Math.round(f37);
                i18 = c3469k.f11743o;
                if (i18 == 2) {
                    f13 = iRound4;
                } else {
                    if (i18 == 1) {
                        f13 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f39);
                    c3469k.f11727P = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f39 -= f13;
                int iRound10 = Math.round(f39);
                c3469k.f11727P = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            canvas2 = canvas;
            c3469k.m5396a(canvas2, z10);
            i21 = i33 + 1;
            fM5398b = f11;
            f15 = f16;
            list = list2;
            paddingLeft = i10;
            paddingTop = i26;
            width = i27;
            paddingBottom = i28;
            i20 = i29;
            height = i30;
            size = i31;
            canvas2 = canvas2;
            c9241a = this;
        }
    }
}
