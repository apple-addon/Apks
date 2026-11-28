package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.Calendar;
import java.util.Iterator;
import p855rf.C22957A;
import p922w2.C24287b;
import p943x2.C24861E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a */
    public final Calendar f56089a;

    /* JADX INFO: renamed from: b */
    public final boolean f56090b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f56089a = C17586E.m22362e(null);
        if (C17606r.m22380f1(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.apple.android.music.R.id.cancel_button);
            setNextFocusRightId(com.apple.android.music.R.id.confirm_button);
        }
        this.f56090b = C17606r.m22380f1(getContext(), com.apple.android.music.R.attr.nestedScrollable);
        C24861E.m30926k(this, new C17605q());
    }

    /* JADX INFO: renamed from: a */
    public final C17611w m22363a() {
        return (C17611w) super.getAdapter();
    }

    /* JADX INFO: renamed from: b */
    public final View m22364b(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (C17611w) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((C17611w) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iM22390b;
        int width;
        int iM22390b2;
        int width2;
        int i10;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C17611w c17611w = (C17611w) super.getAdapter();
        InterfaceC17592d<?> interfaceC17592d = c17611w.f56199b;
        C17591c c17591c = c17611w.f56201d;
        int iMax = Math.max(c17611w.m22390b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(c17611w.m22392d(), materialCalendarGridView.getLastVisiblePosition());
        Long item = c17611w.getItem(iMax);
        Long item2 = c17611w.getItem(iMin);
        Iterator<C24287b<Long, Long>> it = interfaceC17592d.m22372P().iterator();
        while (it.hasNext()) {
            C24287b<Long, Long> next = it.next();
            Long l = next.f82021a;
            if (l != null) {
                Long l10 = next.f82022b;
                if (l10 != null) {
                    Long l11 = l;
                    long jLongValue = l11.longValue();
                    Long l12 = l10;
                    long jLongValue2 = l12.longValue();
                    if (item == null || item2 == null || l11.longValue() > item2.longValue() || l12.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        c17611w = c17611w;
                        it = it;
                    } else {
                        boolean zM29278d = C22957A.m29278d(materialCalendarGridView);
                        long jLongValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.f56089a;
                        C17610v c17610v = c17611w.f56198a;
                        if (jLongValue < jLongValue3) {
                            if (iMax % c17610v.f56192d == 0) {
                                right = 0;
                            } else {
                                right = !zM29278d ? materialCalendarGridView.m22364b(iMax - 1).getRight() : materialCalendarGridView.m22364b(iMax - 1).getLeft();
                            }
                            width = right;
                            iM22390b = iMax;
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iM22390b = c17611w.m22390b() + (calendar.get(5) - 1);
                            View viewM22364b = materialCalendarGridView.m22364b(iM22390b);
                            width = (viewM22364b.getWidth() / 2) + viewM22364b.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            if ((iMin + 1) % c17610v.f56192d == 0) {
                                width2 = materialCalendarGridView.getWidth();
                            } else {
                                width2 = !zM29278d ? materialCalendarGridView.m22364b(iMin).getRight() : materialCalendarGridView.m22364b(iMin).getLeft();
                            }
                            iM22390b2 = iMin;
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iM22390b2 = c17611w.m22390b() + (calendar.get(5) - 1);
                            View viewM22364b2 = materialCalendarGridView.m22364b(iM22390b2);
                            width2 = (viewM22364b2.getWidth() / 2) + viewM22364b2.getLeft();
                        }
                        int itemId = (int) c17611w.getItemId(iM22390b);
                        int itemId2 = (int) c17611w.getItemId(iM22390b2);
                        while (itemId <= itemId2) {
                            int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                            C17611w c17611w2 = c17611w;
                            int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                            View viewM22364b3 = materialCalendarGridView.m22364b(numColumns);
                            int top = viewM22364b3.getTop() + c17591c.f56107a.f56101a.top;
                            Iterator<C24287b<Long, Long>> it2 = it;
                            int bottom = viewM22364b3.getBottom() - c17591c.f56107a.f56101a.bottom;
                            if (zM29278d) {
                                int i11 = iM22390b2 > numColumns2 ? 0 : width2;
                                int width4 = numColumns > iM22390b ? getWidth() : width;
                                i10 = i11;
                                width3 = width4;
                            } else {
                                i10 = numColumns > iM22390b ? 0 : width;
                                width3 = iM22390b2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i10, top, width3, bottom, c17591c.f56114h);
                            itemId++;
                            materialCalendarGridView = this;
                            c17611w = c17611w2;
                            it = it2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (!z10) {
            super.onFocusChanged(false, i10, rect);
            return;
        }
        if (i10 == 33) {
            setSelection(((C17611w) super.getAdapter()).m22392d());
        } else if (i10 == 130) {
            setSelection(((C17611w) super.getAdapter()).m22390b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((C17611w) super.getAdapter()).m22390b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(((C17611w) super.getAdapter()).m22390b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f56090b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i10) {
        if (i10 < ((C17611w) super.getAdapter()).m22390b()) {
            super.setSelection(((C17611w) super.getAdapter()).m22390b());
        } else {
            super.setSelection(i10);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (C17611w) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C17611w)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C17611w.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
