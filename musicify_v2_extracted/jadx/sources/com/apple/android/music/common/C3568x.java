package com.apple.android.music.common;

import com.apple.android.music.L1;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3568x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L1 f42693b;

    public C3568x() {
        this.f42692a = R.layout.empty_layout;
    }

    public int a(CollectionItemView collectionItemView) {
        return this.f42692a;
    }

    public int b(int i10) {
        return this.f42692a;
    }

    public void c(w0 w0Var) {
        this.f42693b = w0Var;
    }

    public int d(int i10, CollectionItemView collectionItemView) {
        L1 l10 = this.f42693b;
        if (l10 != null) {
            return l10.f(i10);
        }
        return 0;
    }

    public C3568x(int i10) {
        this.f42692a = i10;
    }
}
