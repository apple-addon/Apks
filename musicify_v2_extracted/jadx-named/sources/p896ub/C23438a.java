package p896ub;

import ai.C8537n;
import ai.C8538o;
import android.util.Log;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p149Gj.C1711b;
import p195J3.C2454F;
import p292Nj.C4060K;
import p365R8.C5043b;
import p386S8.C5752a;
import p931wb.EnumC24655f;

/* JADX INFO: renamed from: ub.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23438a implements InterfaceC23443f {

    /* JADX INFO: renamed from: a */
    public final String f78259a = C23438a.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final EnumC24655f[] f78260b = {EnumC24655f.V1_5_Allways};

    /* JADX INFO: renamed from: ub.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78261a;

        static {
            int[] iArr = new int[EnumC24655f.values().length];
            try {
                iArr[EnumC24655f.f84097V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC24655f.V1_5_Allways.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC24655f.V1_5_Automatic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC24655f.f84098V3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f78261a = iArr;
        }
    }

    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: a */
    public final Object mo29726a(Request request, Continuation<? super Unit> continuation) {
        Long l;
        String str;
        String str2;
        Long l10 = null;
        String str3 = null;
        boolean z10 = false;
        String str4 = null;
        for (EnumC24655f enumC24655f : this.f78260b) {
            int i10 = a.f78261a[enumC24655f.ordinal()];
            z10 = true;
            if (i10 == 1) {
                l = new Long(C2454F.m3864b());
                str = AppleHeaderName.XAppleMDM;
                str2 = AppleHeaderName.XAppleMD;
            } else if (i10 == 2) {
                ADIInterface.f44327a.getClass();
                l = new Long(ADIInterface.f44332f);
                str = AppleHeaderName.XAppleAMDM;
                str2 = AppleHeaderName.XAppleAMD;
            } else {
                if (i10 == 3) {
                    ADIInterface.f44327a.getClass();
                    new Long(ADIInterface.f44332f);
                    throw new C8538o();
                }
                if (i10 != 4) {
                    throw new C8537n();
                }
                ADIInterface.f44327a.getClass();
                l = new Long(ADIInterface.f44333g);
                str = AppleHeaderName.XAppleIMDM;
                str2 = AppleHeaderName.XAppleIMD;
            }
            String str5 = str2;
            str4 = str;
            l10 = l;
            str3 = str5;
        }
        if (z10 && l10 != null && str4 != null && str3 != null) {
            try {
                C5752a c5752aM16337a = C0767v.m1394e().m26796h().f65954c.m16337a(l10.longValue());
                byte[] bArr = c5752aM16337a.f19429a;
                if (bArr.length != 0) {
                    request.getHeaders().set(str4, new String(C15329e.m19205b(bArr), C1711b.f5563b));
                }
                byte[] bArr2 = c5752aM16337a.f19430b;
                if (bArr2.length != 0) {
                    request.getHeaders().set(str3, new String(C15329e.m19205b(bArr2), C1711b.f5563b));
                }
            } catch (C5043b e10) {
                C4060K.m6151c(Log.e(this.f78259a, "anisetteRequest(" + l10 + ") failed with ", e10));
            }
        }
        return Unit.f64582a;
    }

    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: b */
    public final void mo29727b(Request request) {
        request.getHeaders().remove(AppleHeaderName.XAppleMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleMD);
        request.getHeaders().remove(AppleHeaderName.XAppleAMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleAMD);
        request.getHeaders().remove(AppleHeaderName.XAppleIMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleIMD);
    }
}
