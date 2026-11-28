package com.apple.android.music.player.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.player.e1;
import kotlin.Unit;
import p338q8.AbstractC6046oa;
import p338q8.D6;
import p338q8.F6;
import p338q8.H6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46434a = R.id.queue_header_id_tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46435b = R.id.queue_next_sticky_header_tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46437d;

    public C(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f46437d = newPlayerQueueViewFragment;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) throws Exception {
        View viewI;
        int iM;
        View viewI2;
        int i12;
        View viewE;
        int height;
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46437d;
        int i13 = 0;
        if (newPlayerQueueViewFragment.f46505x0) {
            newPlayerQueueViewFragment.f46505x0 = false;
            return;
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewI = layoutManager.I(0)) == null || (iM = RecyclerView.M(viewI)) == -1) {
            return;
        }
        p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
        if (aVar == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        int i14 = iM - 1;
        while (true) {
            if (i14 < 0 ? true : aVar.w(i14) instanceof p121fa.c) {
                break;
            }
            i14--;
            if (i14 < 0) {
                i14 = 0;
                break;
            }
        }
        AbstractC6046oa abstractC6046oa = newPlayerQueueViewFragment.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        View childAt = abstractC6046oa.f73142f0.getChildAt(0);
        int i15 = this.f46434a;
        if (childAt != null) {
            p100ea.a aVar2 = newPlayerQueueViewFragment.f46501t0;
            if (aVar2 == null) {
                kotlin.jvm.internal.l.m("adapter");
                throw null;
            }
            if (!aVar2.y(i14).equals(childAt.getTag(i15))) {
                childAt = e(i14, recyclerView, new int[0]);
                AbstractC6046oa abstractC6046oa2 = newPlayerQueueViewFragment.f46499r0;
                if (abstractC6046oa2 == null) {
                    kotlin.jvm.internal.l.m("queueSheetBinding");
                    throw null;
                }
                abstractC6046oa2.f73142f0.removeAllViews();
                AbstractC6046oa abstractC6046oa3 = newPlayerQueueViewFragment.f46499r0;
                if (abstractC6046oa3 == null) {
                    kotlin.jvm.internal.l.m("queueSheetBinding");
                    throw null;
                }
                abstractC6046oa3.f73142f0.addView(childAt);
                newPlayerQueueViewFragment.f46753g0 = kotlin.jvm.internal.l.c(childAt.getTag(i15), 1);
                newPlayerQueueViewFragment.f46755i0 = 0;
            }
        } else {
            childAt = e(i14, recyclerView, new int[0]);
            AbstractC6046oa abstractC6046oa4 = newPlayerQueueViewFragment.f46499r0;
            if (abstractC6046oa4 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa4.f73142f0.removeAllViews();
            AbstractC6046oa abstractC6046oa5 = newPlayerQueueViewFragment.f46499r0;
            if (abstractC6046oa5 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa5.f73142f0.addView(childAt);
            newPlayerQueueViewFragment.f46753g0 = kotlin.jvm.internal.l.c(childAt.getTag(i15), 1);
            newPlayerQueueViewFragment.f46755i0 = 0;
        }
        childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), recyclerView.getPaddingRight() + recyclerView.getPaddingLeft(), childAt.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingBottom() + recyclerView.getPaddingTop(), childAt.getLayoutParams().height));
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        this.f46436c = measuredHeight;
        Unit unit = Unit.f62964a;
        childAt.layout(0, 0, measuredWidth, measuredHeight);
        int childCount = recyclerView.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 < childCount) {
                RecyclerView.n layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 != null && (viewI2 = layoutManager2.I(i16)) != null) {
                    if (i14 == i16) {
                        height = 0;
                    } else {
                        p100ea.a aVar3 = newPlayerQueueViewFragment.f46501t0;
                        if (aVar3 == null) {
                            kotlin.jvm.internal.l.m("adapter");
                            throw null;
                        }
                        int iM2 = RecyclerView.M(viewI2);
                        if (iM2 < 0 ? true : aVar3.w(iM2) instanceof p121fa.c) {
                            height = this.f46436c - viewI2.getHeight();
                        } else {
                            height = 0;
                        }
                    }
                    if ((viewI2.getTop() > 0 ? viewI2.getBottom() + height : viewI2.getBottom()) > 0 && viewI2.getTop() <= 0) {
                        break;
                    } else {
                        i16++;
                    }
                } else {
                    throw new Exception("child is null");
                }
            } else {
                viewI2 = null;
                break;
            }
        }
        if (viewI2 == null) {
            return;
        }
        int iM3 = RecyclerView.M(viewI2);
        AbstractC6046oa abstractC6046oa6 = newPlayerQueueViewFragment.f46499r0;
        if (abstractC6046oa6 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        FrameLayout stickyHeaderContainer = abstractC6046oa6.f73142f0;
        kotlin.jvm.internal.l.f(stickyHeaderContainer, "stickyHeaderContainer");
        int childCount2 = stickyHeaderContainer.getChildCount();
        while (true) {
            i12 = this.f46435b;
            if (i13 >= childCount2) {
                viewE = null;
                break;
            }
            viewE = stickyHeaderContainer.getChildAt(i13);
            if (viewE.getTag(i12) != null) {
                break;
            } else {
                i13++;
            }
        }
        p100ea.a aVar4 = newPlayerQueueViewFragment.f46501t0;
        if (aVar4 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        if (iM3 >= 0 ? aVar4.w(iM3) instanceof p121fa.c : true) {
            if (viewE == null) {
                viewE = e(iM3, recyclerView, i12);
                AbstractC6046oa abstractC6046oa7 = newPlayerQueueViewFragment.f46499r0;
                if (abstractC6046oa7 == null) {
                    kotlin.jvm.internal.l.m("queueSheetBinding");
                    throw null;
                }
                abstractC6046oa7.f73142f0.addView(viewE);
            }
            childAt.setTranslationY(viewI2.getTop());
            viewE.setTranslationY(viewI2.getTop() + childAt.getHeight());
            return;
        }
        if (childAt.getTranslationY() != 0.0f) {
            childAt.setTranslationY(0.0f);
        }
        if (viewE != null) {
            AbstractC6046oa abstractC6046oa8 = newPlayerQueueViewFragment.f46499r0;
            if (abstractC6046oa8 != null) {
                abstractC6046oa8.f73142f0.removeView(viewE);
            } else {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
        }
    }

    public final View e(int i10, RecyclerView recyclerView, int... iArr) throws Throwable {
        Throwable th2;
        ViewDataBinding viewDataBindingD;
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46437d;
        p100ea.a aVar = newPlayerQueueViewFragment.f46501t0;
        if (aVar == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        LayoutInflater layoutInflater = aVar.f57193i;
        if (i10 < 0) {
            viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_history, recyclerView, false, androidx.databinding.g.f30585b);
            kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
            th2 = null;
        } else {
            th2 = null;
            p121fa.a aVarW = aVar.w(i10);
            if (aVarW instanceof p121fa.c) {
                p121fa.c cVar = (p121fa.c) aVarW;
                int i11 = cVar.f58063b;
                com.apple.android.music.player.E0 e10 = aVar.f57194j;
                if (i11 == 2) {
                    viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_section, recyclerView, false, e10);
                    kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
                } else if (i11 == 3) {
                    viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_up_next, recyclerView, false, e10);
                    kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
                } else {
                    if (i11 != 4) {
                        throw new IllegalArgumentException(G8.m.b(cVar.f58063b, " is a header case not supported as sticky header", new StringBuilder()));
                    }
                    viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_autoplay, recyclerView, false, e10);
                    kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
                }
            } else {
                viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.header_queue_history, recyclerView, false, androidx.databinding.g.f30585b);
                kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
            }
        }
        p100ea.a aVar2 = newPlayerQueueViewFragment.f46501t0;
        if (aVar2 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw th2;
        }
        e1 e1Var = aVar2.f57191g;
        if (i10 < 0) {
            ((D6) viewDataBindingD).o0(e1Var);
        } else {
            p121fa.a aVarW2 = aVar2.w(i10);
            if (aVarW2 instanceof p121fa.c) {
                int i12 = ((p121fa.c) aVarW2).f58063b;
                if (i12 == 2) {
                    ((F6) viewDataBindingD).o0(e1Var);
                } else if (i12 != 3) {
                    if (i12 != 4) {
                        throw new IllegalArgumentException(i12 + " is a header case not supported as sticky header");
                    }
                } else {
                    if (!(aVarW2 instanceof p121fa.b)) {
                        throw new IllegalArgumentException(i12 + " is not a ContinuePlayingHeaderItem");
                    }
                    ((H6) viewDataBindingD).o0(((p121fa.b) aVarW2).f58062c);
                }
            } else {
                ((D6) viewDataBindingD).o0(e1Var);
            }
        }
        View view = viewDataBindingD.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        p100ea.a aVar3 = newPlayerQueueViewFragment.f46501t0;
        if (aVar3 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw th2;
        }
        view.setTag(this.f46434a, aVar3.y(i10));
        if (iArr.length == 0) {
            return view;
        }
        view.setTag(iArr[0], Boolean.TRUE);
        return view;
    }
}
