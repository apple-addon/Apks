package p914vb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: vb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.icloud.ICloudBagProvider", m24904f = "ICloudExtensions.kt", m24905l = {115}, m24906m = "fetchBag")
public final class C23718b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f79348a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23719c f79349b;

    /* JADX INFO: renamed from: c */
    public int f79350c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23718b(C23719c c23719c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f79349b = c23719c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f79348a = obj;
        this.f79350c |= Integer.MIN_VALUE;
        return this.f79349b.m30072a(this);
    }
}
