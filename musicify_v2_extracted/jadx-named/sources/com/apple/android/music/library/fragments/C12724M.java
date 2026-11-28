package com.apple.android.music.library.fragments;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5780Q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12724M implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45174a;

    public /* synthetic */ C12724M(int i10) {
        this.f45174a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        switch (this.f45174a) {
            case 0:
                num.getClass();
                MediaEntity entity = (MediaEntity) obj2;
                int i10 = LibraryPinsFragment.f45101Q;
                C19981l.m26525g(entity, "entity");
                return "library-pin_item-key-type:" + entity.getContentType() + "-pid:" + entity.getPersistentId();
            default:
                num.intValue();
                C5780Q option = (C5780Q) obj2;
                C19981l.m26525g(option, "option");
                return option.f19479a.toString();
        }
    }
}
