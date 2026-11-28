package p442vf;

import android.animation.Animator;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T extends Animator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f77710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f77711b = new ArrayList();

    public i(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f77711b.add(new h.a());
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(b.c cVar);

    public abstract void d();

    public abstract void e();

    public abstract void f();
}
