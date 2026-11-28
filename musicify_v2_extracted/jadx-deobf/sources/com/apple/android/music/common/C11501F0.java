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
import com.apple.android.music.utils.C15557f1;
import java.util.HashSet;

/* JADX INFO: renamed from: com.apple.android.music.common.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11501F0 extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: k */
    public static final a f41626k = new a();

    /* JADX INFO: renamed from: a */
    public int f41627a;

    /* JADX INFO: renamed from: b */
    public int f41628b;

    /* JADX INFO: renamed from: c */
    public int f41629c;

    /* JADX INFO: renamed from: d */
    public int f41630d;

    /* JADX INFO: renamed from: e */
    public int f41631e;

    /* JADX INFO: renamed from: h */
    public int[] f41634h;

    /* JADX INFO: renamed from: f */
    public int f41632f = -1;

    /* JADX INFO: renamed from: g */
    public HashSet f41633g = new HashSet();

    /* JADX INFO: renamed from: i */
    public d f41635i = f41626k;

    /* JADX INFO: renamed from: j */
    public boolean f41636j = true;

    /* JADX INFO: renamed from: com.apple.android.music.common.F0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements d {
        @Override // com.apple.android.music.common.C11501F0.d
        /* JADX INFO: renamed from: a */
        public final boolean mo15774a(int i10) {
            return false;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.F0$b */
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

    /* JADX INFO: renamed from: com.apple.android.music.common.F0$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a */
        public final int f41637a;

        /* JADX INFO: renamed from: b */
        public final int f41638b;

        /* JADX INFO: renamed from: c */
        public final int f41639c;

        public c(int i10, int i11, int i12) {
            this.f41637a = i10;
            this.f41638b = i11;
            this.f41639c = i12;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.F0$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        boolean mo15774a(int i10);
    }

    public C11501F0(Context context, int i10) {
        m15773j(context, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        c cVar;
        b bVar;
        super.mo13264f(rect, view, recyclerView, c9425z);
        if (view.getLayoutParams() instanceof GridLayoutManager.C9387b) {
            GridLayoutManager.C9387b c9387b = (GridLayoutManager.C9387b) view.getLayoutParams();
            recyclerView.getClass();
            int iM13434M = RecyclerView.m13434M(view);
            if (this.f41636j) {
                if (c9387b.f33567f == this.f41627a) {
                    this.f41635i.getClass();
                    for (int i10 = 1; i10 <= this.f41627a; i10++) {
                        this.f41633g.add(Integer.valueOf(iM13434M + i10));
                    }
                    return;
                }
                if (this.f41633g.contains(Integer.valueOf(iM13434M))) {
                    rect.top = 0;
                } else {
                    rect.top = this.f41631e;
                }
            } else if (this.f41635i.mo15774a(iM13434M)) {
                rect.top = this.f41631e;
            }
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager.C9387b c9387b2 = (GridLayoutManager.C9387b) view.getLayoutParams();
            cVar = new c(((GridLayoutManager) layoutManager).f33559i0, c9387b2.f33566e, c9387b2.f33567f);
        } else if (layoutManager instanceof LinearLayoutManager) {
            cVar = new c(1, 0, 1);
        } else {
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                throw new UnsupportedOperationException("Bad layout params");
            }
            StaggeredGridLayoutManager.C9428c c9428c = (StaggeredGridLayoutManager.C9428c) view.getLayoutParams();
            int i11 = ((StaggeredGridLayoutManager) layoutManager).f33822M;
            StaggeredGridLayoutManager.C9431f c9431f = c9428c.f33854e;
            cVar = new c(i11, c9431f == null ? -1 : c9431f.f33876e, c9428c.f33855f ? i11 : 1);
        }
        int i12 = cVar.f41639c;
        int i13 = cVar.f41638b;
        int i14 = cVar.f41637a;
        if (i14 == i12) {
            bVar = b.SOLO;
        } else if (i13 == 0) {
            bVar = b.START;
        } else {
            bVar = i13 + i12 == i14 ? b.END : b.MIDDLE;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        boolean z10 = AppleMusicApplication.C10541a.m15193a().getResources().getBoolean(R.bool.isrtl);
        int i15 = i12 - 1;
        if (bVar == b.START) {
            if (z10) {
                rect.right = this.f41628b;
                rect.left = this.f41634h[i15];
                return;
            } else {
                rect.left = this.f41628b;
                rect.right = this.f41634h[i15];
                return;
            }
        }
        if (bVar == b.SOLO) {
            int iM13434M2 = RecyclerView.m13434M(view);
            int i16 = this.f41632f;
            if (iM13434M2 >= i16 && i16 != -1) {
                if (z10) {
                    rect.right = this.f41629c;
                    rect.left = this.f41628b;
                    return;
                } else {
                    rect.left = this.f41629c;
                    rect.right = this.f41628b;
                    return;
                }
            }
        }
        b bVar2 = b.END;
        if (bVar == bVar2 || bVar == b.MIDDLE) {
            if (bVar == bVar2) {
                if (z10) {
                    rect.left = this.f41628b;
                } else {
                    rect.right = this.f41628b;
                }
            } else if (z10) {
                rect.left = this.f41634h[i15 + i13];
            } else {
                rect.right = this.f41634h[i15 + i13];
            }
            if (z10) {
                rect.right = (this.f41630d * 2) - this.f41634h[i13 - 1];
            } else {
                rect.left = (this.f41630d * 2) - this.f41634h[i13 - 1];
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m15772i(int i10, int i11, int i12, int i13) {
        this.f41627a = i10;
        this.f41629c = i11;
        this.f41628b = i13;
        int i14 = i12 / 2;
        this.f41630d = i14;
        this.f41631e = i14;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int i15 = AppleMusicApplication.C10541a.m15193a().getResources().getDisplayMetrics().widthPixels;
        int i16 = this.f41627a;
        int[] iArr = new int[i16];
        this.f41634h = iArr;
        if (i16 <= 1) {
            iArr[0] = this.f41628b;
            return;
        }
        int i17 = this.f41628b;
        int i18 = this.f41630d;
        int i19 = ((i15 - (i17 * 2)) - ((i16 - 1) * (i18 * 2))) / i16;
        int i20 = i15 / i16;
        int i21 = i17 + i19 + i18;
        iArr[0] = (i20 - i21) + i18;
        int i22 = 1;
        while (i22 < this.f41627a) {
            int i23 = this.f41630d;
            i21 += (i23 * 2) + i19;
            int i24 = i22 + 1;
            this.f41634h[i22] = ((i24 * i20) - i21) + i23;
            i22 = i24;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m15773j(Context context, int i10) {
        int dimension;
        int dimension2;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        if (C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a())) {
            dimension = (int) context.getResources().getDimension(R.dimen.middleMargin);
            dimension2 = (int) context.getResources().getDimension(R.dimen.endMargin);
        } else {
            dimension = (int) context.getResources().getDimension(R.dimen.default_padding);
            dimension2 = dimension;
        }
        m15772i(i10, dimension2, dimension, dimension2);
    }

    public C11501F0(int i10, int i11, int i12) {
        m15772i(i10, i12, i11, i12);
    }

    public C11501F0(int i10, int i11, int i12, int i13) {
        m15772i(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: g */
    public final void mo9555g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
    }
}
