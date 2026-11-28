package p916vf;

import android.animation.Animator;
import java.util.ArrayList;

/* JADX INFO: renamed from: vf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23754i<T extends Animator> {

    /* JADX INFO: renamed from: a */
    public C23755j f79471a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f79472b = new ArrayList();

    public AbstractC23754i(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f79472b.add(new AbstractC23753h.a());
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo30107a();

    /* JADX INFO: renamed from: b */
    public abstract void mo30108b();

    /* JADX INFO: renamed from: c */
    public abstract void mo30109c(AbstractC23747b.c cVar);

    /* JADX INFO: renamed from: d */
    public abstract void mo30110d();

    /* JADX INFO: renamed from: e */
    public abstract void mo30111e();

    /* JADX INFO: renamed from: f */
    public abstract void mo30112f();
}
