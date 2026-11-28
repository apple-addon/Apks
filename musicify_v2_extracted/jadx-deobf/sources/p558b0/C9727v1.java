package p558b0;

import android.view.InputDevice;
import android.view.KeyEvent;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.library3.librarypin.C13017o;
import p398T0.InterfaceC6251o;
import p649g1.C18622b;
import p649g1.C18623c;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: b0.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9727v1 implements InterfaceC21233l<C18622b, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6251o f35242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9641U0 f35243b;

    public C9727v1(InterfaceC6251o interfaceC6251o, C9641U0 c9641u0) {
        this.f35242a = interfaceC6251o;
        this.f35243b = c9641u0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18622b c18622b) {
        KeyEvent keyEvent = c18622b.f60038a;
        InputDevice device = keyEvent.getDevice();
        boolean zMo8555d = false;
        if (device != null && device.supportsSource(CFTypes.kCFStringEncodingISOLatin1) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && C18623c.m24755j(keyEvent) == 2 && keyEvent.getSource() != 257)) {
            boolean zM16729d = C13017o.m16729d(19, keyEvent);
            InterfaceC6251o interfaceC6251o = this.f35242a;
            if (zM16729d) {
                zMo8555d = interfaceC6251o.mo8555d(5);
            } else if (C13017o.m16729d(20, keyEvent)) {
                zMo8555d = interfaceC6251o.mo8555d(6);
            } else if (C13017o.m16729d(21, keyEvent)) {
                zMo8555d = interfaceC6251o.mo8555d(3);
            } else if (C13017o.m16729d(22, keyEvent)) {
                zMo8555d = interfaceC6251o.mo8555d(4);
            } else if (C13017o.m16729d(23, keyEvent)) {
                InterfaceC21430a1 interfaceC21430a1 = this.f35243b.f34919c;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28177a();
                }
                zMo8555d = true;
            }
        }
        return Boolean.valueOf(zMo8555d);
    }
}
