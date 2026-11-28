package p024b0;

import T0.InterfaceC2347o;
import android.view.InputDevice;
import android.view.KeyEvent;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.library3.librarypin.o;
import p133g1.b;
import p133g1.c;
import p308oi.l;
import p312p1.InterfaceC5645a1;

/* JADX INFO: renamed from: b0.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3050v1 implements l<b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f34708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U0 f34709b;

    public C3050v1(InterfaceC2347o interfaceC2347o, U0 u9) {
        this.f34708a = interfaceC2347o;
        this.f34709b = u9;
    }

    @Override // p308oi.l
    public final Boolean invoke(b bVar) {
        KeyEvent keyEvent = bVar.f58485a;
        InputDevice device = keyEvent.getDevice();
        boolean zD = false;
        if (device != null && device.supportsSource(CFTypes.kCFStringEncodingISOLatin1) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && c.j(keyEvent) == 2 && keyEvent.getSource() != 257)) {
            boolean zD2 = o.d(19, keyEvent);
            InterfaceC2347o interfaceC2347o = this.f34708a;
            if (zD2) {
                zD = interfaceC2347o.d(5);
            } else if (o.d(20, keyEvent)) {
                zD = interfaceC2347o.d(6);
            } else if (o.d(21, keyEvent)) {
                zD = interfaceC2347o.d(3);
            } else if (o.d(22, keyEvent)) {
                zD = interfaceC2347o.d(4);
            } else if (o.d(23, keyEvent)) {
                InterfaceC5645a1 interfaceC5645a1 = this.f34709b.f34392c;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.a();
                }
                zD = true;
            }
        }
        return Boolean.valueOf(zD);
    }
}
