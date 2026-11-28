package p268mh;

import O1.c;
import O1.n;
import V0.C2536b;
import V0.C2537c;
import V0.InterfaceC2557x;
import X0.a;
import Y0.e;
import Y0.g;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.Surface;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static final void a(Surface surface, e eVar, c cVar, a aVar) {
        Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
        try {
            l.d(canvasLockHardwareCanvas);
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            a.C0267a c0267a = aVar.f25366a;
            n nVar = c0267a.f25371b;
            C2536b c2536bA = C2537c.a(canvasLockHardwareCanvas);
            float width = canvasLockHardwareCanvas.getWidth();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(canvasLockHardwareCanvas.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
            c cVar2 = c0267a.f25370a;
            n nVar2 = c0267a.f25371b;
            InterfaceC2557x interfaceC2557x = c0267a.f25372c;
            long j10 = c0267a.f25373d;
            c0267a.f25370a = cVar;
            c0267a.f25371b = nVar;
            c0267a.f25372c = c2536bA;
            c0267a.f25373d = jFloatToRawIntBits;
            c2536bA.save();
            g.a(aVar, eVar);
            c2536bA.g();
            c0267a.f25370a = cVar2;
            c0267a.f25371b = nVar2;
            c0267a.f25372c = interfaceC2557x;
            c0267a.f25373d = j10;
        } finally {
            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }
}
