package W;

import I.C1231c;
import V0.C2551q;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.N2;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: W.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2660t implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24617c;

    public /* synthetic */ C2660t(Object obj, int i10, Object obj2) {
        this.f24615a = i10;
        this.f24616b = obj;
        this.f24617c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24617c;
        Object obj3 = this.f24616b;
        switch (this.f24615a) {
            case 0:
                ((Y0.e) obj3).h(((Number) ((C1231c) obj).d()).floatValue());
                ((C2659s) obj2).f24582c.invoke();
                return Unit.f62964a;
            case 1:
                p252m1.A lc2 = (p252m1.A) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(lc2, "lc");
                p252m1.A a10 = (p252m1.A) obj3;
                if (a10 != null && a10.b()) {
                    ((InterfaceC7000t0) obj2).setValue(Boolean.valueOf(L0.a.e(lc2.y(0L), O1.m.c(lc2.a())).i(L0.a.e(a10.y(0L), O1.m.c(a10.a())))));
                }
                return Unit.f62964a;
            case 2:
                return UIKitAndroidWebViewKt.toWebResourceResponseInjectScripts$lambda$0((WebContainerScripts) obj3, (HTTPResponse) obj2, (String) obj);
            case 3:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((tb.c.a) obj3).g((String) obj2, it);
                return Unit.f62964a;
            case 4:
                p447w1.H.h(((String) obj3) + ", " + ((String) obj2), (p447w1.L) obj);
                return Unit.f62964a;
            default:
                V0.M m10 = (V0.M) obj;
                float fA = ((C6461n4) obj3).f79432d.f82718j.a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (m10.c() & 4294967295L));
                if (!Float.isNaN(fA) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    float fFloatValue = ((Number) ((C1231c) obj2).d()).floatValue();
                    m10.r0(N2.d(m10, fFloatValue));
                    m10.f1(N2.e(m10, fFloatValue));
                    m10.y0(C2551q.a(0.5f, (fA + fIntBitsToFloat) / fIntBitsToFloat));
                }
                return Unit.f62964a;
        }
    }
}
