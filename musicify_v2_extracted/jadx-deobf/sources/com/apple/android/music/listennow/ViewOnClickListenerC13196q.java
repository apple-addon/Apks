package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13196q implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46490a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC11585S0 f46491b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f46492c;

    public /* synthetic */ ViewOnClickListenerC13196q(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10) {
        this.f46490a = i10;
        this.f46491b = interfaceC11585S0;
        this.f46492c = mediaEntity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f46490a) {
            case 0:
                C19981l.m26522d(view);
                this.f46491b.mo2716A((SocialProfile) this.f46492c, view);
                break;
            default:
                C19981l.m26522d(view);
                ((C11950t0) this.f46491b).mo2721q(this.f46492c, view, 0, null);
                break;
        }
    }
}
