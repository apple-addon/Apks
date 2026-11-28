package com.apple.android.music.listennow;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13170P implements InterfaceC10413c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ListenNowRoomFragment f46420a;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowRoomFragment f46421a;

        public a(ListenNowRoomFragment listenNowRoomFragment) {
            this.f46421a = listenNowRoomFragment;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f46421a.getRecyclerView().m13457S();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.P$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowRoomFragment f46422a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f46423b;

        public b(ListenNowRoomFragment listenNowRoomFragment, long j10) {
            this.f46422a = listenNowRoomFragment;
            this.f46423b = j10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            ListenNowRoomFragment listenNowRoomFragment = this.f46422a;
            listenNowRoomFragment.getRecyclerView().postDelayed(new a(listenNowRoomFragment), this.f46423b);
        }
    }

    public C13170P(ListenNowRoomFragment listenNowRoomFragment) {
        this.f46420a = listenNowRoomFragment;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // com.airbnb.epoxy.InterfaceC10413c0
    /* JADX INFO: renamed from: a */
    public final void mo14940a(C10438o result) {
        final long jLongValue;
        Long l;
        C19981l.m26525g(result, "result");
        int i10 = ListenNowRoomFragment.f46360j;
        final ListenNowRoomFragment listenNowRoomFragment = this.f46420a;
        BaseMediaApiRoomEpoxyController baseMediaApiRoomEpoxyController = (BaseMediaApiRoomEpoxyController) listenNowRoomFragment.f49913c;
        if (baseMediaApiRoomEpoxyController != null) {
            baseMediaApiRoomEpoxyController.removeModelBuildListener(this);
        }
        RecyclerView.AbstractC9410k itemAnimator = listenNowRoomFragment.getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            Long[] lArr = {Long.valueOf(itemAnimator.f33746c), Long.valueOf(itemAnimator.f33748e), Long.valueOf(itemAnimator.f33749f), Long.valueOf(itemAnimator.f33747d)};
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
        RecyclerView.AbstractC9410k itemAnimator2 = listenNowRoomFragment.getRecyclerView().getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.listennow.O
                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                /* JADX INFO: renamed from: a */
                public final void mo13557a() {
                    ListenNowRoomFragment listenNowRoomFragment2 = listenNowRoomFragment;
                    RecyclerView recyclerView = listenNowRoomFragment2.getRecyclerView();
                    boolean zIsLaidOut = recyclerView.isLaidOut();
                    long j10 = jLongValue;
                    if (!zIsLaidOut || recyclerView.isLayoutRequested()) {
                        recyclerView.addOnLayoutChangeListener(new C13170P.b(listenNowRoomFragment2, j10));
                    } else {
                        listenNowRoomFragment2.getRecyclerView().postDelayed(new C13170P.a(listenNowRoomFragment2), j10);
                    }
                }
            });
        }
    }
}
