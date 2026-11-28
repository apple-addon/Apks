package p443V5;

import androidx.work.impl.utils.C9569m;
import p106Ei.C1118N;
import p292Nj.AbstractC4044C;

/* JADX INFO: renamed from: V5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7045b {
    /* JADX INFO: renamed from: a */
    default AbstractC4044C mo9552a() {
        return C1118N.m1831d(mo9553b());
    }

    /* JADX INFO: renamed from: b */
    C9569m mo9553b();

    /* JADX INFO: renamed from: c */
    default void m9554c(Runnable runnable) {
        mo9553b().execute(runnable);
    }
}
