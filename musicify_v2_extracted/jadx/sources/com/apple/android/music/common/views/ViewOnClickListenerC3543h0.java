package com.apple.android.music.common.views;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3543h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42593c;

    public /* synthetic */ ViewOnClickListenerC3543h0(Object obj, int i10, Object obj2) {
        this.f42591a = i10;
        this.f42592b = obj;
        this.f42593c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f42593c;
        Object obj2 = this.f42592b;
        switch (this.f42591a) {
            case 0:
                int i10 = MultiTextRadioButtonV2.f42395x;
                kotlin.jvm.internal.l.d(view);
                MultiTextRadioButtonV2 multiTextRadioButtonV2 = (MultiTextRadioButtonV2) obj2;
                if (multiTextRadioButtonV2.l && !multiTextRadioButtonV2.f42403h) {
                    ViewParent parent = multiTextRadioButtonV2.getParent();
                    kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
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
                kotlin.jvm.internal.l.d(onClickListener);
                onClickListener.onClick(view);
                break;
            default:
                PlaylistPageController.addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114((PlaylistPageController) obj2, (MediaEntity) obj, view);
                break;
        }
    }
}
