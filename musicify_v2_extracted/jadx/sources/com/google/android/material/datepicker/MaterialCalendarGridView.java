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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f54634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54635b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f54634a = E.e(null);
        if (r.f1(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.apple.android.music.R.id.cancel_button);
            setNextFocusRightId(com.apple.android.music.R.id.confirm_button);
        }
        this.f54635b = r.f1(getContext(), com.apple.android.music.R.attr.nestedScrollable);
        p468x2.E.k(this, new q());
    }

    public final w a() {
        return (w) super.getAdapter();
    }

    public final View b(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (w) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((w) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iB;
        int width;
        int iB2;
        int width2;
        int i10;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        w wVar = (w) super.getAdapter();
        InterfaceC4846d<?> interfaceC4846d = wVar.f54742b;
        C4845c c4845c = wVar.f54744d;
        int iMax = Math.max(wVar.b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(wVar.d(), materialCalendarGridView.getLastVisiblePosition());
        Long item = wVar.getItem(iMax);
        Long item2 = wVar.getItem(iMin);
        Iterator<p448w2.b<Long, Long>> it = interfaceC4846d.P().iterator();
        while (it.hasNext()) {
            p448w2.b<Long, Long> next = it.next();
            Long l = next.f80194a;
            if (l != null) {
                Long l10 = next.f80195b;
                if (l10 != null) {
                    Long l11 = l;
                    long jLongValue = l11.longValue();
                    Long l12 = l10;
                    long jLongValue2 = l12.longValue();
                    if (item == null || item2 == null || l11.longValue() > item2.longValue() || l12.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        wVar = wVar;
                        it = it;
                    } else {
                        boolean zD = p365rf.A.d(materialCalendarGridView);
                        long jLongValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.f54634a;
                        v vVar = wVar.f54741a;
                        if (jLongValue < jLongValue3) {
                            if (iMax % vVar.f54735d == 0) {
                                right = 0;
                            } else {
                                right = !zD ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                            }
                            width = right;
                            iB = iMax;
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iB = wVar.b() + (calendar.get(5) - 1);
                            View viewB = materialCalendarGridView.b(iB);
                            width = (viewB.getWidth() / 2) + viewB.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            if ((iMin + 1) % vVar.f54735d == 0) {
                                width2 = materialCalendarGridView.getWidth();
                            } else {
                                width2 = !zD ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                            }
                            iB2 = iMin;
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iB2 = wVar.b() + (calendar.get(5) - 1);
                            View viewB2 = materialCalendarGridView.b(iB2);
                            width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                        }
                        int itemId = (int) wVar.getItemId(iB);
                        int itemId2 = (int) wVar.getItemId(iB2);
                        while (itemId <= itemId2) {
                            int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                            w wVar2 = wVar;
                            int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                            View viewB3 = materialCalendarGridView.b(numColumns);
                            int top = viewB3.getTop() + c4845c.f54652a.f54646a.top;
                            Iterator<p448w2.b<Long, Long>> it2 = it;
                            int bottom = viewB3.getBottom() - c4845c.f54652a.f54646a.bottom;
                            if (zD) {
                                int i11 = iB2 > numColumns2 ? 0 : width2;
                                int width4 = numColumns > iB ? getWidth() : width;
                                i10 = i11;
                                width3 = width4;
                            } else {
                                i10 = numColumns > iB ? 0 : width;
                                width3 = iB2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i10, top, width3, bottom, c4845c.f54659h);
                            itemId++;
                            materialCalendarGridView = this;
                            wVar = wVar2;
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
            setSelection(((w) super.getAdapter()).d());
        } else if (i10 == 130) {
            setSelection(((w) super.getAdapter()).b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((w) super.getAdapter()).b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(((w) super.getAdapter()).b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f54635b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i10) {
        if (i10 < ((w) super.getAdapter()).b()) {
            super.setSelection(((w) super.getAdapter()).b());
        } else {
            super.setSelection(i10);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (w) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof w)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), w.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
