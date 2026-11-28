package com.apple.android.music.download;

import android.content.Context;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.download.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12358d extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public Context f44252c;

    /* JADX INFO: renamed from: d */
    public C12350c f44253d;

    /* JADX INFO: renamed from: com.apple.android.music.download.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseCollectionItemView {
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return 2;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f44253d;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return 1;
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final CollectionItemView mo32323clone() {
        C12358d c12358d = (C12358d) super.mo32323clone();
        c12358d.getClass();
        c12358d.f44253d = new C12350c(c12358d);
        return c12358d;
    }
}
