package com.apple.android.music.player;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.model.CollectionItemView;
import p083Dh.InterfaceC0873e;
import p262M9.C3671p;

/* JADX INFO: renamed from: com.apple.android.music.player.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13615O0<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public static final C13615O0<T> f47356a = new C13615O0<>();

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        C10530b c10530b = (C10530b) obj;
        if (c10530b != null && !c10530b.m15175b()) {
            AbstractC10525l abstractC10525l = (AbstractC10525l) c10530b.m15174a();
            if (abstractC10525l.getItemCount() > 0) {
                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(0);
                C13606L0.f47246a.getClass();
                if (C13606L0.m17232g(itemAtIndex)) {
                    return;
                }
                if (C11931r.m16056T(itemAtIndex != null ? itemAtIndex.getContentType() : 0)) {
                    C3671p.m5695l();
                }
            }
        }
        C13606L0.f47247b.m317d();
    }
}
