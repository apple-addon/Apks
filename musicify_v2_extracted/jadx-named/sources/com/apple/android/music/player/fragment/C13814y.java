package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.model.BaseContentItem;
import kotlin.jvm.internal.C19981l;
import p195J3.RunnableC2465K0;
import p196J4.RunnableC2741m0;
import p360R3.RunnableC4959C;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13814y extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NewPlayerQueueViewFragment f48175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13663C f48176b;

    public C13814y(NewPlayerQueueViewFragment newPlayerQueueViewFragment, C13663C c13663c) {
        this.f48175a = newPlayerQueueViewFragment;
        this.f48176b = c13663c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: a */
    public final void mo206a() {
        String str;
        String str2 = NewPlayerQueueViewFragment.f47753J0;
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f48175a;
        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f48018Z;
        String id2 = baseContentItem != null ? baseContentItem.getId() : null;
        boolean z10 = (id2 == null || (str = newPlayerQueueViewFragment.f47759E0) == null || id2.equals(str)) ? false : true;
        if (id2 == null || newPlayerQueueViewFragment.f47759E0 == null) {
            z10 = id2 != newPlayerQueueViewFragment.f47759E0;
        }
        if (newPlayerQueueViewFragment.f47759E0 == null) {
            newPlayerQueueViewFragment.f47759E0 = id2;
        }
        if (z10 && newPlayerQueueViewFragment.mo17330S1().getVisibility() != 0) {
            newPlayerQueueViewFragment.m17432N1(0, new int[0]);
        }
        if (newPlayerQueueViewFragment.f47764l0 || NewPlayerQueueViewFragment.f47754K0 == null) {
            RecyclerView.AbstractC9410k itemAnimator = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.w
                    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                    /* JADX INFO: renamed from: a */
                    public final void mo13557a() {
                        NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                        newPlayerQueueViewFragment2.f48085V.post(new RunnableC2741m0(newPlayerQueueViewFragment2, 2));
                    }
                });
            }
        } else {
            Boolean bool = newPlayerQueueViewFragment.f47767o0;
            if (bool != null && bool.booleanValue()) {
                newPlayerQueueViewFragment.f47767o0 = null;
                RecyclerView.AbstractC9410k itemAnimator2 = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
                if (itemAnimator2 != null) {
                    itemAnimator2.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.v
                        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                        /* JADX INFO: renamed from: a */
                        public final void mo13557a() {
                            NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                            newPlayerQueueViewFragment2.f48085V.post(new RunnableC4959C(newPlayerQueueViewFragment2, 1));
                        }
                    });
                }
            }
        }
        RecyclerView.AbstractC9410k itemAnimator3 = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
        C19981l.m26522d(itemAnimator3);
        final C13663C c13663c = this.f48176b;
        itemAnimator3.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.x
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
            /* JADX INFO: renamed from: a */
            public final void mo13557a() {
                NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                newPlayerQueueViewFragment2.f48085V.post(new RunnableC2465K0(c13663c, 1, newPlayerQueueViewFragment2));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: e */
    public final void mo210e(int i10, int i11) {
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f48175a;
        if (newPlayerQueueViewFragment.f48020b0 != null) {
            return;
        }
        newPlayerQueueViewFragment.m17432N1(4, new int[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: f */
    public final void mo211f(int i10, int i11) {
        if (i11 == 1) {
            this.f48175a.f47776x0 = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: b */
    public final void mo207b(int i10, int i11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: d */
    public final void mo209d(int i10, int i11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: c */
    public final void mo208c(int i10, int i11, Object obj) {
    }
}
