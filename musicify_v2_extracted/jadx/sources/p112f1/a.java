package p112f1;

import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MotionEvent f57474c;

    public a(ArrayList arrayList, int i10, MotionEvent motionEvent) {
        this.f57472a = arrayList;
        this.f57473b = i10;
        this.f57474c = motionEvent;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("changes cannot be empty");
        }
    }
}
