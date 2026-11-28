package com.apple.android.music.player.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13655e1;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p620ea.C18261a;
import p639fa.C18431a;
import p639fa.C18432b;
import p639fa.C18433c;
import p829q8.AbstractC21927D6;
import p829q8.AbstractC21961F6;
import p829q8.AbstractC21995H6;
import p829q8.AbstractC22570oa;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13663C extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final int f47705a = R.id.queue_header_id_tag;

    /* JADX INFO: renamed from: b */
    public final int f47706b = R.id.queue_next_sticky_header_tag;

    /* JADX INFO: renamed from: c */
    public int f47707c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ NewPlayerQueueViewFragment f47708d;

    public C13663C(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f47708d = newPlayerQueueViewFragment;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) throws Exception {
        View viewM13578I;
        int iM13434M;
        View viewM13578I2;
        int i12;
        View viewM17320e;
        int height;
        C19981l.m26525g(recyclerView, "recyclerView");
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f47708d;
        int i13 = 0;
        if (newPlayerQueueViewFragment.f47776x0) {
            newPlayerQueueViewFragment.f47776x0 = false;
            return;
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewM13578I = layoutManager.m13578I(0)) == null || (iM13434M = RecyclerView.m13434M(viewM13578I)) == -1) {
            return;
        }
        C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
        if (c18261a == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        int i14 = iM13434M - 1;
        while (true) {
            if (i14 < 0 ? true : c18261a.m13786w(i14) instanceof C18433c) {
                break;
            }
            i14--;
            if (i14 < 0) {
                i14 = 0;
                break;
            }
        }
        AbstractC22570oa abstractC22570oa = newPlayerQueueViewFragment.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        View childAt = abstractC22570oa.f74850f0.getChildAt(0);
        int i15 = this.f47705a;
        if (childAt != null) {
            C18261a c18261a2 = newPlayerQueueViewFragment.f47772t0;
            if (c18261a2 == null) {
                C19981l.m26531m("adapter");
                throw null;
            }
            if (!c18261a2.m24264y(i14).equals(childAt.getTag(i15))) {
                childAt = m17320e(i14, recyclerView, new int[0]);
                AbstractC22570oa abstractC22570oa2 = newPlayerQueueViewFragment.f47770r0;
                if (abstractC22570oa2 == null) {
                    C19981l.m26531m("queueSheetBinding");
                    throw null;
                }
                abstractC22570oa2.f74850f0.removeAllViews();
                AbstractC22570oa abstractC22570oa3 = newPlayerQueueViewFragment.f47770r0;
                if (abstractC22570oa3 == null) {
                    C19981l.m26531m("queueSheetBinding");
                    throw null;
                }
                abstractC22570oa3.f74850f0.addView(childAt);
                newPlayerQueueViewFragment.f48025g0 = C19981l.m26521c(childAt.getTag(i15), 1);
                newPlayerQueueViewFragment.f48027i0 = 0;
            }
        } else {
            childAt = m17320e(i14, recyclerView, new int[0]);
            AbstractC22570oa abstractC22570oa4 = newPlayerQueueViewFragment.f47770r0;
            if (abstractC22570oa4 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa4.f74850f0.removeAllViews();
            AbstractC22570oa abstractC22570oa5 = newPlayerQueueViewFragment.f47770r0;
            if (abstractC22570oa5 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa5.f74850f0.addView(childAt);
            newPlayerQueueViewFragment.f48025g0 = C19981l.m26521c(childAt.getTag(i15), 1);
            newPlayerQueueViewFragment.f48027i0 = 0;
        }
        childAt.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), recyclerView.getPaddingRight() + recyclerView.getPaddingLeft(), childAt.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingBottom() + recyclerView.getPaddingTop(), childAt.getLayoutParams().height));
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        this.f47707c = measuredHeight;
        Unit unit = Unit.f64582a;
        childAt.layout(0, 0, measuredWidth, measuredHeight);
        int childCount = recyclerView.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 < childCount) {
                RecyclerView.AbstractC9413n layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 != null && (viewM13578I2 = layoutManager2.m13578I(i16)) != null) {
                    if (i14 == i16) {
                        height = 0;
                    } else {
                        C18261a c18261a3 = newPlayerQueueViewFragment.f47772t0;
                        if (c18261a3 == null) {
                            C19981l.m26531m("adapter");
                            throw null;
                        }
                        int iM13434M2 = RecyclerView.m13434M(viewM13578I2);
                        if (iM13434M2 < 0 ? true : c18261a3.m13786w(iM13434M2) instanceof C18433c) {
                            height = this.f47707c - viewM13578I2.getHeight();
                        } else {
                            height = 0;
                        }
                    }
                    if ((viewM13578I2.getTop() > 0 ? viewM13578I2.getBottom() + height : viewM13578I2.getBottom()) > 0 && viewM13578I2.getTop() <= 0) {
                        break;
                    } else {
                        i16++;
                    }
                } else {
                    throw new Exception("child is null");
                }
            } else {
                viewM13578I2 = null;
                break;
            }
        }
        if (viewM13578I2 == null) {
            return;
        }
        int iM13434M3 = RecyclerView.m13434M(viewM13578I2);
        AbstractC22570oa abstractC22570oa6 = newPlayerQueueViewFragment.f47770r0;
        if (abstractC22570oa6 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        FrameLayout stickyHeaderContainer = abstractC22570oa6.f74850f0;
        C19981l.m26524f(stickyHeaderContainer, "stickyHeaderContainer");
        int childCount2 = stickyHeaderContainer.getChildCount();
        while (true) {
            i12 = this.f47706b;
            if (i13 >= childCount2) {
                viewM17320e = null;
                break;
            }
            viewM17320e = stickyHeaderContainer.getChildAt(i13);
            if (viewM17320e.getTag(i12) != null) {
                break;
            } else {
                i13++;
            }
        }
        C18261a c18261a4 = newPlayerQueueViewFragment.f47772t0;
        if (c18261a4 == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        if (iM13434M3 >= 0 ? c18261a4.m13786w(iM13434M3) instanceof C18433c : true) {
            if (viewM17320e == null) {
                viewM17320e = m17320e(iM13434M3, recyclerView, i12);
                AbstractC22570oa abstractC22570oa7 = newPlayerQueueViewFragment.f47770r0;
                if (abstractC22570oa7 == null) {
                    C19981l.m26531m("queueSheetBinding");
                    throw null;
                }
                abstractC22570oa7.f74850f0.addView(viewM17320e);
            }
            childAt.setTranslationY(viewM13578I2.getTop());
            viewM17320e.setTranslationY(viewM13578I2.getTop() + childAt.getHeight());
            return;
        }
        if (childAt.getTranslationY() != 0.0f) {
            childAt.setTranslationY(0.0f);
        }
        if (viewM17320e != null) {
            AbstractC22570oa abstractC22570oa8 = newPlayerQueueViewFragment.f47770r0;
            if (abstractC22570oa8 != null) {
                abstractC22570oa8.f74850f0.removeView(viewM17320e);
            } else {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final View m17320e(int i10, RecyclerView recyclerView, int... iArr) throws Throwable {
        Throwable th2;
        ViewDataBinding viewDataBindingM11715d;
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f47708d;
        C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
        if (c18261a == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        LayoutInflater layoutInflater = c18261a.f58708i;
        if (i10 < 0) {
            viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_history, recyclerView, false, C8878g.f31039b);
            C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
            th2 = null;
        } else {
            th2 = null;
            C18431a c18431aM13786w = c18261a.m13786w(i10);
            if (c18431aM13786w instanceof C18433c) {
                C18433c c18433c = (C18433c) c18431aM13786w;
                int i11 = c18433c.f59608b;
                C13592E0 c13592e0 = c18261a.f58709j;
                if (i11 == 2) {
                    viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_section, recyclerView, false, c13592e0);
                    C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
                } else if (i11 == 3) {
                    viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_up_next, recyclerView, false, c13592e0);
                    C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
                } else {
                    if (i11 != 4) {
                        throw new IllegalArgumentException(C1592m.m2677b(c18433c.f59608b, " is a header case not supported as sticky header", new StringBuilder()));
                    }
                    viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_autoplay, recyclerView, false, c13592e0);
                    C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
                }
            } else {
                viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.header_queue_history, recyclerView, false, C8878g.f31039b);
                C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
            }
        }
        C18261a c18261a2 = newPlayerQueueViewFragment.f47772t0;
        if (c18261a2 == null) {
            C19981l.m26531m("adapter");
            throw th2;
        }
        C13655e1 c13655e1 = c18261a2.f58706g;
        if (i10 < 0) {
            ((AbstractC21927D6) viewDataBindingM11715d).mo28586o0(c13655e1);
        } else {
            C18431a c18431aM13786w2 = c18261a2.m13786w(i10);
            if (c18431aM13786w2 instanceof C18433c) {
                int i12 = ((C18433c) c18431aM13786w2).f59608b;
                if (i12 == 2) {
                    ((AbstractC21961F6) viewDataBindingM11715d).mo28600o0(c13655e1);
                } else if (i12 != 3) {
                    if (i12 != 4) {
                        throw new IllegalArgumentException(i12 + " is a header case not supported as sticky header");
                    }
                } else {
                    if (!(c18431aM13786w2 instanceof C18432b)) {
                        throw new IllegalArgumentException(i12 + " is not a ContinuePlayingHeaderItem");
                    }
                    ((AbstractC21995H6) viewDataBindingM11715d).mo28645o0(((C18432b) c18431aM13786w2).f59607c);
                }
            } else {
                ((AbstractC21927D6) viewDataBindingM11715d).mo28586o0(c13655e1);
            }
        }
        View view = viewDataBindingM11715d.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        C18261a c18261a3 = newPlayerQueueViewFragment.f47772t0;
        if (c18261a3 == null) {
            C19981l.m26531m("adapter");
            throw th2;
        }
        view.setTag(this.f47705a, c18261a3.m24264y(i10));
        if (iArr.length == 0) {
            return view;
        }
        view.setTag(iArr[0], Boolean.TRUE);
        return view;
    }
}
