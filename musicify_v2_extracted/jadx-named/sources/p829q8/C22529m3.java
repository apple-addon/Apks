package p829q8;

import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10075n;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p776n7.C20765a;

/* JADX INFO: renamed from: q8.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22529m3 extends AbstractC22512l3 {

    /* JADX INFO: renamed from: e0 */
    public long f74648e0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (332 == i10) {
            this.f74553a0 = (String) obj;
            synchronized (this) {
                this.f74648e0 |= 1;
            }
            notifyPropertyChanged(332);
            m11684b0();
            return true;
        }
        if (331 == i10) {
            this.f74556d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74648e0 |= 2;
            }
            notifyPropertyChanged(331);
            m11684b0();
            return true;
        }
        if (102 != i10) {
            if (86 != i10) {
                return false;
            }
            this.f74555c0 = (List) obj;
            return true;
        }
        this.f74554b0 = (String[]) obj;
        synchronized (this) {
            this.f74648e0 |= 4;
        }
        notifyPropertyChanged(102);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a A[PHI: r2
      0x002a: PHI (r2v1 long) = (r2v0 long), (r2v16 long) binds: [B:7:0x0018, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
        NewPlaylistPageController.C10697c c10697c;
        ArrayList arrayList;
        int i14;
        synchronized (this) {
            j10 = this.f74648e0;
            j11 = 0;
            this.f74648e0 = 0L;
        }
        String str = this.f74553a0;
        boolean z10 = this.f74556d0;
        String[] strArr3 = this.f74554b0;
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
            ViewPager2 viewPager2 = this.f74550X;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            if (viewPager2 == null || !(viewPager2.getAdapter() instanceof NewPlaylistPageController.C10697c)) {
                j12 = j10;
                j13 = 0;
                i11 = i10;
                strArr = strArr3;
                i12 = 1;
            } else {
                RecyclerView.AbstractC9405f adapter = viewPager2.getAdapter();
                C19981l.m26523e(adapter, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
                NewPlaylistPageController.C10697c c10697c2 = (NewPlaylistPageController.C10697c) adapter;
                List list = c10697c2.f34113d.f33907f;
                C19981l.m26524f(list, "getCurrentList(...)");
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
                        C20765a.a aVar = (C20765a.a) list.get(i15);
                        if (i15 > 0) {
                            c10697c = c10697c2;
                            strArr2 = strArr3;
                            i13 = i10;
                            long j17 = j10;
                            arrayList = arrayList2;
                            i14 = size;
                            j14 = j17;
                            arrayList.add(new C20765a.a(str, aVar.f67421b, aVar.f67422c, aVar.f67423d, aVar.f67424e, aVar.f67425f, aVar.f67426g, null, null, 768));
                        } else {
                            j14 = j10;
                            i13 = i10;
                            strArr2 = strArr3;
                            c10697c = c10697c2;
                            arrayList = arrayList2;
                            i14 = size;
                            C19981l.m26522d(aVar);
                            arrayList.add(aVar);
                        }
                        i15++;
                        c10697c2 = c10697c;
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
                    c10697c2.mo13787x(arrayList2);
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
            ViewPager2 viewPager3 = this.f74550X;
            PathInterpolator pathInterpolator2 = C22193T1.f72871a;
            if (viewPager3 != null && (viewPager3.getAdapter() instanceof NewPlaylistPageController.C10697c)) {
                RecyclerView.AbstractC9405f adapter2 = viewPager3.getAdapter();
                C19981l.m26523e(adapter2, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter");
                NewPlaylistPageController.C10697c c10697c3 = (NewPlaylistPageController.C10697c) adapter2;
                c10697c3.f39631g = strArr;
                List<T> list3 = c10697c3.f34113d.f33907f;
                C19981l.m26524f(list3, "getCurrentList(...)");
                ArrayList arrayList3 = new ArrayList();
                List<T> list4 = list3;
                if (!list4.isEmpty()) {
                    int size2 = list4.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        C20765a.a aVar2 = (C20765a.a) list3.get(i16);
                        if (strArr == null || strArr.length != i12) {
                            C19981l.m26522d(aVar2);
                            arrayList3.add(aVar2);
                        } else {
                            arrayList3.add(new C20765a.a(aVar2.f67420a, aVar2.f67421b, aVar2.f67422c, aVar2.f67423d, aVar2.f67424e, aVar2.f67425f, aVar2.f67426g, null, C10075n.m14379m0(strArr), 640));
                        }
                        i12 = 1;
                    }
                    c10697c3.mo13787x(arrayList3);
                }
            }
        }
        if ((j12 & 18) != j13) {
            this.f74551Y.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74648e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74648e0 = 16L;
        }
        m11684b0();
    }
}
