package com.apple.android.music.library.fragments;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f43951c;

    public /* synthetic */ N(Object obj, int i10, Object obj2) {
        this.f43949a = i10;
        this.f43950b = obj;
        this.f43951c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f43951c;
        Object obj2 = this.f43950b;
        switch (this.f43949a) {
            case 0:
                int i10 = LibraryPinsFragment.f43875Q;
                ((LibraryPinsFragment) obj2).z1().removePinItemFromCache((MediaEntity) obj);
                return Unit.f62964a;
            case 1:
                return SocialProfileRoomViewModel.toRoomPerson$lambda$6$lambda$5((String) obj2, (String) obj);
            default:
                ((p308oi.a) obj2).invoke();
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
        }
    }
}
