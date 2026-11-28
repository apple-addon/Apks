package E8;

import T0.G;
import V0.AbstractC2555v;
import V0.C2558y;
import X0.j;
import android.net.Uri;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import p024b0.C3003f1;
import p042bi.AbstractC3137a;
import p308oi.l;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3261b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f3260a = i10;
        this.f3261b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f3260a) {
            case 0:
                C8.c event = (C8.c) obj;
                kotlin.jvm.internal.l.g(event, "event");
                e eVar = (e) this.f3261b;
                if (eVar.l.p()) {
                    eVar.l.c(event);
                }
                return Unit.f62964a;
            case 1:
                if (!((G) obj).a()) {
                    ((C3003f1) this.f3261b).f34504b.b(-1);
                }
                return Unit.f62964a;
            case 2:
                return obj == ((AbstractC3137a) this.f3261b) ? "(this Collection)" : String.valueOf(obj);
            case 3:
                return VocalAttenuationControl.c((VocalAttenuationControl) this.f3261b, (Throwable) obj);
            case 4:
                Uri uri = (Uri) obj;
                kotlin.jvm.internal.l.g(uri, "uri");
                ((ProfileSetupStepFragment) this.f3261b).h1().getPickedImageUri().setValue(uri);
                return Unit.f62964a;
            case 5:
                return Unit.f62964a;
            case 6:
                X0.e Canvas = (X0.e) obj;
                kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                long jB = C2558y.b(C2558y.f23307e, 0.4f);
                InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) this.f3261b;
                float f10 = 2;
                X0.e.k1(Canvas, jB, (interfaceC6995q0.a() - 160.0f) / f10, (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) & 4294967295L), new j(0, 0, 160.0f, 0.0f, 30), null, 15, 40);
                return Unit.f62964a;
            default:
                X0.e drawBehind = (X0.e) obj;
                kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                X0.e.J1(drawBehind, (AbstractC2555v) this.f3261b, 0L, 0L, 0.0f, null, null, 17, 62);
                return Unit.f62964a;
        }
    }
}
