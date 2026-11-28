package com.apple.android.music.common;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.model.CollectionItemView;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: com.apple.android.music.common.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11953v implements InterfaceC0873e<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollectionItemView f42980a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC9033t f42981b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42982c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11931r f42983d;

    public C11953v(C11931r c11931r, CollectionItemView collectionItemView, ActivityC9033t activityC9033t, int i10) {
        this.f42983d = c11931r;
        this.f42980a = collectionItemView;
        this.f42981b = activityC9033t;
        this.f42982c = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Boolean bool) throws Throwable {
        Boolean bool2 = bool;
        if (bool2 != null) {
            this.f42980a.setFollowing(bool2.booleanValue());
        }
        this.f42983d.mo16088q0(this.f42981b, this.f42980a, null, this.f42982c, false);
    }
}
