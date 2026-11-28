package com.apple.android.music.profiles;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.profiles.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14091g0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49027a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18030a f49028b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p f49029c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f49030d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List f49031e;

    public /* synthetic */ C14091g0(InterfaceC18030a interfaceC18030a, InterfaceC21237p interfaceC21237p, int i10, List list, int i11) {
        this.f49027a = i11;
        this.f49028b = interfaceC18030a;
        this.f49029c = interfaceC21237p;
        this.f49030d = i10;
        this.f49031e = list;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f49027a) {
            case 0:
                this.f49028b.mo24018a(0);
                this.f49029c.invoke(Integer.valueOf(this.f49030d), (ArrayList) this.f49031e);
                break;
            default:
                this.f49028b.mo24018a(0);
                this.f49029c.invoke(Integer.valueOf(this.f49030d), this.f49031e);
                break;
        }
        return Unit.f64582a;
    }
}
