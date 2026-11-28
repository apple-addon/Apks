package p821q;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: q.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21674B {

    /* JADX INFO: renamed from: a */
    public int f70352a = 0;

    /* JADX INFO: renamed from: b */
    public float f70353b = -1.0f;

    /* JADX INFO: renamed from: c */
    public float f70354c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f70355d = -1.0f;

    /* JADX INFO: renamed from: e */
    public int[] f70356e = new int[0];

    /* JADX INFO: renamed from: f */
    public boolean f70357f = false;

    /* JADX INFO: renamed from: g */
    public final TextView f70358g;

    /* JADX INFO: renamed from: h */
    public final Context f70359h;

    /* JADX INFO: renamed from: q.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {
    }

    /* JADX INFO: renamed from: q.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
    }

    /* JADX INFO: renamed from: q.B$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public C21674B(TextView textView) {
        this.f70358g = textView;
        this.f70359h = textView.getContext();
        new b();
    }

    /* JADX INFO: renamed from: a */
    public static int[] m28334a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m28335b() {
        return !(this.f70358g instanceof C21713k);
    }
}
