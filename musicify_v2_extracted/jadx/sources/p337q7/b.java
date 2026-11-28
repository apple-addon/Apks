package p337q7;

import Gj.A;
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
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.D;
import com.airbnb.epoxy.q0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CircleProgressView;
import com.apple.android.music.common.views.CircleView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.IndexDancingBarView;
import com.apple.android.music.download.controller.a;
import com.apple.android.music.download.views.DownloadProgressButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.F;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.i1;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p258m7.d;
import p258m7.f;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends D<a> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f69414H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f69415L;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f69417Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f69418T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f69419U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f69420V;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f69422X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f69423Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f69424Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f69425a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f69426b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f69427c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f69428d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f69429e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public f f69430f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public q0 f69431g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public q0 f69432h0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MediaEntity f69435k;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f69438y;
    public String l = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f69437x = "";

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f69416M = "";

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f69421W = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final NumberFormat f69433i0 = NumberFormat.getInstance(Locale.getDefault());

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f69434j0 = 0.05f;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final float f69436k0 = 0.08f;

    public b(MediaEntity mediaEntity) {
        this.f69435k = mediaEntity;
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void i(a holder) throws Throwable {
        Throwable th2;
        Drawable drawable;
        Pair pair;
        l.g(holder, "holder");
        f fVarD = this.f69430f0;
        if (fVarD == null) {
            int i10 = f.f65148k;
            fVarD = f.a.d();
        }
        holder.g().setText(this.l);
        if (M()) {
            holder.g().setEnabled(true);
            holder.f().setEnabled(true);
            holder.i().setEnabled(true);
        } else {
            holder.g().setEnabled(false);
            holder.f().setEnabled(false);
            holder.i().setEnabled(false);
        }
        if (this.f69422X) {
            holder.f().setVisibility(0);
            holder.f().setText(this.f69437x);
        } else {
            holder.f().setVisibility(8);
        }
        if (O()) {
            ImageView imageView = holder.f69410j;
            if (imageView == null) {
                l.m("videoGlyph");
                throw null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = holder.f69410j;
            if (imageView2 == null) {
                l.m("videoGlyph");
                throw null;
            }
            imageView2.setVisibility(8);
        }
        CustomTextView customTextViewG = holder.g();
        String str = this.l;
        MediaEntity mediaEntity = this.f69435k;
        i1.s(customTextViewG, str, mediaEntity.isExplicit());
        if (N()) {
            ImageView imageView3 = holder.f69404d;
            if (imageView3 == null) {
                l.m("popularityIndicator");
                throw null;
            }
            imageView3.setVisibility(4);
            ImageView imageView4 = holder.f69405e;
            if (imageView4 == null) {
                l.m("favoriteImageView");
                throw null;
            }
            imageView4.setVisibility(0);
        } else {
            ImageView imageView5 = holder.f69404d;
            if (imageView5 == null) {
                l.m("popularityIndicator");
                throw null;
            }
            imageView5.setVisibility(this.f69438y ? 0 : 4);
            ImageView imageView6 = holder.f69405e;
            if (imageView6 == null) {
                l.m("favoriteImageView");
                throw null;
            }
            imageView6.setVisibility(4);
        }
        holder.e().setPlaying(this.f69414H);
        String str2 = this.f69415L;
        if (str2 == null) {
            th2 = null;
            holder.e().getIndexView().setText(" ");
        } else {
            if (str2 == null) {
                l.m("itemIndex");
                throw null;
            }
            NumberFormat numberFormat = this.f69433i0;
            numberFormat.setGroupingUsed(false);
            TextView indexView = holder.e().getIndexView();
            th2 = null;
            String str3 = this.f69415L;
            if (str3 == null) {
                l.m("itemIndex");
                throw null;
            }
            indexView.setText(numberFormat.format(Integer.valueOf(Integer.parseInt(str3))));
        }
        CustomTextView customTextView = holder.f69413n;
        if (customTextView != null) {
            customTextView.setText(this.f69416M);
            List listA0 = A.a0(this.f69416M, new String[]{":"}, 6);
            int size = listA0.size();
            String strR = "";
            if (size != 1) {
                if (size == 2) {
                    int i11 = Integer.parseInt((String) listA0.get(0));
                    int i12 = Integer.parseInt((String) listA0.get(1));
                    Context context = customTextView.getContext();
                    l.f(context, "getContext(...)");
                    strR = J.r(context, i11, i12);
                } else if (size == 3) {
                    int i13 = Integer.parseInt((String) listA0.get(0));
                    int i14 = Integer.parseInt((String) listA0.get(1));
                    int i15 = Integer.parseInt((String) listA0.get(2));
                    Context context2 = customTextView.getContext();
                    l.f(context2, "getContext(...)");
                    strR = J.q(context2, i13, i14, i15);
                }
            }
            customTextView.setContentDescription(strR);
        }
        if (L()) {
            holder.c().setVisibility(L() ? 0 : 8);
            holder.c().setChecked(Q());
            if (P()) {
                holder.e().setVisibility(4);
                DownloadProgressButton downloadProgressButton = holder.f69407g;
                if (downloadProgressButton == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton.setVisibility(0);
                DownloadProgressButton downloadProgressButton2 = holder.f69407g;
                if (downloadProgressButton2 == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton2.setDownloadProgress(this.f69427c0);
            } else {
                DownloadProgressButton downloadProgressButton3 = holder.f69407g;
                if (downloadProgressButton3 == null) {
                    l.m("previewProgressView");
                    throw th2;
                }
                downloadProgressButton3.setVisibility(8);
                holder.e().setVisibility(0);
            }
        } else {
            holder.c().setVisibility(8);
        }
        if (L()) {
            holder.h().setVisibility(8);
            holder.b().setVisibility(8);
            holder.d().setVisibility(8);
        } else {
            a aVar = a.f43025a;
            int i16 = this.f69424Z;
            aVar.getClass();
            int iH = a.h(i16);
            mediaEntity.getTitle();
            mediaEntity.getPersistentId();
            if (this.f69424Z == 2) {
                holder.h().setVisibility(8);
                holder.b().setVisibility(0);
                holder.b().setDownloadProgress(this.f69425a0);
                holder.b().setContentDescription(TrackActionButton.i(this.f69425a0, holder.h().getContext()));
            } else if (iH != 0) {
                holder.h().setVisibility(0);
                holder.h().setImageDrawable(holder.h().getContext().getDrawable(iH));
                ImageView imageViewH = holder.h();
                L7.b bVar = L7.b.f11625a;
                Context context3 = holder.h().getContext();
                l.f(context3, "getContext(...)");
                int i17 = this.f69424Z;
                bVar.getClass();
                imageViewH.setContentDescription(L7.b.a(context3, i17));
                holder.b().setVisibility(8);
                L7.b.b(holder.h());
            } else {
                holder.h().setVisibility(4);
                holder.b().setVisibility(8);
            }
            holder.d().setVisibility(0);
        }
        holder.i().setOnClickListener(this.f69431g0);
        holder.i().setOnLongClickListener(this.f69432h0);
        if (L()) {
            TypedValue typedValue = new TypedValue();
            holder.i().getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
            drawable = holder.i().getContext().getDrawable(typedValue.resourceId);
        } else {
            drawable = i1.C(holder.i(), fVarD.a().f65131h);
        }
        if (l.c(this.f69417Q, mediaEntity.getId())) {
            if (L()) {
                pair = new Pair(Integer.valueOf(holder.i().getContext().getColor(com.apple.android.music.R.color.track_highlight_color)), BlendMode.SRC_IN);
            } else {
                pair = new Pair(Integer.valueOf(F.a(fVarD.b(), fVarD.d() ? F.e(this.f69434j0, -1) : F.e(this.f69436k0, -16777216), fVarD.d())), fVarD.d() ? BlendMode.LIGHTEN : BlendMode.DARKEN);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            BlendMode blendMode = (BlendMode) pair.component2();
            ColorDrawable colorDrawable = new ColorDrawable(iIntValue);
            colorDrawable.setTintBlendMode(blendMode);
            drawable = new LayerDrawable(new Drawable[]{colorDrawable, drawable});
        }
        if (drawable != null) {
            holder.i().setBackground(drawable);
        }
        if (!L()) {
            d.a aVarC = fVarD.c();
            holder.g().setTextColor(aVarC.f65140f);
            CustomTextView customTextViewF = holder.f();
            ColorStateList colorStateList = aVarC.f65141g;
            customTextViewF.setTextColor(colorStateList);
            CustomTextView customTextView2 = holder.f69413n;
            if (customTextView2 != null) {
                customTextView2.setTextColor(colorStateList);
            }
            View view = holder.f69412m;
            if (view == null) {
                l.m("divider");
                throw th2;
            }
            view.setBackgroundColor(fVarD.a().f65134k);
            IndexDancingBarView indexDancingBarViewE = holder.e();
            int i18 = aVarC.f65135a;
            indexDancingBarViewE.setDancingBarColor(i18);
            holder.e().getIndexView().setTextColor(colorStateList);
            DownloadProgressButton downloadProgressButtonB = holder.b();
            CircleView circleView = downloadProgressButtonB.f42597b;
            if (circleView != null) {
                circleView.setColor(aVarC.f65137c);
            }
            CircleProgressView circleProgressView = downloadProgressButtonB.f42598c;
            if (circleProgressView != null) {
                circleProgressView.setTintColor(i18);
            }
            ProgressBar progressBar = downloadProgressButtonB.f42599d;
            if (progressBar != null) {
                progressBar.getIndeterminateDrawable().setColorFilter(i18, PorterDuff.Mode.SRC_ATOP);
            }
            holder.g().setExplicitBadgeColor(Integer.valueOf(aVarC.f65136b));
            int i19 = f.f65148k;
            ImageView[] imageViewArr = {holder.h()};
            ColorStateList colorStateList2 = aVarC.f65142h;
            f.a.b(colorStateList2, imageViewArr);
            ImageView imageView7 = holder.f69405e;
            if (imageView7 == null) {
                l.m("favoriteImageView");
                throw th2;
            }
            ImageView imageView8 = holder.f69404d;
            if (imageView8 == null) {
                l.m("popularityIndicator");
                throw th2;
            }
            f.a.b(colorStateList2, imageView7, imageView8);
            ImageView imageView9 = holder.f69410j;
            if (imageView9 == null) {
                l.m("videoGlyph");
                throw th2;
            }
            f.a.b(colorStateList2, imageView9, holder.d());
        }
        G0.s(holder.g(), mediaEntity, R() || !M());
        G0.s(holder.f(), mediaEntity, R() || !M());
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void h(a holder, AbstractC3245w<?> abstractC3245w) throws Throwable {
        l.g(holder, "holder");
        if (((b) abstractC3245w).Q() != Q()) {
            holder.c().setChecked(Q());
        } else {
            i(holder);
        }
    }

    public boolean L() {
        return this.f69419U;
    }

    public boolean M() {
        return this.f69421W;
    }

    public boolean N() {
        return this.f69429e0;
    }

    public boolean O() {
        return this.f69423Y;
    }

    public boolean P() {
        return this.f69426b0;
    }

    public boolean Q() {
        return this.f69420V;
    }

    public boolean R() {
        return this.f69428d0;
    }

    @Override // com.airbnb.epoxy.D
    /* JADX INFO: renamed from: S */
    public void A(a holder) {
        l.g(holder, "holder");
        holder.i().setOnClickListener(null);
    }
}
