package p037Bf;

import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: renamed from: Bf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0393o {

    /* JADX INFO: renamed from: c */
    public C0388j f1404c;

    /* JADX INFO: renamed from: a */
    public boolean f1402a = false;

    /* JADX INFO: renamed from: b */
    public boolean f1403b = false;

    /* JADX INFO: renamed from: d */
    public RectF f1405d = new RectF();

    /* JADX INFO: renamed from: e */
    public final Path f1406e = new Path();

    /* JADX INFO: renamed from: a */
    public abstract void mo701a(NavigationView navigationView);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo702b();

    /* JADX INFO: renamed from: c */
    public final void m703c() {
        C0388j c0388j;
        RectF rectF = this.f1405d;
        if (rectF.left > rectF.right || rectF.top > rectF.bottom || (c0388j = this.f1404c) == null) {
            return;
        }
        C0389k.a.f1369a.m690a(c0388j, 1.0f, rectF, null, this.f1406e);
    }
}
