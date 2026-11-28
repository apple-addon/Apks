package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.C11931r;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11665g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f42152a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11663e f42153b;

    public ViewOnClickListenerC11665g(C11663e c11663e, View view) {
        this.f42153b = c11663e;
        this.f42152a = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C11663e c11663e = this.f42153b;
        c11663e.m16067K();
        C11663e.m15922w0(c11663e, MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToPlaylistOnly);
        c11663e.m15928z0(this.f42152a);
        C11931r.m16054P(c11663e.m16067K());
    }
}
