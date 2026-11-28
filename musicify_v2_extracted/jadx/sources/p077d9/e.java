package p077d9;

import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends p.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f56678d;

    public e(g gVar) {
        this.f56678d = gVar;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final RecyclerView.D b(RecyclerView.D d10, ArrayList arrayList, int i10, int i11) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int width = d10.f33215a.getWidth() + i10;
        View view = d10.f33215a;
        int height = view.getHeight() + i11;
        view.getLeft();
        int top2 = i11 - view.getTop();
        int size = arrayList.size();
        RecyclerView.D d11 = null;
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView.D d12 = (RecyclerView.D) arrayList.get(i13);
            if (d12.f33215a.getRight() - width == 0) {
                View view2 = d12.f33215a;
                if (top2 < 0 && (top = view2.getTop() - i11) > 0 && view2.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    d11 = d12;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = view2.getBottom() - height) < 0 && view2.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    d11 = d12;
                    i12 = iAbs;
                }
            }
        }
        return d11;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(RecyclerView recyclerView, RecyclerView.D d10) {
        h hVar;
        super.c(recyclerView, d10);
        d10.c();
        d dVar = (d) this.f56678d;
        if (dVar.f56675u == null || (hVar = dVar.f56674t) == null) {
            return;
        }
        hVar.v0();
        for (int iNextSetBit = dVar.f56675u.nextSetBit(0); iNextSetBit != -1; iNextSetBit = dVar.f56675u.nextSetBit(iNextSetBit + 1)) {
            if (dVar.f56676v.T()) {
                if (dVar.w == null) {
                    dVar.w = new Handler();
                }
                dVar.w.post(new b(dVar, iNextSetBit));
            } else {
                dVar.h(iNextSetBit);
            }
        }
        dVar.f56675u.clear();
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(RecyclerView recyclerView, RecyclerView.D d10) {
        int i10;
        h hVar = ((d) this.f56678d).f56674t;
        if (hVar != null) {
            hVar.v0();
            i10 = 3;
        } else {
            i10 = 0;
        }
        return p.d.n(i10, 0);
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
        return ((int) Math.signum(i11)) * 10;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(RecyclerView recyclerView, RecyclerView.D d10, RecyclerView.D d11) {
        int iC = d10.c();
        int iC2 = d11.c();
        d dVar = (d) this.f56678d;
        if (iC2 > 0) {
            if (iC2 <= dVar.f56673s.getItemCount() - 1) {
                if (dVar.f56673s.moveItemToIdx(iC, iC2)) {
                    dVar.f33237a.c(iC, iC2);
                    if (dVar.f56675u == null) {
                        dVar.f56675u = new BitSet();
                    }
                    dVar.f56675u.set(iC2);
                    AccessibilityManager accessibilityManager = (AccessibilityManager) dVar.f56676v.getContext().getSystemService("accessibility");
                    if (accessibilityManager.isEnabled()) {
                        accessibilityManager.interrupt();
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(C.ROLE_FLAG_HAS_CHAPTER_TRACK);
                        String title = dVar.f56673s.getItemAtIndex(iC).getTitle();
                        String string = iC < iC2 ? dVar.f56676v.getContext().getString(R.string.after) : dVar.f56676v.getContext().getString(R.string.before);
                        accessibilityEventObtain.getText().add(string + " " + title);
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                        return true;
                    }
                }
            }
            return true;
        }
        dVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        new Rect();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, 0.0f, 0.0f, 0);
        RecyclerView recyclerView2 = dVar.f56676v;
        if (recyclerView2 != null) {
            recyclerView2.dispatchTouchEvent(motionEventObtain);
            dVar.f56676v.post(new a(iC2, 0, dVar));
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(RecyclerView.D d10, int i10) {
        ((d) this.f56678d).f56673s.removeItem(d10.c());
    }
}
