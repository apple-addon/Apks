package p994zb;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p149Gj.C1708A;
import sb.C23150d;
import sb.InterfaceC23149c;

/* JADX INFO: renamed from: zb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25784l {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Comparable m32201a(Uri uri, AbstractC18775c abstractC18775c) {
        C25783k c25783k;
        if (abstractC18775c instanceof C25783k) {
            c25783k = (C25783k) abstractC18775c;
            int i10 = c25783k.f89277b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25783k.f89277b = i10 - Integer.MIN_VALUE;
            } else {
                c25783k = new C25783k(abstractC18775c);
            }
        } else {
            c25783k = new C25783k(abstractC18775c);
        }
        Object objMo29469a = c25783k.f89276a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25783k.f89277b;
        if (i11 == 0) {
            C8541r.m11034b(objMo29469a);
            Request requestBuild = new Request.Builder().setUri(uri).setMethod(Request.Method.GET).followRedirects(false).build();
            C23150d.b bVar = C23150d.f77308a;
            InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
            c25783k.f89277b = 1;
            objMo29469a = interfaceC23149cM29470a.mo29469a(requestBuild, c25783k);
            if (objMo29469a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo29469a);
        }
        String str = ((Response) objMo29469a).getHeaders().get("location");
        if (str != null && str.length() > 0) {
            return Uri.parse(C1708A.m2880k0(str).toString());
        }
        return null;
    }
}
