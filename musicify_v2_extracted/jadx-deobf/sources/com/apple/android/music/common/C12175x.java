package com.apple.android.music.common;

import com.apple.android.music.InterfaceC10579L1;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12175x {

    /* JADX INFO: renamed from: a */
    public final int f43898a;

    /* JADX INFO: renamed from: b */
    public InterfaceC10579L1 f43899b;

    public C12175x() {
        this.f43898a = R.layout.empty_layout;
    }

    /* JADX INFO: renamed from: a */
    public int mo5656a(CollectionItemView collectionItemView) {
        return this.f43898a;
    }

    /* JADX INFO: renamed from: b */
    public int mo5657b(int i10) {
        return this.f43898a;
    }

    /* JADX INFO: renamed from: c */
    public void mo7032c(C12174w0 c12174w0) {
        this.f43899b = c12174w0;
    }

    /* JADX INFO: renamed from: d */
    public int mo5658d(int i10, CollectionItemView collectionItemView) {
        InterfaceC10579L1 interfaceC10579L1 = this.f43899b;
        if (interfaceC10579L1 != null) {
            return interfaceC10579L1.mo7344f(i10);
        }
        return 0;
    }

    public C12175x(int i10) {
        this.f43898a = i10;
    }
}
