package com.apple.android.music.player.fragment;

import com.apple.android.medialibrary.results.AbstractC10525l;
import kotlin.jvm.internal.C19981l;
import p394Sh.AbstractC6205a;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13661B extends AbstractC6205a<AbstractC10525l> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NewPlayerQueueViewFragment f47699b;

    public C13661B(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f47699b = newPlayerQueueViewFragment;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(Object obj) {
        AbstractC10525l svQueryResults = (AbstractC10525l) obj;
        C19981l.m26525g(svQueryResults, "svQueryResults");
        String str = NewPlayerQueueViewFragment.f47753J0;
        this.f47699b.m17339d2(svQueryResults);
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        String str = NewPlayerQueueViewFragment.f47753J0;
        e10.getMessage();
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
    }
}
