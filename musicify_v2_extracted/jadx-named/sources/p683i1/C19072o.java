package p683i1;

import android.view.MotionEvent;
import java.util.List;
import p306Oc.C4446c;

/* JADX INFO: renamed from: i1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19072o {

    /* JADX INFO: renamed from: a */
    public final Object f61080a;

    /* JADX INFO: renamed from: b */
    public final C19067j f61081b;

    /* JADX INFO: renamed from: c */
    public final int f61082c;

    /* JADX INFO: renamed from: d */
    public final int f61083d;

    /* JADX INFO: renamed from: e */
    public final int f61084e;

    /* JADX INFO: renamed from: f */
    public int f61085f;

    public C19072o() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    public C19072o(List<C19081x> list, C19067j c19067j) {
        this.f61080a = list;
        this.f61081b = c19067j;
        MotionEvent motionEventM25294a = m25294a();
        int i10 = 0;
        this.f61082c = motionEventM25294a != null ? motionEventM25294a.getClassification() : 0;
        MotionEvent motionEventM25294a2 = m25294a();
        this.f61083d = motionEventM25294a2 != null ? motionEventM25294a2.getButtonState() : 0;
        MotionEvent motionEventM25294a3 = m25294a();
        this.f61084e = motionEventM25294a3 != null ? motionEventM25294a3.getMetaState() : 0;
        MotionEvent motionEventM25294a4 = m25294a();
        if (motionEventM25294a4 != null) {
            int actionMasked = motionEventM25294a4.getActionMasked();
            if (actionMasked == 0) {
                i10 = 1;
            } else if (actionMasked == 1) {
                i10 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i10 = 1;
                        break;
                    case 6:
                        i10 = 2;
                        break;
                    case 7:
                        i10 = 3;
                        break;
                    case 8:
                        i10 = 6;
                        break;
                    case 9:
                        i10 = 4;
                        break;
                    case 10:
                        i10 = 5;
                        break;
                }
            } else {
                i10 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i10 < size) {
                    C19081x c19081x = list.get(i10);
                    if (C4446c.m6769g(c19081x)) {
                        i10 = 2;
                    } else if (C4446c.m6767e(c19081x)) {
                        i10 = 1;
                    } else {
                        i10++;
                    }
                } else {
                    i10 = 3;
                }
            }
        }
        this.f61085f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final MotionEvent m25294a() {
        C19067j c19067j = this.f61081b;
        if (c19067j != null) {
            return c19067j.f61060b.f61113b;
        }
        return null;
    }
}
