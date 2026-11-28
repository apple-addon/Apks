package p420ub;

import D1.v;
import Gj.C1150b;
import J3.F;
import Nj.K;
import R8.b;
import android.util.Log;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.e;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.o;
import p457wb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76511a = a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f[] f76512b = {f.V1_5_Allways};

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0836a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76513a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.f82253V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.V1_5_Allways.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.V1_5_Automatic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.f82254V3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f76513a = iArr;
        }
    }

    @Override // p420ub.f
    public final Object a(Request request, Continuation<? super Unit> continuation) {
        Long l;
        String str;
        String str2;
        Long l10 = null;
        String str3 = null;
        boolean z10 = false;
        String str4 = null;
        for (f fVar : this.f76512b) {
            int i10 = C0836a.f76513a[fVar.ordinal()];
            z10 = true;
            if (i10 == 1) {
                l = new Long(F.b());
                str = AppleHeaderName.XAppleMDM;
                str2 = AppleHeaderName.XAppleMD;
            } else if (i10 == 2) {
                ADIInterface.f43113a.getClass();
                l = new Long(ADIInterface.f43118f);
                str = AppleHeaderName.XAppleAMDM;
                str2 = AppleHeaderName.XAppleAMD;
            } else {
                if (i10 == 3) {
                    ADIInterface.f43113a.getClass();
                    new Long(ADIInterface.f43118f);
                    throw new o();
                }
                if (i10 != 4) {
                    throw new n();
                }
                ADIInterface.f43113a.getClass();
                l = new Long(ADIInterface.f43119g);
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
                S8.a aVarA = v.e().h().f64312c.a(l10.longValue());
                byte[] bArr = aVarA.f19182a;
                if (bArr.length != 0) {
                    request.getHeaders().set(str4, new String(e.b(bArr), C1150b.f5517b));
                }
                byte[] bArr2 = aVarA.f19183b;
                if (bArr2.length != 0) {
                    request.getHeaders().set(str3, new String(e.b(bArr2), C1150b.f5517b));
                }
            } catch (b e10) {
                K.c(Log.e(this.f76511a, "anisetteRequest(" + l10 + ") failed with ", e10));
            }
        }
        return Unit.f62964a;
    }

    @Override // p420ub.f
    public final void b(Request request) {
        request.getHeaders().remove(AppleHeaderName.XAppleMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleMD);
        request.getHeaders().remove(AppleHeaderName.XAppleAMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleAMD);
        request.getHeaders().remove(AppleHeaderName.XAppleIMDM);
        request.getHeaders().remove(AppleHeaderName.XAppleIMD);
    }
}
