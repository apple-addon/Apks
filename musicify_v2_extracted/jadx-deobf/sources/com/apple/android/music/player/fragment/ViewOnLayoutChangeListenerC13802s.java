package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22570oa;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13802s implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NewPlayerQueueViewFragment f48159a;

    public ViewOnLayoutChangeListenerC13802s(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f48159a = newPlayerQueueViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AbstractC22570oa abstractC22570oa = this.f48159a.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        RecyclerView queueMainContent = abstractC22570oa.f74847c0;
        C19981l.m26524f(queueMainContent, "queueMainContent");
        queueMainContent.setPadding(queueMainContent.getPaddingLeft(), queueMainContent.getPaddingTop(), queueMainContent.getPaddingRight(), view.getHeight());
    }
}
