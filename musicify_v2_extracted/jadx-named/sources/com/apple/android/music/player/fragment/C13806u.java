package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import kotlin.jvm.internal.C19981l;
import p910v5.AbstractC23659p;
import p910v5.C23662s;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13806u extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC23659p f48164a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NewPlayerQueueViewFragment f48165b;

    public C13806u(AbstractC23659p abstractC23659p, NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f48164a = abstractC23659p;
        this.f48165b = newPlayerQueueViewFragment;
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p transition) {
        RecyclerView.AbstractC9410k itemAnimator;
        C19981l.m26525g(transition, "transition");
        this.f48164a.mo30032y(this);
        final NewPlayerQueueViewFragment newPlayerQueueViewFragment = this.f48165b;
        LinkedList linkedList = newPlayerQueueViewFragment.f47768p0;
        if (linkedList != null) {
            while (linkedList.peek() != null) {
                final Runnable runnable = (Runnable) linkedList.poll();
                if (runnable != null && (itemAnimator = newPlayerQueueViewFragment.getRecyclerView().getItemAnimator()) != null) {
                    itemAnimator.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.t
                        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                        /* JADX INFO: renamed from: a */
                        public final void mo13557a() {
                            newPlayerQueueViewFragment.f48085V.post(runnable);
                        }
                    });
                }
            }
        }
        newPlayerQueueViewFragment.f47768p0 = null;
    }
}
