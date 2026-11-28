package com.apple.android.music.library.fragments;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12725N implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45177c;

    public /* synthetic */ C12725N(Object obj, int i10, Object obj2) {
        this.f45175a = i10;
        this.f45176b = obj;
        this.f45177c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f45177c;
        Object obj2 = this.f45176b;
        switch (this.f45175a) {
            case 0:
                int i10 = LibraryPinsFragment.f45101Q;
                ((LibraryPinsFragment) obj2).m16518z1().removePinItemFromCache((MediaEntity) obj);
                return Unit.f64582a;
            case 1:
                return SocialProfileRoomViewModel.toRoomPerson$lambda$6$lambda$5((String) obj2, (String) obj);
            default:
                ((InterfaceC21222a) obj2).invoke();
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
        }
    }
}
