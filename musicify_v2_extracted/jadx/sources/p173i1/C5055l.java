package p173i1;

import F.C1112u;
import U0.c;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import p287ni.b;

/* JADX INFO: renamed from: i1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5055l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f59500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f59501b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f59502c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f59503d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1112u<a> f59504e = new C1112u<>((Object) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59505f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59506g = -1;

    /* JADX INFO: renamed from: i1.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59507a;

        public /* synthetic */ a(long j10) {
            this.f59507a = j10;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f59507a == ((a) obj).f59507a;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f59507a);
        }

        public final String toString() {
            return "IndirectPointerEventData(packedValue=" + this.f59507a + ')';
        }
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f59501b;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j10 = this.f59500a;
                this.f59500a = 1 + j10;
                sparseLongArray.put(pointerId, j10);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j11 = this.f59500a;
            this.f59500a = 1 + j11;
            sparseLongArray.put(pointerId2, j11);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f59502c.put(pointerId2, true);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f59505f && source == this.f59506g) {
            return;
        }
        this.f59505f = toolType;
        this.f59506g = source;
        this.f59502c.clear();
        this.f59501b.clear();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0169  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:72:0x019f  */
    public final z c(MotionEvent motionEvent, androidx.compose.ui.platform.a aVar) {
        int actionIndex;
        long jValueAt;
        long jFloatToRawIntBits;
        long jM;
        char c10;
        int i10;
        int historySize;
        int i11;
        char c11;
        long jFloatToRawIntBits2;
        float historicalX;
        C5055l c5055l = this;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = c5055l.f59502c;
        SparseLongArray sparseLongArray = c5055l.f59501b;
        int i12 = 3;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z10 = true;
        boolean z11 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z12 = actionMasked == 8;
        if (z11) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList = c5055l.f59503d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i13 = 0;
        while (i13 < pointerCount) {
            boolean z13 = (z11 || i13 == actionIndex || (z12 && motionEvent.getButtonState() == 0)) ? false : z10;
            int pointerId = motionEvent.getPointerId(i13);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j10 = c5055l.f59500a;
                c5055l.f59500a = j10 + 1;
                sparseLongArray.put(pointerId, j10);
                jValueAt = j10;
            }
            float pressure = motionEvent.getPressure(i13);
            long jA = c.a((((long) Float.floatToRawIntBits(motionEvent.getY(i13))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i13))) << 32), 0.0f, i12);
            if (i13 == 0) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getRawY())) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getRawX())) << 32);
                jM = aVar.M(jFloatToRawIntBits);
            } else {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getRawY(i13))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getRawX(i13))) << 32);
                jM = aVar.M(jFloatToRawIntBits);
            }
            long j11 = jM;
            int toolType = motionEvent.getToolType(i13);
            if (toolType != 0) {
                if (toolType != 1) {
                    c10 = ' ';
                    if (toolType == 2) {
                        i10 = 3;
                    } else if (toolType == i12) {
                        i10 = 2;
                    } else if (toolType == 4) {
                        i10 = 4;
                    }
                } else {
                    c10 = ' ';
                    i10 = 1;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                i11 = 0;
                while (i11 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i13, i11);
                    float historicalY = motionEvent.getHistoricalY(i13, i11);
                    if ((Float.floatToRawIntBits(historicalX) & Log.LOG_LEVEL_OFF) >= 2139095040 && (Float.floatToRawIntBits(historicalY) & Log.LOG_LEVEL_OFF) < 2139095040) {
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(historicalX)) << c10) | (((long) Float.floatToRawIntBits(historicalY)) & 4294967295L);
                        arrayList2.add(new C5048e(motionEvent.getHistoricalEventTime(i11), jFloatToRawIntBits3, jFloatToRawIntBits3));
                    }
                    i11++;
                    actionIndex = actionIndex;
                }
                int i14 = actionIndex;
                if (motionEvent.getActionMasked() == 8) {
                    c11 = '\n';
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c10) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & 4294967295L);
                } else {
                    c11 = '\n';
                    jFloatToRawIntBits2 = 0;
                }
                arrayList.add(new A(jValueAt, motionEvent.getEventTime(), jFloatToRawIntBits, j11, z13, pressure, i10, sparseBooleanArray.get(motionEvent.getPointerId(i13), false), arrayList2, jFloatToRawIntBits2, jA));
                i13++;
                i12 = 3;
                z10 = true;
                actionIndex = i14;
                z12 = z12;
                c5055l = this;
            } else {
                c10 = ' ';
            }
            i10 = 0;
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            i11 = 0;
            while (i11 < historySize) {
                historicalX = motionEvent.getHistoricalX(i13, i11);
                float historicalY2 = motionEvent.getHistoricalY(i13, i11);
                if ((Float.floatToRawIntBits(historicalX) & Log.LOG_LEVEL_OFF) >= 2139095040) {
                }
                i11++;
                actionIndex = actionIndex;
            }
            int i15 = actionIndex;
            if (motionEvent.getActionMasked() == 8) {
                c11 = '\n';
                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c10) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & 4294967295L);
            } else {
                c11 = '\n';
                jFloatToRawIntBits2 = 0;
            }
            arrayList.add(new A(jValueAt, motionEvent.getEventTime(), jFloatToRawIntBits, j11, z13, pressure, i10, sparseBooleanArray.get(motionEvent.getPointerId(i13), false), arrayList3, jFloatToRawIntBits2, jA));
            i13++;
            i12 = 3;
            z10 = true;
            actionIndex = i15;
            z12 = z12;
            c5055l = this;
        }
        d(motionEvent);
        motionEvent.getEventTime();
        return new z(arrayList, motionEvent);
    }

    public final void d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f59502c;
        SparseLongArray sparseLongArray = this.f59501b;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i10) == iKeyAt) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
    }
}
