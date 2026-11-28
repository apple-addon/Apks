package p658gc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.viewmodel.EnumC15618e;
import ec.EnumC18267b;
import p324P9.C4589a;
import p324P9.C4594f;
import p753lh.C20390b;

/* JADX INFO: renamed from: gc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18716e extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f60276a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C18715d c18715dM24829d = C18715d.m24829d();
        c18715dM24829d.f60271e.set(null);
        c18715dM24829d.f60272f.set(null);
        C18715d.m24829d().getClass();
        if (!C18715d.m24831f(context)) {
            C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE));
            EnumC18267b.INSTANCE.m24277t();
            return;
        }
        try {
            C18715d c18715dM24829d2 = C18715d.m24829d();
            synchronized (c18715dM24829d2.f60270d) {
                c18715dM24829d2.f60270d.notifyAll();
            }
        } catch (IllegalMonitorStateException unused) {
        }
        C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE));
        try {
            C18715d.m24829d().getClass();
            if (C18715d.m24832g()) {
                C18715d c18715dM24829d3 = C18715d.m24829d();
                synchronized (c18715dM24829d3.f60268b) {
                    c18715dM24829d3.f60268b.notifyAll();
                }
                C20390b.m26863b().m26867f(new ConnectedToWifiEvent());
                EnumC18267b.INSTANCE.m24277t();
            }
        } catch (IllegalMonitorStateException unused2) {
        }
        try {
            C18715d.m24829d().getClass();
            if (C18715d.m24830e(context)) {
                C18715d c18715dM24829d4 = C18715d.m24829d();
                synchronized (c18715dM24829d4.f60269c) {
                    c18715dM24829d4.f60269c.notifyAll();
                }
                C20390b.m26863b().m26867f(new ConnectedToCellularEvent());
                EnumC18267b.INSTANCE.m24276s();
            }
        } catch (IllegalMonitorStateException unused3) {
        }
    }
}
