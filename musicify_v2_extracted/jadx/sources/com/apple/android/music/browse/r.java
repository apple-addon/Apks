package com.apple.android.music.browse;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f38394c;

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return 0;
    }

    @Override // com.apple.android.music.common.w0
    public final List<String> getContentIds() {
        return this.f38394c.f38367d;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f38394c.getItemAtIndex(i10);
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f38394c.f38366c.size();
    }

    @Override // com.apple.android.music.common.w0
    public final void m(ArrayList arrayList, HashMap map) {
        this.f38394c.m(arrayList, map);
    }
}
