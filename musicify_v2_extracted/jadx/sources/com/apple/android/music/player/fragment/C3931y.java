package com.apple.android.music.player.fragment;

import J4.RunnableC1430m0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3931y extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f46902b;

    public C3931y(NewPlayerQueueViewFragment newPlayerQueueViewFragment, C c10) {
        this.f46901a = newPlayerQueueViewFragment;
        this.f46902b = c10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
        String str;
        String str2 = NewPlayerQueueViewFragment.f46482J0;
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46901a;
        BaseContentItem baseContentItem = newPlayerQueueViewFragment.f46746Z;
        String id2 = baseContentItem != null ? baseContentItem.getId() : null;
        boolean z10 = (id2 == null || (str = newPlayerQueueViewFragment.f46488E0) == null || id2.equals(str)) ? false : true;
        if (id2 == null || newPlayerQueueViewFragment.f46488E0 == null) {
            z10 = id2 != newPlayerQueueViewFragment.f46488E0;
        }
        if (newPlayerQueueViewFragment.f46488E0 == null) {
            newPlayerQueueViewFragment.f46488E0 = id2;
        }
        if (z10 && newPlayerQueueViewFragment.S1().getVisibility() != 0) {
            newPlayerQueueViewFragment.N1(0, new int[0]);
        }
        if (newPlayerQueueViewFragment.f46493l0 || NewPlayerQueueViewFragment.f46483K0 == null) {
            RecyclerView.k itemAnimator = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.w
                    @Override // androidx.recyclerview.widget.RecyclerView.k.a
                    public final void a() {
                        NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                        newPlayerQueueViewFragment2.f46813V.post(new RunnableC1430m0(newPlayerQueueViewFragment2, 2));
                    }
                });
            }
        } else {
            Boolean bool = newPlayerQueueViewFragment.f46496o0;
            if (bool != null && bool.booleanValue()) {
                newPlayerQueueViewFragment.f46496o0 = null;
                RecyclerView.k itemAnimator2 = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
                if (itemAnimator2 != null) {
                    itemAnimator2.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.v
                        @Override // androidx.recyclerview.widget.RecyclerView.k.a
                        public final void a() {
                            NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                            newPlayerQueueViewFragment2.f46813V.post(new R3.C(newPlayerQueueViewFragment2, 1));
                        }
                    });
                }
            }
        }
        RecyclerView.k itemAnimator3 = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator();
        kotlin.jvm.internal.l.d(itemAnimator3);
        final C c10 = this.f46902b;
        itemAnimator3.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.x
            @Override // androidx.recyclerview.widget.RecyclerView.k.a
            public final void a() {
                NewPlayerQueueViewFragment newPlayerQueueViewFragment2 = newPlayerQueueViewFragment;
                newPlayerQueueViewFragment2.f46813V.post(new J3.K0(c10, 1, newPlayerQueueViewFragment2));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void e(int i10, int i11) {
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46901a;
        if (newPlayerQueueViewFragment.f46748b0 != null) {
            return;
        }
        newPlayerQueueViewFragment.N1(4, new int[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void f(int i10, int i11) {
        if (i11 == 1) {
            this.f46901a.f46505x0 = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int i10, int i11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int i10, int i11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void c(int i10, int i11, Object obj) {
    }
}
