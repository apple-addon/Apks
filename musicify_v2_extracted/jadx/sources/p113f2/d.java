package p113f2;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.a;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57485a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57486b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f57487c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap<String, a> f57488d;

    public abstract void a(HashMap<String, p092e2.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract d clone();

    public d c(d dVar) {
        this.f57485a = dVar.f57485a;
        this.f57486b = dVar.f57486b;
        this.f57487c = dVar.f57487c;
        this.f57488d = dVar.f57488d;
        return this;
    }

    public abstract void d(HashSet<String> hashSet);

    public abstract void e(Context context, AttributeSet attributeSet);

    public void f(HashMap<String, Integer> map) {
    }
}
