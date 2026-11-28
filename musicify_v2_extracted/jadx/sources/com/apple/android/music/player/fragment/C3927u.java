package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3927u extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p433v5.p f46890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46891b;

    public C3927u(p433v5.p pVar, NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f46890a = pVar;
        this.f46891b = newPlayerQueueViewFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p transition) {
        RecyclerView.k itemAnimator;
        kotlin.jvm.internal.l.g(transition, "transition");
        this.f46890a.y(this);
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f46891b;
        LinkedList linkedList = newPlayerQueueViewFragment.f46497p0;
        if (linkedList != null) {
            while (linkedList.peek() != null) {
                final Runnable runnable = (Runnable) linkedList.poll();
                if (runnable != null && (itemAnimator = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator()) != null) {
                    itemAnimator.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.t
                        @Override // androidx.recyclerview.widget.RecyclerView.k.a
                        public final void a() {
                            newPlayerQueueViewFragment.f46813V.post(runnable);
                        }
                    });
                }
            }
        }
        newPlayerQueueViewFragment.f46497p0 = null;
    }
}
