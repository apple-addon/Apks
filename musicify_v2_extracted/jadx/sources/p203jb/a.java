package p203jb;

import I.C1273x0;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p457wb.h;
import p496yb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61007a = a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f61008b = c.Idle;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f61009c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f61010d = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: jb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0727a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0727a[] $VALUES;
        public static final EnumC0727a Cancelled;
        public static final EnumC0727a CreateAccount;
        public static final EnumC0727a Failed;
        public static final EnumC0727a UseExisting;

        static {
            EnumC0727a enumC0727a = new EnumC0727a("Failed", 0);
            Failed = enumC0727a;
            EnumC0727a enumC0727a2 = new EnumC0727a("UseExisting", 1);
            UseExisting = enumC0727a2;
            EnumC0727a enumC0727a3 = new EnumC0727a("CreateAccount", 2);
            CreateAccount = enumC0727a3;
            EnumC0727a enumC0727a4 = new EnumC0727a("Cancelled", 3);
            Cancelled = enumC0727a4;
            EnumC0727a[] enumC0727aArr = {enumC0727a, enumC0727a2, enumC0727a3, enumC0727a4};
            $VALUES = enumC0727aArr;
            $ENTRIES = C4609h0.e(enumC0727aArr);
        }

        public EnumC0727a() {
            throw null;
        }

        public static p169hi.a<EnumC0727a> a() {
            return $ENTRIES;
        }

        public static EnumC0727a valueOf(String str) {
            return (EnumC0727a) Enum.valueOf(EnumC0727a.class, str);
        }

        public static EnumC0727a[] values() {
            return (EnumC0727a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f61013c;

        public b() {
            this(null, null, 15);
        }

        public b(String str, String str2, int i10) {
            str = (i10 & 1) != 0 ? "" : str;
            str2 = (i10 & 2) != 0 ? "" : str2;
            boolean z10 = (i10 & 4) == 0;
            this.f61011a = str;
            this.f61012b = str2;
            this.f61013c = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Authenticating;
        public static final c Idle;

        static {
            c cVar = new c("Idle", 0);
            Idle = cVar;
            c cVar2 = new c("Authenticating", 1);
            Authenticating = cVar2;
            c[] cVarArr = {cVar, cVar2};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f61015b;

        static {
            int[] iArr = new int[EnumC0727a.values().length];
            try {
                iArr[EnumC0727a.Cancelled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0727a.CreateAccount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0727a.UseExisting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0727a.Failed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f61014a = iArr;
            int[] iArr2 = new int[AuthenticateStatus.StatusCode.values().length];
            try {
                iArr2[AuthenticateStatus.StatusCode.InvalidCredentials.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.NeedsHSA2VerificationCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.NotAgreedToTerms.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.NotITunesStoreAccount.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.StoreFrontChanged.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.Success.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.Cancelled.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.FailedToStart.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.Unknown.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AuthenticateStatus.StatusCode.NotYetBeenUsedWithAppStore.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            f61015b = iArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:103:0x0205  */
    /* JADX WARN: Code duplicated, block: B:106:0x0218  */
    /* JADX WARN: Code duplicated, block: B:108:0x0222  */
    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:111:0x024b  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:113:0x026b  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x0304  */
    /* JADX WARN: Code duplicated, block: B:137:0x0316  */
    /* JADX WARN: Code duplicated, block: B:145:0x0343  */
    /* JADX WARN: Code duplicated, block: B:148:0x035f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0362  */
    /* JADX WARN: Code duplicated, block: B:151:0x036c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x016e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01da  */
    /* JADX WARN: Code duplicated, block: B:93:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x020d -> B:146:0x035b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x028a -> B:116:0x028d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(p457wb.h r28, p150gi.c r29) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.a.a(wb.h, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
    
        if (r14 == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r14 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(boolean r13, p150gi.c r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.a.b(boolean, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(h hVar, p150gi.c cVar) {
        p203jb.d dVar;
        p496yb.d dVar2;
        String str;
        String str2;
        String str3;
        p496yb.c cVar2;
        ArrayList arrayList;
        p496yb.b bVar;
        p496yb.c cVar3;
        ArrayList arrayList2;
        p496yb.b bVar2;
        p496yb.c cVar4;
        p496yb.c cVar5;
        if (cVar instanceof p203jb.d) {
            dVar = (p203jb.d) cVar;
            int i10 = dVar.f61035d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f61035d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new p203jb.d(this, cVar);
            }
        } else {
            dVar = new p203jb.d(this, cVar);
        }
        Object objF = dVar.f61033b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f61035d;
        try {
            if (i11 == 0) {
                r.b(objF);
                Objects.toString(hVar);
                p496yb.a aVar2 = new p496yb.a();
                Map<String, ? extends Object> map = ((p139g7.b) Oc.c.h().e()).f58655b;
                if (map != null) {
                    aVar2.f85198h = map;
                }
                yb.c.b kind = yb.c.b.Authentication;
                l.g(kind, "kind");
                aVar2.f85191a = kind;
                String str4 = "";
                if (hVar == null || (cVar5 = hVar.f82258a) == null) {
                    str = null;
                } else {
                    str = cVar5.f85195e;
                    if (str == null) {
                        str = "";
                    }
                }
                aVar2.f85195e = str;
                if (hVar == null || (cVar4 = hVar.f82258a) == null) {
                    str2 = "Apple ID Password";
                } else {
                    str2 = cVar4.f85196f;
                    if (str2 == null) {
                        str2 = "";
                    }
                }
                aVar2.f85196f = str2;
                if (hVar == null || (cVar3 = hVar.f82258a) == null || (arrayList2 = cVar3.f85192b) == null || (bVar2 = (p496yb.b) v.e0(0, arrayList2)) == null) {
                    str3 = "Cancel";
                } else {
                    str3 = bVar2.f85187a;
                    if (str3 == null) {
                        str3 = "";
                    }
                }
                p496yb.b bVar3 = new p496yb.b(str3, p496yb.b.EnumC0893b.Cancel, 0);
                ArrayList arrayList3 = aVar2.f85192b;
                arrayList3.add(bVar3);
                if (hVar == null || (cVar2 = hVar.f82258a) == null || (arrayList = cVar2.f85192b) == null || (bVar = (p496yb.b) v.e0(1, arrayList)) == null) {
                    str4 = "Ok";
                } else {
                    String str5 = bVar.f85187a;
                    if (str5 != null) {
                        str4 = str5;
                    }
                }
                arrayList3.add(new p496yb.b(str4, p496yb.b.EnumC0893b.Action, 0));
                p280nb.a aVarE = Oc.c.h().e();
                dVar.f61032a = this;
                dVar.f61035d = 1;
                objF = aVarE.f(aVar2, null, dVar);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = dVar.f61032a;
                r.b(objF);
            }
            dVar2 = (p496yb.d) objF;
            String str6 = this.f61007a;
        } catch (Exception unused) {
            String str7 = this.f61007a;
            dVar2 = new p496yb.d();
            dVar2.f85202c = true;
        }
        if (!dVar2.f85202c) {
            p496yb.b bVar4 = dVar2.f85200a;
            if ((bVar4 != null ? bVar4.f85190d : null) != p496yb.b.EnumC0893b.Cancel) {
                if ((bVar4 != null ? bVar4.f85190d : null) == p496yb.b.EnumC0893b.Action) {
                    LinkedHashMap linkedHashMap = dVar2.f85201b;
                    Object orDefault = linkedHashMap.getOrDefault("password", null);
                    String str8 = orDefault instanceof String ? (String) orDefault : null;
                    Object orDefault2 = linkedHashMap.getOrDefault("username", null);
                    String str9 = orDefault2 instanceof String ? (String) orDefault2 : null;
                    return (str9 == null || str8 == null) ? new b(null, null, 15) : new b(str9, str8, 12);
                }
            }
        }
        return new b(null, null, 11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(C1273x0 c1273x0, p150gi.c cVar) {
        e eVar;
        p308oi.a aVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f61040e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f61040e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objF = eVar.f61038c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f61040e;
        if (i11 == 0) {
            r.b(objF);
            p496yb.a aVar3 = new p496yb.a();
            yb.c.b kind = yb.c.b.HSA2Code;
            l.g(kind, "kind");
            aVar3.f85191a = kind;
            aVar3.f85195e = "Enter Code";
            aVar3.f85196f = "Code";
            p496yb.b bVar = new p496yb.b("Cancel", p496yb.b.EnumC0893b.Cancel, 0);
            ArrayList arrayList = aVar3.f85192b;
            arrayList.add(bVar);
            arrayList.add(new p496yb.b("Ok", p496yb.b.EnumC0893b.Action, 1));
            aVar3.f85193c.add(new e(e.a.Default, 8));
            p280nb.a aVarE = Oc.c.h().e();
            eVar.f61036a = this;
            eVar.f61037b = c1273x0;
            eVar.f61040e = 1;
            objF = aVarE.f(aVar3, null, eVar);
            aVar = c1273x0;
            if (objF == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p308oi.a aVar4 = eVar.f61037b;
            this = eVar.f61036a;
            r.b(objF);
            aVar = aVar4;
        }
        p496yb.d dVar = (p496yb.d) objF;
        String str = this.f61007a;
        if (dVar.f85202c) {
            aVar.invoke();
            return null;
        }
        p496yb.b bVar2 = dVar.f85200a;
        if ((bVar2 != null ? bVar2.f85190d : null) != p496yb.b.EnumC0893b.Cancel) {
            if ((bVar2 != null ? bVar2.f85190d : null) == p496yb.b.EnumC0893b.Action) {
                LinkedHashMap linkedHashMap = dVar.f85201b;
                Objects.toString(linkedHashMap);
                Object orDefault = linkedHashMap.getOrDefault("code", null);
                if (orDefault instanceof String) {
                    return (String) orDefault;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(AuthenticateStatus authenticateStatus, p150gi.c cVar) throws Throwable {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f61044d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f61044d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objG = fVar.f61042b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f61044d;
        if (i11 == 0) {
            r.b(objG);
            String customerMessage = authenticateStatus.getCustomerMessage();
            if (customerMessage == null || customerMessage.length() == 0) {
                return Boolean.TRUE;
            }
            p280nb.a aVarE = Oc.c.h().e();
            p496yb.c cVar2 = new p496yb.c();
            cVar2.f85196f = authenticateStatus.getCustomerMessage();
            p496yb.b bVar = new p496yb.b(aVarE.a("AUTHENTICATE_RETRY_BUTTON_CANCEL"), p496yb.b.EnumC0893b.Cancel, 0);
            ArrayList arrayList = cVar2.f85192b;
            arrayList.add(bVar);
            arrayList.add(new p496yb.b(aVarE.a("AUTHENTICATE_RETRY_BUTTON_RETRY"), p496yb.b.EnumC0893b.Action, 0));
            fVar.f61041a = this;
            fVar.f61044d = 1;
            objG = aVarE.g(cVar2, fVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = fVar.f61041a;
            r.b(objG);
        }
        p496yb.d dVar = (p496yb.d) objG;
        String str = this.f61007a;
        if (dVar.f85202c) {
            return Boolean.TRUE;
        }
        p496yb.b bVar2 = dVar.f85200a;
        if (bVar2 == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(bVar2.f85190d == p496yb.b.EnumC0893b.Cancel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p150gi.c cVar) throws Throwable {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f61047c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f61047c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objG = gVar.f61045a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f61047c;
        if (i11 == 0) {
            r.b(objG);
            p280nb.a aVarE = Oc.c.h().e();
            String strA = aVarE.a("EMPTY_ACCOUNT_BUTTON_USE_EXISTING");
            String strA2 = aVarE.a("EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT");
            String strA3 = aVarE.a("EMPTY_ACCOUNT_BUTTON_CANCEL");
            String strA4 = aVarE.a("EMPTY_ACCOUNT_TITLE");
            p496yb.c cVar2 = new p496yb.c();
            p496yb.c.EnumC0895c style = p496yb.c.EnumC0895c.Vertical;
            l.g(style, "style");
            cVar2.f85199i = style;
            p496yb.b.EnumC0893b enumC0893b = p496yb.b.EnumC0893b.Action;
            p496yb.b bVar = new p496yb.b(strA, enumC0893b, EnumC0727a.UseExisting.ordinal());
            ArrayList arrayList = cVar2.f85192b;
            arrayList.add(bVar);
            arrayList.add(new p496yb.b(strA2, enumC0893b, EnumC0727a.CreateAccount.ordinal()));
            arrayList.add(new p496yb.b(strA3, p496yb.b.EnumC0893b.Cancel, EnumC0727a.Cancelled.ordinal()));
            cVar2.f85196f = strA4;
            gVar.f61047c = 1;
            objG = aVarE.g(cVar2, gVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objG);
        }
        p496yb.d dVar = (p496yb.d) objG;
        if (dVar.f85202c) {
            return EnumC0727a.Cancelled;
        }
        p496yb.b bVar2 = dVar.f85200a;
        return bVar2 != null ? EnumC0727a.a().get(bVar2.f85189c) : EnumC0727a.Failed;
    }
}
