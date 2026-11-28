package com.apple.android.music.common.closecaptions;

import S7.a;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SubtitleView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f41357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<PlayerTimedTextItem> f41358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediaPlayerCaptionStyleCompat f41362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f41363g;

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
        List<PlayerTimedTextItem> list = subtitleView.f41358b;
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
        float f15 = subtitleView.f41359c * (paddingBottom - paddingTop);
        float f16 = 0.0f;
        if (f15 <= 0.0f) {
            return;
        }
        int i25 = 0;
        while (i25 < size) {
            a aVar = (a) subtitleView.f41357a.get(i25);
            PlayerTimedTextItem playerTimedTextItem = subtitleView.f41358b.get(i25);
            boolean z10 = subtitleView.f41360d;
            boolean z11 = subtitleView.f41361e;
            MediaPlayerCaptionStyleCompat mediaPlayerCaptionStyleCompat = subtitleView.f41362f;
            float f17 = f16;
            float f18 = subtitleView.f41363g;
            aVar.getClass();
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
            CharSequence charSequence2 = aVar.f19167j;
            i11 = i25;
            CharSequence text = playerTimedTextItem.getText();
            TextPaint textPaint = aVar.f19165h;
            if (charSequence2 == text || (charSequence2 != null && charSequence2.equals(text))) {
                Layout.Alignment alignment3 = aVar.f19168k;
                Layout.Alignment textAlignment = playerTimedTextItem.getTextAlignment();
                if ((alignment3 == null ? textAlignment == null : alignment3.equals(textAlignment)) && aVar.l == playerTimedTextItem.getImage() && aVar.f19169m == playerTimedTextItem.getLinePosition() && aVar.f19170n == playerTimedTextItem.getLineType() && Integer.valueOf(aVar.f19171o).equals(Integer.valueOf(playerTimedTextItem.getAnchorType())) && aVar.f19172p == playerTimedTextItem.getPosition() && Integer.valueOf(aVar.f19173q).equals(Integer.valueOf(playerTimedTextItem.getLineAnchorType())) && aVar.f19174r == playerTimedTextItem.getSize() && aVar.f19175s == playerTimedTextItem.getImageHeight() && aVar.f19176t == z10 && aVar.f19177u == z11 && aVar.f19178v == mediaPlayerCaptionStyleCompat.getForegroundColor() && aVar.w == mediaPlayerCaptionStyleCompat.getBackGroundColor() && aVar.f19179x == i26 && aVar.f19181z == mediaPlayerCaptionStyleCompat.getEdgeType() && aVar.f19180y == mediaPlayerCaptionStyleCompat.getEdgeColor()) {
                    Typeface typeface = textPaint.getTypeface();
                    Typeface typeface2 = mediaPlayerCaptionStyleCompat.getTypeface();
                    if ((typeface == null ? typeface2 == null : typeface.equals(typeface2)) && aVar.f19147A == f15 && aVar.f19148B == f18 && aVar.f19149C == paddingLeft && aVar.f19150D == paddingTop && aVar.f19151E == paddingRight && aVar.f19152F == paddingBottom) {
                        aVar.a(canvas2, z12);
                    }
                    i25 = i11 + 1;
                    subtitleView = this;
                    f16 = f17;
                    size = i10;
                    f15 = f15;
                    paddingBottom = paddingBottom;
                }
            }
            aVar.f19167j = playerTimedTextItem.getText();
            aVar.f19168k = playerTimedTextItem.getTextAlignment();
            aVar.l = playerTimedTextItem.getImage();
            aVar.f19169m = playerTimedTextItem.getLinePosition();
            aVar.f19170n = playerTimedTextItem.getLineType();
            aVar.f19171o = playerTimedTextItem.getAnchorType();
            aVar.f19172p = playerTimedTextItem.getPosition();
            aVar.f19173q = playerTimedTextItem.getLineAnchorType();
            aVar.f19174r = playerTimedTextItem.getSize();
            aVar.f19175s = playerTimedTextItem.getImageHeight();
            aVar.f19176t = z10;
            aVar.f19177u = z11;
            aVar.f19178v = mediaPlayerCaptionStyleCompat.getForegroundColor();
            aVar.w = mediaPlayerCaptionStyleCompat.getBackGroundColor();
            aVar.f19179x = i26;
            aVar.f19181z = mediaPlayerCaptionStyleCompat.getEdgeType();
            aVar.f19180y = mediaPlayerCaptionStyleCompat.getEdgeColor();
            textPaint.setTypeface(mediaPlayerCaptionStyleCompat.getTypeface());
            aVar.f19147A = f15;
            aVar.f19148B = f18;
            aVar.f19149C = paddingLeft;
            aVar.f19150D = paddingTop;
            aVar.f19151E = paddingRight;
            aVar.f19152F = paddingBottom;
            if (z12) {
                int i27 = paddingRight - paddingLeft;
                int i28 = paddingBottom - paddingTop;
                textPaint.setTextSize(f15);
                int i29 = (int) ((aVar.f19147A * 0.125f) + 0.5f);
                int i30 = i29 * 2;
                int i31 = i27 - i30;
                float f19 = aVar.f19174r;
                if (f19 != -3.4028235E38f) {
                    i31 = (int) (i31 * f19);
                }
                int i32 = i31;
                if (i32 <= 0) {
                    f15 = f15;
                    paddingBottom = paddingBottom;
                } else {
                    if (aVar.f19177u && aVar.f19176t) {
                        string = aVar.f19167j;
                    } else {
                        if (aVar.f19176t) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(aVar.f19167j);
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
                            string = aVar.f19167j.toString();
                        }
                        alignment = aVar.f19168k;
                        if (alignment == null) {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        alignment2 = alignment;
                        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i32, alignment2, aVar.f19163f, aVar.f19164g, true);
                        aVar.f19153G = staticLayout;
                        height = staticLayout.getHeight();
                        lineCount = aVar.f19153G.getLineCount();
                        i13 = 0;
                        iMax = 0;
                        while (i13 < lineCount) {
                            iMax = Math.max((int) Math.ceil(aVar.f19153G.getLineWidth(i13)), iMax);
                            i13++;
                            height = height;
                        }
                        i14 = height;
                        if (aVar.f19174r != -3.4028235E38f || iMax >= i32) {
                            i15 = iMax;
                        } else {
                            i15 = i32;
                        }
                        i16 = i15 + i30;
                        f12 = aVar.f19172p;
                        if (f12 != -3.4028235E38f) {
                            int iRound3 = Math.round(i27 * f12);
                            int i34 = aVar.f19149C;
                            i23 = iRound3 + i34;
                            i24 = aVar.f19173q;
                            if (i24 == 2) {
                                i23 -= i16;
                            } else if (i24 == 1) {
                                i23 = ((i23 * 2) - i16) / 2;
                            }
                            iMax2 = Math.max(i23, i34);
                            iMin = Math.min(iMax2 + i16, aVar.f19151E);
                        } else {
                            iMax2 = (i27 - i16) / 2;
                            iMin = iMax2 + i16;
                        }
                        i17 = iMin - iMax2;
                        if (i17 <= 0) {
                            f13 = aVar.f19169m;
                            if (f13 != -3.4028235E38f) {
                                if (aVar.f19170n == 0) {
                                    iRound = Math.round(i28 * f13) + aVar.f19150D;
                                } else {
                                    lineBottom = aVar.f19153G.getLineBottom(0) - aVar.f19153G.getLineTop(0);
                                    f14 = aVar.f19169m;
                                    if (f14 >= f17) {
                                        iRound2 = Math.round(f14 * lineBottom);
                                        i18 = aVar.f19150D;
                                    } else {
                                        iRound2 = Math.round((f14 + 1.0f) * lineBottom);
                                        i18 = aVar.f19152F;
                                    }
                                    iRound = iRound2 + i18;
                                }
                                i19 = aVar.f19171o;
                                if (i19 == 2) {
                                    iRound -= i14;
                                } else if (i19 == 1) {
                                    iRound = ((iRound * 2) - i14) / 2;
                                }
                                i20 = iRound + i14;
                                i21 = aVar.f19152F;
                                if (i20 > i21) {
                                    iRound = i21 - i14;
                                } else {
                                    i22 = aVar.f19150D;
                                    if (iRound < i22) {
                                        iRound = i22;
                                    }
                                }
                            } else {
                                iRound = (aVar.f19152F - i14) - ((int) (i28 * aVar.f19148B));
                            }
                            aVar.f19153G = new StaticLayout(charSequence, textPaint, i17, alignment2, aVar.f19163f, aVar.f19164g, true);
                            aVar.f19154H = iMax2;
                            aVar.f19155I = iRound;
                            aVar.f19156J = i29;
                        }
                    }
                    charSequence = string;
                    alignment = aVar.f19168k;
                    if (alignment == null) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                    alignment2 = alignment;
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, i32, alignment2, aVar.f19163f, aVar.f19164g, true);
                    aVar.f19153G = staticLayout2;
                    height = staticLayout2.getHeight();
                    lineCount = aVar.f19153G.getLineCount();
                    i13 = 0;
                    iMax = 0;
                    while (i13 < lineCount) {
                        iMax = Math.max((int) Math.ceil(aVar.f19153G.getLineWidth(i13)), iMax);
                        i13++;
                        height = height;
                    }
                    i14 = height;
                    if (aVar.f19174r != -3.4028235E38f) {
                        i15 = iMax;
                    } else {
                        i15 = iMax;
                    }
                    i16 = i15 + i30;
                    f12 = aVar.f19172p;
                    if (f12 != -3.4028235E38f) {
                        int iRound4 = Math.round(i27 * f12);
                        int i35 = aVar.f19149C;
                        i23 = iRound4 + i35;
                        i24 = aVar.f19173q;
                        if (i24 == 2) {
                            i23 -= i16;
                        } else if (i24 == 1) {
                            i23 = ((i23 * 2) - i16) / 2;
                        }
                        iMax2 = Math.max(i23, i35);
                        iMin = Math.min(iMax2 + i16, aVar.f19151E);
                    } else {
                        iMax2 = (i27 - i16) / 2;
                        iMin = iMax2 + i16;
                    }
                    i17 = iMin - iMax2;
                    if (i17 <= 0) {
                        f13 = aVar.f19169m;
                        if (f13 != -3.4028235E38f) {
                            if (aVar.f19170n == 0) {
                                iRound = Math.round(i28 * f13) + aVar.f19150D;
                            } else {
                                lineBottom = aVar.f19153G.getLineBottom(0) - aVar.f19153G.getLineTop(0);
                                f14 = aVar.f19169m;
                                if (f14 >= f17) {
                                    iRound2 = Math.round(f14 * lineBottom);
                                    i18 = aVar.f19150D;
                                } else {
                                    iRound2 = Math.round((f14 + 1.0f) * lineBottom);
                                    i18 = aVar.f19152F;
                                }
                                iRound = iRound2 + i18;
                            }
                            i19 = aVar.f19171o;
                            if (i19 == 2) {
                                iRound -= i14;
                            } else if (i19 == 1) {
                                iRound = ((iRound * 2) - i14) / 2;
                            }
                            i20 = iRound + i14;
                            i21 = aVar.f19152F;
                            if (i20 > i21) {
                                iRound = i21 - i14;
                            } else {
                                i22 = aVar.f19150D;
                                if (iRound < i22) {
                                    iRound = i22;
                                }
                            }
                        } else {
                            iRound = (aVar.f19152F - i14) - ((int) (i28 * aVar.f19148B));
                        }
                        aVar.f19153G = new StaticLayout(charSequence, textPaint, i17, alignment2, aVar.f19163f, aVar.f19164g, true);
                        aVar.f19154H = iMax2;
                        aVar.f19155I = iRound;
                        aVar.f19156J = i29;
                    }
                }
            } else {
                f15 = f15;
                paddingBottom = paddingBottom;
                float f20 = paddingRight - paddingLeft;
                float f21 = (aVar.f19172p * f20) + paddingLeft;
                float f22 = paddingBottom - paddingTop;
                float f23 = (aVar.f19169m * f22) + paddingTop;
                int iRound5 = Math.round(f20 * aVar.f19174r);
                float f24 = aVar.f19175s;
                int iRound6 = f24 != -3.4028235E38f ? Math.round(f22 * f24) : Math.round((aVar.l.getHeight() / aVar.l.getWidth()) * iRound5);
                int i36 = aVar.f19171o;
                if (i36 == 2) {
                    f10 = iRound5;
                } else {
                    if (i36 == 1) {
                        f10 = iRound5 / 2;
                    }
                    int iRound7 = Math.round(f21);
                    i12 = aVar.f19173q;
                    if (i12 == 2) {
                        f11 = iRound6;
                    } else {
                        if (i12 == 1) {
                            f11 = iRound6 / 2;
                        }
                        int iRound8 = Math.round(f23);
                        aVar.f19157K = new Rect(iRound7, iRound8, iRound5 + iRound7, iRound6 + iRound8);
                    }
                    f23 -= f11;
                    int iRound9 = Math.round(f23);
                    aVar.f19157K = new Rect(iRound7, iRound9, iRound5 + iRound7, iRound6 + iRound9);
                }
                f21 -= f10;
                int iRound10 = Math.round(f21);
                i12 = aVar.f19173q;
                if (i12 == 2) {
                    f11 = iRound6;
                } else {
                    if (i12 == 1) {
                        f11 = iRound6 / 2;
                    }
                    int iRound11 = Math.round(f23);
                    aVar.f19157K = new Rect(iRound10, iRound11, iRound5 + iRound10, iRound6 + iRound11);
                }
                f23 -= f11;
                int iRound12 = Math.round(f23);
                aVar.f19157K = new Rect(iRound10, iRound12, iRound5 + iRound10, iRound6 + iRound12);
            }
            canvas2 = canvas;
            aVar.a(canvas2, z12);
            i25 = i11 + 1;
            subtitleView = this;
            f16 = f17;
            size = i10;
            f15 = f15;
            paddingBottom = paddingBottom;
        }
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        if (this.f41361e == z10) {
            return;
        }
        this.f41361e = z10;
        invalidate();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        if (this.f41360d == z10 && this.f41361e == z10) {
            return;
        }
        this.f41360d = z10;
        this.f41361e = z10;
        invalidate();
    }

    public void setBottomPaddingFraction(float f10) {
        if (this.f41363g == f10) {
            return;
        }
        this.f41363g = f10;
        invalidate();
    }

    public void setCues(List<PlayerTimedTextItem> list) {
        if (this.f41358b == list) {
            return;
        }
        this.f41358b = list;
        int size = list == null ? 0 : list.size();
        while (true) {
            ArrayList arrayList = this.f41357a;
            if (arrayList.size() >= size) {
                invalidate();
                return;
            }
            arrayList.add(new a(getContext()));
        }
    }

    public void setFractionalTextSize(float f10) {
        if (this.f41359c == f10) {
            return;
        }
        this.f41359c = f10;
        invalidate();
    }

    public void setStyle(MediaPlayerCaptionStyleCompat mediaPlayerCaptionStyleCompat) {
        if (this.f41362f == mediaPlayerCaptionStyleCompat) {
            return;
        }
        this.f41362f = mediaPlayerCaptionStyleCompat;
        invalidate();
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41357a = new ArrayList();
        this.f41359c = 0.0533f;
        this.f41360d = true;
        this.f41361e = true;
        this.f41362f = MediaPlayerCaptionStyleCompat.DEFAULT;
        this.f41363g = 0.08f;
    }
}
