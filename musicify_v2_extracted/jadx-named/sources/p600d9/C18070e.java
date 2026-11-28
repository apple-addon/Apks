package p600d9;

import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: renamed from: d9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18070e extends C9447p.d {

    /* JADX INFO: renamed from: d */
    public final InterfaceC18072g f58183d;

    public C18070e(InterfaceC18072g interfaceC18072g) {
        this.f58183d = interfaceC18072g;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: b */
    public final RecyclerView.AbstractC9399D mo13768b(RecyclerView.AbstractC9399D abstractC9399D, ArrayList arrayList, int i10, int i11) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int width = abstractC9399D.f33718a.getWidth() + i10;
        View view = abstractC9399D.f33718a;
        int height = view.getHeight() + i11;
        view.getLeft();
        int top2 = i11 - view.getTop();
        int size = arrayList.size();
        RecyclerView.AbstractC9399D abstractC9399D2 = null;
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.AbstractC9399D abstractC9399D3 = (RecyclerView.AbstractC9399D) arrayList.get(i13);
            if (abstractC9399D3.f33718a.getRight() - width == 0) {
                View view2 = abstractC9399D3.f33718a;
                if (top2 < 0 && (top = view2.getTop() - i11) > 0 && view2.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = view2.getBottom() - height) < 0 && view2.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs;
                }
            }
        }
        return abstractC9399D2;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: c */
    public final void mo13769c(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D) {
        InterfaceC18073h interfaceC18073h;
        super.mo13769c(recyclerView, abstractC9399D);
        abstractC9399D.m13514c();
        C18069d c18069d = (C18069d) this.f58183d;
        if (c18069d.f58179u == null || (interfaceC18073h = c18069d.f58178t) == null) {
            return;
        }
        interfaceC18073h.mo16464v0();
        for (int iNextSetBit = c18069d.f58179u.nextSetBit(0); iNextSetBit != -1; iNextSetBit = c18069d.f58179u.nextSetBit(iNextSetBit + 1)) {
            if (c18069d.f58180v.m13458T()) {
                if (c18069d.f58181w == null) {
                    c18069d.f58181w = new Handler();
                }
                c18069d.f58181w.post(new RunnableC18067b(c18069d, iNextSetBit));
            } else {
                c18069d.m13534h(iNextSetBit);
            }
        }
        c18069d.f58179u.clear();
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: g */
    public final int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D) {
        int i10;
        InterfaceC18073h interfaceC18073h = ((C18069d) this.f58183d).f58178t;
        if (interfaceC18073h != null) {
            interfaceC18073h.mo16464v0();
            i10 = 3;
        } else {
            i10 = 0;
        }
        return C9447p.d.m13766n(i10, 0);
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: k */
    public final int mo13772k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
        return ((int) Math.signum(i11)) * 10;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: q */
    public final boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2) {
        int iM13514c = abstractC9399D.m13514c();
        int iM13514c2 = abstractC9399D2.m13514c();
        C18069d c18069d = (C18069d) this.f58183d;
        if (iM13514c2 > 0) {
            if (iM13514c2 <= c18069d.f58177s.getItemCount() - 1) {
                if (c18069d.f58177s.moveItemToIdx(iM13514c, iM13514c2)) {
                    c18069d.f33741a.m13543c(iM13514c, iM13514c2);
                    if (c18069d.f58179u == null) {
                        c18069d.f58179u = new BitSet();
                    }
                    c18069d.f58179u.set(iM13514c2);
                    AccessibilityManager accessibilityManager = (AccessibilityManager) c18069d.f58180v.getContext().getSystemService("accessibility");
                    if (accessibilityManager.isEnabled()) {
                        accessibilityManager.interrupt();
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        String title = c18069d.f58177s.getItemAtIndex(iM13514c).getTitle();
                        String string = iM13514c < iM13514c2 ? c18069d.f58180v.getContext().getString(R.string.after) : c18069d.f58180v.getContext().getString(R.string.before);
                        accessibilityEventObtain.getText().add(string + " " + title);
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                        return true;
                    }
                }
            }
            return true;
        }
        c18069d.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        new Rect();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, 0.0f, 0.0f, 0);
        RecyclerView recyclerView2 = c18069d.f58180v;
        if (recyclerView2 != null) {
            recyclerView2.dispatchTouchEvent(motionEventObtain);
            c18069d.f58180v.post(new RunnableC18066a(iM13514c2, 0, c18069d));
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.C9447p.d
    /* JADX INFO: renamed from: t */
    public final void mo3726t(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        ((C18069d) this.f58183d).f58177s.removeItem(abstractC9399D.m13514c());
    }
}
