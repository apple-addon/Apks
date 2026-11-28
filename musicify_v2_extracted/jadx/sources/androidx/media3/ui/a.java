package androidx.media3.ui;

import A.e;
import C3.C1005x;
import L4.g;
import L4.k;
import L4.l;
import Tf.f;
import Tf.q;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<B3.a> f32097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f32098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L4.b f32099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32103h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32105k;
    public final float l;

    public a(Context context) {
        super(context, null);
        this.f32096a = new ArrayList();
        this.f32097b = Collections.EMPTY_LIST;
        this.f32098c = 0.0533f;
        this.f32099d = L4.b.f11570g;
        this.f32100e = 0.2f;
        this.l = context.getResources().getDisplayMetrics().density;
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(List list, L4.b bVar, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f32097b = (List) g.a(list).stream().map(new L4.c()).collect(Collectors.toList());
        this.f32099d = bVar;
        this.f32098c = f10;
        this.f32100e = f11;
        float f17 = this.l;
        this.f32101f = f12 * f17;
        this.f32102g = f13 * f17;
        this.f32103h = f14 * f17;
        this.f32104j = f15 * f17;
        this.f32105k = f16 * f17;
        while (true) {
            ArrayList arrayList = this.f32096a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new k(getContext()));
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
        List<String> listB;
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
        a aVar = this;
        Canvas canvas2 = canvas;
        List<B3.a> list = aVar.f32097b;
        if (list.isEmpty()) {
            return;
        }
        int height = aVar.getHeight();
        int paddingLeft = aVar.getPaddingLeft();
        int paddingTop = aVar.getPaddingTop();
        int width = aVar.getWidth() - aVar.getPaddingRight();
        int paddingBottom = height - aVar.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i20 = paddingBottom - paddingTop;
        float fB = l.b(0, height, i20, aVar.f32098c);
        float f15 = 0.0f;
        if (fB <= 0.0f) {
            return;
        }
        int size = list.size();
        int i21 = 0;
        while (i21 < size) {
            float f16 = f15;
            B3.a aVarA = list.get(i21);
            if (aVarA.f848p != Integer.MIN_VALUE) {
                B3.a.C0012a c0012aA = aVarA.a();
                c0012aA.f858h = -3.4028235E38f;
                c0012aA.f859i = Integer.MIN_VALUE;
                c0012aA.f853c = null;
                int i22 = aVarA.f839f;
                float f17 = aVarA.f838e;
                if (i22 == 0) {
                    c0012aA.f855e = 1.0f - f17;
                    c0012aA.f856f = 0;
                } else {
                    c0012aA.f855e = (-f17) - 1.0f;
                    c0012aA.f856f = 1;
                }
                int i23 = aVarA.f840g;
                if (i23 == 0) {
                    c0012aA.f857g = 2;
                } else if (i23 == 2) {
                    c0012aA.f857g = 0;
                }
                aVarA = c0012aA.a();
            }
            float fB2 = l.b(aVarA.f846n, height, i20, aVarA.f847o);
            float f18 = aVarA.f838e;
            List<B3.a> list2 = list;
            int i24 = aVarA.f839f;
            if (f18 == r3 || i24 != 1) {
                i10 = paddingLeft;
                i11 = (int) (((double) i20) * 0.05d);
                i12 = (int) (((double) (width - i10)) * 0.05d);
            } else {
                i10 = paddingLeft;
                i12 = 0;
                i11 = 0;
            }
            k kVar = (k) aVar.f32096a.get(i21);
            int i25 = i12;
            L4.b bVar = aVar.f32099d;
            int i26 = paddingTop;
            float f19 = aVar.f32100e;
            int i27 = width;
            float f20 = aVar.f32101f;
            int i28 = paddingBottom;
            float f21 = aVar.f32102g;
            int i29 = i20;
            float f22 = aVar.f32103h;
            int i30 = height;
            float f23 = aVar.f32104j;
            int i31 = size;
            float f24 = aVar.f32105k;
            int i32 = i10 + i11;
            int i33 = i21;
            int i34 = i26 + i25;
            int i35 = i27 - i11;
            int i36 = i28 - i11;
            kVar.getClass();
            Bitmap bitmap = aVarA.f837d;
            boolean z10 = bitmap == null;
            ?? spannableStringBuilder = aVarA.f834a;
            if (z10) {
                if (TextUtils.isEmpty(spannableStringBuilder)) {
                    f11 = fB;
                } else {
                    f10 = f19;
                    i13 = aVarA.l ? aVarA.f845m : bVar.f11573c;
                }
                i21 = i33 + 1;
                fB = f11;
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
                aVar = this;
            } else {
                f10 = f19;
                i13 = -16777216;
            }
            ?? r10 = kVar.f11606j;
            float f25 = fB;
            TextPaint textPaint = kVar.f11602f;
            float f26 = aVarA.f844k;
            float f27 = aVarA.f843j;
            int i37 = aVarA.f842i;
            float f28 = aVarA.f841h;
            int i38 = aVarA.f840g;
            Layout.Alignment alignment = aVarA.f835b;
            if ((r10 == spannableStringBuilder || (r10 != 0 && r10.equals(spannableStringBuilder))) && Objects.equals(kVar.f11607k, alignment) && kVar.l == bitmap && kVar.f11608m == f18 && kVar.f11609n == i24) {
                i14 = i38;
                if (Integer.valueOf(kVar.f11610o).equals(Integer.valueOf(i14)) && kVar.f11611p == f28 && Integer.valueOf(kVar.f11612q).equals(Integer.valueOf(i37)) && kVar.f11613r == f27 && kVar.f11614s == f26 && kVar.f11615t == bVar.f11571a && kVar.f11616u == bVar.f11572b && kVar.f11617v == i13 && kVar.f11618x == bVar.f11574d && kVar.w == bVar.f11575e && Objects.equals(textPaint.getTypeface(), bVar.f11576f) && kVar.f11619y == f25 && kVar.f11620z == fB2) {
                    float f29 = kVar.f11580A;
                    if (f29 == f10 && Math.abs(f29 - f10) < 1.0E-4f && Math.abs(kVar.f11581B - f20) < 1.0E-4f && Math.abs(kVar.f11582C - f21) < 1.0E-4f && Math.abs(kVar.f11583D - f22) < 1.0E-4f && Math.abs(kVar.f11584E - f23) < 1.0E-4f && Math.abs(kVar.f11585F - f24) < 1.0E-4f && kVar.f11586G == i32 && kVar.f11587H == i34 && kVar.f11588I == i35 && kVar.f11589J == i36) {
                        kVar.a(canvas2, z10);
                        f11 = f25;
                    }
                    i21 = i33 + 1;
                    fB = f11;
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
                    aVar = this;
                }
            } else {
                i14 = i38;
            }
            q qVar = L4.a.f11567a;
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
                                listB = L4.a.f11568b.b(spannableStringBuilder);
                                i15 = 2;
                            } else {
                                listB = L4.a.f11567a.b(spannableStringBuilder);
                                i15 = 1;
                            }
                            List<String> list3 = listB;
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
                            f fVar = L4.a.f11569c;
                            fVar.getClass();
                            Iterator it = arrayList.iterator();
                            StringBuilder sb2 = new StringBuilder();
                            fVar.a(sb2, it);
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
                                        StringBuilder sbD = e.d("Span out of bounds: start=", spanStart, ",end=", spanEnd, ",len=");
                                        sbD.append(spannableStringBuilder.length());
                                        C1005x.g(sbD.toString());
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
            kVar.f11606j = spannableStringBuilder;
            kVar.f11607k = alignment;
            kVar.l = bitmap;
            kVar.f11608m = f18;
            kVar.f11609n = i24;
            kVar.f11610o = i14;
            kVar.f11611p = f28;
            kVar.f11612q = i37;
            kVar.f11613r = f27;
            kVar.f11614s = f26;
            kVar.f11615t = bVar.f11571a;
            kVar.f11616u = bVar.f11572b;
            kVar.f11617v = i13;
            kVar.f11618x = bVar.f11574d;
            kVar.w = bVar.f11575e;
            textPaint.setTypeface(bVar.f11576f);
            f11 = f25;
            kVar.f11619y = f11;
            kVar.f11620z = fB2;
            kVar.f11580A = f10;
            kVar.f11581B = f20;
            kVar.f11582C = f21;
            kVar.f11583D = f22;
            kVar.f11584E = f23;
            kVar.f11585F = f24;
            kVar.f11586G = i32;
            kVar.f11587H = i34;
            kVar.f11588I = i16;
            kVar.f11589J = i36;
            if (z10) {
                kVar.f11606j.getClass();
                CharSequence charSequence = kVar.f11606j;
                SpannableStringBuilder spannableStringBuilder2 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(kVar.f11606j);
                int i47 = kVar.f11588I - kVar.f11586G;
                int i48 = kVar.f11589J - kVar.f11587H;
                textPaint.setTextSize(kVar.f11619y);
                int i49 = (int) ((kVar.f11619y * 0.125f) + 0.5f);
                int i50 = i49 * 2;
                int i51 = ((i47 - i50) - ((int) kVar.f11581B)) - ((int) kVar.f11582C);
                float f30 = kVar.f11613r;
                if (f30 != r3) {
                    i51 = (int) (i51 * f30);
                }
                int i52 = i51;
                if (i52 <= 0) {
                    C1005x.g("Skipped drawing subtitle cue (insufficient space)");
                } else {
                    if (kVar.f11620z > f16) {
                        i19 = 0;
                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan((int) kVar.f11620z), 0, spannableStringBuilder2.length(), 16711680);
                    } else {
                        i19 = 0;
                    }
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder2);
                    if (kVar.f11618x == 1) {
                        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder3.getSpans(i19, spannableStringBuilder3.length(), ForegroundColorSpan.class);
                        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                            spannableStringBuilder3.removeSpan(foregroundColorSpan);
                        }
                    }
                    Layout.Alignment alignment2 = kVar.f11607k;
                    if (alignment2 == null) {
                        alignment2 = Layout.Alignment.ALIGN_CENTER;
                    }
                    Layout.Alignment alignment3 = alignment2;
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, i52, alignment3, kVar.f11600d, kVar.f11601e, true);
                    kVar.f11590K = staticLayout;
                    int height2 = staticLayout.getHeight();
                    int lineCount = kVar.f11590K.getLineCount();
                    int iMax2 = 0;
                    for (int i53 = 0; i53 < lineCount; i53++) {
                        iMax2 = Math.max((int) Math.ceil(kVar.f11590K.getLineWidth(i53)), iMax2);
                    }
                    int i54 = iMax2 + i50;
                    float f31 = i54;
                    float f32 = kVar.f11611p;
                    if (f32 != r3) {
                        int iRound2 = Math.round(i47 * f32);
                        int i55 = kVar.f11586G;
                        int i56 = iRound2 + i55;
                        int i57 = kVar.f11612q;
                        if (i57 == 1) {
                            i56 = ((i56 * 2) - i54) / 2;
                        } else if (i57 == 2) {
                            i56 -= i54;
                        }
                        iMax = Math.max(i56, i55);
                        iMin = Math.min(i54 + iMax, kVar.f11588I);
                    } else {
                        iMax = ((i47 - i54) / 2) + kVar.f11586G;
                        iMin = iMax + i54;
                    }
                    int i58 = iMin - iMax;
                    if (i58 <= 0) {
                        C1005x.g("Skipped drawing subtitle cue (invalid horizontal positioning)");
                    } else {
                        float f33 = kVar.f11608m;
                        if (f33 != -8388609) {
                            if (kVar.f11609n == 0) {
                                iRound = Math.round(i48 * f33) + kVar.f11587H;
                                int i59 = kVar.f11610o;
                                if (i59 == 2) {
                                    iRound -= height2;
                                } else if (i59 == 1) {
                                    iRound = ((iRound * 2) - height2) / 2;
                                }
                            } else {
                                int lineBottom = kVar.f11590K.getLineBottom(0) - kVar.f11590K.getLineTop(0);
                                float f34 = kVar.f11608m;
                                iRound = f34 >= f16 ? Math.round(f34 * lineBottom) + kVar.f11587H : (Math.round((f34 + 1.0f) * lineBottom) + kVar.f11589J) - height2;
                            }
                            int i60 = iRound + height2;
                            int i61 = kVar.f11589J;
                            if (i60 > i61) {
                                iRound = i61 - height2;
                            } else {
                                int i62 = kVar.f11587H;
                                if (iRound < i62) {
                                    iRound = i62;
                                }
                            }
                        } else {
                            iRound = (kVar.f11589J - height2) - ((int) (i48 * kVar.f11580A));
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
                        kVar.f11590K = new StaticLayout(spannableStringBuilder4, textPaint, i58, alignment3, kVar.f11600d, kVar.f11601e, true);
                        kVar.f11591L = new StaticLayout(spannableStringBuilder3, textPaint, i58, alignment3, kVar.f11600d, kVar.f11601e, true);
                        kVar.f11592M = iMax;
                        kVar.f11593N = iRound;
                        kVar.f11594O = i49;
                        kVar.f11596Q.set(f14 - kVar.f11581B, -kVar.f11583D, f14 + f31 + kVar.f11582C, height2 + kVar.f11584E);
                    }
                }
            } else {
                kVar.l.getClass();
                Bitmap bitmap2 = kVar.l;
                int i63 = kVar.f11588I;
                int i64 = kVar.f11586G;
                int i65 = kVar.f11589J;
                int i66 = kVar.f11587H;
                float f36 = i63 - i64;
                float f37 = (kVar.f11611p * f36) + i64;
                float f38 = i65 - i66;
                float f39 = (kVar.f11608m * f38) + i66;
                int iRound3 = Math.round(f36 * kVar.f11613r);
                float f40 = kVar.f11614s;
                int iRound4 = f40 != r3 ? Math.round(f38 * f40) : Math.round((bitmap2.getHeight() / bitmap2.getWidth()) * iRound3);
                int i67 = kVar.f11612q;
                if (i67 == 2) {
                    f12 = iRound3;
                } else {
                    if (i67 == 1) {
                        f12 = iRound3 / 2;
                    }
                    int iRound5 = Math.round(f37);
                    i18 = kVar.f11610o;
                    if (i18 == 2) {
                        f13 = iRound4;
                    } else {
                        if (i18 == 1) {
                            f13 = iRound4 / 2;
                        }
                        int iRound6 = Math.round(f39);
                        kVar.f11595P = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                    }
                    f39 -= f13;
                    int iRound7 = Math.round(f39);
                    kVar.f11595P = new Rect(iRound5, iRound7, iRound3 + iRound5, iRound4 + iRound7);
                }
                f37 -= f12;
                int iRound8 = Math.round(f37);
                i18 = kVar.f11610o;
                if (i18 == 2) {
                    f13 = iRound4;
                } else {
                    if (i18 == 1) {
                        f13 = iRound4 / 2;
                    }
                    int iRound9 = Math.round(f39);
                    kVar.f11595P = new Rect(iRound8, iRound9, iRound3 + iRound8, iRound4 + iRound9);
                }
                f39 -= f13;
                int iRound10 = Math.round(f39);
                kVar.f11595P = new Rect(iRound8, iRound10, iRound3 + iRound8, iRound4 + iRound10);
            }
            canvas2 = canvas;
            kVar.a(canvas2, z10);
            i21 = i33 + 1;
            fB = f11;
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
            aVar = this;
        }
    }
}
