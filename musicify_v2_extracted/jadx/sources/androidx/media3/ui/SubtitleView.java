package androidx.media3.ui;

import B3.f;
import L4.l;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public a f32068H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View f32069L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<B3.a> f32070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L4.b f32071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<String> f32072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32077h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32079k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f32080x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f32081y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(List list, L4.b bVar, List list2, float f10, float f11, float f12, float f13, float f14, float f15, float f16);
    }

    public SubtitleView(Context context) {
        this(context, null);
    }

    private List<B3.a> getCuesWithStylingPreferencesApplied() {
        if (this.l && this.f32080x) {
            return this.f32070a;
        }
        ArrayList arrayList = new ArrayList(this.f32070a.size());
        for (int i10 = 0; i10 < this.f32070a.size(); i10++) {
            B3.a.C0012a c0012aA = this.f32070a.get(i10).a();
            if (!this.l) {
                c0012aA.f863n = false;
                CharSequence charSequence = c0012aA.f851a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        c0012aA.b(SpannableString.valueOf(charSequence));
                    }
                    CharSequence charSequence2 = c0012aA.f851a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof f)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                l.a(c0012aA);
            } else if (!this.f32080x) {
                l.a(c0012aA);
            }
            arrayList.add(c0012aA.a());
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

    private L4.b getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean zIsInEditMode = isInEditMode();
        L4.b bVar = L4.b.f11570g;
        if (zIsInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return bVar;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        return new L4.b(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
    }

    private <T extends View & a> void setView(T t9) {
        removeView(this.f32069L);
        View view = this.f32069L;
        if (view instanceof c) {
            ((c) view).f32118b.destroy();
        }
        this.f32069L = t9;
        this.f32068H = t9;
        addView(t9);
    }

    public final void a() {
        this.f32068H.a(getCuesWithStylingPreferencesApplied(), this.f32071b, this.f32072c, this.f32073d, this.f32074e, this.f32075f, this.f32076g, this.f32077h, this.f32078j, this.f32079k);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f32080x = z10;
        a();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.l = z10;
        a();
    }

    public void setBackgroundRadius(float f10) {
        this.f32079k = f10;
        a();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f32074e = f10;
        a();
    }

    public void setCues(List<B3.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f32070a = list;
        a();
    }

    public void setCustomTypefaceUris(List<String> list) {
        this.f32072c = list;
        a();
    }

    public void setFractionalTextSize(float f10) {
        this.f32073d = f10;
        a();
    }

    public void setStyle(L4.b bVar) {
        this.f32071b = bVar;
        a();
    }

    public void setViewType(int i10) {
        if (this.f32081y == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new androidx.media3.ui.a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new c(getContext()));
        }
        this.f32081y = i10;
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32070a = Collections.EMPTY_LIST;
        this.f32071b = L4.b.f11570g;
        this.f32073d = 0.0533f;
        this.f32074e = 0.2f;
        this.l = true;
        this.f32080x = true;
        androidx.media3.ui.a aVar = new androidx.media3.ui.a(context);
        this.f32068H = aVar;
        this.f32069L = aVar;
        addView(aVar);
        this.f32081y = 1;
    }
}
