package com.apple.android.music.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.utils.f1;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class F0 extends RecyclerView.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f40441k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40446e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f40449h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40447f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashSet f40448g = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f40450i = f40441k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40451j = true;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements d {
        @Override // com.apple.android.music.common.F0.d
        public final boolean a(int i10) {
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b END;
        public static final b MIDDLE;
        public static final b SOLO;
        public static final b START;

        static {
            b bVar = new b("SOLO", 0);
            SOLO = bVar;
            b bVar2 = new b("START", 1);
            START = bVar2;
            b bVar3 = new b("MIDDLE", 2);
            MIDDLE = bVar3;
            b bVar4 = new b("END", 3);
            END = bVar4;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f40452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f40453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f40454c;

        public c(int i10, int i11, int i12) {
            this.f40452a = i10;
            this.f40453b = i11;
            this.f40454c = i12;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        boolean a(int i10);
    }

    public F0(Context context, int i10) {
        j(context, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        c cVar;
        b bVar;
        super.f(rect, view, recyclerView, zVar);
        if (view.getLayoutParams() instanceof GridLayoutManager.b) {
            GridLayoutManager.b bVar2 = (GridLayoutManager.b) view.getLayoutParams();
            recyclerView.getClass();
            int iM = RecyclerView.M(view);
            if (this.f40451j) {
                if (bVar2.f33066f == this.f40442a) {
                    this.f40450i.getClass();
                    for (int i10 = 1; i10 <= this.f40442a; i10++) {
                        this.f40448g.add(Integer.valueOf(iM + i10));
                    }
                    return;
                }
                if (this.f40448g.contains(Integer.valueOf(iM))) {
                    rect.top = 0;
                } else {
                    rect.top = this.f40446e;
                }
            } else if (this.f40450i.a(iM)) {
                rect.top = this.f40446e;
            }
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager.b bVar3 = (GridLayoutManager.b) view.getLayoutParams();
            cVar = new c(((GridLayoutManager) layoutManager).f33058i0, bVar3.f33065e, bVar3.f33066f);
        } else if (layoutManager instanceof LinearLayoutManager) {
            cVar = new c(1, 0, 1);
        } else {
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                throw new UnsupportedOperationException("Bad layout params");
            }
            StaggeredGridLayoutManager.c cVar2 = (StaggeredGridLayoutManager.c) view.getLayoutParams();
            int i11 = ((StaggeredGridLayoutManager) layoutManager).f33316M;
            StaggeredGridLayoutManager.f fVar = cVar2.f33348e;
            cVar = new c(i11, fVar == null ? -1 : fVar.f33370e, cVar2.f33349f ? i11 : 1);
        }
        int i12 = cVar.f40454c;
        int i13 = cVar.f40453b;
        int i14 = cVar.f40452a;
        if (i14 == i12) {
            bVar = b.SOLO;
        } else if (i13 == 0) {
            bVar = b.START;
        } else {
            bVar = i13 + i12 == i14 ? b.END : b.MIDDLE;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        boolean z10 = AppleMusicApplication.a.a().getResources().getBoolean(R.bool.isrtl);
        int i15 = i12 - 1;
        if (bVar == b.START) {
            if (z10) {
                rect.right = this.f40443b;
                rect.left = this.f40449h[i15];
                return;
            } else {
                rect.left = this.f40443b;
                rect.right = this.f40449h[i15];
                return;
            }
        }
        if (bVar == b.SOLO) {
            int iM2 = RecyclerView.M(view);
            int i16 = this.f40447f;
            if (iM2 >= i16 && i16 != -1) {
                if (z10) {
                    rect.right = this.f40444c;
                    rect.left = this.f40443b;
                    return;
                } else {
                    rect.left = this.f40444c;
                    rect.right = this.f40443b;
                    return;
                }
            }
        }
        b bVar4 = b.END;
        if (bVar == bVar4 || bVar == b.MIDDLE) {
            if (bVar == bVar4) {
                if (z10) {
                    rect.left = this.f40443b;
                } else {
                    rect.right = this.f40443b;
                }
            } else if (z10) {
                rect.left = this.f40449h[i15 + i13];
            } else {
                rect.right = this.f40449h[i15 + i13];
            }
            if (z10) {
                rect.right = (this.f40445d * 2) - this.f40449h[i13 - 1];
            } else {
                rect.left = (this.f40445d * 2) - this.f40449h[i13 - 1];
            }
        }
    }

    public final void i(int i10, int i11, int i12, int i13) {
        this.f40442a = i10;
        this.f40444c = i11;
        this.f40443b = i13;
        int i14 = i12 / 2;
        this.f40445d = i14;
        this.f40446e = i14;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int i15 = AppleMusicApplication.a.a().getResources().getDisplayMetrics().widthPixels;
        int i16 = this.f40442a;
        int[] iArr = new int[i16];
        this.f40449h = iArr;
        if (i16 <= 1) {
            iArr[0] = this.f40443b;
            return;
        }
        int i17 = this.f40443b;
        int i18 = this.f40445d;
        int i19 = ((i15 - (i17 * 2)) - ((i16 - 1) * (i18 * 2))) / i16;
        int i20 = i15 / i16;
        int i21 = i17 + i19 + i18;
        iArr[0] = (i20 - i21) + i18;
        int i22 = 1;
        while (i22 < this.f40442a) {
            int i23 = this.f40445d;
            i21 += (i23 * 2) + i19;
            int i24 = i22 + 1;
            this.f40449h[i22] = ((i24 * i20) - i21) + i23;
            i22 = i24;
        }
    }

    public final void j(Context context, int i10) {
        int dimension;
        int dimension2;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (f1.j(AppleMusicApplication.a.a())) {
            dimension = (int) context.getResources().getDimension(R.dimen.middleMargin);
            dimension2 = (int) context.getResources().getDimension(R.dimen.endMargin);
        } else {
            dimension = (int) context.getResources().getDimension(R.dimen.default_padding);
            dimension2 = dimension;
        }
        i(i10, dimension2, dimension, dimension2);
    }

    public F0(int i10, int i11, int i12) {
        i(i10, i12, i11, i12);
    }

    public F0(int i10, int i11, int i12, int i13) {
        i(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
    }
}
