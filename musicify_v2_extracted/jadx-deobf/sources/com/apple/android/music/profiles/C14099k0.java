package com.apple.android.music.profiles;

import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.profiles.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14099k0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49062a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f49063b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f49064c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f49065d;

    public /* synthetic */ C14099k0(int i10, int i11, Object obj, Object obj2) {
        this.f49062a = i11;
        this.f49064c = obj;
        this.f49063b = i10;
        this.f49065d = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f49062a) {
            case 0:
                ((InterfaceC21237p) this.f49064c).invoke(Integer.valueOf(this.f49063b), (List) this.f49065d);
                break;
            default:
                C13606L0.m17244s(4, this.f49063b, (PlayerActivity) this.f49065d, (CollectionItemView) this.f49064c);
                break;
        }
        return Unit.f64582a;
    }
}
