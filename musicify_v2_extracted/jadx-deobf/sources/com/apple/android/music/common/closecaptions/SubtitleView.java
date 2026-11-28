package com.apple.android.music.common.closecaptions;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import com.apple.android.music.playback.model.PlayerTimedTextItem;
import com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat;
import java.util.ArrayList;
import java.util.List;
import p385S7.C5751a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SubtitleView extends View {

    /* JADX INFO: renamed from: a */
    public final ArrayList f42549a;

    /* JADX INFO: renamed from: b */
    public List<PlayerTimedTextItem> f42550b;

    /* JADX INFO: renamed from: c */
    public float f42551c;

    /* JADX INFO: renamed from: d */
    public boolean f42552d;

    /* JADX INFO: renamed from: e */
    public boolean f42553e;

    /* JADX INFO: renamed from: f */
    public MediaPlayerCaptionStyleCompat f42554f;

    /* JADX INFO: renamed from: g */
    public float f42555g;

    public SubtitleView(Context context) {
        this(context, null);
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private MediaPlayerCaptionStyleCompat getUserCaptionStyleV19() {
        return MediaPlayerCaptionStyleCompat.createFromCaptionStyle(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0287  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b0 A[LOOP:1: B:122:0x02ae->B:123:0x02b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:138:0x0306  */
    /* JADX WARN: Code duplicated, block: B:142:0x0313  */
    /* JADX WARN: Code duplicated, block: B:144:0x0319  */
    /* JADX WARN: Code duplicated, block: B:146:0x031d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0328  */
    /* JADX WARN: Code duplicated, block: B:149:0x033c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0346  */
    /* JADX WARN: Code duplicated, block: B:154:0x0357  */
    /* JADX WARN: Code duplicated, block: B:155:0x035a  */
    /* JADX WARN: Code duplicated, block: B:157:0x035d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0368  */
    /* JADX WARN: Code duplicated, block: B:161:0x036b  */
    /* JADX WARN: Code duplicated, block: B:163:0x036f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0371  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f7  */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int backgroundColor;
        int i10;
        int i11;
        float f10;
        int i12;
        float f11;
        CharSequence charSequence;
        CharSequence string;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int height;
        int lineCount;
        int i13;
        int iMax;
        int i14;
        int i15;
        int i16;
        float f12;
        int iMax2;
        int iMin;
        int i17;
        float f13;
        int iRound;
        int lineBottom;
        float f14;
        int iRound2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        SubtitleView subtitleView = this;
        Canvas canvas2 = canvas;
        List<PlayerTimedTextItem> list = subtitleView.f42550b;
        int size = list == null ? 0 : list.size();
        int top = subtitleView.getTop();
        int bottom = subtitleView.getBottom();
        int paddingLeft = subtitleView.getPaddingLeft() + subtitleView.getLeft();
        int paddingTop = subtitleView.getPaddingTop() + top;
        int paddingRight = subtitleView.getPaddingRight() + subtitleView.getRight();
        int paddingBottom = bottom - subtitleView.getPaddingBottom();
        if (paddingBottom <= paddingTop || paddingRight <= paddingLeft) {
            return;
        }
        float f15 = subtitleView.f42551c * (paddingBottom - paddingTop);
        float f16 = 0.0f;
        if (f15 <= 0.0f) {
            return;
        }
        int i25 = 0;
        while (i25 < size) {
            C5751a c5751a = (C5751a) subtitleView.f42549a.get(i25);
            PlayerTimedTextItem playerTimedTextItem = subtitleView.f42550b.get(i25);
            boolean z10 = subtitleView.f42552d;
            boolean z11 = subtitleView.f42553e;
            MediaPlayerCaptionStyleCompat mediaPlayerCaptionStyleCompat = subtitleView.f42554f;
            float f17 = f16;
            float f18 = subtitleView.f42555g;
            c5751a.getClass();
            boolean z12 = playerTimedTextItem.getImage() == null;
            if (z12) {
                if (TextUtils.isEmpty(playerTimedTextItem.getText())) {
                    i10 = size;
                    i11 = i25;
                } else {
                    backgroundColor = (playerTimedTextItem.hasBackgroundColor() && z10) ? playerTimedTextItem.getBackgroundColor() : mediaPlayerCaptionStyleCompat.getWindowColor();
                }
                i25 = i11 + 1;
                subtitleView = this;
                f16 = f17;
                size = i10;
                f15 = f15;
                paddingBottom = paddingBottom;
            } else {
                backgroundColor = -16777216;
            }
            int i26 = backgroundColor;
            i10 = size;
            CharSequence charSequence2 = c5751a.f19412j;
            i11 = i25;
            CharSequence text = playerTimedTextItem.getText();
            TextPaint textPaint = c5751a.f19410h;
            if (charSequence2 == text || (charSequence2 != null && charSequence2.equals(text))) {
                Layout.Alignment alignment3 = c5751a.f19413k;
                Layout.Alignment textAlignment = playerTimedTextItem.getTextAlignment();
                if ((alignment3 == null ? textAlignment == null : alignment3.equals(textAlignment)) && c5751a.f19414l == playerTimedTextItem.getImage() && c5751a.f19415m == playerTimedTextItem.getLinePosition() && c5751a.f19416n == playerTimedTextItem.getLineType() && Integer.valueOf(c5751a.f19417o).equals(Integer.valueOf(playerTimedTextItem.getAnchorType())) && c5751a.f19418p == playerTimedTextItem.getPosition() && Integer.valueOf(c5751a.f19419q).equals(Integer.valueOf(playerTimedTextItem.getLineAnchorType())) && c5751a.f19420r == playerTimedTextItem.getSize() && c5751a.f19421s == playerTimedTextItem.getImageHeight() && c5751a.f19422t == z10 && c5751a.f19423u == z11 && c5751a.f19424v == mediaPlayerCaptionStyleCompat.getForegroundColor() && c5751a.f19425w == mediaPlayerCaptionStyleCompat.getBackGroundColor() && c5751a.f19426x == i26 && c5751a.f19428z == mediaPlayerCaptionStyleCompat.getEdgeType() && c5751a.f19427y == mediaPlayerCaptionStyleCompat.getEdgeColor()) {
                    Typeface typeface = textPaint.getTypeface();
                    Typeface typeface2 = mediaPlayerCaptionStyleCompat.getTypeface();
                    if ((typeface == null ? typeface2 == null : typeface.equals(typeface2)) && c5751a.f19392A == f15 && c5751a.f19393B == f18 && c5751a.f19394C == paddingLeft && c5751a.f19395D == paddingTop && c5751a.f19396E == paddingRight && c5751a.f19397F == paddingBottom) {
                        c5751a.m8301a(canvas2, z12);
                    }
                    i25 = i11 + 1;
                    subtitleView = this;
                    f16 = f17;
                    size = i10;
                    f15 = f15;
                    paddingBottom = paddingBottom;
                }
            }
            c5751a.f19412j = playerTimedTextItem.getText();
            c5751a.f19413k = playerTimedTextItem.getTextAlignment();
            c5751a.f19414l = playerTimedTextItem.getImage();
            c5751a.f19415m = playerTimedTextItem.getLinePosition();
            c5751a.f19416n = playerTimedTextItem.getLineType();
            c5751a.f19417o = playerTimedTextItem.getAnchorType();
            c5751a.f19418p = playerTimedTextItem.getPosition();
            c5751a.f19419q = playerTimedTextItem.getLineAnchorType();
            c5751a.f19420r = playerTimedTextItem.getSize();
            c5751a.f19421s = playerTimedTextItem.getImageHeight();
            c5751a.f19422t = z10;
            c5751a.f19423u = z11;
            c5751a.f19424v = mediaPlayerCaptionStyleCompat.getForegroundColor();
            c5751a.f19425w = mediaPlayerCaptionStyleCompat.getBackGroundColor();
            c5751a.f19426x = i26;
            c5751a.f19428z = mediaPlayerCaptionStyleCompat.getEdgeType();
            c5751a.f19427y = mediaPlayerCaptionStyleCompat.getEdgeColor();
            textPaint.setTypeface(mediaPlayerCaptionStyleCompat.getTypeface());
            c5751a.f19392A = f15;
            c5751a.f19393B = f18;
            c5751a.f19394C = paddingLeft;
            c5751a.f19395D = paddingTop;
            c5751a.f19396E = paddingRight;
            c5751a.f19397F = paddingBottom;
            if (z12) {
                int i27 = paddingRight - paddingLeft;
                int i28 = paddingBottom - paddingTop;
                textPaint.setTextSize(f15);
                int i29 = (int) ((c5751a.f19392A * 0.125f) + 0.5f);
                int i30 = i29 * 2;
                int i31 = i27 - i30;
                float f19 = c5751a.f19420r;
                if (f19 != -3.4028235E38f) {
                    i31 = (int) (i31 * f19);
                }
                int i32 = i31;
                if (i32 <= 0) {
                    f15 = f15;
                    paddingBottom = paddingBottom;
                } else {
                    if (c5751a.f19423u && c5751a.f19422t) {
                        string = c5751a.f19412j;
                    } else {
                        if (c5751a.f19422t) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c5751a.f19412j);
                            int length = spannableStringBuilder.length();
                            AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spannableStringBuilder.getSpans(0, length, AbsoluteSizeSpan.class);
                            RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(0, length, RelativeSizeSpan.class);
                            int length2 = absoluteSizeSpanArr.length;
                            int i33 = 0;
                            while (i33 < length2) {
                                AbsoluteSizeSpan[] absoluteSizeSpanArr2 = absoluteSizeSpanArr;
                                spannableStringBuilder.removeSpan(absoluteSizeSpanArr2[i33]);
                                i33++;
                                absoluteSizeSpanArr = absoluteSizeSpanArr2;
                            }
                            for (RelativeSizeSpan relativeSizeSpan : relativeSizeSpanArr) {
                                spannableStringBuilder.removeSpan(relativeSizeSpan);
                            }
                            charSequence = spannableStringBuilder;
                        } else {
                            string = c5751a.f19412j.toString();
                        }
                        alignment = c5751a.f19413k;
                        if (alignment == null) {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        alignment2 = alignment;
                        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i32, alignment2, c5751a.f19408f, c5751a.f19409g, true);
                        c5751a.f19398G = staticLayout;
                        height = staticLayout.getHeight();
                        lineCount = c5751a.f19398G.getLineCount();
                        i13 = 0;
                        iMax = 0;
                        while (i13 < lineCount) {
                            iMax = Math.max((int) Math.ceil(c5751a.f19398G.getLineWidth(i13)), iMax);
                            i13++;
                            height = height;
                        }
                        i14 = height;
                        if (c5751a.f19420r != -3.4028235E38f || iMax >= i32) {
                            i15 = iMax;
                        } else {
                            i15 = i32;
                        }
                        i16 = i15 + i30;
                        f12 = c5751a.f19418p;
                        if (f12 != -3.4028235E38f) {
                            int iRound3 = Math.round(i27 * f12);
                            int i34 = c5751a.f19394C;
                            i23 = iRound3 + i34;
                            i24 = c5751a.f19419q;
                            if (i24 == 2) {
                                i23 -= i16;
                            } else if (i24 == 1) {
                                i23 = ((i23 * 2) - i16) / 2;
                            }
                            iMax2 = Math.max(i23, i34);
                            iMin = Math.min(iMax2 + i16, c5751a.f19396E);
                        } else {
                            iMax2 = (i27 - i16) / 2;
                            iMin = iMax2 + i16;
                        }
                        i17 = iMin - iMax2;
                        if (i17 <= 0) {
                            f13 = c5751a.f19415m;
                            if (f13 != -3.4028235E38f) {
                                if (c5751a.f19416n == 0) {
                                    iRound = Math.round(i28 * f13) + c5751a.f19395D;
                                } else {
                                    lineBottom = c5751a.f19398G.getLineBottom(0) - c5751a.f19398G.getLineTop(0);
                                    f14 = c5751a.f19415m;
                                    if (f14 >= f17) {
                                        iRound2 = Math.round(f14 * lineBottom);
                                        i18 = c5751a.f19395D;
                                    } else {
                                        iRound2 = Math.round((f14 + 1.0f) * lineBottom);
                                        i18 = c5751a.f19397F;
                                    }
                                    iRound = iRound2 + i18;
                                }
                                i19 = c5751a.f19417o;
                                if (i19 == 2) {
                                    iRound -= i14;
                                } else if (i19 == 1) {
                                    iRound = ((iRound * 2) - i14) / 2;
                                }
                                i20 = iRound + i14;
                                i21 = c5751a.f19397F;
                                if (i20 > i21) {
                                    iRound = i21 - i14;
                                } else {
                                    i22 = c5751a.f19395D;
                                    if (iRound < i22) {
                                        iRound = i22;
                                    }
                                }
                            } else {
                                iRound = (c5751a.f19397F - i14) - ((int) (i28 * c5751a.f19393B));
                            }
                            c5751a.f19398G = new StaticLayout(charSequence, textPaint, i17, alignment2, c5751a.f19408f, c5751a.f19409g, true);
                            c5751a.f19399H = iMax2;
                            c5751a.f19400I = iRound;
                            c5751a.f19401J = i29;
                        }
                    }
                    charSequence = string;
                    alignment = c5751a.f19413k;
                    if (alignment == null) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                    alignment2 = alignment;
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, i32, alignment2, c5751a.f19408f, c5751a.f19409g, true);
                    c5751a.f19398G = staticLayout2;
                    height = staticLayout2.getHeight();
                    lineCount = c5751a.f19398G.getLineCount();
                    i13 = 0;
                    iMax = 0;
                    while (i13 < lineCount) {
                        iMax = Math.max((int) Math.ceil(c5751a.f19398G.getLineWidth(i13)), iMax);
                        i13++;
                        height = height;
                    }
                    i14 = height;
                    if (c5751a.f19420r != -3.4028235E38f) {
                        i15 = iMax;
                    } else {
                        i15 = iMax;
                    }
                    i16 = i15 + i30;
                    f12 = c5751a.f19418p;
                    if (f12 != -3.4028235E38f) {
                        int iRound4 = Math.round(i27 * f12);
                        int i35 = c5751a.f19394C;
                        i23 = iRound4 + i35;
                        i24 = c5751a.f19419q;
                        if (i24 == 2) {
                            i23 -= i16;
                        } else if (i24 == 1) {
                            i23 = ((i23 * 2) - i16) / 2;
                        }
                        iMax2 = Math.max(i23, i35);
                        iMin = Math.min(iMax2 + i16, c5751a.f19396E);
                    } else {
                        iMax2 = (i27 - i16) / 2;
                        iMin = iMax2 + i16;
                    }
                    i17 = iMin - iMax2;
                    if (i17 <= 0) {
                        f13 = c5751a.f19415m;
                        if (f13 != -3.4028235E38f) {
                            if (c5751a.f19416n == 0) {
                                iRound = Math.round(i28 * f13) + c5751a.f19395D;
                            } else {
                                lineBottom = c5751a.f19398G.getLineBottom(0) - c5751a.f19398G.getLineTop(0);
                                f14 = c5751a.f19415m;
                                if (f14 >= f17) {
                                    iRound2 = Math.round(f14 * lineBottom);
                                    i18 = c5751a.f19395D;
                                } else {
                                    iRound2 = Math.round((f14 + 1.0f) * lineBottom);
                                    i18 = c5751a.f19397F;
                                }
                                iRound = iRound2 + i18;
                            }
                            i19 = c5751a.f19417o;
                            if (i19 == 2) {
                                iRound -= i14;
                            } else if (i19 == 1) {
                                iRound = ((iRound * 2) - i14) / 2;
                            }
                            i20 = iRound + i14;
                            i21 = c5751a.f19397F;
                            if (i20 > i21) {
                                iRound = i21 - i14;
                            } else {
                                i22 = c5751a.f19395D;
                                if (iRound < i22) {
                                    iRound = i22;
                                }
                            }
                        } else {
                            iRound = (c5751a.f19397F - i14) - ((int) (i28 * c5751a.f19393B));
                        }
                        c5751a.f19398G = new StaticLayout(charSequence, textPaint, i17, alignment2, c5751a.f19408f, c5751a.f19409g, true);
                        c5751a.f19399H = iMax2;
                        c5751a.f19400I = iRound;
                        c5751a.f19401J = i29;
                    }
                }
            } else {
                f15 = f15;
                paddingBottom = paddingBottom;
                float f20 = paddingRight - paddingLeft;
                float f21 = (c5751a.f19418p * f20) + paddingLeft;
                float f22 = paddingBottom - paddingTop;
                float f23 = (c5751a.f19415m * f22) + paddingTop;
                int iRound5 = Math.round(f20 * c5751a.f19420r);
                float f24 = c5751a.f19421s;
                int iRound6 = f24 != -3.4028235E38f ? Math.round(f22 * f24) : Math.round((c5751a.f19414l.getHeight() / c5751a.f19414l.getWidth()) * iRound5);
                int i36 = c5751a.f19417o;
                if (i36 == 2) {
                    f10 = iRound5;
                } else {
                    if (i36 == 1) {
                        f10 = iRound5 / 2;
                    }
                    int iRound7 = Math.round(f21);
                    i12 = c5751a.f19419q;
                    if (i12 == 2) {
                        f11 = iRound6;
                    } else {
                        if (i12 == 1) {
                            f11 = iRound6 / 2;
                        }
                        int iRound8 = Math.round(f23);
                        c5751a.f19402K = new Rect(iRound7, iRound8, iRound5 + iRound7, iRound6 + iRound8);
                    }
                    f23 -= f11;
                    int iRound9 = Math.round(f23);
                    c5751a.f19402K = new Rect(iRound7, iRound9, iRound5 + iRound7, iRound6 + iRound9);
                }
                f21 -= f10;
                int iRound10 = Math.round(f21);
                i12 = c5751a.f19419q;
                if (i12 == 2) {
                    f11 = iRound6;
                } else {
                    if (i12 == 1) {
                        f11 = iRound6 / 2;
                    }
                    int iRound11 = Math.round(f23);
                    c5751a.f19402K = new Rect(iRound10, iRound11, iRound5 + iRound10, iRound6 + iRound11);
                }
                f23 -= f11;
                int iRound12 = Math.round(f23);
                c5751a.f19402K = new Rect(iRound10, iRound12, iRound5 + iRound10, iRound6 + iRound12);
            }
            canvas2 = canvas;
            c5751a.m8301a(canvas2, z12);
            i25 = i11 + 1;
            subtitleView = this;
            f16 = f17;
            size = i10;
            f15 = f15;
            paddingBottom = paddingBottom;
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        if (this.f42553e == z10) {
            return;
        }
        this.f42553e = z10;
        invalidate();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        if (this.f42552d == z10 && this.f42553e == z10) {
            return;
        }
        this.f42552d = z10;
        this.f42553e = z10;
        invalidate();
    }

    public void setBottomPaddingFraction(float f10) {
        if (this.f42555g == f10) {
            return;
        }
        this.f42555g = f10;
        invalidate();
    }

    public void setCues(List<PlayerTimedTextItem> list) {
        if (this.f42550b == list) {
            return;
        }
        this.f42550b = list;
        int size = list == null ? 0 : list.size();
        while (true) {
            ArrayList arrayList = this.f42549a;
            if (arrayList.size() >= size) {
                invalidate();
                return;
            }
            arrayList.add(new C5751a(getContext()));
        }
    }

    public void setFractionalTextSize(float f10) {
        if (this.f42551c == f10) {
            return;
        }
        this.f42551c = f10;
        invalidate();
    }

    public void setStyle(MediaPlayerCaptionStyleCompat mediaPlayerCaptionStyleCompat) {
        if (this.f42554f == mediaPlayerCaptionStyleCompat) {
            return;
        }
        this.f42554f = mediaPlayerCaptionStyleCompat;
        invalidate();
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42549a = new ArrayList();
        this.f42551c = 0.0533f;
        this.f42552d = true;
        this.f42553e = true;
        this.f42554f = MediaPlayerCaptionStyleCompat.DEFAULT;
        this.f42555g = 0.08f;
    }
}
