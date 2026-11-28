package com.apple.android.music.listennow;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenNowRoomFragment f45186a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowRoomFragment f45187a;

        public a(ListenNowRoomFragment listenNowRoomFragment) {
            this.f45187a = listenNowRoomFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f45187a.getRecyclerView().S();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowRoomFragment f45188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f45189b;

        public b(ListenNowRoomFragment listenNowRoomFragment, long j10) {
            this.f45188a = listenNowRoomFragment;
            this.f45189b = j10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            ListenNowRoomFragment listenNowRoomFragment = this.f45188a;
            listenNowRoomFragment.getRecyclerView().postDelayed(new a(listenNowRoomFragment), this.f45189b);
        }
    }

    public P(ListenNowRoomFragment listenNowRoomFragment) {
        this.f45186a = listenNowRoomFragment;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // com.airbnb.epoxy.c0
    public final void a(C3238o result) {
        final long jLongValue;
        Long l;
        kotlin.jvm.internal.l.g(result, "result");
        int i10 = ListenNowRoomFragment.f45126j;
        final ListenNowRoomFragment listenNowRoomFragment = this.f45186a;
        BaseMediaApiRoomEpoxyController baseMediaApiRoomEpoxyController = (BaseMediaApiRoomEpoxyController) listenNowRoomFragment.f48555c;
        if (baseMediaApiRoomEpoxyController != null) {
            baseMediaApiRoomEpoxyController.removeModelBuildListener(this);
        }
        RecyclerView.k itemAnimator = listenNowRoomFragment.getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            Long[] lArr = {Long.valueOf(itemAnimator.f33242c), Long.valueOf(itemAnimator.f33244e), Long.valueOf(itemAnimator.f33245f), Long.valueOf(itemAnimator.f33243d)};
            if (lArr.length == 0) {
                l = null;
            } else {
                Long l10 = lArr[0];
                int length = lArr.length - 1;
                if (1 <= length) {
                    int i11 = 1;
                    while (true) {
                        Long l11 = lArr[i11];
                        if (l10.compareTo(l11) < 0) {
                            l10 = l11;
                        }
                        if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
                l = l10;
            }
            Long l12 = l;
            if (l12 != null) {
                jLongValue = l12.longValue();
            } else {
                jLongValue = 500;
            }
        } else {
            jLongValue = 500;
        }
        RecyclerView.k itemAnimator2 = listenNowRoomFragment.getRecyclerView().getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.h(new RecyclerView.k.a() { // from class: com.apple.android.music.listennow.O
                @Override // androidx.recyclerview.widget.RecyclerView.k.a
                public final void a() {
                    ListenNowRoomFragment listenNowRoomFragment2 = listenNowRoomFragment;
                    RecyclerView recyclerView = listenNowRoomFragment2.getRecyclerView();
                    boolean zIsLaidOut = recyclerView.isLaidOut();
                    long j10 = jLongValue;
                    if (!zIsLaidOut || recyclerView.isLayoutRequested()) {
                        recyclerView.addOnLayoutChangeListener(new P.b(listenNowRoomFragment2, j10));
                    } else {
                        listenNowRoomFragment2.getRecyclerView().postDelayed(new P.a(listenNowRoomFragment2), j10);
                    }
                }
            });
        }
    }
}
