package p655g7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: g7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.storeapi.StoreApiDialogConnector", m24904f = "StoreApiDialogConnector.kt", m24905l = {C13449BR.explicit}, m24906m = "reAuthNeeded")
public final class C18685c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f60213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18684b f60214b;

    /* JADX INFO: renamed from: c */
    public int f60215c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18685c(C18684b c18684b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f60214b = c18684b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f60213a = obj;
        this.f60215c |= Integer.MIN_VALUE;
        return this.f60214b.mo24817e(this);
    }
}
