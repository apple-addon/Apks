package p828q7;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.airbnb.epoxy.AbstractC10382D;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CircleProgressView;
import com.apple.android.music.common.views.CircleView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.IndexDancingBarView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15566i1;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p240L7.C3479b;
import p763m7.C20585d;
import p763m7.C20587f;
import p829q8.C21972G0;

/* JADX INFO: renamed from: q7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21858b extends AbstractC10382D<C21857a> {

    /* JADX INFO: renamed from: H */
    public boolean f71120H;

    /* JADX INFO: renamed from: L */
    public String f71121L;

    /* JADX INFO: renamed from: Q */
    public String f71123Q;

    /* JADX INFO: renamed from: T */
    public boolean f71124T;

    /* JADX INFO: renamed from: U */
    public boolean f71125U;

    /* JADX INFO: renamed from: V */
    public boolean f71126V;

    /* JADX INFO: renamed from: X */
    public boolean f71128X;

    /* JADX INFO: renamed from: Y */
    public boolean f71129Y;

    /* JADX INFO: renamed from: Z */
    public int f71130Z;

    /* JADX INFO: renamed from: a0 */
    public float f71131a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f71132b0;

    /* JADX INFO: renamed from: c0 */
    public float f71133c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f71134d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f71135e0;

    /* JADX INFO: renamed from: f0 */
    public C20587f f71136f0;

    /* JADX INFO: renamed from: g0 */
    public ViewOnClickListenerC10448q0 f71137g0;

    /* JADX INFO: renamed from: h0 */
    public ViewOnClickListenerC10448q0 f71138h0;

    /* JADX INFO: renamed from: k */
    public final MediaEntity f71141k;

    /* JADX INFO: renamed from: y */
    public boolean f71145y;

    /* JADX INFO: renamed from: l */
    public String f71143l = "";

    /* JADX INFO: renamed from: x */
    public String f71144x = "";

    /* JADX INFO: renamed from: M */
    public String f71122M = "";

    /* JADX INFO: renamed from: W */
    public boolean f71127W = true;

    /* JADX INFO: renamed from: i0 */
    public final NumberFormat f71139i0 = NumberFormat.getInstance(Locale.getDefault());

    /* JADX INFO: renamed from: j0 */
    public final float f71140j0 = 0.05f;

    /* JADX INFO: renamed from: k0 */
    public final float f71142k0 = 0.08f;

    public AbstractC21858b(MediaEntity mediaEntity) {
        this.f71141k = mediaEntity;
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void mo2334i(C21857a holder) throws Throwable {
        Throwable th2;
        Drawable drawable;
        Pair pair;
        C19981l.m26525g(holder, "holder");
        C20587f c20587fM27135d = this.f71136f0;
        if (c20587fM27135d == null) {
            int i10 = C20587f.f66800k;
            c20587fM27135d = C20587f.a.m27135d();
        }
        holder.m28519g().setText(this.f71143l);
        if (mo28525M()) {
            holder.m28519g().setEnabled(true);
            holder.m28518f().setEnabled(true);
            holder.m28521i().setEnabled(true);
        } else {
            holder.m28519g().setEnabled(false);
            holder.m28518f().setEnabled(false);
            holder.m28521i().setEnabled(false);
        }
        if (this.f71128X) {
            holder.m28518f().setVisibility(0);
            holder.m28518f().setText(this.f71144x);
        } else {
            holder.m28518f().setVisibility(8);
        }
        if (mo28527O()) {
            ImageView imageView = holder.f71115j;
            if (imageView == null) {
                C19981l.m26531m("videoGlyph");
                throw null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = holder.f71115j;
            if (imageView2 == null) {
                C19981l.m26531m("videoGlyph");
                throw null;
            }
            imageView2.setVisibility(8);
        }
        CustomTextView customTextViewM28519g = holder.m28519g();
        String str = this.f71143l;
        MediaEntity mediaEntity = this.f71141k;
        C15566i1.m19451s(customTextViewM28519g, str, mediaEntity.isExplicit());
        if (mo28526N()) {
            ImageView imageView3 = holder.f71109d;
            if (imageView3 == null) {
                C19981l.m26531m("popularityIndicator");
                throw null;
            }
            imageView3.setVisibility(4);
            ImageView imageView4 = holder.f71110e;
            if (imageView4 == null) {
                C19981l.m26531m("favoriteImageView");
                throw null;
            }
            imageView4.setVisibility(0);
        } else {
            ImageView imageView5 = holder.f71109d;
            if (imageView5 == null) {
                C19981l.m26531m("popularityIndicator");
                throw null;
            }
            imageView5.setVisibility(this.f71145y ? 0 : 4);
            ImageView imageView6 = holder.f71110e;
            if (imageView6 == null) {
                C19981l.m26531m("favoriteImageView");
                throw null;
            }
            imageView6.setVisibility(4);
        }
        holder.m28517e().setPlaying(this.f71120H);
        String str2 = this.f71121L;
        if (str2 == null) {
            th2 = null;
            holder.m28517e().getIndexView().setText(" ");
        } else {
            if (str2 == null) {
                C19981l.m26531m("itemIndex");
                throw null;
            }
            NumberFormat numberFormat = this.f71139i0;
            numberFormat.setGroupingUsed(false);
            TextView indexView = holder.m28517e().getIndexView();
            th2 = null;
            String str3 = this.f71121L;
            if (str3 == null) {
                C19981l.m26531m("itemIndex");
                throw null;
            }
            indexView.setText(numberFormat.format(Integer.valueOf(Integer.parseInt(str3))));
        }
        CustomTextView customTextView = holder.f71119n;
        if (customTextView != null) {
            customTextView.setText(this.f71122M);
            List listM2870a0 = C1708A.m2870a0(this.f71122M, new String[]{":"}, 6);
            int size = listM2870a0.size();
            String strM19354r = "";
            if (size != 1) {
                if (size == 2) {
                    int i11 = Integer.parseInt((String) listM2870a0.get(0));
                    int i12 = Integer.parseInt((String) listM2870a0.get(1));
                    Context context = customTextView.getContext();
                    C19981l.m26524f(context, "getContext(...)");
                    strM19354r = C15501J.m19354r(context, i11, i12);
                } else if (size == 3) {
                    int i13 = Integer.parseInt((String) listM2870a0.get(0));
                    int i14 = Integer.parseInt((String) listM2870a0.get(1));
                    int i15 = Integer.parseInt((String) listM2870a0.get(2));
                    Context context2 = customTextView.getContext();
                    C19981l.m26524f(context2, "getContext(...)");
                    strM19354r = C15501J.m19353q(context2, i13, i14, i15);
                }
            }
            customTextView.setContentDescription(strM19354r);
        }
        if (mo28524L()) {
            holder.m28515c().setVisibility(mo28524L() ? 0 : 8);
            holder.m28515c().setChecked(mo28529Q());
            if (mo28528P()) {
                holder.m28517e().setVisibility(4);
                DownloadProgressButton downloadProgressButton = holder.f71112g;
                if (downloadProgressButton == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton.setVisibility(0);
                DownloadProgressButton downloadProgressButton2 = holder.f71112g;
                if (downloadProgressButton2 == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton2.setDownloadProgress(this.f71133c0);
            } else {
                DownloadProgressButton downloadProgressButton3 = holder.f71112g;
                if (downloadProgressButton3 == null) {
                    C19981l.m26531m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton3.setVisibility(8);
                holder.m28517e().setVisibility(0);
            }
        } else {
            holder.m28515c().setVisibility(8);
        }
        if (mo28524L()) {
            holder.m28520h().setVisibility(8);
            holder.m28514b().setVisibility(8);
            holder.m28516d().setVisibility(8);
        } else {
            C12357a c12357a = C12357a.f44236a;
            int i16 = this.f71130Z;
            c12357a.getClass();
            int iM16312h = C12357a.m16312h(i16);
            mediaEntity.getTitle();
            mediaEntity.getPersistentId();
            if (this.f71130Z == 2) {
                holder.m28520h().setVisibility(8);
                holder.m28514b().setVisibility(0);
                holder.m28514b().setDownloadProgress(this.f71131a0);
                holder.m28514b().setContentDescription(TrackActionButton.m15877i(this.f71131a0, holder.m28520h().getContext()));
            } else if (iM16312h != 0) {
                holder.m28520h().setVisibility(0);
                holder.m28520h().setImageDrawable(holder.m28520h().getContext().getDrawable(iM16312h));
                ImageView imageViewM28520h = holder.m28520h();
                C3479b c3479b = C3479b.f11759a;
                Context context3 = holder.m28520h().getContext();
                C19981l.m26524f(context3, "getContext(...)");
                int i17 = this.f71130Z;
                c3479b.getClass();
                imageViewM28520h.setContentDescription(C3479b.m5405a(context3, i17));
                holder.m28514b().setVisibility(8);
                C3479b.m5406b(holder.m28520h());
            } else {
                holder.m28520h().setVisibility(4);
                holder.m28514b().setVisibility(8);
            }
            holder.m28516d().setVisibility(0);
        }
        holder.m28521i().setOnClickListener(this.f71137g0);
        holder.m28521i().setOnLongClickListener(this.f71138h0);
        if (mo28524L()) {
            TypedValue typedValue = new TypedValue();
            holder.m28521i().getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
            drawable = holder.m28521i().getContext().getDrawable(typedValue.resourceId);
        } else {
            drawable = C15566i1.m19447C(holder.m28521i(), c20587fM27135d.mo26707a().f66783h);
        }
        if (C19981l.m26521c(this.f71123Q, mediaEntity.getId())) {
            if (mo28524L()) {
                pair = new Pair(Integer.valueOf(holder.m28521i().getContext().getColor(com.apple.android.music.R.color.track_highlight_color)), BlendMode.SRC_IN);
            } else {
                pair = new Pair(Integer.valueOf(C15493F.m19321a(c20587fM27135d.mo27126b(), c20587fM27135d.m27128d() ? C15493F.m19325e(this.f71140j0, -1) : C15493F.m19325e(this.f71142k0, -16777216), c20587fM27135d.m27128d())), c20587fM27135d.m27128d() ? BlendMode.LIGHTEN : BlendMode.DARKEN);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            BlendMode blendMode = (BlendMode) pair.component2();
            ColorDrawable colorDrawable = new ColorDrawable(iIntValue);
            colorDrawable.setTintBlendMode(blendMode);
            drawable = new LayerDrawable(new Drawable[]{colorDrawable, drawable});
        }
        if (drawable != null) {
            holder.m28521i().setBackground(drawable);
        }
        if (!mo28524L()) {
            C20585d.a aVarM27127c = c20587fM27135d.m27127c();
            holder.m28519g().setTextColor(aVarM27127c.f66792f);
            CustomTextView customTextViewM28518f = holder.m28518f();
            ColorStateList colorStateList = aVarM27127c.f66793g;
            customTextViewM28518f.setTextColor(colorStateList);
            CustomTextView customTextView2 = holder.f71119n;
            if (customTextView2 != null) {
                customTextView2.setTextColor(colorStateList);
            }
            View view = holder.f71118m;
            if (view == null) {
                C19981l.m26531m("divider");
                throw th2;
            }
            view.setBackgroundColor(c20587fM27135d.mo26707a().f66786k);
            IndexDancingBarView indexDancingBarViewM28517e = holder.m28517e();
            int i18 = aVarM27127c.f66787a;
            indexDancingBarViewM28517e.setDancingBarColor(i18);
            holder.m28517e().getIndexView().setTextColor(colorStateList);
            DownloadProgressButton downloadProgressButtonM28514b = holder.m28514b();
            CircleView circleView = downloadProgressButtonM28514b.f43803b;
            if (circleView != null) {
                circleView.setColor(aVarM27127c.f66789c);
            }
            CircleProgressView circleProgressView = downloadProgressButtonM28514b.f43804c;
            if (circleProgressView != null) {
                circleProgressView.setTintColor(i18);
            }
            ProgressBar progressBar = downloadProgressButtonM28514b.f43805d;
            if (progressBar != null) {
                progressBar.getIndeterminateDrawable().setColorFilter(i18, PorterDuff.Mode.SRC_ATOP);
            }
            holder.m28519g().setExplicitBadgeColor(Integer.valueOf(aVarM27127c.f66788b));
            int i19 = C20587f.f66800k;
            ImageView[] imageViewArr = {holder.m28520h()};
            ColorStateList colorStateList2 = aVarM27127c.f66794h;
            C20587f.a.m27133b(colorStateList2, imageViewArr);
            ImageView imageView7 = holder.f71110e;
            if (imageView7 == null) {
                C19981l.m26531m("favoriteImageView");
                throw th2;
            }
            ImageView imageView8 = holder.f71109d;
            if (imageView8 == null) {
                C19981l.m26531m("popularityIndicator");
                throw th2;
            }
            C20587f.a.m27133b(colorStateList2, imageView7, imageView8);
            ImageView imageView9 = holder.f71115j;
            if (imageView9 == null) {
                C19981l.m26531m("videoGlyph");
                throw th2;
            }
            C20587f.a.m27133b(colorStateList2, imageView9, holder.m28516d());
        }
        C21972G0.m28628s(holder.m28519g(), mediaEntity, mo28530R() || !mo28525M());
        C21972G0.m28628s(holder.m28518f(), mediaEntity, mo28530R() || !mo28525M());
    }

    @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void mo14691h(C21857a holder, AbstractC10469w<?> abstractC10469w) throws Throwable {
        C19981l.m26525g(holder, "holder");
        if (((AbstractC21858b) abstractC10469w).mo28529Q() != mo28529Q()) {
            holder.m28515c().setChecked(mo28529Q());
        } else {
            mo2334i(holder);
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean mo28524L() {
        return this.f71125U;
    }

    /* JADX INFO: renamed from: M */
    public boolean mo28525M() {
        return this.f71127W;
    }

    /* JADX INFO: renamed from: N */
    public boolean mo28526N() {
        return this.f71135e0;
    }

    /* JADX INFO: renamed from: O */
    public boolean mo28527O() {
        return this.f71129Y;
    }

    /* JADX INFO: renamed from: P */
    public boolean mo28528P() {
        return this.f71132b0;
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo28529Q() {
        return this.f71126V;
    }

    /* JADX INFO: renamed from: R */
    public boolean mo28530R() {
        return this.f71134d0;
    }

    @Override // com.airbnb.epoxy.AbstractC10382D
    /* JADX INFO: renamed from: S */
    public void mo2337A(C21857a holder) {
        C19981l.m26525g(holder, "holder");
        holder.m28521i().setOnClickListener(null);
    }
}
