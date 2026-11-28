package com.apple.android.music.common.fragment;

import ai.InterfaceC8529f;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import p073D7.InterfaceC0810p;
import p282N8.InterfaceC3945q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p970y7.InterfaceC25297H;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11887e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42738a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8529f f42739b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42740c;

    public /* synthetic */ C11887e(InterfaceC8529f interfaceC8529f, Object obj, int i10) {
        this.f42738a = i10;
        this.f42739b = interfaceC8529f;
        this.f42740c = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC8529f interfaceC8529f = this.f42739b;
        Object obj = this.f42740c;
        switch (this.f42738a) {
            case 0:
                ((InterfaceC21233l) interfaceC8529f).invoke((C12177y) obj);
                break;
            case 1:
                ((InterfaceC21222a) interfaceC8529f).invoke();
                C13332c.m16937h((InterfaceC3945q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ChooseLocation", null, null, null, null, null, null, 1008);
                break;
            default:
                ((InterfaceC21233l) interfaceC8529f).invoke(new InterfaceC25297H.b(((InterfaceC0810p.a) obj).f2734b));
                break;
        }
        return Unit.f64582a;
    }
}
