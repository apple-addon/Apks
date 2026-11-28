package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p338q8.AbstractC6046oa;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC3925s implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewPlayerQueueViewFragment f46885a;

    public ViewOnLayoutChangeListenerC3925s(NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f46885a = newPlayerQueueViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        AbstractC6046oa abstractC6046oa = this.f46885a.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        RecyclerView queueMainContent = abstractC6046oa.f73139c0;
        kotlin.jvm.internal.l.f(queueMainContent, "queueMainContent");
        queueMainContent.setPadding(queueMainContent.getPaddingLeft(), queueMainContent.getPaddingTop(), queueMainContent.getPaddingRight(), view.getHeight());
    }
}
