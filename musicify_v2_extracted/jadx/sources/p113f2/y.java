package p113f2;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p134g2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f57839a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashSet<View> f57841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<x.a> f57842d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<x> f57840b = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<x.a> f57843e = new ArrayList<>();

    public y(q qVar) {
        this.f57839a = qVar;
    }

    public static void a(x xVar) {
        e sharedValues = ConstraintLayout.getSharedValues();
        int i10 = xVar.f57826u;
        Bi.e eVar = new Bi.e(8);
        HashMap<Integer, HashSet<WeakReference<Object>>> map = sharedValues.f58530a;
        HashSet<WeakReference<Object>> hashSet = map.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            map.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference<>(eVar));
    }
}
