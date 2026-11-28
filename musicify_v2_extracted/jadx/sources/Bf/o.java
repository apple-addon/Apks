package Bf;

import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f1416c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1414a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1415b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f1417d = new RectF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f1418e = new Path();

    public abstract void a(NavigationView navigationView);

    public abstract boolean b();

    public final void c() {
        j jVar;
        RectF rectF = this.f1417d;
        if (rectF.left > rectF.right || rectF.top > rectF.bottom || (jVar = this.f1416c) == null) {
            return;
        }
        k.a.f1381a.a(jVar, 1.0f, rectF, null, this.f1418e);
    }
}
