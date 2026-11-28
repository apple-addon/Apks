package com.apple.android.music.player;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import ga.C18704k;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;
import p196J4.C2775r4;
import p196J4.C2806x;
import p620ea.C18261a;
import p639fa.C18431a;
import p639fa.C18435e;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.player.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13906z0 extends C9447p.d {

    /* JADX INFO: renamed from: H */
    public boolean f48453H;

    /* JADX INFO: renamed from: d */
    public final C18261a f48454d;

    /* JADX INFO: renamed from: e */
    public final NewPlayerQueueViewModel f48455e;

    /* JADX INFO: renamed from: f */
    public final ColorDrawable f48456f;

    /* JADX INFO: renamed from: g */
    public final Drawable f48457g;

    /* JADX INFO: renamed from: h */
    public final int f48458h;

    /* JADX INFO: renamed from: j */
    public final int f48459j;

    /* JADX INFO: renamed from: k */
    public final int f48460k;

    /* JADX INFO: renamed from: l */
    public boolean f48461l;

    /* JADX INFO: renamed from: x */
    public int f48462x;

    /* JADX INFO: renamed from: y */
    public int f48463y;

    public C13906z0(Context context, C18261a playerAdapter, NewPlayerQueueViewModel viewModel) {
        C19981l.m26525g(playerAdapter, "playerAdapter");
        C19981l.m26525g(viewModel, "viewModel");
        this.f48454d = playerAdapter;
        this.f48455e = viewModel;
        this.f48456f = new ColorDrawable();
        this.f48458h = (int) context.getResources().getDimension(R.dimen.default_padding);
        this.f48457g = context.getDrawable(R.drawable.actionitem_delete);
        this.f48459j = context.getResources().getDimensionPixelSize(R.dimen.up_next_shadow_height);
        this.f48460k = context.getResources().getColor(R.color.black_alpha_10);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: a */
    public final boolean mo13767a(RecyclerView recyclerView, RecyclerView.AbstractC9399D current, RecyclerView.AbstractC9399D target) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(current, "current");
        C19981l.m26525g(target, "target");
        if ((current instanceof C18704k) && (target instanceof C18704k)) {
            int i10 = ((C18704k) current).f60246w;
            int i11 = ((C18704k) target).f60246w;
            if (i10 == i11) {
                return true;
            }
            if (i10 == 7 && i11 == 4) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: c */
    public final void mo13769c(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        super.mo13769c(recyclerView, viewHolder);
        if (this.f48461l) {
            this.f48454d.m24263A(this.f48462x, this.f48463y, true);
            this.f48462x = -1;
            this.f48463y = -1;
        }
        this.f48461l = false;
        if (this.f48453H) {
            NewPlayerQueueViewModel newPlayerQueueViewModel = this.f48455e;
            newPlayerQueueViewModel.getDataItems().setValue(newPlayerQueueViewModel.getDataItems().getValue());
            this.f48453H = false;
        }
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: g */
    public final int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(viewHolder, "viewHolder");
        if (this.f48454d.f58710k) {
            return C9447p.d.m13766n(3, viewHolder instanceof C18704k ? 48 : 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: k */
    public final int mo13772k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
        C19981l.m26525g(recyclerView, "recyclerView");
        if (i11 >= 0) {
            return super.mo13772k(recyclerView, i10, i11, i12, j10);
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        C19981l.m26523e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).m13398e1() < this.f48454d.f58712m - 1) {
            return 0;
        }
        return super.mo13772k(recyclerView, i10, i11, i12, j10);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: l */
    public final boolean mo13773l() {
        return this.f48454d.f58710k;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: m */
    public final boolean mo13774m() {
        return false;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: o */
    public final void mo3724o(Canvas c10, RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, float f10, float f11, int i10, boolean z10) {
        int left;
        int left2;
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        C18261a c18261a = this.f48454d;
        int i11 = c18261a.f58713n;
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        View viewMo13383E = layoutManager != null ? layoutManager.mo13383E(i11) : null;
        View itemView = viewHolder.f33718a;
        if (viewMo13383E == null || itemView.getBottom() + f11 >= viewMo13383E.getTop()) {
            C19981l.m26524f(itemView, "itemView");
            if (i10 == 1 && z10) {
                if (viewHolder.m13514c() == -1 || viewHolder.m13514c() < c18261a.f58712m) {
                    return;
                }
                int bottom = itemView.getBottom() - itemView.getTop();
                ColorDrawable colorDrawable = this.f48456f;
                C19981l.m26523e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(recyclerView.getContext().getResources().getColor(R.color.color_primary));
                if (f10 < 0.0f) {
                    colorDrawable.setBounds(itemView.getRight() + ((int) f10), itemView.getTop(), itemView.getRight(), itemView.getBottom());
                } else {
                    colorDrawable.setBounds(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + ((int) f10), itemView.getBottom());
                }
                colorDrawable.draw(c10);
                Drawable drawable = this.f48457g;
                C19981l.m26522d(drawable);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicWidth2 = drawable.getIntrinsicWidth();
                int iM2560a = C1491f.m2560a(bottom, intrinsicWidth2, 2, itemView.getTop());
                int i12 = intrinsicWidth2 + iM2560a;
                int i13 = this.f48458h;
                if (f10 < 0.0f) {
                    left = (itemView.getRight() - i13) - intrinsicWidth;
                    left2 = itemView.getRight() - i13;
                } else {
                    left = itemView.getLeft() + i13;
                    left2 = itemView.getLeft() + i13 + intrinsicWidth;
                }
                drawable.setBounds(left, iM2560a, left2, i12);
                drawable.draw(c10);
            }
            super.mo3724o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
        }
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: p */
    public final void mo13775p(Canvas c10, RecyclerView recyclerView, RecyclerView.AbstractC9399D viewHolder, float f10, int i10, boolean z10) {
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(viewHolder, "viewHolder");
        View itemView = viewHolder.f33718a;
        C19981l.m26524f(itemView, "itemView");
        if (i10 == 2 && z10) {
            RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
            View viewMo13383E = layoutManager != null ? layoutManager.mo13383E(this.f48454d.f58712m - 1) : null;
            if (viewMo13383E != null) {
                if (itemView.getTop() + f10 < viewMo13383E.getHeight() + viewMo13383E.getTop()) {
                    return;
                }
            }
            int i11 = (int) f10;
            int top = itemView.getTop();
            int i12 = this.f48459j;
            int i13 = (top - i12) + i11;
            int top2 = itemView.getTop() + i11;
            int bottom = itemView.getBottom() + i11;
            int bottom2 = itemView.getBottom() + i12 + i11;
            Rect rect = new Rect(itemView.getLeft(), i13, itemView.getRight(), top2);
            Rect rect2 = new Rect(itemView.getLeft(), bottom, itemView.getRight(), bottom2);
            int i14 = this.f48460k;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, top2, 0.0f, i13, new int[]{i14, 0}, new float[]{0.0f, 1.0f}, tileMode);
            Paint paint = new Paint(4);
            paint.setShader(linearGradient);
            paint.setStyle(Paint.Style.FILL);
            c10.drawRect(rect, paint);
            paint.setShader(new LinearGradient(0.0f, bottom, 0.0f, bottom2, new int[]{i14, 0}, new float[]{0.0f, 1.0f}, tileMode));
            c10.drawRect(rect2, paint);
        }
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: q */
    public final boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D source, RecyclerView.AbstractC9399D abstractC9399D) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(source, "source");
        int iM13514c = source.m13514c();
        int iM13514c2 = abstractC9399D.m13514c();
        this.f48463y = iM13514c2;
        this.f48454d.m24263A(iM13514c, iM13514c2, false);
        return true;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: s */
    public final void mo13777s(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        if (i10 == 2) {
            Integer numValueOf = abstractC9399D != null ? Integer.valueOf(abstractC9399D.m13514c()) : null;
            if (numValueOf != null) {
                this.f48461l = true;
                this.f48462x = numValueOf.intValue();
            }
        }
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: t */
    public final void mo3726t(RecyclerView.AbstractC9399D viewHolder, int i10) {
        C19981l.m26525g(viewHolder, "viewHolder");
        int iM13514c = viewHolder.m13514c();
        C18261a c18261a = this.f48454d;
        C18431a c18431aM13786w = c18261a.m13786w(iM13514c);
        if (c18431aM13786w instanceof C18435e) {
            C25744w c25744w = ((C18435e) c18431aM13786w).f59610b;
            C13655e1 c13655e1 = c18261a.f58706g;
            c13655e1.getClass();
            Bundle bundle = c25744w.f88928d.f89108J;
            C2806x mediaBrowser = c13655e1.getMediaBrowser();
            if (bundle == null || mediaBrowser == null) {
                return;
            }
            long j10 = bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID);
            Bundle bundle2 = new Bundle(1);
            bundle2.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID, j10);
            mediaBrowser.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM, bundle2), bundle2);
        }
    }
}
