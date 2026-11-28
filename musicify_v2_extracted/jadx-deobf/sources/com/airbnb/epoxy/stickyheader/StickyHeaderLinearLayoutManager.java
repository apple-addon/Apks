package com.airbnb.epoxy.stickyheader;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10420f;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p150H.C1787a;
import p170I.C2084W;
import p195J3.C2533x;
import p803oi.InterfaceC21222a;
import p827q6.ViewTreeObserverOnGlobalLayoutListenerC21856a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", CarrierLinkQueryParameters.ADAM_ID, "b", "epoxy-adapter_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class StickyHeaderLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h0 */
    public AbstractC10420f f38128h0;

    /* JADX INFO: renamed from: i0 */
    public float f38129i0;

    /* JADX INFO: renamed from: j0 */
    public final ArrayList f38130j0;

    /* JADX INFO: renamed from: k0 */
    public final C10453a f38131k0;

    /* JADX INFO: renamed from: l0 */
    public View f38132l0;

    /* JADX INFO: renamed from: m0 */
    public int f38133m0;

    /* JADX INFO: renamed from: n0 */
    public int f38134n0;

    /* JADX INFO: renamed from: o0 */
    public int f38135o0;

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C10453a extends RecyclerView.AbstractC9407h {
        public C10453a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: a */
        public final void mo206a() {
            ArrayList arrayList;
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            stickyHeaderLinearLayoutManager.f38130j0.clear();
            AbstractC10420f abstractC10420f = stickyHeaderLinearLayoutManager.f38128h0;
            int iMo8627d = abstractC10420f != null ? abstractC10420f.mo8627d() : 0;
            int i10 = 0;
            while (true) {
                arrayList = stickyHeaderLinearLayoutManager.f38130j0;
                if (i10 >= iMo8627d) {
                    break;
                }
                AbstractC10420f abstractC10420f2 = stickyHeaderLinearLayoutManager.f38128h0;
                if (abstractC10420f2 != null ? abstractC10420f2.mo14953z(i10) : false) {
                    arrayList.add(Integer.valueOf(i10));
                }
                i10++;
            }
            if (stickyHeaderLinearLayoutManager.f38132l0 == null || arrayList.contains(Integer.valueOf(stickyHeaderLinearLayoutManager.f38133m0))) {
                return;
            }
            stickyHeaderLinearLayoutManager.m14982K1(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: d */
        public final void mo209d(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f38130j0.size();
            ArrayList arrayList = stickyHeaderLinearLayoutManager.f38130j0;
            if (size > 0) {
                for (int iM14973B1 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, i10); iM14973B1 != -1 && iM14973B1 < size; iM14973B1++) {
                    arrayList.set(iM14973B1, Integer.valueOf(((Number) arrayList.get(iM14973B1)).intValue() + i11));
                }
            }
            int i12 = i11 + i10;
            while (i10 < i12) {
                AbstractC10420f abstractC10420f = stickyHeaderLinearLayoutManager.f38128h0;
                if (abstractC10420f != null ? abstractC10420f.mo14953z(i10) : false) {
                    int iM14973B2 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, i10);
                    if (iM14973B2 != -1) {
                        arrayList.add(iM14973B2, Integer.valueOf(i10));
                    } else {
                        arrayList.add(Integer.valueOf(i10));
                    }
                }
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: e */
        public final void mo210e(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f38130j0.size();
            if (size > 0) {
                ArrayList arrayList = stickyHeaderLinearLayoutManager.f38130j0;
                if (i10 < i11) {
                    for (int iM14973B1 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, i10); iM14973B1 != -1 && iM14973B1 < size; iM14973B1++) {
                        int iIntValue = ((Number) arrayList.get(iM14973B1)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + 1) {
                            arrayList.set(iM14973B1, Integer.valueOf(iIntValue - (i11 - i10)));
                            m14985g(iM14973B1);
                        } else {
                            if (iIntValue < i10 + 1 || iIntValue > i11) {
                                return;
                            }
                            arrayList.set(iM14973B1, Integer.valueOf(iIntValue - 1));
                            m14985g(iM14973B1);
                        }
                    }
                    return;
                }
                for (int iM14973B2 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, i11); iM14973B2 != -1 && iM14973B2 < size; iM14973B2++) {
                    int iIntValue2 = ((Number) arrayList.get(iM14973B2)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + 1) {
                        arrayList.set(iM14973B2, Integer.valueOf((i11 - i10) + iIntValue2));
                        m14985g(iM14973B2);
                    } else {
                        if (i11 > iIntValue2 || iIntValue2 > i10) {
                            return;
                        }
                        arrayList.set(iM14973B2, Integer.valueOf(iIntValue2 + 1));
                        m14985g(iM14973B2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
        /* JADX INFO: renamed from: f */
        public final void mo211f(int i10, int i11) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int size = stickyHeaderLinearLayoutManager.f38130j0.size();
            if (size > 0) {
                int i12 = i10 + i11;
                int i13 = i12 - 1;
                ArrayList arrayList = stickyHeaderLinearLayoutManager.f38130j0;
                if (i10 <= i13) {
                    while (true) {
                        int iM14978G1 = stickyHeaderLinearLayoutManager.m14978G1(i13);
                        if (iM14978G1 != -1) {
                            arrayList.remove(iM14978G1);
                            size--;
                        }
                        if (i13 == i10) {
                            break;
                        } else {
                            i13--;
                        }
                    }
                }
                if (stickyHeaderLinearLayoutManager.f38132l0 != null && !arrayList.contains(Integer.valueOf(stickyHeaderLinearLayoutManager.f38133m0))) {
                    stickyHeaderLinearLayoutManager.m14982K1(null);
                }
                for (int iM14973B1 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, i12); iM14973B1 != -1 && iM14973B1 < size; iM14973B1++) {
                    arrayList.set(iM14973B1, Integer.valueOf(((Number) arrayList.get(iM14973B1)).intValue() - i11));
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m14985g(int i10) {
            StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager = StickyHeaderLinearLayoutManager.this;
            int iIntValue = ((Number) stickyHeaderLinearLayoutManager.f38130j0.remove(i10)).intValue();
            int iM14973B1 = StickyHeaderLinearLayoutManager.m14973B1(stickyHeaderLinearLayoutManager, iIntValue);
            ArrayList arrayList = stickyHeaderLinearLayoutManager.f38130j0;
            if (iM14973B1 != -1) {
                arrayList.add(iM14973B1, Integer.valueOf(iIntValue));
            } else {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10454b implements Parcelable {
        public static final Parcelable.Creator<C10454b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final Parcelable f38137a;

        /* JADX INFO: renamed from: b */
        public final int f38138b;

        /* JADX INFO: renamed from: c */
        public final int f38139c;

        /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Parcelable.Creator<C10454b> {
            @Override // android.os.Parcelable.Creator
            public final C10454b createFromParcel(Parcel parcel) {
                C19981l.m26525g(parcel, "parcel");
                return new C10454b(parcel.readParcelable(C10454b.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public final C10454b[] newArray(int i10) {
                return new C10454b[i10];
            }
        }

        public C10454b(Parcelable superState, int i10, int i11) {
            C19981l.m26525g(superState, "superState");
            this.f38137a = superState;
            this.f38138b = i10;
            this.f38139c = i11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C10454b)) {
                return false;
            }
            C10454b c10454b = (C10454b) obj;
            return C19981l.m26521c(this.f38137a, c10454b.f38137a) && this.f38138b == c10454b.f38138b && this.f38139c == c10454b.f38139c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f38139c) + C2084W.m3470a(this.f38138b, this.f38137a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SavedState(superState=");
            sb2.append(this.f38137a);
            sb2.append(", scrollPosition=");
            sb2.append(this.f38138b);
            sb2.append(", scrollOffset=");
            return C2533x.m4043d(sb2, this.f38139c, ')');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel out, int i10) {
            C19981l.m26525g(out, "out");
            out.writeParcelable(this.f38137a, i10);
            out.writeInt(this.f38138b);
            out.writeInt(this.f38139c);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10455c extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38141b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10455c(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38141b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13388W0(this.f38141b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10456d extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38143b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10456d(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38143b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13389X0(this.f38143b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10457e extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38145b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10457e(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38145b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13390Y0(this.f38145b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10458f extends AbstractC19983n implements InterfaceC21222a<PointF> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f38147b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10458f(int i10) {
            super(0);
            this.f38147b = i10;
        }

        @Override // p803oi.InterfaceC21222a
        public final PointF invoke() {
            return StickyHeaderLinearLayoutManager.super.mo13393a(this.f38147b);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10459g extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38149b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10459g(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38149b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13388W0(this.f38149b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10460h extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38151b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10460h(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38151b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13389X0(this.f38151b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10461i extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9425z f38153b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10461i(RecyclerView.C9425z c9425z) {
            super(0);
            this.f38153b = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.this.m13390Y0(this.f38153b));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10462j extends AbstractC19983n implements InterfaceC21222a<View> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f38155b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f38156c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RecyclerView.C9420u f38157d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerView.C9425z f38158e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10462j(View view, int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            super(0);
            this.f38155b = view;
            this.f38156c = i10;
            this.f38157d = c9420u;
            this.f38158e = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final View invoke() {
            return StickyHeaderLinearLayoutManager.super.mo13345i0(this.f38155b, this.f38156c, this.f38157d, this.f38158e);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10463k extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerView.C9420u f38160b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView.C9425z f38161c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10463k(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            super(0);
            this.f38160b = c9420u;
            this.f38161c = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            StickyHeaderLinearLayoutManager.super.mo13357t0(this.f38160b, this.f38161c);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10464l extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f38163b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView.C9420u f38164c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RecyclerView.C9425z f38165d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10464l(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            super(0);
            this.f38163b = i10;
            this.f38164c = c9420u;
            this.f38165d = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.super.mo13334G0(this.f38163b, this.f38164c, this.f38165d));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10465m extends AbstractC19983n implements InterfaceC21222a<Integer> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f38167b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView.C9420u f38168c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RecyclerView.C9425z f38169d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10465m(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
            super(0);
            this.f38167b = i10;
            this.f38168c = c9420u;
            this.f38169d = c9425z;
        }

        @Override // p803oi.InterfaceC21222a
        public final Integer invoke() {
            return Integer.valueOf(StickyHeaderLinearLayoutManager.super.mo13338I0(this.f38167b, this.f38168c, this.f38169d));
        }
    }

    public StickyHeaderLinearLayoutManager(Context context) {
        super(1);
        this.f38130j0 = new ArrayList();
        this.f38131k0 = new C10453a();
        this.f38133m0 = -1;
        this.f38134n0 = -1;
    }

    /* JADX INFO: renamed from: B1 */
    public static final int m14973B1(StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager, int i10) {
        ArrayList arrayList = stickyHeaderLinearLayoutManager.f38130j0;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: A */
    public final int mo13382A(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10459g(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: B */
    public final int mo13325B(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10460h(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: C */
    public final int mo13327C(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10461i(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G0 */
    public final int mo13334G0(int i10, RecyclerView.C9420u recycler, RecyclerView.C9425z state) {
        C19981l.m26525g(recycler, "recycler");
        C19981l.m26525g(state, "state");
        int iIntValue = ((Number) m14981J1(new C10464l(i10, recycler, state))).intValue();
        if (iIntValue != 0) {
            m14984M1(recycler, false);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: G1 */
    public final int m14978G1(int i10) {
        ArrayList arrayList = this.f38130j0;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: H0 */
    public final void mo13384H0(int i10) {
        mo13417u1(i10, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: H1 */
    public final int m14979H1(int i10) {
        ArrayList arrayList = this.f38130j0;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: I0 */
    public final int mo13338I0(int i10, RecyclerView.C9420u recycler, RecyclerView.C9425z state) {
        C19981l.m26525g(recycler, "recycler");
        C19981l.m26525g(state, "state");
        int iIntValue = ((Number) m14981J1(new C10465m(i10, recycler, state))).intValue();
        if (iIntValue != 0) {
            m14984M1(recycler, false);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: I1 */
    public final void m14980I1(View view) {
        mo13591c0(view);
        if (this.f33586M == 1) {
            view.layout(getPaddingLeft(), 0, this.f33753H - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), this.f33754L - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final <T> T m14981J1(InterfaceC21222a<? extends T> interfaceC21222a) {
        int iM13715j;
        View view = this.f38132l0;
        if (view != null && (iM13715j = this.f33755a.m13715j(view)) >= 0) {
            this.f33755a.m13708c(iM13715j);
        }
        T tInvoke = interfaceC21222a.invoke();
        View view2 = this.f38132l0;
        if (view2 != null) {
            m13599p(view2, -1);
        }
        return tInvoke;
    }

    /* JADX INFO: renamed from: K1 */
    public final void m14982K1(RecyclerView.C9420u c9420u) {
        View view = this.f38132l0;
        if (view == null) {
            return;
        }
        this.f38132l0 = null;
        this.f38133m0 = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        AbstractC10420f abstractC10420f = this.f38128h0;
        if (abstractC10420f != null) {
            abstractC10420f.mo14949G(view);
        }
        RecyclerView.AbstractC9399D abstractC9399DM13435O = RecyclerView.m13435O(view);
        abstractC9399DM13435O.f33727j &= -129;
        abstractC9399DM13435O.m13526o();
        abstractC9399DM13435O.m13512a(4);
        m13575D0(view);
        if (c9420u != null) {
            c9420u.m13621j(view);
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m14983L1(RecyclerView.AbstractC9405f<?> abstractC9405f) {
        AbstractC10420f abstractC10420f = this.f38128h0;
        C10453a c10453a = this.f38131k0;
        if (abstractC10420f != null) {
            abstractC10420f.m13540v(c10453a);
        }
        if (!(abstractC9405f instanceof AbstractC10420f)) {
            this.f38128h0 = null;
            this.f38130j0.clear();
            return;
        }
        AbstractC10420f abstractC10420f2 = (AbstractC10420f) abstractC9405f;
        this.f38128h0 = abstractC10420f2;
        if (abstractC10420f2 != null) {
            abstractC10420f2.m13538t(c10453a);
        }
        c10453a.mo206a();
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
    /* JADX INFO: renamed from: M1 */
    public final void m14984M1(RecyclerView.C9420u c9420u, boolean z10) {
        float width;
        View viewM13578I;
        int iM13514c;
        int i10;
        View view;
        RecyclerView.AbstractC9399D abstractC9399DM13435O;
        RecyclerView recyclerView;
        int iM13697f;
        RecyclerView.C9414o c9414o;
        View view2;
        View viewM13578I2;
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
        View viewM13616e;
        AbstractC10420f abstractC10420f;
        ViewParent parent;
        RecyclerView recyclerView2;
        AbstractC10420f abstractC10420f2;
        ArrayList arrayList = this.f38130j0;
        int size = arrayList.size();
        int iM13579J = m13579J();
        if (size > 0 && iM13579J > 0) {
            int i15 = 0;
            while (true) {
                width = 0.0f;
                if (i15 >= iM13579J) {
                    viewM13578I = null;
                    iM13514c = -1;
                    i10 = -1;
                    break;
                }
                viewM13578I = m13578I(i15);
                C19981l.m26522d(viewM13578I);
                ViewGroup.LayoutParams layoutParams4 = viewM13578I.getLayoutParams();
                C19981l.m26523e(layoutParams4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.C9414o c9414o2 = (RecyclerView.C9414o) layoutParams4;
                if (!c9414o2.f33774a.m13521j() && !c9414o2.f33774a.m13519h()) {
                    if (this.f33586M == 1) {
                        if (this.f33590V) {
                            if (viewM13578I.getTranslationY() + viewM13578I.getTop() <= this.f33754L + this.f38129i0) {
                                iM13514c = c9414o2.f33774a.m13514c();
                                i10 = i15;
                                break;
                            }
                        } else if (viewM13578I.getBottom() - viewM13578I.getTranslationY() >= this.f38129i0) {
                            iM13514c = c9414o2.f33774a.m13514c();
                            i10 = i15;
                            break;
                        }
                    } else if (this.f33590V) {
                        if (viewM13578I.getTranslationX() + viewM13578I.getLeft() <= this.f33753H + 0.0f) {
                            iM13514c = c9414o2.f33774a.m13514c();
                            i10 = i15;
                            break;
                        }
                    } else if (viewM13578I.getRight() - viewM13578I.getTranslationX() >= 0.0f) {
                        iM13514c = c9414o2.f33774a.m13514c();
                        i10 = i15;
                        break;
                    }
                }
                i15++;
            }
            if (viewM13578I != null && iM13514c != -1) {
                int iM14979H1 = m14979H1(iM13514c);
                int iIntValue = iM14979H1 != -1 ? ((Number) arrayList.get(iM14979H1)).intValue() : -1;
                int i16 = iM14979H1 + 1;
                int iIntValue2 = size > i16 ? ((Number) arrayList.get(i16)).intValue() : -1;
                if (iIntValue != -1) {
                    if (iIntValue != iM13514c) {
                        if (iIntValue2 != iIntValue + 1) {
                            view = this.f38132l0;
                            if (view != null && ((abstractC10420f2 = this.f38128h0) == null || RecyclerView.m13435O(view).f33723f != abstractC10420f2.mo10768f(iIntValue))) {
                                m14982K1(c9420u);
                            }
                            if (this.f38132l0 == null) {
                                viewM13616e = c9420u.m13616e(iIntValue);
                                C19981l.m26524f(viewM13616e, "recycler.getViewForPosition(position)");
                                abstractC10420f = this.f38128h0;
                                if (abstractC10420f != null) {
                                    abstractC10420f.mo14948F(viewM13616e);
                                }
                                m13597m(viewM13616e);
                                m14980I1(viewM13616e);
                                parent = viewM13616e.getParent();
                                recyclerView2 = this.f33756b;
                                if (parent == recyclerView2 || recyclerView2.indexOfChild(viewM13616e) == -1) {
                                    throw new IllegalArgumentException(C1787a.m3017c(this.f33756b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                RecyclerView.AbstractC9399D abstractC9399DM13435O2 = RecyclerView.m13435O(viewM13616e);
                                abstractC9399DM13435O2.m13512a(128);
                                this.f33756b.f33683g.m13380d(abstractC9399DM13435O2);
                                this.f38132l0 = viewM13616e;
                                this.f38133m0 = iIntValue;
                            }
                            if (z10) {
                                View view4 = this.f38132l0;
                                C19981l.m26522d(view4);
                                c9420u.getClass();
                                abstractC9399DM13435O = RecyclerView.m13435O(view4);
                                recyclerView = RecyclerView.this;
                                if (abstractC9399DM13435O != null) {
                                    throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                if (iM13697f >= 0) {
                                }
                                StringBuilder sbM31d = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                sbM31d.append(recyclerView.f33645K0.m13638b());
                                sbM31d.append(recyclerView.m13444C());
                                throw new IndexOutOfBoundsException(sbM31d.toString());
                            }
                            view3 = this.f38132l0;
                            C19981l.m26522d(view3);
                            if (RecyclerView.AbstractC9413n.m13566V(view3) != iIntValue) {
                                View view5 = this.f38132l0;
                                C19981l.m26522d(view5);
                                c9420u.getClass();
                                abstractC9399DM13435O = RecyclerView.m13435O(view5);
                                recyclerView = RecyclerView.this;
                                if (abstractC9399DM13435O != null) {
                                    throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                if (iM13697f >= 0 || iM13697f >= recyclerView.f33707y.mo8627d()) {
                                    StringBuilder sbM31d2 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                    sbM31d2.append(recyclerView.f33645K0.m13638b());
                                    sbM31d2.append(recyclerView.m13444C());
                                    throw new IndexOutOfBoundsException(sbM31d2.toString());
                                }
                                int i17 = iIntValue;
                                c9420u.m13624m(abstractC9399DM13435O, iM13697f, i17, Long.MAX_VALUE);
                                View view6 = abstractC9399DM13435O.f33718a;
                                ViewGroup.LayoutParams layoutParams5 = view6.getLayoutParams();
                                if (layoutParams5 == null) {
                                    c9414o = (RecyclerView.C9414o) recyclerView.generateDefaultLayoutParams();
                                    view6.setLayoutParams(c9414o);
                                } else if (recyclerView.checkLayoutParams(layoutParams5)) {
                                    c9414o = (RecyclerView.C9414o) layoutParams5;
                                } else {
                                    c9414o = (RecyclerView.C9414o) recyclerView.generateLayoutParams(layoutParams5);
                                    view6.setLayoutParams(c9414o);
                                }
                                c9414o.f33776c = true;
                                c9414o.f33774a = abstractC9399DM13435O;
                                c9414o.f33777d = view6.getParent() == null;
                                this.f38133m0 = i17;
                                m14980I1(view5);
                                if (this.f38134n0 != -1) {
                                    view5.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC21856a(view5, this));
                                }
                            }
                            view2 = this.f38132l0;
                            if (view2 != null) {
                                if (iIntValue2 != -1 || (viewM13578I2 = m13578I((iIntValue2 - iM13514c) + i10)) == this.f38132l0) {
                                    viewM13578I2 = null;
                                }
                                if (this.f33586M == 0) {
                                    width = this.f33590V ? 0.0f + (this.f33753H - view2.getWidth()) : 0.0f;
                                    if (viewM13578I2 != null) {
                                        layoutParams2 = viewM13578I2.getLayoutParams();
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
                                        layoutParams3 = viewM13578I2.getLayoutParams();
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
                                        if (this.f33590V) {
                                            left = viewM13578I2.getRight() + i14;
                                            if (left >= width) {
                                                width = left;
                                            }
                                        } else {
                                            left = (viewM13578I2.getLeft() - i13) - view2.getWidth();
                                            if (left <= width) {
                                                width = left;
                                            }
                                        }
                                    }
                                }
                                view2.setTranslationX(width);
                                if (this.f33586M == 1) {
                                    height = this.f38129i0;
                                    if (this.f33590V) {
                                        height += this.f33754L - view2.getHeight();
                                    }
                                    if (viewM13578I2 != null) {
                                        layoutParams = viewM13578I2.getLayoutParams();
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
                                        ViewGroup.LayoutParams layoutParams6 = viewM13578I2.getLayoutParams();
                                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                                        i12 = marginLayoutParams4 != null ? marginLayoutParams4.topMargin : 0;
                                        if (this.f33590V) {
                                            top = viewM13578I2.getBottom() + i11;
                                            if (top >= height) {
                                                height = top;
                                            }
                                        } else {
                                            top = (viewM13578I2.getTop() - i12) - view2.getHeight();
                                            if (top <= height) {
                                                height = top;
                                            }
                                        }
                                    }
                                } else {
                                    height = this.f38129i0;
                                }
                                view2.setTranslationY(height);
                                return;
                            }
                            return;
                        }
                    } else if (this.f33586M == 1) {
                        if (this.f33590V) {
                            if (viewM13578I.getBottom() - viewM13578I.getTranslationY() > this.f33754L + this.f38129i0) {
                                if (iIntValue2 != iIntValue + 1) {
                                    view = this.f38132l0;
                                    if (view != null) {
                                        m14982K1(c9420u);
                                    }
                                    if (this.f38132l0 == null) {
                                        viewM13616e = c9420u.m13616e(iIntValue);
                                        C19981l.m26524f(viewM13616e, "recycler.getViewForPosition(position)");
                                        abstractC10420f = this.f38128h0;
                                        if (abstractC10420f != null) {
                                            abstractC10420f.mo14948F(viewM13616e);
                                        }
                                        m13597m(viewM13616e);
                                        m14980I1(viewM13616e);
                                        parent = viewM13616e.getParent();
                                        recyclerView2 = this.f33756b;
                                        if (parent == recyclerView2) {
                                        }
                                        throw new IllegalArgumentException(C1787a.m3017c(this.f33756b, new StringBuilder("View should be fully attached to be ignored")));
                                    }
                                    if (z10) {
                                        View view7 = this.f38132l0;
                                        C19981l.m26522d(view7);
                                        c9420u.getClass();
                                        abstractC9399DM13435O = RecyclerView.m13435O(view7);
                                        recyclerView = RecyclerView.this;
                                        if (abstractC9399DM13435O != null) {
                                            throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                        }
                                        iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                        if (iM13697f >= 0) {
                                        }
                                        StringBuilder sbM31d3 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                        sbM31d3.append(recyclerView.f33645K0.m13638b());
                                        sbM31d3.append(recyclerView.m13444C());
                                        throw new IndexOutOfBoundsException(sbM31d3.toString());
                                    }
                                    view3 = this.f38132l0;
                                    C19981l.m26522d(view3);
                                    if (RecyclerView.AbstractC9413n.m13566V(view3) != iIntValue) {
                                        View view8 = this.f38132l0;
                                        C19981l.m26522d(view8);
                                        c9420u.getClass();
                                        abstractC9399DM13435O = RecyclerView.m13435O(view8);
                                        recyclerView = RecyclerView.this;
                                        if (abstractC9399DM13435O != null) {
                                            throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                        }
                                        iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                        if (iM13697f >= 0) {
                                        }
                                        StringBuilder sbM31d4 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                        sbM31d4.append(recyclerView.f33645K0.m13638b());
                                        sbM31d4.append(recyclerView.m13444C());
                                        throw new IndexOutOfBoundsException(sbM31d4.toString());
                                    }
                                    view2 = this.f38132l0;
                                    if (view2 != null) {
                                        if (iIntValue2 != -1) {
                                            viewM13578I2 = null;
                                        } else {
                                            viewM13578I2 = null;
                                        }
                                        if (this.f33586M == 0) {
                                            if (this.f33590V) {
                                            }
                                            if (viewM13578I2 != null) {
                                                layoutParams2 = viewM13578I2.getLayoutParams();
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
                                                layoutParams3 = viewM13578I2.getLayoutParams();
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
                                                if (this.f33590V) {
                                                    left = viewM13578I2.getRight() + i14;
                                                    if (left >= width) {
                                                        width = left;
                                                    }
                                                } else {
                                                    left = (viewM13578I2.getLeft() - i13) - view2.getWidth();
                                                    if (left <= width) {
                                                        width = left;
                                                    }
                                                }
                                            }
                                        }
                                        view2.setTranslationX(width);
                                        if (this.f33586M == 1) {
                                            height = this.f38129i0;
                                            if (this.f33590V) {
                                                height += this.f33754L - view2.getHeight();
                                            }
                                            if (viewM13578I2 != null) {
                                                layoutParams = viewM13578I2.getLayoutParams();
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
                                                ViewGroup.LayoutParams layoutParams7 = viewM13578I2.getLayoutParams();
                                                if (layoutParams7 instanceof ViewGroup.MarginLayoutParams) {
                                                }
                                                if (marginLayoutParams4 != null) {
                                                }
                                                if (this.f33590V) {
                                                    top = viewM13578I2.getBottom() + i11;
                                                    if (top >= height) {
                                                        height = top;
                                                    }
                                                } else {
                                                    top = (viewM13578I2.getTop() - i12) - view2.getHeight();
                                                    if (top <= height) {
                                                        height = top;
                                                    }
                                                }
                                            }
                                        } else {
                                            height = this.f38129i0;
                                        }
                                        view2.setTranslationY(height);
                                        return;
                                    }
                                    return;
                                }
                            }
                        } else if (viewM13578I.getTranslationY() + viewM13578I.getTop() < this.f38129i0) {
                            if (iIntValue2 != iIntValue + 1) {
                                view = this.f38132l0;
                                if (view != null) {
                                    m14982K1(c9420u);
                                }
                                if (this.f38132l0 == null) {
                                    viewM13616e = c9420u.m13616e(iIntValue);
                                    C19981l.m26524f(viewM13616e, "recycler.getViewForPosition(position)");
                                    abstractC10420f = this.f38128h0;
                                    if (abstractC10420f != null) {
                                        abstractC10420f.mo14948F(viewM13616e);
                                    }
                                    m13597m(viewM13616e);
                                    m14980I1(viewM13616e);
                                    parent = viewM13616e.getParent();
                                    recyclerView2 = this.f33756b;
                                    if (parent == recyclerView2) {
                                    }
                                    throw new IllegalArgumentException(C1787a.m3017c(this.f33756b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                if (z10) {
                                    View view9 = this.f38132l0;
                                    C19981l.m26522d(view9);
                                    c9420u.getClass();
                                    abstractC9399DM13435O = RecyclerView.m13435O(view9);
                                    recyclerView = RecyclerView.this;
                                    if (abstractC9399DM13435O != null) {
                                        throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                    if (iM13697f >= 0) {
                                    }
                                    StringBuilder sbM31d5 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                    sbM31d5.append(recyclerView.f33645K0.m13638b());
                                    sbM31d5.append(recyclerView.m13444C());
                                    throw new IndexOutOfBoundsException(sbM31d5.toString());
                                }
                                view3 = this.f38132l0;
                                C19981l.m26522d(view3);
                                if (RecyclerView.AbstractC9413n.m13566V(view3) != iIntValue) {
                                    View view10 = this.f38132l0;
                                    C19981l.m26522d(view10);
                                    c9420u.getClass();
                                    abstractC9399DM13435O = RecyclerView.m13435O(view10);
                                    recyclerView = RecyclerView.this;
                                    if (abstractC9399DM13435O != null) {
                                        throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                    if (iM13697f >= 0) {
                                    }
                                    StringBuilder sbM31d6 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                    sbM31d6.append(recyclerView.f33645K0.m13638b());
                                    sbM31d6.append(recyclerView.m13444C());
                                    throw new IndexOutOfBoundsException(sbM31d6.toString());
                                }
                                view2 = this.f38132l0;
                                if (view2 != null) {
                                    if (iIntValue2 != -1) {
                                        viewM13578I2 = null;
                                    } else {
                                        viewM13578I2 = null;
                                    }
                                    if (this.f33586M == 0) {
                                        if (this.f33590V) {
                                        }
                                        if (viewM13578I2 != null) {
                                            layoutParams2 = viewM13578I2.getLayoutParams();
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
                                            layoutParams3 = viewM13578I2.getLayoutParams();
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
                                            if (this.f33590V) {
                                                left = viewM13578I2.getRight() + i14;
                                                if (left >= width) {
                                                    width = left;
                                                }
                                            } else {
                                                left = (viewM13578I2.getLeft() - i13) - view2.getWidth();
                                                if (left <= width) {
                                                    width = left;
                                                }
                                            }
                                        }
                                    }
                                    view2.setTranslationX(width);
                                    if (this.f33586M == 1) {
                                        height = this.f38129i0;
                                        if (this.f33590V) {
                                            height += this.f33754L - view2.getHeight();
                                        }
                                        if (viewM13578I2 != null) {
                                            layoutParams = viewM13578I2.getLayoutParams();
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
                                            ViewGroup.LayoutParams layoutParams8 = viewM13578I2.getLayoutParams();
                                            if (layoutParams8 instanceof ViewGroup.MarginLayoutParams) {
                                            }
                                            if (marginLayoutParams4 != null) {
                                            }
                                            if (this.f33590V) {
                                                top = viewM13578I2.getBottom() + i11;
                                                if (top >= height) {
                                                    height = top;
                                                }
                                            } else {
                                                top = (viewM13578I2.getTop() - i12) - view2.getHeight();
                                                if (top <= height) {
                                                    height = top;
                                                }
                                            }
                                        }
                                    } else {
                                        height = this.f38129i0;
                                    }
                                    view2.setTranslationY(height);
                                    return;
                                }
                                return;
                            }
                        }
                    } else if (this.f33590V) {
                        if (viewM13578I.getRight() - viewM13578I.getTranslationX() > this.f33753H + 0.0f) {
                            if (iIntValue2 != iIntValue + 1) {
                                view = this.f38132l0;
                                if (view != null) {
                                    m14982K1(c9420u);
                                }
                                if (this.f38132l0 == null) {
                                    viewM13616e = c9420u.m13616e(iIntValue);
                                    C19981l.m26524f(viewM13616e, "recycler.getViewForPosition(position)");
                                    abstractC10420f = this.f38128h0;
                                    if (abstractC10420f != null) {
                                        abstractC10420f.mo14948F(viewM13616e);
                                    }
                                    m13597m(viewM13616e);
                                    m14980I1(viewM13616e);
                                    parent = viewM13616e.getParent();
                                    recyclerView2 = this.f33756b;
                                    if (parent == recyclerView2) {
                                    }
                                    throw new IllegalArgumentException(C1787a.m3017c(this.f33756b, new StringBuilder("View should be fully attached to be ignored")));
                                }
                                if (z10) {
                                    View view11 = this.f38132l0;
                                    C19981l.m26522d(view11);
                                    c9420u.getClass();
                                    abstractC9399DM13435O = RecyclerView.m13435O(view11);
                                    recyclerView = RecyclerView.this;
                                    if (abstractC9399DM13435O != null) {
                                        throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                    if (iM13697f >= 0) {
                                    }
                                    StringBuilder sbM31d7 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                    sbM31d7.append(recyclerView.f33645K0.m13638b());
                                    sbM31d7.append(recyclerView.m13444C());
                                    throw new IndexOutOfBoundsException(sbM31d7.toString());
                                }
                                view3 = this.f38132l0;
                                C19981l.m26522d(view3);
                                if (RecyclerView.AbstractC9413n.m13566V(view3) != iIntValue) {
                                    View view12 = this.f38132l0;
                                    C19981l.m26522d(view12);
                                    c9420u.getClass();
                                    abstractC9399DM13435O = RecyclerView.m13435O(view12);
                                    recyclerView = RecyclerView.this;
                                    if (abstractC9399DM13435O != null) {
                                        throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                    }
                                    iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                    if (iM13697f >= 0) {
                                    }
                                    StringBuilder sbM31d8 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                    sbM31d8.append(recyclerView.f33645K0.m13638b());
                                    sbM31d8.append(recyclerView.m13444C());
                                    throw new IndexOutOfBoundsException(sbM31d8.toString());
                                }
                                view2 = this.f38132l0;
                                if (view2 != null) {
                                    if (iIntValue2 != -1) {
                                        viewM13578I2 = null;
                                    } else {
                                        viewM13578I2 = null;
                                    }
                                    if (this.f33586M == 0) {
                                        if (this.f33590V) {
                                        }
                                        if (viewM13578I2 != null) {
                                            layoutParams2 = viewM13578I2.getLayoutParams();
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
                                            layoutParams3 = viewM13578I2.getLayoutParams();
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
                                            if (this.f33590V) {
                                                left = viewM13578I2.getRight() + i14;
                                                if (left >= width) {
                                                    width = left;
                                                }
                                            } else {
                                                left = (viewM13578I2.getLeft() - i13) - view2.getWidth();
                                                if (left <= width) {
                                                    width = left;
                                                }
                                            }
                                        }
                                    }
                                    view2.setTranslationX(width);
                                    if (this.f33586M == 1) {
                                        height = this.f38129i0;
                                        if (this.f33590V) {
                                            height += this.f33754L - view2.getHeight();
                                        }
                                        if (viewM13578I2 != null) {
                                            layoutParams = viewM13578I2.getLayoutParams();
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
                                            ViewGroup.LayoutParams layoutParams9 = viewM13578I2.getLayoutParams();
                                            if (layoutParams9 instanceof ViewGroup.MarginLayoutParams) {
                                            }
                                            if (marginLayoutParams4 != null) {
                                            }
                                            if (this.f33590V) {
                                                top = viewM13578I2.getBottom() + i11;
                                                if (top >= height) {
                                                    height = top;
                                                }
                                            } else {
                                                top = (viewM13578I2.getTop() - i12) - view2.getHeight();
                                                if (top <= height) {
                                                    height = top;
                                                }
                                            }
                                        }
                                    } else {
                                        height = this.f38129i0;
                                    }
                                    view2.setTranslationY(height);
                                    return;
                                }
                                return;
                            }
                        }
                    } else if (viewM13578I.getTranslationX() + viewM13578I.getLeft() < 0.0f) {
                        if (iIntValue2 != iIntValue + 1) {
                            view = this.f38132l0;
                            if (view != null) {
                                m14982K1(c9420u);
                            }
                            if (this.f38132l0 == null) {
                                viewM13616e = c9420u.m13616e(iIntValue);
                                C19981l.m26524f(viewM13616e, "recycler.getViewForPosition(position)");
                                abstractC10420f = this.f38128h0;
                                if (abstractC10420f != null) {
                                    abstractC10420f.mo14948F(viewM13616e);
                                }
                                m13597m(viewM13616e);
                                m14980I1(viewM13616e);
                                parent = viewM13616e.getParent();
                                recyclerView2 = this.f33756b;
                                if (parent == recyclerView2) {
                                }
                                throw new IllegalArgumentException(C1787a.m3017c(this.f33756b, new StringBuilder("View should be fully attached to be ignored")));
                            }
                            if (z10) {
                                View view13 = this.f38132l0;
                                C19981l.m26522d(view13);
                                c9420u.getClass();
                                abstractC9399DM13435O = RecyclerView.m13435O(view13);
                                recyclerView = RecyclerView.this;
                                if (abstractC9399DM13435O != null) {
                                    throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                if (iM13697f >= 0) {
                                }
                                StringBuilder sbM31d9 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                sbM31d9.append(recyclerView.f33645K0.m13638b());
                                sbM31d9.append(recyclerView.m13444C());
                                throw new IndexOutOfBoundsException(sbM31d9.toString());
                            }
                            view3 = this.f38132l0;
                            C19981l.m26522d(view3);
                            if (RecyclerView.AbstractC9413n.m13566V(view3) != iIntValue) {
                                View view14 = this.f38132l0;
                                C19981l.m26522d(view14);
                                c9420u.getClass();
                                abstractC9399DM13435O = RecyclerView.m13435O(view14);
                                recyclerView = RecyclerView.this;
                                if (abstractC9399DM13435O != null) {
                                    throw new IllegalArgumentException(C1787a.m3017c(recyclerView, new StringBuilder("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter")));
                                }
                                iM13697f = recyclerView.f33679e.m13697f(iIntValue, 0);
                                if (iM13697f >= 0) {
                                }
                                StringBuilder sbM31d10 = C0004e.m31d("Inconsistency detected. Invalid item position ", iIntValue, "(offset:", iM13697f, ").state:");
                                sbM31d10.append(recyclerView.f33645K0.m13638b());
                                sbM31d10.append(recyclerView.m13444C());
                                throw new IndexOutOfBoundsException(sbM31d10.toString());
                            }
                            view2 = this.f38132l0;
                            if (view2 != null) {
                                if (iIntValue2 != -1) {
                                    viewM13578I2 = null;
                                } else {
                                    viewM13578I2 = null;
                                }
                                if (this.f33586M == 0) {
                                    if (this.f33590V) {
                                    }
                                    if (viewM13578I2 != null) {
                                        layoutParams2 = viewM13578I2.getLayoutParams();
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
                                        layoutParams3 = viewM13578I2.getLayoutParams();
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
                                        if (this.f33590V) {
                                            left = viewM13578I2.getRight() + i14;
                                            if (left >= width) {
                                                width = left;
                                            }
                                        } else {
                                            left = (viewM13578I2.getLeft() - i13) - view2.getWidth();
                                            if (left <= width) {
                                                width = left;
                                            }
                                        }
                                    }
                                }
                                view2.setTranslationX(width);
                                if (this.f33586M == 1) {
                                    height = this.f38129i0;
                                    if (this.f33590V) {
                                        height += this.f33754L - view2.getHeight();
                                    }
                                    if (viewM13578I2 != null) {
                                        layoutParams = viewM13578I2.getLayoutParams();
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
                                        ViewGroup.LayoutParams layoutParams10 = viewM13578I2.getLayoutParams();
                                        if (layoutParams10 instanceof ViewGroup.MarginLayoutParams) {
                                        }
                                        if (marginLayoutParams4 != null) {
                                        }
                                        if (this.f33590V) {
                                            top = viewM13578I2.getBottom() + i11;
                                            if (top >= height) {
                                                height = top;
                                            }
                                        } else {
                                            top = (viewM13578I2.getTop() - i12) - view2.getHeight();
                                            if (top <= height) {
                                                height = top;
                                            }
                                        }
                                    }
                                } else {
                                    height = this.f38129i0;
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
        if (this.f38132l0 != null) {
            m14982K1(c9420u);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9424y.b
    /* JADX INFO: renamed from: a */
    public final PointF mo13393a(int i10) {
        return (PointF) m14981J1(new C10458f(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: f0 */
    public final void mo13594f0(RecyclerView.AbstractC9405f abstractC9405f) {
        m14983L1(abstractC9405f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: g0 */
    public final void mo13595g0(RecyclerView recyclerView) {
        m14983L1(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: i0 */
    public final View mo13345i0(View view, int i10, RecyclerView.C9420u recycler, RecyclerView.C9425z state) {
        C19981l.m26525g(recycler, "recycler");
        C19981l.m26525g(state, "state");
        return (View) m14981J1(new C10462j(view, i10, recycler, state));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u recycler, RecyclerView.C9425z state) {
        C19981l.m26525g(recycler, "recycler");
        C19981l.m26525g(state, "state");
        m14981J1(new C10463k(recycler, state));
        if (state.f33814g) {
            return;
        }
        m14984M1(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: u1 */
    public final void mo13417u1(int i10, int i11) {
        this.f38134n0 = -1;
        this.f38135o0 = Integer.MIN_VALUE;
        int iM14979H1 = m14979H1(i10);
        if (iM14979H1 == -1 || m14978G1(i10) != -1) {
            super.mo13417u1(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (m14978G1(i12) != -1) {
            super.mo13417u1(i12, i11);
            return;
        }
        if (this.f38132l0 == null || iM14979H1 != m14978G1(this.f38133m0)) {
            this.f38134n0 = i10;
            this.f38135o0 = i11;
            super.mo13417u1(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            View view = this.f38132l0;
            C19981l.m26522d(view);
            super.mo13417u1(i10, view.getHeight() + i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: v0 */
    public final void mo13419v0(Parcelable state) {
        C19981l.m26525g(state, "state");
        C10454b c10454b = (C10454b) state;
        this.f38134n0 = c10454b.f38138b;
        this.f38135o0 = c10454b.f38139c;
        super.mo13419v0(c10454b.f38137a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: w0 */
    public final Parcelable mo13422w0() {
        return new C10454b(super.mo13422w0(), this.f38134n0, this.f38135o0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: x */
    public final int mo13423x(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10455c(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: y */
    public final int mo13360y(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10456d(state))).intValue();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: z */
    public final int mo13361z(RecyclerView.C9425z state) {
        C19981l.m26525g(state, "state");
        return ((Number) m14981J1(new C10457e(state))).intValue();
    }
}
