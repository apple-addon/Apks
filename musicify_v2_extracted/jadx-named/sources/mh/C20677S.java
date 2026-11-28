package mh;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.Surface;
import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.C6982b;
import p438V0.C6984c;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p498Y0.C7880e;
import p498Y0.C7882g;

/* JADX INFO: renamed from: mh.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20677S {
    /* JADX INFO: renamed from: a */
    public static final void m27231a(Surface surface, C7880e c7880e, InterfaceC4289c interfaceC4289c, C7564a c7564a) {
        Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
        try {
            C19981l.m26522d(canvasLockHardwareCanvas);
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            C7564a.a aVar = c7564a.f25709a;
            EnumC4300n enumC4300n = aVar.f25714b;
            C6982b c6982bM9426a = C6984c.m9426a(canvasLockHardwareCanvas);
            float width = canvasLockHardwareCanvas.getWidth();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(canvasLockHardwareCanvas.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
            InterfaceC4289c interfaceC4289c2 = aVar.f25713a;
            EnumC4300n enumC4300n2 = aVar.f25714b;
            InterfaceC7016x interfaceC7016x = aVar.f25715c;
            long j10 = aVar.f25716d;
            aVar.f25713a = interfaceC4289c;
            aVar.f25714b = enumC4300n;
            aVar.f25715c = c6982bM9426a;
            aVar.f25716d = jFloatToRawIntBits;
            c6982bM9426a.save();
            C7882g.m10332a(c7564a, c7880e);
            c6982bM9426a.mo9412g();
            aVar.f25713a = interfaceC4289c2;
            aVar.f25714b = enumC4300n2;
            aVar.f25715c = interfaceC7016x;
            aVar.f25716d = j10;
        } finally {
            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }
}
