package p054Ca;

import android.os.Bundle;
import com.apple.android.music.sdk.SDKLandingFragment;
import com.apple.android.music.sdk.SdkLandingViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ca.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0613c implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2104a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2105b;

    public /* synthetic */ C0613c(Object obj, int i10) {
        this.f2104a = i10;
        this.f2105b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2104a) {
            case 0:
                Bundle result = (Bundle) obj2;
                C19981l.m26525g((String) obj, "<unused var>");
                C19981l.m26525g(result, "result");
                ((SdkLandingViewModel) ((SDKLandingFragment) this.f2105b).f50109a.getValue()).onConsentResult(result.getBoolean("consent_granted"));
                break;
            default:
                ((InterfaceC21000g.a.C26255a) this.f2105b).invoke(obj);
                break;
        }
        return Unit.f64582a;
    }
}
