package p558b0;

import android.database.ContentObserver;
import android.os.Handler;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9722u extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC9671d0 f35225a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f35226b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9722u(InterfaceC9671d0 interfaceC9671d0, InterfaceC25623t0<Boolean> interfaceC25623t0, Handler handler) {
        super(handler);
        this.f35225a = interfaceC9671d0;
        this.f35226b = interfaceC25623t0;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f35226b.setValue(Boolean.valueOf(this.f35225a.mo14019a()));
    }
}
