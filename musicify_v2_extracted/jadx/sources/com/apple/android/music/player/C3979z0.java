package com.apple.android.music.player;

import J4.C1483x;
import J4.r4;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3979z0 extends androidx.recyclerview.widget.p.d {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f47174H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p100ea.a f47175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NewPlayerQueueViewModel f47176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorDrawable f47177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Drawable f47178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47179h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f47180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f47181k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f47182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f47183y;

    public C3979z0(Context context, p100ea.a playerAdapter, NewPlayerQueueViewModel viewModel) {
        kotlin.jvm.internal.l.g(playerAdapter, "playerAdapter");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.f47175d = playerAdapter;
        this.f47176e = viewModel;
        this.f47177f = new ColorDrawable();
        this.f47179h = (int) context.getResources().getDimension(R.dimen.default_padding);
        this.f47178g = context.getDrawable(R.drawable.actionitem_delete);
        this.f47180j = context.getResources().getDimensionPixelSize(R.dimen.up_next_shadow_height);
        this.f47181k = context.getResources().getColor(R.color.black_alpha_10);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean a(RecyclerView recyclerView, RecyclerView.D current, RecyclerView.D target) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(current, "current");
        kotlin.jvm.internal.l.g(target, "target");
        if ((current instanceof p142ga.k) && (target instanceof p142ga.k)) {
            int i10 = ((p142ga.k) current).w;
            int i11 = ((p142ga.k) target).w;
            if (i10 == i11) {
                return true;
            }
            if (i10 == 7 && i11 == 4) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(RecyclerView recyclerView, RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        super.c(recyclerView, viewHolder);
        if (this.l) {
            this.f47175d.A(this.f47182x, this.f47183y, true);
            this.f47182x = -1;
            this.f47183y = -1;
        }
        this.l = false;
        if (this.f47174H) {
            NewPlayerQueueViewModel newPlayerQueueViewModel = this.f47176e;
            newPlayerQueueViewModel.getDataItems().setValue(newPlayerQueueViewModel.getDataItems().getValue());
            this.f47174H = false;
        }
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(RecyclerView recyclerView, RecyclerView.D viewHolder) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        if (this.f47175d.f57195k) {
            return androidx.recyclerview.widget.p.d.n(3, viewHolder instanceof p142ga.k ? 48 : 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        if (i11 >= 0) {
            return super.k(recyclerView, i10, i11, i12, j10);
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.l.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).e1() < this.f47175d.f57196m - 1) {
            return 0;
        }
        return super.k(recyclerView, i10, i11, i12, j10);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean l() {
        return this.f47175d.f57195k;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean m() {
        return false;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void o(Canvas c10, RecyclerView recyclerView, RecyclerView.D viewHolder, float f10, float f11, int i10, boolean z10) {
        int left;
        int left2;
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        p100ea.a aVar = this.f47175d;
        int i11 = aVar.f57197n;
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        View viewE = layoutManager != null ? layoutManager.E(i11) : null;
        View itemView = viewHolder.f33215a;
        if (viewE == null || itemView.getBottom() + f11 >= viewE.getTop()) {
            kotlin.jvm.internal.l.f(itemView, "itemView");
            if (i10 == 1 && z10) {
                if (viewHolder.c() == -1 || viewHolder.c() < aVar.f57196m) {
                    return;
                }
                int bottom = itemView.getBottom() - itemView.getTop();
                ColorDrawable colorDrawable = this.f47177f;
                kotlin.jvm.internal.l.e(colorDrawable, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                colorDrawable.setColor(recyclerView.getContext().getResources().getColor(R.color.color_primary));
                if (f10 < 0.0f) {
                    colorDrawable.setBounds(itemView.getRight() + ((int) f10), itemView.getTop(), itemView.getRight(), itemView.getBottom());
                } else {
                    colorDrawable.setBounds(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + ((int) f10), itemView.getBottom());
                }
                colorDrawable.draw(c10);
                Drawable drawable = this.f47178g;
                kotlin.jvm.internal.l.d(drawable);
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicWidth2 = drawable.getIntrinsicWidth();
                int iA = G3.f.a(bottom, intrinsicWidth2, 2, itemView.getTop());
                int i12 = intrinsicWidth2 + iA;
                int i13 = this.f47179h;
                if (f10 < 0.0f) {
                    left = (itemView.getRight() - i13) - intrinsicWidth;
                    left2 = itemView.getRight() - i13;
                } else {
                    left = itemView.getLeft() + i13;
                    left2 = itemView.getLeft() + i13 + intrinsicWidth;
                }
                drawable.setBounds(left, iA, left2, i12);
                drawable.draw(c10);
            }
            super.o(c10, recyclerView, viewHolder, f10, f11, i10, z10);
        }
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void p(Canvas c10, RecyclerView recyclerView, RecyclerView.D viewHolder, float f10, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        View itemView = viewHolder.f33215a;
        kotlin.jvm.internal.l.f(itemView, "itemView");
        if (i10 == 2 && z10) {
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            View viewE = layoutManager != null ? layoutManager.E(this.f47175d.f57196m - 1) : null;
            if (viewE != null) {
                if (itemView.getTop() + f10 < viewE.getHeight() + viewE.getTop()) {
                    return;
                }
            }
            int i11 = (int) f10;
            int top = itemView.getTop();
            int i12 = this.f47180j;
            int i13 = (top - i12) + i11;
            int top2 = itemView.getTop() + i11;
            int bottom = itemView.getBottom() + i11;
            int bottom2 = itemView.getBottom() + i12 + i11;
            Rect rect = new Rect(itemView.getLeft(), i13, itemView.getRight(), top2);
            Rect rect2 = new Rect(itemView.getLeft(), bottom, itemView.getRight(), bottom2);
            int i14 = this.f47181k;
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

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(RecyclerView recyclerView, RecyclerView.D source, RecyclerView.D d10) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(source, "source");
        int iC = source.c();
        int iC2 = d10.c();
        this.f47183y = iC2;
        this.f47175d.A(iC, iC2, false);
        return true;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void s(RecyclerView.D d10, int i10) {
        if (i10 == 2) {
            Integer numValueOf = d10 != null ? Integer.valueOf(d10.c()) : null;
            if (numValueOf != null) {
                this.l = true;
                this.f47182x = numValueOf.intValue();
            }
        }
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(RecyclerView.D viewHolder, int i10) {
        kotlin.jvm.internal.l.g(viewHolder, "viewHolder");
        int iC = viewHolder.c();
        p100ea.a aVar = this.f47175d;
        p121fa.a aVarW = aVar.w(iC);
        if (aVarW instanceof p121fa.e) {
            C7059w c7059w = ((p121fa.e) aVarW).f58065b;
            e1 e1Var = aVar.f57191g;
            e1Var.getClass();
            Bundle bundle = c7059w.f86992d.f87167J;
            C1483x mediaBrowser = e1Var.getMediaBrowser();
            if (bundle == null || mediaBrowser == null) {
                return;
            }
            long j10 = bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID);
            Bundle bundle2 = new Bundle(1);
            bundle2.putLong(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ID, j10);
            mediaBrowser.q0(new r4(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM, bundle2), bundle2);
        }
    }
}
