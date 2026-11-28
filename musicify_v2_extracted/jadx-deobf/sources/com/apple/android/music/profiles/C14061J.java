package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.p586ui.modal.C15402V;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.profiles.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14061J implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48934a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48935b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48936c;

    public /* synthetic */ C14061J(Object obj, int i10, Object obj2) {
        this.f48934a = i10;
        this.f48935b = obj;
        this.f48936c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f48934a) {
            case 0:
                String str = ((AbstractC14074W.d) this.f48935b).f48970c.f49002c;
                if (str != null) {
                    ((C14042D) this.f48936c).f48877d.invoke(str);
                }
                return Unit.f64582a;
            case 1:
                ((InterfaceC21222a) this.f48935b).invoke();
                ((C15402V.b) this.f48936c).f52177c.invoke();
                return Unit.f64582a;
            default:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f48936c;
                return "approveFollowRequests rejected for " + ((String) this.f48935b) + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
        }
    }
}
