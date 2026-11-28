package p096E8;

import android.net.Uri;
import bi.AbstractC10062a;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p052C8.C0568c;
import p398T0.InterfaceC6225G;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p558b0.C9679f1;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: E8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1030a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3266b;

    public /* synthetic */ C1030a(Object obj, int i10) {
        this.f3265a = i10;
        this.f3266b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f3265a) {
            case 0:
                C0568c event = (C0568c) obj;
                C19981l.m26525g(event, "event");
                C1034e c1034e = (C1034e) this.f3266b;
                if (c1034e.f3283l.m10288p()) {
                    c1034e.f3283l.mo1744c(event);
                }
                return Unit.f64582a;
            case 1:
                if (!((InterfaceC6225G) obj).mo8505a()) {
                    ((C9679f1) this.f3266b).f35033b.m14013b(-1);
                }
                return Unit.f64582a;
            case 2:
                return obj == ((AbstractC10062a) this.f3266b) ? "(this Collection)" : String.valueOf(obj);
            case 3:
                return VocalAttenuationControl.m16177c((VocalAttenuationControl) this.f3266b, (Throwable) obj);
            case 4:
                Uri uri = (Uri) obj;
                C19981l.m26525g(uri, "uri");
                ((ProfileSetupStepFragment) this.f3266b).m19151h1().getPickedImageUri().setValue(uri);
                return Unit.f64582a;
            case 5:
                return Unit.f64582a;
            case 6:
                InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                C19981l.m26525g(Canvas, "$this$Canvas");
                long jM9469b = C7017y.m9469b(C7017y.f23608e, 0.4f);
                InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) this.f3266b;
                float f10 = 2;
                InterfaceC7568e.m10045k1(Canvas, jM9469b, (interfaceC25614q0.mo31756a() - 160.0f) / f10, (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) & 4294967295L), new C7573j(0, 0, 160.0f, 0.0f, 30), null, 15, 40);
                return Unit.f64582a;
            default:
                InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(drawBehind, "$this$drawBehind");
                InterfaceC7568e.m10037J1(drawBehind, (AbstractC7014v) this.f3266b, 0L, 0L, 0.0f, null, null, 17, 62);
                return Unit.f64582a;
        }
    }
}
