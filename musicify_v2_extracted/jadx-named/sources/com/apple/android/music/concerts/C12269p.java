package com.apple.android.music.concerts;

import bi.C10087z;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p710j8.C19327A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12269p extends C19980k implements InterfaceC21233l<Set<? extends C19327A>, Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Set<? extends C19327A> set) {
        Set<? extends C19327A> set2 = set;
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f43952d;
        ConcertHubViewModel concertHubViewModelM16212t1 = concertHubFragment.m16212t1();
        if (set2 == null) {
            set2 = C10087z.f36821a;
        }
        concertHubViewModelM16212t1.updateGenres(set2);
        return Unit.f64582a;
    }
}
