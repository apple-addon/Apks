package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.model.BaseContentItem;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p196J4.C2658Y;
import p270Mh.C3747a;
import p487Xa.C7760i;
import p487Xa.C7762k;
import p487Xa.C7767p;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11716n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseContentItem f42290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11663e f42291b;

    public ViewOnClickListenerC11716n(C11663e c11663e, BaseContentItem baseContentItem) {
        this.f42291b = c11663e;
        this.f42290a = baseContentItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C0135a c0135a = this.f42291b.f42144f0;
        BaseContentItem baseContentItem = this.f42290a;
        String profileId = baseContentItem.getId();
        C7767p c7767p = C7767p.f26509a;
        C19981l.m26525g(profileId, "profileId");
        C7760i c7760i = new C7760i(profileId, null);
        C7767p.f26509a.getClass();
        c0135a.mo316c(new C3747a(new C7762k(c7760i, "block", profileId)).m32294i(C25431a.m31570a()).m32295j(new C2658Y(baseContentItem, 7), new C11497D0().m15767a()));
    }
}
