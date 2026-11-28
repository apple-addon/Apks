package p173i1;

import Oc.c;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: renamed from: i1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5058o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f59518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5053j f59519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59523f;

    public C5058o() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    public C5058o(List<x> list, C5053j c5053j) {
        this.f59518a = list;
        this.f59519b = c5053j;
        MotionEvent motionEventA = a();
        int i10 = 0;
        this.f59520c = motionEventA != null ? motionEventA.getClassification() : 0;
        MotionEvent motionEventA2 = a();
        this.f59521d = motionEventA2 != null ? motionEventA2.getButtonState() : 0;
        MotionEvent motionEventA3 = a();
        this.f59522e = motionEventA3 != null ? motionEventA3.getMetaState() : 0;
        MotionEvent motionEventA4 = a();
        if (motionEventA4 != null) {
            int actionMasked = motionEventA4.getActionMasked();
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
                    x xVar = list.get(i10);
                    if (c.g(xVar)) {
                        i10 = 2;
                    } else if (c.e(xVar)) {
                        i10 = 1;
                    } else {
                        i10++;
                    }
                } else {
                    i10 = 3;
                }
            }
        }
        this.f59523f = i10;
    }

    public final MotionEvent a() {
        C5053j c5053j = this.f59519b;
        if (c5053j != null) {
            return c5053j.f59498b.f59550b;
        }
        return null;
    }
}
