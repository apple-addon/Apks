package p141Gb;

import ai.C8541r;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Gb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1636e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m2738a(AbstractC18775c abstractC18775c) throws Exception {
        C1632a c1632a;
        if (abstractC18775c instanceof C1632a) {
            c1632a = (C1632a) abstractC18775c;
            int i10 = c1632a.f5285b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1632a.f5285b = i10 - Integer.MIN_VALUE;
            } else {
                c1632a = new C1632a(abstractC18775c);
            }
        } else {
            c1632a = new C1632a(abstractC18775c);
        }
        Object objM29616a = c1632a.f5284a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1632a.f5285b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/getPushNotificationSettings";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("v", "2");
            aVarM2628b.m29624g("serviceId", "com.apple.Music");
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1632a.f5285b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1632a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m2739b(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1633b c1633b;
        if (abstractC18775c instanceof C1633b) {
            c1633b = (C1633b) abstractC18775c;
            int i10 = c1633b.f5287b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1633b.f5287b = i10 - Integer.MIN_VALUE;
            } else {
                c1633b = new C1633b(abstractC18775c);
            }
        } else {
            c1633b = new C1633b(abstractC18775c);
        }
        Object objM29616a = c1633b.f5286a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1633b.f5287b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/getRestoreInAppCommand";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("bwc", "true");
            aVarM2628b.m29624g("v", "1");
            aVarM2628b.m29624g("guid", str);
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1633b.f5287b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1633b);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m2740c(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1634c c1634c;
        if (abstractC18775c instanceof C1634c) {
            c1634c = (C1634c) abstractC18775c;
            int i10 = c1634c.f5289b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1634c.f5289b = i10 - Integer.MIN_VALUE;
            } else {
                c1634c = new C1634c(abstractC18775c);
            }
        } else {
            c1634c = new C1634c(abstractC18775c);
        }
        Object objM29616a = c1634c.f5288a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1634c.f5289b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/setPushNotificationSettings";
            aVarM2628b.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVarM2628b.m29619b(bytes);
            aVarM2628b.m29620c("Content-Type", "application/json; charset=UTF-8");
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1634c.f5289b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1634c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m2741d(long j10, AbstractC18775c abstractC18775c, String str) throws Exception {
        C1635d c1635d;
        if (abstractC18775c instanceof C1635d) {
            c1635d = (C1635d) abstractC18775c;
            int i10 = c1635d.f5291b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1635d.f5291b = i10 - Integer.MIN_VALUE;
            } else {
                c1635d = new C1635d(abstractC18775c);
            }
        } else {
            c1635d = new C1635d(abstractC18775c);
        }
        Object objM29616a = c1635d.f5290a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1635d.f5291b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/getSyncInAppCommand";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER, String.valueOf(j10));
            aVarM2628b.m29624g("bwc", "true");
            aVarM2628b.m29624g("v", "1");
            aVarM2628b.m29624g("guid", str);
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1635d.f5291b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1635d);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b.bodyAsString();
    }
}
