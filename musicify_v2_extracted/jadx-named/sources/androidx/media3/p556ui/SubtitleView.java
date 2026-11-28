package androidx.media3.p556ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p025B3.C0229a;
import p025B3.InterfaceC0234f;
import p238L4.C3460b;
import p238L4.C3470l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public InterfaceC9238a f32548H;

    /* JADX INFO: renamed from: L */
    public View f32549L;

    /* JADX INFO: renamed from: a */
    public List<C0229a> f32550a;

    /* JADX INFO: renamed from: b */
    public C3460b f32551b;

    /* JADX INFO: renamed from: c */
    public List<String> f32552c;

    /* JADX INFO: renamed from: d */
    public float f32553d;

    /* JADX INFO: renamed from: e */
    public float f32554e;

    /* JADX INFO: renamed from: f */
    public float f32555f;

    /* JADX INFO: renamed from: g */
    public float f32556g;

    /* JADX INFO: renamed from: h */
    public float f32557h;

    /* JADX INFO: renamed from: j */
    public float f32558j;

    /* JADX INFO: renamed from: k */
    public float f32559k;

    /* JADX INFO: renamed from: l */
    public boolean f32560l;

    /* JADX INFO: renamed from: x */
    public boolean f32561x;

    /* JADX INFO: renamed from: y */
    public int f32562y;

    /* JADX INFO: renamed from: androidx.media3.ui.SubtitleView$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC9238a {
        /* JADX INFO: renamed from: a */
        void mo13042a(List list, C3460b c3460b, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<C0229a> getCuesWithStylingPreferencesApplied() {
        if (this.f32560l && this.f32561x) {
            return this.f32550a;
        }
        ArrayList arrayList = new ArrayList(this.f32550a.size());
        for (int i10 = 0; i10 < this.f32550a.size(); i10++) {
            C0229a.a aVarM475a = this.f32550a.get(i10).m475a();
            if (!this.f32560l) {
                aVarM475a.f844n = false;
                CharSequence charSequence = aVarM475a.f831a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        aVarM475a.m478b(SpannableString.valueOf(charSequence));
                    }
                    CharSequence charSequence2 = aVarM475a.f831a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof InterfaceC0234f)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                C3470l.m5397a(aVarM475a);
            } else if (!this.f32561x) {
                C3470l.m5397a(aVarM475a);
            }
            arrayList.add(aVarM475a.m477a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C3460b getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean zIsInEditMode = isInEditMode();
        C3460b c3460b = C3460b.f11702g;
        if (zIsInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return c3460b;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        return new C3460b(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
    }

    private <T extends View & InterfaceC9238a> void setView(T t9) {
        removeView(this.f32549L);
        View view = this.f32549L;
        if (view instanceof C9243c) {
            ((C9243c) view).f32601b.destroy();
        }
        this.f32549L = t9;
        this.f32548H = t9;
        addView(t9);
    }

    /* JADX INFO: renamed from: a */
    public final void m13041a() {
        this.f32548H.mo13042a(getCuesWithStylingPreferencesApplied(), this.f32551b, this.f32552c, this.f32553d, this.f32554e, this.f32555f, this.f32556g, this.f32557h, this.f32558j, this.f32559k);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f32561x = z10;
        m13041a();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f32560l = z10;
        m13041a();
    }

    public void setBackgroundRadius(float f10) {
        this.f32559k = f10;
        m13041a();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f32554e = f10;
        m13041a();
    }

    public void setCues(List<C0229a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f32550a = list;
        m13041a();
    }

    public void setCustomTypefaceUris(List<String> list) {
        this.f32552c = list;
        m13041a();
    }

    public void setFractionalTextSize(float f10) {
        this.f32553d = f10;
        m13041a();
    }

    public void setStyle(C3460b c3460b) {
        this.f32551b = c3460b;
        m13041a();
    }

    public void setViewType(int i10) {
        if (this.f32562y == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new C9241a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new C9243c(getContext()));
        }
        this.f32562y = i10;
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32550a = Collections.EMPTY_LIST;
        this.f32551b = C3460b.f11702g;
        this.f32553d = 0.0533f;
        this.f32554e = 0.2f;
        this.f32560l = true;
        this.f32561x = true;
        C9241a c9241a = new C9241a(context);
        this.f32548H = c9241a;
        this.f32549L = c9241a;
        addView(c9241a);
        this.f32562y = 1;
    }
}
