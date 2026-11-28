package com.apple.android.music.common.recyclerview;

import R6.b;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$n;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselConfiguringLayoutManager extends RecyclerView.n {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final float f41713M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f41714Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f41715T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f41716U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f41717V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f41718W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Integer f41719X;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselConfiguringLayoutManager(float f10, Context context) {
        this(context, f10, 0, null, 508);
        l.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o F() {
        throw new UnsupportedOperationException("This is a dummy layout used ONLY to provide padding and peek values for an epoxy Carousel. DO NOT USE AS A NORMAL LAYOUT MANAGER!");
    }

    public /* synthetic */ CarouselConfiguringLayoutManager(Context context, float f10, int i10, Integer num, int i11) {
        this(context, f10, (i11 & 4) != 0 ? -1 : i10, 0, -1, 0, -1, (i11 & 128) != 0 ? null : num, null);
    }

    public CarouselConfiguringLayoutManager(Context context, float f10, int i10, int i11, int i12, int i13, int i14, Integer num, b bVar) {
        int dimensionPixelSize;
        l.g(context, "context");
        this.f41713M = f10;
        this.f41714Q = i10;
        this.f41715T = i11;
        this.f41716U = i12;
        this.f41717V = i13;
        this.f41718W = i14;
        this.f41719X = num;
        if (i14 == -1) {
            if (f1.j(context)) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.middleMargin) / 2;
            }
            this.f41718W = dimensionPixelSize;
        }
        if (i10 == -1) {
            this.f41714Q = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        }
        if (i12 == -1) {
            this.f41716U = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        }
        if (num == null) {
            this.f41719X = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.endMargin) / 2);
        }
    }
}
