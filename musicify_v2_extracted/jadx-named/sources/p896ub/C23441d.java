package p896ub;

import com.apple.android.music.storeapi.modelprivate.Request;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ub.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.decorators.FpdiRequestDecorator", m24904f = "FpdiRequestDecorator.kt", m24905l = {21}, m24906m = "shouldApplyFPDI")
public final class C23441d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23440c f78268a;

    /* JADX INFO: renamed from: b */
    public Request f78269b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f78270c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23440c f78271d;

    /* JADX INFO: renamed from: e */
    public int f78272e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23441d(C23440c c23440c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f78271d = c23440c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f78270c = obj;
        this.f78272e |= Integer.MIN_VALUE;
        return this.f78271d.m29728c(null, this);
    }
}
