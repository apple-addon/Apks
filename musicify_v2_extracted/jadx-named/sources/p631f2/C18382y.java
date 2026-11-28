package p631f2;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p040Bi.C0414e;
import p650g2.C18633e;

/* JADX INFO: renamed from: f2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18382y {

    /* JADX INFO: renamed from: a */
    public final C18374q f59379a;

    /* JADX INFO: renamed from: c */
    public HashSet<View> f59381c;

    /* JADX INFO: renamed from: d */
    public ArrayList<C18381x.a> f59382d;

    /* JADX INFO: renamed from: b */
    public final ArrayList<C18381x> f59380b = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public final ArrayList<C18381x.a> f59383e = new ArrayList<>();

    public C18382y(C18374q c18374q) {
        this.f59379a = c18374q;
    }

    /* JADX INFO: renamed from: a */
    public static void m24550a(C18381x c18381x) {
        C18633e sharedValues = ConstraintLayout.getSharedValues();
        int i10 = c18381x.f59365u;
        C0414e c0414e = new C0414e(8);
        HashMap<Integer, HashSet<WeakReference<Object>>> map = sharedValues.f60085a;
        HashSet<WeakReference<Object>> hashSet = map.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            map.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference<>(c0414e));
    }
}
