package com.apple.android.music.common.fragment;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import la.C20227d;
import p298O4.C4353J;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11906x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42802b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42803c;

    public /* synthetic */ C11906x(Object obj, int i10, Object obj2) {
        this.f42801a = i10;
        this.f42802b = obj;
        this.f42803c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f42801a) {
            case 0:
                return Boolean.valueOf(!((NavHostContainerFragment) this.f42802b).isHidden() ? ((C4353J) this.f42803c).m6721f() : false);
            default:
                ((C20227d) this.f42802b).f65530e.invoke((MediaEntity) this.f42803c);
                return Unit.f64582a;
        }
    }
}
