package com.apple.android.music.common.views;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC12136h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43797a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f43798b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f43799c;

    public /* synthetic */ ViewOnClickListenerC12136h0(Object obj, int i10, Object obj2) {
        this.f43797a = i10;
        this.f43798b = obj;
        this.f43799c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f43799c;
        Object obj2 = this.f43798b;
        switch (this.f43797a) {
            case 0:
                int i10 = MultiTextRadioButtonV2.f43594x;
                C19981l.m26522d(view);
                MultiTextRadioButtonV2 multiTextRadioButtonV2 = (MultiTextRadioButtonV2) obj2;
                if (multiTextRadioButtonV2.f43605l && !multiTextRadioButtonV2.f43602h) {
                    ViewParent parent = multiTextRadioButtonV2.getParent();
                    C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        View childAt = viewGroup.getChildAt(i11);
                        if (childAt != null && (childAt instanceof MultiTextRadioButtonV2)) {
                            if (view == childAt) {
                                multiTextRadioButtonV2.setChecked(true);
                            } else {
                                ((MultiTextRadioButtonV2) childAt).setChecked(false);
                            }
                        }
                    }
                }
                View.OnClickListener onClickListener = (View.OnClickListener) obj;
                C19981l.m26522d(onClickListener);
                onClickListener.onClick(view);
                break;
            default:
                PlaylistPageController.m15367x2c70ed50((PlaylistPageController) obj2, (MediaEntity) obj, view);
                break;
        }
    }
}
