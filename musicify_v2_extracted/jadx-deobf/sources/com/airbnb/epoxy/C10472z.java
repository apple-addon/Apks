package com.airbnb.epoxy;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.airbnb.epoxy.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10472z implements C10376A.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10376A f38190a;

    public C10472z(C10376A c10376a) {
        this.f38190a = c10376a;
    }

    @Override // com.airbnb.epoxy.C10376A.b
    /* JADX INFO: renamed from: a */
    public final void mo14876a(AbstractC10469w abstractC10469w, C10392J c10392j, int i10) {
        C10376A.m14871J(c10392j, abstractC10469w);
        ArrayList arrayList = this.f38190a.f37945k;
        if (i10 < arrayList.size()) {
            AbstractC10469w<?> abstractC10469w2 = (AbstractC10469w) arrayList.get(i10);
            if (abstractC10469w2.f38181a == abstractC10469w.f38181a) {
                c10392j.m14896t(abstractC10469w, abstractC10469w2, Collections.EMPTY_LIST, i10);
                return;
            }
        }
        c10392j.m14896t(abstractC10469w, null, Collections.EMPTY_LIST, i10);
    }
}
