package com.airbnb.epoxy.stickyheader;

import H.C1151a;
import I.W;
import J3.C1366x;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3229f;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", CarrierLinkQueryParameters.ADAM_ID, "b", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StickyHeaderLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AbstractC3229f f37539h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f37540i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ArrayList f37541j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a f37542k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View f37543l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f37544m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f37545n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f37546o0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends RecyclerView.h {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            ArrayList arrayList;
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            stickyHeaderLinearLayoutManager.f37541j0.clear();
            AbstractC3229f abstractC3229f = stickyHeaderLinearLayoutManager.f37539h0;
            int iD = abstractC3229f != null ? abstractC3229f.d() : 0;
            int i10 = 0;
            while (true) {
                arrayList = stickyHeaderLinearLayoutManager.f37541j0;
                if (i10 >= iD) {
                    break;
                }
                AbstractC3229f abstractC3229f2 = stickyHeaderLinearLayoutManager.f37539h0;
                if (abstractC3229f2 != null ? abstractC3229f2.z(i10) : false) {
                    arrayList.add(Integer.valueOf(i10));
                }
                i10++;
            }
            if (stickyHeaderLinearLayoutManager.f37543l0 == null || arrayList.contains(Integer.valueOf(stickyHeaderLinearLayoutManager.f37544m0))) {
                return;
            }
            stickyHeaderLinearLayoutManager.K1(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f37541j0.size();
            ArrayList arrayList = stickyHeaderLinearLayoutManager.f37541j0;
            if (size > 0) {
                for (int iB1 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, i10); iB1 != -1 && iB1 < size; iB1++) {
                    arrayList.set(iB1, Integer.valueOf(((Number) arrayList.get(iB1)).intValue() + i11));
                }
            }
            int i12 = i11 + i10;
            while (i10 < i12) {
                AbstractC3229f abstractC3229f = stickyHeaderLinearLayoutManager.f37539h0;
                if (abstractC3229f != null ? abstractC3229f.z(i10) : false) {
                    int iB2 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, i10);
                    if (iB2 != -1) {
                        arrayList.add(iB2, Integer.valueOf(i10));
                    } else {
                        arrayList.add(Integer.valueOf(i10));
                    }
                }
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f37541j0.size();
            if (size > 0) {
                ArrayList arrayList = stickyHeaderLinearLayoutManager.f37541j0;
                if (i10 < i11) {
                    for (int iB1 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, i10); iB1 != -1 && iB1 < size; iB1++) {
                        int iIntValue = ((Number) arrayList.get(iB1)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + 1) {
                            arrayList.set(iB1, Integer.valueOf(iIntValue - (i11 - i10)));
                            g(iB1);
                        } else {
                            if (iIntValue < i10 + 1 || iIntValue > i11) {
                                return;
                            }
                            arrayList.set(iB1, Integer.valueOf(iIntValue - 1));
                            g(iB1);
                        }
                    }
                    return;
                }
                for (int iB2 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, i11); iB2 != -1 && iB2 < size; iB2++) {
                    int iIntValue2 = ((Number) arrayList.get(iB2)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + 1) {
                        arrayList.set(iB2, Integer.valueOf((i11 - i10) + iIntValue2));
                        g(iB2);
                    } else {
                        if (i11 > iIntValue2 || iIntValue2 > i10) {
                            return;
                        }
                        arrayList.set(iB2, Integer.valueOf(iIntValue2 + 1));
                        g(iB2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f37541j0.size();
            if (size > 0) {
                int i12 = i10 + i11;
                int i13 = i12 - 1;
                ArrayList arrayList = stickyHeaderLinearLayoutManager.f37541j0;
                if (i10 <= i13) {
                    while (true) {
                        int iG1 = stickyHeaderLinearLayoutManager.G1(i13);
                        if (iG1 != -1) {
                            arrayList.remove(iG1);
                            size--;
                        }
                        if (i13 == i10) {
                            break;
                        } else {
                            i13--;
                        }
                    }
                }
                if (stickyHeaderLinearLayoutManager.f37543l0 != null && !arrayList.contains(Integer.valueOf(stickyHeaderLinearLayoutManager.f37544m0))) {
                    stickyHeaderLinearLayoutManager.K1(null);
                }
                for (int iB1 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, i12); iB1 != -1 && iB1 < size; iB1++) {
                    arrayList.set(iB1, Integer.valueOf(((Number) arrayList.get(iB1)).intValue() - i11));
                }
            }
        }

        public final void g(int i10) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int iIntValue = ((Number) stickyHeaderLinearLayoutManager.f37541j0.remove(i10)).intValue();
            int iB1 = StickyHeaderLinearLayoutManager.B1(stickyHeaderLinearLayoutManager, iIntValue);
            ArrayList arrayList = stickyHeaderLinearLayoutManager.f37541j0;
            if (iB1 != -1) {
                arrayList.add(iB1, Integer.valueOf(iIntValue));
            } else {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Parcelable f37548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f37550c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                kotlin.jvm.internal.l.g(parcel, "parcel");
                return new b(parcel.readParcelable(b.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable superState, int i10, int i11) {
            kotlin.jvm.internal.l.g(superState, "superState");
            this.f37548a = superState;
            this.f37549b = i10;
            this.f37550c = i11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f37548a, bVar.f37548a) && this.f37549b == bVar.f37549b && this.f37550c == bVar.f37550c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f37550c) + W.a(this.f37549b, this.f37548a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SavedState(superState=");
            sb2.append(this.f37548a);
            sb2.append(", scrollPosition=");
            sb2.append(this.f37549b);
            sb2.append(", scrollOffset=");
            return C1366x.d(sb2, this.f37550c, ')');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel out, int i10) {
            kotlin.jvm.internal.l.g(out, "out");
            out.writeParcelable(this.f37548a, i10);
            out.writeInt(this.f37549b);
            out.writeInt(this.f37550c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37552b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView.z zVar) {
            super(0);
            this.f37552b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.W0(this.f37552b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37554b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RecyclerView.z zVar) {
            super(0);
            this.f37554b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.X0(this.f37554b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37556b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RecyclerView.z zVar) {
            super(0);
            this.f37556b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.Y0(this.f37556b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<PointF> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37558b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f37558b = i10;
        }

        @Override // p308oi.a
        public final PointF invoke() {
            return StickyHeaderLinearLayoutManager.super.a(this.f37558b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37560b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RecyclerView.z zVar) {
            super(0);
            this.f37560b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.W0(this.f37560b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37562b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RecyclerView.z zVar) {
            super(0);
            this.f37562b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.X0(this.f37562b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37564b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(RecyclerView.z zVar) {
            super(0);
            this.f37564b = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.Y0(this.f37564b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends n implements p308oi.a<View> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f37566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f37567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.u f37568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37569e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(View view, int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            super(0);
            this.f37566b = view;
            this.f37567c = i10;
            this.f37568d = uVar;
            this.f37569e = zVar;
        }

        @Override // p308oi.a
        public final View invoke() {
            return StickyHeaderLinearLayoutManager.super.i0(this.f37566b, this.f37567c, this.f37568d, this.f37569e);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.u f37571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37572c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(RecyclerView.u uVar, RecyclerView.z zVar) {
            super(0);
            this.f37571b = uVar;
            this.f37572c = zVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            StickyHeaderLinearLayoutManager.super.t0(this.f37571b, this.f37572c);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.u f37575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37576d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            super(0);
            this.f37574b = i10;
            this.f37575c = uVar;
            this.f37576d = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.super.G0(this.f37574b, this.f37575c, this.f37576d));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends n implements p308oi.a<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f37578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.u f37579c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.z f37580d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
            super(0);
            this.f37578b = i10;
            this.f37579c = uVar;
            this.f37580d = zVar;
        }

        @Override // p308oi.a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.super.I0(this.f37578b, this.f37579c, this.f37580d));
        }
    }

    public StickyHeaderLinearLayoutManager(Context context) {
        super(1);
        this.f37541j0 = new ArrayList();
        this.f37542k0 = new a();
        this.f37544m0 = -1;
        this.f37545n0 = -1;
    }

    public static final int B1(StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager, int i10) {
        ArrayList arrayList = stickyHeaderLinearLayoutManager.f37541j0;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (((Number) arrayList.get(i13)).intValue() >= i10) {
                    size = i13;
                }
            }
            if (((Number) arrayList.get(i12)).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int A(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new g(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int B(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new h(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int C(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new i(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int i10, RecyclerView.u recycler, RecyclerView.z state) {
        kotlin.jvm.internal.l.g(recycler, "recycler");
        kotlin.jvm.internal.l.g(state, "state");
        int iIntValue = ((Number) J1(new l(i10, recycler, state))).intValue();
        if (iIntValue != 0) {
            M1(recycler, false);
        }
        return iIntValue;
    }

    public final int G1(int i10) {
        ArrayList arrayList = this.f37541j0;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (((Number) arrayList.get(i12)).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (((Number) arrayList.get(i12)).intValue() >= i10) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void H0(int i10) {
        u1(i10, Integer.MIN_VALUE);
    }

    public final int H1(int i10) {
        ArrayList arrayList = this.f37541j0;
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (((Number) arrayList.get(i12)).intValue() <= i10) {
                if (i12 < arrayList.size() - 1) {
                    i11 = i12 + 1;
                    if (((Number) arrayList.get(i11)).intValue() <= i10) {
                    }
                }
                return i12;
            }
            size = i12 - 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int i10, RecyclerView.u recycler, RecyclerView.z state) {
        kotlin.jvm.internal.l.g(recycler, "recycler");
        kotlin.jvm.internal.l.g(state, "state");
        int iIntValue = ((Number) J1(new m(i10, recycler, state))).intValue();
        if (iIntValue != 0) {
            M1(recycler, false);
        }
        return iIntValue;
    }

    public final void I1(View view) {
        c0(view);
        if (this.f33085M == 1) {
            view.layout(getPaddingLeft(), 0, this.f33249H - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), this.f33250L - getPaddingBottom());
        }
    }

    public final <T> T J1(p308oi.a<? extends T> aVar) {
        int iJ;
        View view = this.f37543l0;
        if (view != null && (iJ = this.f33251a.j(view)) >= 0) {
            this.f33251a.c(iJ);
        }
        T tInvoke = aVar.invoke();
        View view2 = this.f37543l0;
        if (view2 != null) {
            p(view2, -1);
        }
        return tInvoke;
    }

    public final void K1(RecyclerView.u uVar) {
        View view = this.f37543l0;
        if (view == null) {
            return;
        }
        this.f37543l0 = null;
        this.f37544m0 = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        AbstractC3229f abstractC3229f = this.f37539h0;
        if (abstractC3229f != null) {
            abstractC3229f.G(view);
        }
        RecyclerView.D dO = RecyclerView.O(view);
        dO.f33224j &= -129;
        dO.o();
        dO.a(4);
        D0(view);
        if (uVar != null) {
            uVar.j(view);
        }
    }

    public final void L1(RecyclerView.f<?> fVar) {
        AbstractC3229f abstractC3229f = this.f37539h0;
        a aVar = this.f37542k0;
        if (abstractC3229f != null) {
            abstractC3229f.v(aVar);
        }
        if (!(fVar instanceof AbstractC3229f)) {
            this.f37539h0 = null;
            this.f37541j0.clear();
            return;
        }
        AbstractC3229f abstractC3229f2 = (AbstractC3229f) fVar;
        this.f37539h0 = abstractC3229f2;
        if (abstractC3229f2 != null) {
            abstractC3229f2.t(aVar);
        }
        aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0211  */
    /* JADX WARN: Code duplicated, block: B:109:0x0213  */
    /* JADX WARN: Code duplicated, block: B:111:0x021d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0222  */
    /* JADX WARN: Code duplicated, block: B:116:0x0226  */
    /* JADX WARN: Code duplicated, block: B:118:0x0231  */
    /* JADX WARN: Code duplicated, block: B:120:0x0239  */
    /* JADX WARN: Code duplicated, block: B:121:0x023c  */
    /* JADX WARN: Code duplicated, block: B:123:0x023f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0242  */
    /* JADX WARN: Code duplicated, block: B:127:0x024b  */
    /* JADX WARN: Code duplicated, block: B:128:0x024e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0251  */
    /* JADX WARN: Code duplicated, block: B:131:0x0254  */
    /* JADX WARN: Code duplicated, block: B:134:0x0259  */
    /* JADX WARN: Code duplicated, block: B:137:0x0264 A[PHI: r3
      0x0264: PHI (r3v27 float) = (r3v26 float), (r3v30 float) binds: [B:139:0x0273, B:135:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x0266  */
    /* JADX WARN: Code duplicated, block: B:142:0x027c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0282  */
    /* JADX WARN: Code duplicated, block: B:146:0x028d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0295  */
    /* JADX WARN: Code duplicated, block: B:149:0x0298  */
    /* JADX WARN: Code duplicated, block: B:151:0x029b  */
    /* JADX WARN: Code duplicated, block: B:152:0x029e  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bd A[PHI: r0
      0x02bd: PHI (r0v8 float) = (r0v7 float), (r0v11 float) binds: [B:165:0x02cc, B:161:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:167:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0149  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:84:0x018a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0195  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ad  */
    public final void M1(RecyclerView.u uVar, boolean z10) {
        float width;
        View viewI;
        int iC;
        int i10;
        View view;
        RecyclerView.D dO;
        RecyclerView recyclerView;
        int iF;
        RecyclerView.o oVar;
        View view2;
        View viewI2;
        float height;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i11;
        int i12;
        float top;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i13;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i14;
        float left;
        View view3;
        View viewE;
        AbstractC3229f abstractC3229f;
        ViewParent parent;
        RecyclerView recyclerView2;
        AbstractC3229f abstractC3229f2;
        ArrayList arrayList = this.f37541j0;
        int size = arrayList.size();
        int iJ = J();
        if (size > 0 && iJ > 0) {
            int i15 = 0;
            while (true) {
                width = 0.0f;
                if (i15 >= iJ) {
                    viewI = null;
                    iC = -1;
                    i10 = -1;
                    break;
                }
                viewI = I(i15);
                kotlin.jvm.internal.l.d(viewI);
                ViewGroup.LayoutParams layoutParams4 = viewI.getLayoutParams();
                kotlin.jvm.internal.l.e(layoutParams4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.o oVar2 = (RecyclerView.o) layoutParams4;
                if (!oVar2.f33269a.j() && !oVar2.f33269a.h()) {
                    if (this.f33085M == 1) {
                        if (this.f33089V) {
                            if (viewI.getTranslationY() + viewI.getTop() <= this.f33250L + this.f37540i0) {
                                iC = oVar2.f33269a.c();
                                i10 = i15;
                                break;
                            }
                        } else if (viewI.getBottom() - viewI.getTranslationY() >= this.f37540i0) {
                            iC = oVar2.f33269a.c();
                            i10 = i15;
                            break;
                        }
                    } else if (this.f33089V) {
                        if (viewI.getTranslationX() + viewI.getLeft() <= this.f33249H + 0.0f) {
                            iC = oVar2.f33269a.c();
                            i10 = i15;
                            break;
                        }
                    } else if (viewI.getRight() - viewI.getTranslationX() >= 0.0f) {
                        iC = oVar2.f33269a.c();
                        i10 = i15;
                        break;
                    }
                }
                i15++;
            }
            if (viewI != null && iC != -1) {
                int iH1 = H1(iC);
                int iIntValue = iH1 != -1 ? ((Number) arrayList.get(iH1)).intValue() : -1;
                int i16 = iH1 + 1;
                int iIntValue2 = size > i16 ? ((Number) arrayList.get(i16)).intValue() : -1;
                if (iIntValue != -1) {
                    if (iIntValue != iC) {
                        if (iIntValue2 != iIntValue + 1) {
                            view = this.f37543l0;
                            if (view != null && ((abstractC3229f2 = this.f37539h0) == null || RecyclerView.O(view).f33220f != abstractC3229f2.f(iIntValue))) {
                                K1(uVar);
                            }
                            if (this.f37543l0 == null) {
                                viewE = uVar.e(iIntValue);
                                kotlin.jvm.internal.l.f(viewE, "recycler.getViewForPosition(position)");
                                abstractC3229f = this.f37539h0;
                                if (abstractC3229f != null) {
                                    abstractC3229f.F(viewE);
                                }
                                m(viewE);
                                I1(viewE);
                                parent = viewE.getParent();
                                recyclerView2 = this.f33252b;
                                if (parent == recyclerView2 || recyclerView2.indexOfChild(viewE) == -1) {
                                    throw new IllegalArgumentException(C1151a.c(this.f33252b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                RecyclerView.D dO2 = RecyclerView.O(viewE);
                                dO2.a(128);
                                this.f33252b.f33181g.d(dO2);
                                this.f37543l0 = viewE;
                                this.f37544m0 = iIntValue;
                            }
                            if (z10) {
                                View view4 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view4);
                                uVar.getClass();
                                dO = RecyclerView.O(view4);
                                recyclerView = RecyclerView.this;
                                if (dO != null) {
                                    throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iF = recyclerView.f33177e.f(iIntValue, 0);
                                if (iF >= 0) {
                                }
                                StringBuilder sbD = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                sbD.append(recyclerView.f33143K0.b());
                                sbD.append(recyclerView.C());
                                throw new IndexOutOfBoundsException(sbD.toString());
                            }
                            view3 = this.f37543l0;
                            kotlin.jvm.internal.l.d(view3);
                            if (RecyclerView.n.V(view3) != iIntValue) {
                                View view5 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view5);
                                uVar.getClass();
                                dO = RecyclerView.O(view5);
                                recyclerView = RecyclerView.this;
                                if (dO != null) {
                                    throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iF = recyclerView.f33177e.f(iIntValue, 0);
                                if (iF >= 0 || iF >= recyclerView.f33204y.d()) {
                                    StringBuilder sbD2 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                    sbD2.append(recyclerView.f33143K0.b());
                                    sbD2.append(recyclerView.C());
                                    throw new IndexOutOfBoundsException(sbD2.toString());
                                }
                                int i17 = iIntValue;
                                uVar.m(dO, iF, i17, Long.MAX_VALUE);
                                View view6 = dO.f33215a;
                                ViewGroup.LayoutParams layoutParams5 = view6.getLayoutParams();
                                if (layoutParams5 == null) {
                                    oVar = (RecyclerView.o) recyclerView.generateDefaultLayoutParams();
                                    view6.setLayoutParams(oVar);
                                } else if (recyclerView.checkLayoutParams(layoutParams5)) {
                                    oVar = (RecyclerView.o) layoutParams5;
                                } else {
                                    oVar = (RecyclerView.o) recyclerView.generateLayoutParams(layoutParams5);
                                    view6.setLayoutParams(oVar);
                                }
                                oVar.f33271c = true;
                                oVar.f33269a = dO;
                                oVar.f33272d = view6.getParent() == null;
                                this.f37544m0 = i17;
                                I1(view5);
                                if (this.f37545n0 != -1) {
                                    view5.getViewTreeObserver().addOnGlobalLayoutListener(new p336q6.a(view5, this));
                                }
                            }
                            view2 = this.f37543l0;
                            if (view2 != null) {
                                if (iIntValue2 != -1 || (viewI2 = I((iIntValue2 - iC) + i10)) == this.f37543l0) {
                                    viewI2 = null;
                                }
                                if (this.f33085M == 0) {
                                    width = this.f33089V ? 0.0f + (this.f33249H - view2.getWidth()) : 0.0f;
                                    if (viewI2 != null) {
                                        layoutParams2 = viewI2.getLayoutParams();
                                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                        } else {
                                            marginLayoutParams2 = null;
                                        }
                                        if (marginLayoutParams2 != null) {
                                            i13 = marginLayoutParams2.leftMargin;
                                        } else {
                                            i13 = 0;
                                        }
                                        layoutParams3 = viewI2.getLayoutParams();
                                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                        } else {
                                            marginLayoutParams3 = null;
                                        }
                                        if (marginLayoutParams3 != null) {
                                            i14 = marginLayoutParams3.rightMargin;
                                        } else {
                                            i14 = 0;
                                        }
                                        if (this.f33089V) {
                                            left = viewI2.getRight() + i14;
                                            if (left >= width) {
                                                width = left;
                                            }
                                        } else {
                                            left = (viewI2.getLeft() - i13) - view2.getWidth();
                                            if (left <= width) {
                                                width = left;
                                            }
                                        }
                                    }
                                }
                                view2.setTranslationX(width);
                                if (this.f33085M == 1) {
                                    height = this.f37540i0;
                                    if (this.f33089V) {
                                        height += this.f33250L - view2.getHeight();
                                    }
                                    if (viewI2 != null) {
                                        layoutParams = viewI2.getLayoutParams();
                                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        } else {
                                            marginLayoutParams = null;
                                        }
                                        if (marginLayoutParams != null) {
                                            i11 = marginLayoutParams.bottomMargin;
                                        } else {
                                            i11 = 0;
                                        }
                                        ViewGroup.LayoutParams layoutParams6 = viewI2.getLayoutParams();
                                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                                        i12 = marginLayoutParams4 != null ? marginLayoutParams4.topMargin : 0;
                                        if (this.f33089V) {
                                            top = viewI2.getBottom() + i11;
                                            if (top >= height) {
                                                height = top;
                                            }
                                        } else {
                                            top = (viewI2.getTop() - i12) - view2.getHeight();
                                            if (top <= height) {
                                                height = top;
                                            }
                                        }
                                    }
                                } else {
                                    height = this.f37540i0;
                                }
                                view2.setTranslationY(height);
                                return;
                            }
                            return;
                        }
                    } else if (this.f33085M == 1) {
                        if (this.f33089V) {
                            if (viewI.getBottom() - viewI.getTranslationY() > this.f33250L + this.f37540i0) {
                                if (iIntValue2 != iIntValue + 1) {
                                    view = this.f37543l0;
                                    if (view != null) {
                                        K1(uVar);
                                    }
                                    if (this.f37543l0 == null) {
                                        viewE = uVar.e(iIntValue);
                                        kotlin.jvm.internal.l.f(viewE, "recycler.getViewForPosition(position)");
                                        abstractC3229f = this.f37539h0;
                                        if (abstractC3229f != null) {
                                            abstractC3229f.F(viewE);
                                        }
                                        m(viewE);
                                        I1(viewE);
                                        parent = viewE.getParent();
                                        recyclerView2 = this.f33252b;
                                        if (parent == recyclerView2) {
                                        }
                                        throw new IllegalArgumentException(C1151a.c(this.f33252b, new StringBuilder("View should be fully attached to be ignored")));
                                    }
                                    if (z10) {
                                        View view7 = this.f37543l0;
                                        kotlin.jvm.internal.l.d(view7);
                                        uVar.getClass();
                                        dO = RecyclerView.O(view7);
                                        recyclerView = RecyclerView.this;
                                        if (dO != null) {
                                            throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                        }
                                        iF = recyclerView.f33177e.f(iIntValue, 0);
                                        if (iF >= 0) {
                                        }
                                        StringBuilder sbD3 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                        sbD3.append(recyclerView.f33143K0.b());
                                        sbD3.append(recyclerView.C());
                                        throw new IndexOutOfBoundsException(sbD3.toString());
                                    }
                                    view3 = this.f37543l0;
                                    kotlin.jvm.internal.l.d(view3);
                                    if (RecyclerView.n.V(view3) != iIntValue) {
                                        View view8 = this.f37543l0;
                                        kotlin.jvm.internal.l.d(view8);
                                        uVar.getClass();
                                        dO = RecyclerView.O(view8);
                                        recyclerView = RecyclerView.this;
                                        if (dO != null) {
                                            throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                        }
                                        iF = recyclerView.f33177e.f(iIntValue, 0);
                                        if (iF >= 0) {
                                        }
                                        StringBuilder sbD4 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                        sbD4.append(recyclerView.f33143K0.b());
                                        sbD4.append(recyclerView.C());
                                        throw new IndexOutOfBoundsException(sbD4.toString());
                                    }
                                    view2 = this.f37543l0;
                                    if (view2 != null) {
                                        if (iIntValue2 != -1) {
                                            viewI2 = null;
                                        } else {
                                            viewI2 = null;
                                        }
                                        if (this.f33085M == 0) {
                                            if (this.f33089V) {
                                            }
                                            if (viewI2 != null) {
                                                layoutParams2 = viewI2.getLayoutParams();
                                                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                                } else {
                                                    marginLayoutParams2 = null;
                                                }
                                                if (marginLayoutParams2 != null) {
                                                    i13 = marginLayoutParams2.leftMargin;
                                                } else {
                                                    i13 = 0;
                                                }
                                                layoutParams3 = viewI2.getLayoutParams();
                                                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                                    marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                                } else {
                                                    marginLayoutParams3 = null;
                                                }
                                                if (marginLayoutParams3 != null) {
                                                    i14 = marginLayoutParams3.rightMargin;
                                                } else {
                                                    i14 = 0;
                                                }
                                                if (this.f33089V) {
                                                    left = viewI2.getRight() + i14;
                                                    if (left >= width) {
                                                        width = left;
                                                    }
                                                } else {
                                                    left = (viewI2.getLeft() - i13) - view2.getWidth();
                                                    if (left <= width) {
                                                        width = left;
                                                    }
                                                }
                                            }
                                        }
                                        view2.setTranslationX(width);
                                        if (this.f33085M == 1) {
                                            height = this.f37540i0;
                                            if (this.f33089V) {
                                                height += this.f33250L - view2.getHeight();
                                            }
                                            if (viewI2 != null) {
                                                layoutParams = viewI2.getLayoutParams();
                                                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                                } else {
                                                    marginLayoutParams = null;
                                                }
                                                if (marginLayoutParams != null) {
                                                    i11 = marginLayoutParams.bottomMargin;
                                                } else {
                                                    i11 = 0;
                                                }
                                                ViewGroup.LayoutParams layoutParams7 = viewI2.getLayoutParams();
                                                if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                                                }
                                                if (marginLayoutParams4 != null) {
                                                }
                                                if (this.f33089V) {
                                                    top = viewI2.getBottom() + i11;
                                                    if (top >= height) {
                                                        height = top;
                                                    }
                                                } else {
                                                    top = (viewI2.getTop() - i12) - view2.getHeight();
                                                    if (top <= height) {
                                                        height = top;
                                                    }
                                                }
                                            }
                                        } else {
                                            height = this.f37540i0;
                                        }
                                        view2.setTranslationY(height);
                                        return;
                                    }
                                    return;
                                }
                            }
                        } else if (viewI.getTranslationY() + viewI.getTop() < this.f37540i0) {
                            if (iIntValue2 != iIntValue + 1) {
                                view = this.f37543l0;
                                if (view != null) {
                                    K1(uVar);
                                }
                                if (this.f37543l0 == null) {
                                    viewE = uVar.e(iIntValue);
                                    kotlin.jvm.internal.l.f(viewE, "recycler.getViewForPosition(position)");
                                    abstractC3229f = this.f37539h0;
                                    if (abstractC3229f != null) {
                                        abstractC3229f.F(viewE);
                                    }
                                    m(viewE);
                                    I1(viewE);
                                    parent = viewE.getParent();
                                    recyclerView2 = this.f33252b;
                                    if (parent == recyclerView2) {
                                    }
                                    throw new IllegalArgumentException(C1151a.c(this.f33252b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                if (z10) {
                                    View view9 = this.f37543l0;
                                    kotlin.jvm.internal.l.d(view9);
                                    uVar.getClass();
                                    dO = RecyclerView.O(view9);
                                    recyclerView = RecyclerView.this;
                                    if (dO != null) {
                                        throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iF = recyclerView.f33177e.f(iIntValue, 0);
                                    if (iF >= 0) {
                                    }
                                    StringBuilder sbD5 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                    sbD5.append(recyclerView.f33143K0.b());
                                    sbD5.append(recyclerView.C());
                                    throw new IndexOutOfBoundsException(sbD5.toString());
                                }
                                view3 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view3);
                                if (RecyclerView.n.V(view3) != iIntValue) {
                                    View view10 = this.f37543l0;
                                    kotlin.jvm.internal.l.d(view10);
                                    uVar.getClass();
                                    dO = RecyclerView.O(view10);
                                    recyclerView = RecyclerView.this;
                                    if (dO != null) {
                                        throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iF = recyclerView.f33177e.f(iIntValue, 0);
                                    if (iF >= 0) {
                                    }
                                    StringBuilder sbD6 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                    sbD6.append(recyclerView.f33143K0.b());
                                    sbD6.append(recyclerView.C());
                                    throw new IndexOutOfBoundsException(sbD6.toString());
                                }
                                view2 = this.f37543l0;
                                if (view2 != null) {
                                    if (iIntValue2 != -1) {
                                        viewI2 = null;
                                    } else {
                                        viewI2 = null;
                                    }
                                    if (this.f33085M == 0) {
                                        if (this.f33089V) {
                                        }
                                        if (viewI2 != null) {
                                            layoutParams2 = viewI2.getLayoutParams();
                                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                            } else {
                                                marginLayoutParams2 = null;
                                            }
                                            if (marginLayoutParams2 != null) {
                                                i13 = marginLayoutParams2.leftMargin;
                                            } else {
                                                i13 = 0;
                                            }
                                            layoutParams3 = viewI2.getLayoutParams();
                                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                            } else {
                                                marginLayoutParams3 = null;
                                            }
                                            if (marginLayoutParams3 != null) {
                                                i14 = marginLayoutParams3.rightMargin;
                                            } else {
                                                i14 = 0;
                                            }
                                            if (this.f33089V) {
                                                left = viewI2.getRight() + i14;
                                                if (left >= width) {
                                                    width = left;
                                                }
                                            } else {
                                                left = (viewI2.getLeft() - i13) - view2.getWidth();
                                                if (left <= width) {
                                                    width = left;
                                                }
                                            }
                                        }
                                    }
                                    view2.setTranslationX(width);
                                    if (this.f33085M == 1) {
                                        height = this.f37540i0;
                                        if (this.f33089V) {
                                            height += this.f33250L - view2.getHeight();
                                        }
                                        if (viewI2 != null) {
                                            layoutParams = viewI2.getLayoutParams();
                                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                            } else {
                                                marginLayoutParams = null;
                                            }
                                            if (marginLayoutParams != null) {
                                                i11 = marginLayoutParams.bottomMargin;
                                            } else {
                                                i11 = 0;
                                            }
                                            ViewGroup.LayoutParams layoutParams8 = viewI2.getLayoutParams();
                                            if (layoutParams8 instanceof ViewGroup.MarginLayoutParams) {
                                            }
                                            if (marginLayoutParams4 != null) {
                                            }
                                            if (this.f33089V) {
                                                top = viewI2.getBottom() + i11;
                                                if (top >= height) {
                                                    height = top;
                                                }
                                            } else {
                                                top = (viewI2.getTop() - i12) - view2.getHeight();
                                                if (top <= height) {
                                                    height = top;
                                                }
                                            }
                                        }
                                    } else {
                                        height = this.f37540i0;
                                    }
                                    view2.setTranslationY(height);
                                    return;
                                }
                                return;
                            }
                        }
                    } else if (this.f33089V) {
                        if (viewI.getRight() - viewI.getTranslationX() > this.f33249H + 0.0f) {
                            if (iIntValue2 != iIntValue + 1) {
                                view = this.f37543l0;
                                if (view != null) {
                                    K1(uVar);
                                }
                                if (this.f37543l0 == null) {
                                    viewE = uVar.e(iIntValue);
                                    kotlin.jvm.internal.l.f(viewE, "recycler.getViewForPosition(position)");
                                    abstractC3229f = this.f37539h0;
                                    if (abstractC3229f != null) {
                                        abstractC3229f.F(viewE);
                                    }
                                    m(viewE);
                                    I1(viewE);
                                    parent = viewE.getParent();
                                    recyclerView2 = this.f33252b;
                                    if (parent == recyclerView2) {
                                    }
                                    throw new IllegalArgumentException(C1151a.c(this.f33252b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                if (z10) {
                                    View view11 = this.f37543l0;
                                    kotlin.jvm.internal.l.d(view11);
                                    uVar.getClass();
                                    dO = RecyclerView.O(view11);
                                    recyclerView = RecyclerView.this;
                                    if (dO != null) {
                                        throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iF = recyclerView.f33177e.f(iIntValue, 0);
                                    if (iF >= 0) {
                                    }
                                    StringBuilder sbD7 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                    sbD7.append(recyclerView.f33143K0.b());
                                    sbD7.append(recyclerView.C());
                                    throw new IndexOutOfBoundsException(sbD7.toString());
                                }
                                view3 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view3);
                                if (RecyclerView.n.V(view3) != iIntValue) {
                                    View view12 = this.f37543l0;
                                    kotlin.jvm.internal.l.d(view12);
                                    uVar.getClass();
                                    dO = RecyclerView.O(view12);
                                    recyclerView = RecyclerView.this;
                                    if (dO != null) {
                                        throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iF = recyclerView.f33177e.f(iIntValue, 0);
                                    if (iF >= 0) {
                                    }
                                    StringBuilder sbD8 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                    sbD8.append(recyclerView.f33143K0.b());
                                    sbD8.append(recyclerView.C());
                                    throw new IndexOutOfBoundsException(sbD8.toString());
                                }
                                view2 = this.f37543l0;
                                if (view2 != null) {
                                    if (iIntValue2 != -1) {
                                        viewI2 = null;
                                    } else {
                                        viewI2 = null;
                                    }
                                    if (this.f33085M == 0) {
                                        if (this.f33089V) {
                                        }
                                        if (viewI2 != null) {
                                            layoutParams2 = viewI2.getLayoutParams();
                                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                            } else {
                                                marginLayoutParams2 = null;
                                            }
                                            if (marginLayoutParams2 != null) {
                                                i13 = marginLayoutParams2.leftMargin;
                                            } else {
                                                i13 = 0;
                                            }
                                            layoutParams3 = viewI2.getLayoutParams();
                                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                            } else {
                                                marginLayoutParams3 = null;
                                            }
                                            if (marginLayoutParams3 != null) {
                                                i14 = marginLayoutParams3.rightMargin;
                                            } else {
                                                i14 = 0;
                                            }
                                            if (this.f33089V) {
                                                left = viewI2.getRight() + i14;
                                                if (left >= width) {
                                                    width = left;
                                                }
                                            } else {
                                                left = (viewI2.getLeft() - i13) - view2.getWidth();
                                                if (left <= width) {
                                                    width = left;
                                                }
                                            }
                                        }
                                    }
                                    view2.setTranslationX(width);
                                    if (this.f33085M == 1) {
                                        height = this.f37540i0;
                                        if (this.f33089V) {
                                            height += this.f33250L - view2.getHeight();
                                        }
                                        if (viewI2 != null) {
                                            layoutParams = viewI2.getLayoutParams();
                                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                            } else {
                                                marginLayoutParams = null;
                                            }
                                            if (marginLayoutParams != null) {
                                                i11 = marginLayoutParams.bottomMargin;
                                            } else {
                                                i11 = 0;
                                            }
                                            ViewGroup.LayoutParams layoutParams9 = viewI2.getLayoutParams();
                                            if (layoutParams9 instanceof ViewGroup.MarginLayoutParams) {
                                            }
                                            if (marginLayoutParams4 != null) {
                                            }
                                            if (this.f33089V) {
                                                top = viewI2.getBottom() + i11;
                                                if (top >= height) {
                                                    height = top;
                                                }
                                            } else {
                                                top = (viewI2.getTop() - i12) - view2.getHeight();
                                                if (top <= height) {
                                                    height = top;
                                                }
                                            }
                                        }
                                    } else {
                                        height = this.f37540i0;
                                    }
                                    view2.setTranslationY(height);
                                    return;
                                }
                                return;
                            }
                        }
                    } else if (viewI.getTranslationX() + viewI.getLeft() < 0.0f) {
                        if (iIntValue2 != iIntValue + 1) {
                            view = this.f37543l0;
                            if (view != null) {
                                K1(uVar);
                            }
                            if (this.f37543l0 == null) {
                                viewE = uVar.e(iIntValue);
                                kotlin.jvm.internal.l.f(viewE, "recycler.getViewForPosition(position)");
                                abstractC3229f = this.f37539h0;
                                if (abstractC3229f != null) {
                                    abstractC3229f.F(viewE);
                                }
                                m(viewE);
                                I1(viewE);
                                parent = viewE.getParent();
                                recyclerView2 = this.f33252b;
                                if (parent == recyclerView2) {
                                }
                                throw new IllegalArgumentException(C1151a.c(this.f33252b, new StringBuilder("View should be fully attached to be ignored")));
                            }
                            if (z10) {
                                View view13 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view13);
                                uVar.getClass();
                                dO = RecyclerView.O(view13);
                                recyclerView = RecyclerView.this;
                                if (dO != null) {
                                    throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iF = recyclerView.f33177e.f(iIntValue, 0);
                                if (iF >= 0) {
                                }
                                StringBuilder sbD9 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                sbD9.append(recyclerView.f33143K0.b());
                                sbD9.append(recyclerView.C());
                                throw new IndexOutOfBoundsException(sbD9.toString());
                            }
                            view3 = this.f37543l0;
                            kotlin.jvm.internal.l.d(view3);
                            if (RecyclerView.n.V(view3) != iIntValue) {
                                View view14 = this.f37543l0;
                                kotlin.jvm.internal.l.d(view14);
                                uVar.getClass();
                                dO = RecyclerView.O(view14);
                                recyclerView = RecyclerView.this;
                                if (dO != null) {
                                    throw new IllegalArgumentException(C1151a.c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iF = recyclerView.f33177e.f(iIntValue, 0);
                                if (iF >= 0) {
                                }
                                StringBuilder sbD10 = A.e.d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iF, ").state:");
                                sbD10.append(recyclerView.f33143K0.b());
                                sbD10.append(recyclerView.C());
                                throw new IndexOutOfBoundsException(sbD10.toString());
                            }
                            view2 = this.f37543l0;
                            if (view2 != null) {
                                if (iIntValue2 != -1) {
                                    viewI2 = null;
                                } else {
                                    viewI2 = null;
                                }
                                if (this.f33085M == 0) {
                                    if (this.f33089V) {
                                    }
                                    if (viewI2 != null) {
                                        layoutParams2 = viewI2.getLayoutParams();
                                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                        } else {
                                            marginLayoutParams2 = null;
                                        }
                                        if (marginLayoutParams2 != null) {
                                            i13 = marginLayoutParams2.leftMargin;
                                        } else {
                                            i13 = 0;
                                        }
                                        layoutParams3 = viewI2.getLayoutParams();
                                        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                        } else {
                                            marginLayoutParams3 = null;
                                        }
                                        if (marginLayoutParams3 != null) {
                                            i14 = marginLayoutParams3.rightMargin;
                                        } else {
                                            i14 = 0;
                                        }
                                        if (this.f33089V) {
                                            left = viewI2.getRight() + i14;
                                            if (left >= width) {
                                                width = left;
                                            }
                                        } else {
                                            left = (viewI2.getLeft() - i13) - view2.getWidth();
                                            if (left <= width) {
                                                width = left;
                                            }
                                        }
                                    }
                                }
                                view2.setTranslationX(width);
                                if (this.f33085M == 1) {
                                    height = this.f37540i0;
                                    if (this.f33089V) {
                                        height += this.f33250L - view2.getHeight();
                                    }
                                    if (viewI2 != null) {
                                        layoutParams = viewI2.getLayoutParams();
                                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        } else {
                                            marginLayoutParams = null;
                                        }
                                        if (marginLayoutParams != null) {
                                            i11 = marginLayoutParams.bottomMargin;
                                        } else {
                                            i11 = 0;
                                        }
                                        ViewGroup.LayoutParams layoutParams10 = viewI2.getLayoutParams();
                                        if (layoutParams10 instanceof ViewGroup.MarginLayoutParams) {
                                        }
                                        if (marginLayoutParams4 != null) {
                                        }
                                        if (this.f33089V) {
                                            top = viewI2.getBottom() + i11;
                                            if (top >= height) {
                                                height = top;
                                            }
                                        } else {
                                            top = (viewI2.getTop() - i12) - view2.getHeight();
                                            if (top <= height) {
                                                height = top;
                                            }
                                        }
                                    }
                                } else {
                                    height = this.f37540i0;
                                }
                                view2.setTranslationY(height);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (this.f37543l0 != null) {
            K1(uVar);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.y.b
    public final PointF a(int i10) {
        return (PointF) J1(new f(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void f0(RecyclerView.f fVar) {
        L1(fVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(RecyclerView recyclerView) {
        L1(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final View i0(View view, int i10, RecyclerView.u recycler, RecyclerView.z state) {
        kotlin.jvm.internal.l.g(recycler, "recycler");
        kotlin.jvm.internal.l.g(state, "state");
        return (View) J1(new j(view, i10, recycler, state));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void t0(RecyclerView.u recycler, RecyclerView.z state) {
        kotlin.jvm.internal.l.g(recycler, "recycler");
        kotlin.jvm.internal.l.g(state, "state");
        J1(new k(recycler, state));
        if (state.f33309g) {
            return;
        }
        M1(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void u1(int i10, int i11) {
        this.f37545n0 = -1;
        this.f37546o0 = Integer.MIN_VALUE;
        int iH1 = H1(i10);
        if (iH1 == -1 || G1(i10) != -1) {
            super.u1(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (G1(i12) != -1) {
            super.u1(i12, i11);
            return;
        }
        if (this.f37543l0 == null || iH1 != G1(this.f37544m0)) {
            this.f37545n0 = i10;
            this.f37546o0 = i11;
            super.u1(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            View view = this.f37543l0;
            kotlin.jvm.internal.l.d(view);
            super.u1(i10, view.getHeight() + i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void v0(Parcelable state) {
        kotlin.jvm.internal.l.g(state, "state");
        b bVar = (b) state;
        this.f37545n0 = bVar.f37549b;
        this.f37546o0 = bVar.f37550c;
        super.v0(bVar.f37548a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable w0() {
        return new b(super.w0(), this.f37545n0, this.f37546o0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int x(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new c(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new d(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.z state) {
        kotlin.jvm.internal.l.g(state, "state");
        return ((Number) J1(new e(state))).intValue();
    }
}
