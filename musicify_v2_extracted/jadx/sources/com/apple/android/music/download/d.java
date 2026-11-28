package com.apple.android.music.download;

import android.content.Context;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f43041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f43042d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseCollectionItemView {
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return 2;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f43042d;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return 1;
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo18clone() {
        d dVar = (d) super.mo18clone();
        dVar.getClass();
        dVar.f43042d = new c(dVar);
        return dVar;
    }
}
