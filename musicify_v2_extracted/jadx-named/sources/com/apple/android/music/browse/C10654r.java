package com.apple.android.music.browse;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.browse.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10654r extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public C10641e f39561c;

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return 0;
    }

    @Override // com.apple.android.music.common.C12174w0
    public final List<String> getContentIds() {
        return this.f39561c.f39534d;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f39561c.getItemAtIndex(i10);
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f39561c.f39533c.size();
    }

    @Override // com.apple.android.music.common.C12174w0
    /* JADX INFO: renamed from: m */
    public final void mo8651m(ArrayList arrayList, HashMap map) {
        this.f39561c.mo8651m(arrayList, map);
    }
}
