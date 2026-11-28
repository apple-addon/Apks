package p297O3;

import android.content.Context;
import android.os.Build;
import java.io.IOException;
import p047C3.C0519d0;
import p047C3.C0550x;
import p987z3.C25700A;

/* JADX INFO: renamed from: O3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4326i implements InterfaceC4332o.b {

    /* JADX INFO: renamed from: a */
    public final Context f14659a;

    public C4326i(Context context) {
        this.f14659a = context;
    }

    @Override // p297O3.InterfaceC4332o.b
    /* JADX INFO: renamed from: a */
    public final InterfaceC4332o mo6575a(InterfaceC4332o.a aVar) throws IOException {
        Context context;
        if (Build.VERSION.SDK_INT < 31 && ((context = this.f14659a) == null || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new C4316A.a().mo6575a(aVar);
        }
        int iM32063h = C25700A.m32063h(aVar.f14667c.f88847o);
        C0550x.m1061f("Creating an asynchronous MediaCodec adapter for track type " + C0519d0.m959D(iM32063h));
        C4322e.a aVar2 = new C4322e.a(new C4320c(iM32063h), new C4321d(iM32063h));
        aVar2.f14626c = true;
        return aVar2.mo6575a(aVar);
    }
}
