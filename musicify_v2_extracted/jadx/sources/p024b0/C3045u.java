package p024b0;

import android.database.ContentObserver;
import android.os.Handler;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3045u extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2996d0 f34691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f34692b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3045u(InterfaceC2996d0 interfaceC2996d0, InterfaceC7000t0<Boolean> interfaceC7000t0, Handler handler) {
        super(handler);
        this.f34691a = interfaceC2996d0;
        this.f34692b = interfaceC7000t0;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f34692b.setValue(Boolean.valueOf(this.f34691a.a()));
    }
}
