package Hb;

import G4.C1135c;
import Gj.C1150b;
import J3.F;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.responses.MachineDataProvisioningStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import java.util.LinkedHashMap;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p457wb.f fVar, byte[] bArr, p150gi.c cVar) throws p400tb.g, IOException {
        o oVar;
        long jB;
        MachineDataProvisioningStatus.Companion companion;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f6208c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f6208c = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(cVar);
            }
        } else {
            oVar = new o(cVar);
        }
        Object objA = oVar.f6207b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f6208c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            p457wb.f fVar2 = p457wb.f.f82253V1;
            String str = fVar == fVar2 ? "md-finish-provisioning" : "amd-finish-provisioning";
            MachineDataProvisioningStatus.Companion companion2 = MachineDataProvisioningStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = str;
            aVar2.f76192d = false;
            aVar2.f76196h = new n();
            aVar2.c("Content-Type", AppleHeaderName.ContentTypePlist);
            if (fVar == fVar2) {
                jB = F.b();
            } else if (fVar == p457wb.f.f82254V3) {
                ADIInterface.f43113a.getClass();
                jB = ADIInterface.f43119g;
            } else {
                ADIInterface.f43113a.getClass();
                jB = ADIInterface.f43118f;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (bArr.length != 0) {
                linkedHashMap.put("clientData", new String(com.apple.android.music.storeapi.bplist.e.b(bArr), C1150b.f5517b));
            }
            String strA = C5335f0.z().a().a();
            if (strA.length() <= 0) {
                strA = null;
            }
            if (strA != null) {
                linkedHashMap.put("guid", strA);
            }
            if (fVar == fVar2) {
                linkedHashMap.put("dsID", Long.valueOf(jB));
                com.apple.android.music.foothill.impl.e eVar = D1.v.e().h().f64311b;
                ADIInterface.f43113a.getClass();
                byte[] bArrG = eVar.g((int) ADIInterface.f43121i, jB);
                if (bArrG != null && bArrG.length > 0) {
                    linkedHashMap.put("kbsync", bArrG);
                }
            }
            com.apple.android.music.storeapi.bplist.a aVar3 = new com.apple.android.music.storeapi.bplist.a();
            aVar3.a(linkedHashMap);
            String strA2 = com.apple.android.music.storeapi.bplist.i.a(aVar3);
            kotlin.jvm.internal.l.d(strA2);
            p400tb.b bVarD = C1135c.d(strA2, C1150b.f5517b, "getBytes(...)", aVar2);
            oVar.f6206a = companion2;
            oVar.f6208c = 1;
            objA = p400tb.c.a(bVarD, oVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = oVar.f6206a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar3 = (p400tb.f) objA;
        H1.n.i(fVar3);
        return companion.toMachineDataProvisioningStatus(fVar3);
    }
}
