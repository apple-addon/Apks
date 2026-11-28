package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p197J5.C2828e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: b */
    public SidecarDeviceState f34535b;

    /* JADX INFO: renamed from: d */
    public final C2828e f34537d;

    /* JADX INFO: renamed from: e */
    public final SidecarInterface.SidecarCallback f34538e;

    /* JADX INFO: renamed from: a */
    public final Object f34534a = new Object();

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f34536c = new WeakHashMap();

    public DistinctElementSidecarCallback(C2828e c2828e, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f34537d = c2828e;
        this.f34538e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (p197J5.C2828e.a.m4680b(r2) == p197J5.C2828e.a.m4680b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f34534a) {
            try {
                C2828e c2828e = this.f34537d;
                SidecarDeviceState sidecarDeviceState2 = this.f34535b;
                c2828e.getClass();
                if (!C19981l.m26521c(sidecarDeviceState2, sidecarDeviceState)) {
                    if (sidecarDeviceState2 == null) {
                    }
                    this.f34535b = sidecarDeviceState;
                    this.f34538e.onDeviceStateChanged(sidecarDeviceState);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean zM4671b;
        synchronized (this.f34534a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f34536c.get(iBinder);
                this.f34537d.getClass();
                if (C19981l.m26521c(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    zM4671b = true;
                } else {
                    zM4671b = (sidecarWindowLayoutInfo2 == null || sidecarWindowLayoutInfo == null) ? false : C2828e.m4671b(C2828e.a.m4681c(sidecarWindowLayoutInfo2), C2828e.a.m4681c(sidecarWindowLayoutInfo));
                }
                if (zM4671b) {
                    return;
                }
                this.f34536c.put(iBinder, sidecarWindowLayoutInfo);
                this.f34538e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
