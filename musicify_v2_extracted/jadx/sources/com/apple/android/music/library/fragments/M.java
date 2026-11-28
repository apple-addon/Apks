package com.apple.android.music.library.fragments;

import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43948a;

    public /* synthetic */ M(int i10) {
        this.f43948a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        switch (this.f43948a) {
            case 0:
                num.getClass();
                MediaEntity entity = (MediaEntity) obj2;
                int i10 = LibraryPinsFragment.f43875Q;
                kotlin.jvm.internal.l.g(entity, "entity");
                return "library-pin_item-key-type:" + entity.getContentType() + "-pid:" + entity.getPersistentId();
            default:
                num.intValue();
                Sa.Q option = (Sa.Q) obj2;
                kotlin.jvm.internal.l.g(option, "option");
                return option.f19232a.toString();
        }
    }
}
