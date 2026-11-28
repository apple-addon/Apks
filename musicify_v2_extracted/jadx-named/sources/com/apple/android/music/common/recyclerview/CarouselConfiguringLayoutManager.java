package com.apple.android.music.common.recyclerview;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15557f1;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p363R6.C5033b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$n;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CarouselConfiguringLayoutManager extends RecyclerView.AbstractC9413n {

    /* JADX INFO: renamed from: M */
    public final float f42907M;

    /* JADX INFO: renamed from: Q */
    public final int f42908Q;

    /* JADX INFO: renamed from: T */
    public final int f42909T;

    /* JADX INFO: renamed from: U */
    public final int f42910U;

    /* JADX INFO: renamed from: V */
    public final int f42911V;

    /* JADX INFO: renamed from: W */
    public final int f42912W;

    /* JADX INFO: renamed from: X */
    public final Integer f42913X;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselConfiguringLayoutManager(float f10, Context context) {
        this(context, f10, 0, null, 508);
        C19981l.m26525g(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: F */
    public final RecyclerView.C9414o mo13331F() {
        throw new UnsupportedOperationException("This is a dummy layout used ONLY to provide padding and peek values for an epoxy Carousel. DO NOT USE AS A NORMAL LAYOUT MANAGER!");
    }

    public /* synthetic */ CarouselConfiguringLayoutManager(Context context, float f10, int i10, Integer num, int i11) {
        this(context, f10, (i11 & 4) != 0 ? -1 : i10, 0, -1, 0, -1, (i11 & 128) != 0 ? null : num, null);
    }

    public CarouselConfiguringLayoutManager(Context context, float f10, int i10, int i11, int i12, int i13, int i14, Integer num, C5033b c5033b) {
        int dimensionPixelSize;
        C19981l.m26525g(context, "context");
        this.f42907M = f10;
        this.f42908Q = i10;
        this.f42909T = i11;
        this.f42910U = i12;
        this.f42911V = i13;
        this.f42912W = i14;
        this.f42913X = num;
        if (i14 == -1) {
            if (C15557f1.m19406j(context)) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin) / 2;
            }
            this.f42912W = dimensionPixelSize;
        }
        if (i10 == -1) {
            this.f42908Q = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        }
        if (i12 == -1) {
            this.f42910U = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        }
        if (num == null) {
            this.f42913X = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.endMargin) / 2);
        }
    }
}
