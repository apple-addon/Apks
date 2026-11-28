package com.apple.android.music.browse;

import com.apple.android.music.InterfaceC10579L1;
import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import lc.C20315c;

/* JADX INFO: renamed from: com.apple.android.music.browse.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10639c extends C12175x {

    /* JADX INFO: renamed from: c */
    public C20315c f39532c;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (1112 == i10) {
            return R.layout.subscription_upsell_button;
        }
        if (1113 == i10) {
            return R.layout.inapp_banner;
        }
        if (1111 == i10) {
            return R.layout.header_page_c_a;
        }
        if (12 == i10) {
            return R.layout.grid_a_c;
        }
        return (30 == i10 || 33 == i10 || 2 == i10) ? R.layout.shows_item : this.f39532c.mo5657b(i10);
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            return this.f39532c.mo5658d(i10, collectionItemView);
        }
        InterfaceC10579L1 interfaceC10579L1 = this.f43899b;
        if (interfaceC10579L1 != null) {
            return interfaceC10579L1.mo7344f(i10);
        }
        return 0;
    }
}
