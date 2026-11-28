package V5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    default Nj.C a() {
            r0 = this;
            androidx.work.impl.utils.m r0 = r0.b()
            Nj.C r0 = Ei.N.d(r0)
            return r0
    }

    androidx.work.impl.utils.m b();

    default void c(java.lang.Runnable r1) {
            r0 = this;
            androidx.work.impl.utils.m r0 = r0.b()
            r0.execute(r1)
            return
    }
}
