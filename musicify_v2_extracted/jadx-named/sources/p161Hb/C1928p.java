package p161Hb;

import ai.C8541r;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0767v;
import p134G4.C1521c;
import p149Gj.C1711b;
import p152H1.C1878n;
import p195J3.C2454F;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;
import p931wb.EnumC24655f;

/* JADX INFO: renamed from: Hb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1928p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3221a(EnumC24655f enumC24655f, byte[] bArr, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C1927o c1927o;
        long jM3864b;
        MachineDataProvisioningStatus.Companion companion;
        if (abstractC18775c instanceof C1927o) {
            c1927o = (C1927o) abstractC18775c;
            int i10 = c1927o.f6262c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1927o.f6262c = i10 - Integer.MIN_VALUE;
            } else {
                c1927o = new C1927o(abstractC18775c);
            }
        } else {
            c1927o = new C1927o(abstractC18775c);
        }
        Object objM29616a = c1927o.f6261b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1927o.f6262c;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            EnumC24655f enumC24655f2 = EnumC24655f.f84097V1;
            String str = enumC24655f == enumC24655f2 ? "md-finish-provisioning" : "amd-finish-provisioning";
            MachineDataProvisioningStatus.Companion companion2 = MachineDataProvisioningStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = str;
            aVar.f77937d = false;
            aVar.f77941h = new C1926n();
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            if (enumC24655f == enumC24655f2) {
                jM3864b = C2454F.m3864b();
            } else if (enumC24655f == EnumC24655f.f84098V3) {
                ADIInterface.f44327a.getClass();
                jM3864b = ADIInterface.f44333g;
            } else {
                ADIInterface.f44327a.getClass();
                jM3864b = ADIInterface.f44332f;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (bArr.length != 0) {
                linkedHashMap.put("clientData", new String(C15329e.m19205b(bArr), C1711b.f5563b));
            }
            String strM16345a = C20236f0.m26744z().m6894a().m16345a();
            if (strM16345a.length() <= 0) {
                strM16345a = null;
            }
            if (strM16345a != null) {
                linkedHashMap.put("guid", strM16345a);
            }
            if (enumC24655f == enumC24655f2) {
                linkedHashMap.put("dsID", Long.valueOf(jM3864b));
                C12383e c12383e = C0767v.m1394e().m26796h().f65953b;
                ADIInterface.f44327a.getClass();
                byte[] bArrM16352g = c12383e.m16352g((int) ADIInterface.f44335i, jM3864b);
                if (bArrM16352g != null && bArrM16352g.length > 0) {
                    linkedHashMap.put("kbsync", bArrM16352g);
                }
            }
            C15325a c15325a = new C15325a();
            c15325a.m19187a(linkedHashMap);
            String strM19208a = C15333i.m19208a(c15325a);
            C19981l.m26522d(strM19208a);
            C23309b c23309bM2624d = C1521c.m2624d(strM19208a, C1711b.f5563b, "getBytes(...)", aVar);
            c1927o.f6260a = companion2;
            c1927o.f6262c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1927o);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c1927o.f6260a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toMachineDataProvisioningStatus(c23313f);
    }
}
