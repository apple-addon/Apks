package com.apple.android.music.concerts;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p200j8.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p extends C5267k implements p308oi.l<Set<? extends A>, Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Unit invoke(Set<? extends A> set) {
        Set<? extends A> set2 = set;
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f42745d;
        ConcertHubViewModel concertHubViewModelT1 = concertHubFragment.t1();
        if (set2 == null) {
            set2 = p042bi.z.f36260a;
        }
        concertHubViewModelT1.updateGenres(set2);
        return Unit.f62964a;
    }
}
