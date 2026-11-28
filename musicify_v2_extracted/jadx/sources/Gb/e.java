package Gb;

import G4.C1138f;
import Gj.C1150b;
import H1.n;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.storeapi.modelprivate.Request;
import kotlin.jvm.internal.l;
import p020ai.r;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f5247b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f5247b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object objA = aVar.f5246a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f5247b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/getPushNotificationSettings";
            aVarB.e(Request.Method.GET);
            aVarB.g("v", "2");
            aVarB.g("serviceId", "com.apple.Music");
            p400tb.b bVarA = aVarB.a();
            aVar.f5247b = 1;
            objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        return fVar.f76211b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(String str, p150gi.c cVar) throws Exception {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f5249b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f5249b = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar);
            }
        } else {
            bVar = new b(cVar);
        }
        Object objA = bVar.f5248a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f5249b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/getRestoreInAppCommand";
            aVarB.e(Request.Method.GET);
            aVarB.g("bwc", "true");
            aVarB.g("v", "1");
            aVarB.g("guid", str);
            p400tb.b bVarA = aVarB.a();
            bVar.f5249b = 1;
            objA = p400tb.c.a(bVarA, bVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        return fVar.f76211b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(String str, p150gi.c cVar) throws Exception {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f5251b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f5251b = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f5250a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f5251b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/setPushNotificationSettings";
            aVarB.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVarB.b(bytes);
            aVarB.c("Content-Type", "application/json; charset=UTF-8");
            p400tb.b bVarA = aVarB.a();
            cVar2.f5251b = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        return fVar.f76211b.bodyAsString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(long j10, p150gi.c cVar, String str) throws Exception {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f5253b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f5253b = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objA = dVar.f5252a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f5253b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/getSyncInAppCommand";
            aVarB.e(Request.Method.GET);
            aVarB.g(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_SERIALNUMBER, String.valueOf(j10));
            aVarB.g("bwc", "true");
            aVarB.g("v", "1");
            aVarB.g("guid", str);
            p400tb.b bVarA = aVarB.a();
            dVar.f5253b = 1;
            objA = p400tb.c.a(bVarA, dVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        return fVar.f76211b.bodyAsString();
    }
}
