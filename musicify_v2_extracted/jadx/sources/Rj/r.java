package Rj;

import Qj.InterfaceC1832g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface r<T> extends InterfaceC1832g<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static /* synthetic */ InterfaceC1832g a(r rVar, p108ei.e eVar, int i10, Pj.a aVar, int i11) {
            if ((i11 & 1) != 0) {
                eVar = p108ei.f.f57341a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                aVar = Pj.a.SUSPEND;
            }
            return rVar.c(eVar, i10, aVar);
        }
    }

    InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar);
}
