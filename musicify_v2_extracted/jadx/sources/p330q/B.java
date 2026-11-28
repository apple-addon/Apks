package p330q;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68660a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f68661b = -1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f68662c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68663d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f68664e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68665f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f68666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f68667h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public B(TextView textView) {
        this.f68666g = textView;
        this.f68667h = textView.getContext();
        new b();
    }

    public static int[] a(int[] iArr) {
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

    public final boolean b() {
        return !(this.f68666g instanceof C5732k);
    }
}
