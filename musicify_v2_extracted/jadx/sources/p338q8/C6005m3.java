package p338q8;

import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.n;
import p277n7.a;

/* JADX INFO: renamed from: q8.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6005m3 extends AbstractC5988l3 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72940e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (332 == i10) {
            this.f72845a0 = (String) obj;
            synchronized (this) {
                this.f72940e0 |= 1;
            }
            notifyPropertyChanged(332);
            b0();
            return true;
        }
        if (331 == i10) {
            this.f72848d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72940e0 |= 2;
            }
            notifyPropertyChanged(331);
            b0();
            return true;
        }
        if (102 != i10) {
            if (86 != i10) {
                return false;
            }
            this.f72847c0 = (List) obj;
            return true;
        }
        this.f72846b0 = (String[]) obj;
        synchronized (this) {
            this.f72940e0 |= 4;
        }
        notifyPropertyChanged(102);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a A[PHI: r2
      0x002a: PHI (r2v1 long) = (r2v0 long), (r2v16 long) binds: [B:7:0x0018, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        long j12;
        long j13;
        int i11;
        String[] strArr;
        int i12;
        long j14;
        int i13;
        String[] strArr2;
        NewPlaylistPageController.c cVar;
        ArrayList arrayList;
        int i14;
        synchronized (this) {
            j10 = this.f72940e0;
            j11 = 0;
            this.f72940e0 = 0L;
        }
        String str = this.f72845a0;
        boolean z10 = this.f72848d0;
        String[] strArr3 = this.f72846b0;
        long j15 = j10 & 18;
        if (j15 == 0) {
            i10 = 0;
        } else {
            if (j15 != 0) {
                j10 |= z10 ? 64L : 32L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j16 = 20 & j10;
        if ((17 & j10) != 0) {
            ViewPager2 viewPager2 = this.f72842X;
            PathInterpolator pathInterpolator = T1.f71163a;
            if (viewPager2 == null || !(viewPager2.getAdapter() instanceof NewPlaylistPageController.c)) {
                j12 = j10;
                j13 = 0;
                i11 = i10;
                strArr = strArr3;
                i12 = 1;
            } else {
                RecyclerView.f adapter = viewPager2.getAdapter();
                l.e(adapter, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
                NewPlaylistPageController.c cVar2 = (NewPlaylistPageController.c) adapter;
                List list = cVar2.f33600d.f33401f;
                l.f(list, "getCurrentList(...)");
                ArrayList arrayList2 = new ArrayList();
                List list2 = list;
                if (list2.isEmpty()) {
                    j12 = j10;
                    j13 = 0;
                    i11 = i10;
                    strArr = strArr3;
                    i12 = 1;
                } else {
                    int size = list2.size();
                    int i15 = 0;
                    while (i15 < size) {
                        a.C0776a c0776a = (a.C0776a) list.get(i15);
                        if (i15 > 0) {
                            cVar = cVar2;
                            strArr2 = strArr3;
                            i13 = i10;
                            long j17 = j10;
                            arrayList = arrayList2;
                            i14 = size;
                            j14 = j17;
                            arrayList.add(new a.C0776a(str, c0776a.f65765b, c0776a.f65766c, c0776a.f65767d, c0776a.f65768e, c0776a.f65769f, c0776a.f65770g, null, null, 768));
                        } else {
                            j14 = j10;
                            i13 = i10;
                            strArr2 = strArr3;
                            cVar = cVar2;
                            arrayList = arrayList2;
                            i14 = size;
                            l.d(c0776a);
                            arrayList.add(c0776a);
                        }
                        i15++;
                        cVar2 = cVar;
                        arrayList2 = arrayList;
                        size = i14;
                        strArr3 = strArr2;
                        i10 = i13;
                        list = list;
                        j10 = j14;
                        j11 = j11;
                    }
                    j12 = j10;
                    j13 = j11;
                    i11 = i10;
                    strArr = strArr3;
                    i12 = 1;
                    cVar2.x(arrayList2);
                }
            }
        } else {
            j12 = j10;
            j13 = 0;
            i11 = i10;
            strArr = strArr3;
            i12 = 1;
        }
        if (j16 != 0) {
            ViewPager2 viewPager3 = this.f72842X;
            PathInterpolator pathInterpolator2 = T1.f71163a;
            if (viewPager3 != null && (viewPager3.getAdapter() instanceof NewPlaylistPageController.c)) {
                RecyclerView.f adapter2 = viewPager3.getAdapter();
                l.e(adapter2, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
                NewPlaylistPageController.c cVar3 = (NewPlaylistPageController.c) adapter2;
                cVar3.f38462g = strArr;
                List<T> list3 = cVar3.f33600d.f33401f;
                l.f(list3, "getCurrentList(...)");
                ArrayList arrayList3 = new ArrayList();
                List<T> list4 = list3;
                if (!list4.isEmpty()) {
                    int size2 = list4.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        a.C0776a c0776a2 = (a.C0776a) list3.get(i16);
                        if (strArr == null || strArr.length != i12) {
                            l.d(c0776a2);
                            arrayList3.add(c0776a2);
                        } else {
                            arrayList3.add(new a.C0776a(c0776a2.f65764a, c0776a2.f65765b, c0776a2.f65766c, c0776a2.f65767d, c0776a2.f65768e, c0776a2.f65769f, c0776a2.f65770g, null, n.m0(strArr), 640));
                        }
                        i12 = 1;
                    }
                    cVar3.x(arrayList3);
                }
            }
        }
        if ((j12 & 18) != j13) {
            this.f72843Y.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72940e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72940e0 = 16L;
        }
        b0();
    }
}
