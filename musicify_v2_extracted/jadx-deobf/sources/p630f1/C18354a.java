package p630f1;

import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: renamed from: f1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18354a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f58993a;

    /* JADX INFO: renamed from: b */
    public final int f58994b;

    /* JADX INFO: renamed from: c */
    public final MotionEvent f58995c;

    public C18354a(ArrayList arrayList, int i10, MotionEvent motionEvent) {
        this.f58993a = arrayList;
        this.f58994b = i10;
        this.f58995c = motionEvent;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("changes cannot be empty");
        }
    }
}
