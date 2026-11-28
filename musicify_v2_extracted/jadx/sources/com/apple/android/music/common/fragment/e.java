package com.apple.android.music.common.fragment;

import com.apple.android.music.common.C3569y;
import com.apple.android.music.figarometrics.events.ClickEvent;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p493y7.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f41546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41547c;

    public /* synthetic */ e(InterfaceC2826f interfaceC2826f, Object obj, int i10) {
        this.f41545a = i10;
        this.f41546b = interfaceC2826f;
        this.f41547c = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC2826f interfaceC2826f = this.f41546b;
        Object obj = this.f41547c;
        switch (this.f41545a) {
            case 0:
                ((p308oi.l) interfaceC2826f).invoke((C3569y) obj);
                break;
            case 1:
                ((p308oi.a) interfaceC2826f).invoke();
                com.apple.android.music.metrics.c.h((N8.q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ChooseLocation", null, null, null, null, null, null, 1008);
                break;
            default:
                ((p308oi.l) interfaceC2826f).invoke(new H.b(((D7.p.a) obj).f2732b));
                break;
        }
        return Unit.f62964a;
    }
}
