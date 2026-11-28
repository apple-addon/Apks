package p442vf;

import android.animation.Animator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T extends android.animation.Animator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p442vf.j f77710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f77711b;

    public i(int r4) {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f77711b = r0
            r0 = 0
        Lb:
            if (r0 >= r4) goto L1a
            java.util.ArrayList r1 = r3.f77711b
            vf.h$a r2 = new vf.h$a
            r2.<init>()
            r1.add(r2)
            int r0 = r0 + 1
            goto Lb
        L1a:
            return
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(vf.b.c r1);

    public abstract void d();

    public abstract void e();

    public abstract void f();
}
