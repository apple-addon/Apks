package p713jb;

import ai.C8537n;
import ai.C8541r;
import android.util.Log;
import bi.C10083v;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p170I.C2162x0;
import p292Nj.C4060K;
import p306Oc.C4446c;
import p655g7.C18684b;
import p679hi.InterfaceC18961a;
import p779nb.AbstractC20779a;
import p803oi.InterfaceC21222a;
import p931wb.C24657h;
import p974yb.C25369a;
import p974yb.C25370b;
import p974yb.C25371c;
import p974yb.C25372d;
import p974yb.C25373e;

/* JADX INFO: renamed from: jb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19476a {

    /* JADX INFO: renamed from: a */
    public final String f62595a = C19476a.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public c f62596b = c.Idle;

    /* JADX INFO: renamed from: c */
    public String f62597c = "";

    /* JADX INFO: renamed from: d */
    public String f62598d = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: jb.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Cancelled;
        public static final a CreateAccount;
        public static final a Failed;
        public static final a UseExisting;

        static {
            a aVar = new a("Failed", 0);
            Failed = aVar;
            a aVar2 = new a("UseExisting", 1);
            UseExisting = aVar2;
            a aVar3 = new a("CreateAccount", 2);
            CreateAccount = aVar3;
            a aVar4 = new a("Cancelled", 3);
            Cancelled = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC18961a<a> m25838a() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: jb.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f62599a;

        /* JADX INFO: renamed from: b */
        public final String f62600b;

        /* JADX INFO: renamed from: c */
        public final boolean f62601c;

        public b() {
            this(null, null, 15);
        }

        public b(String str, String str2, int i10) {
            str = (i10 & 1) != 0 ? "" : str;
            str2 = (i10 & 2) != 0 ? "" : str2;
            boolean z10 = (i10 & 4) == 0;
            this.f62599a = str;
            this.f62600b = str2;
            this.f62601c = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: jb.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    /* JADX INFO: renamed from: jb.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f62602a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f62603b;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Cancelled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CreateAccount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.UseExisting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.Failed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f62602a = iArr;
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
            f62603b = iArr2;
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
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m25832a(p931wb.C24657h r28, gi.AbstractC18775c r29) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p713jb.C19476a.m25832a(wb.h, gi.c):java.lang.Object");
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25833b(boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C19478c c19478c;
        ErrorCode errorCode;
        a aVar;
        int i10;
        if (abstractC18775c instanceof C19478c) {
            c19478c = (C19478c) abstractC18775c;
            int i11 = c19478c.f62620e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19478c.f62620e = i11 - Integer.MIN_VALUE;
            } else {
                c19478c = new C19478c(this, abstractC18775c);
            }
        } else {
            c19478c = new C19478c(this, abstractC18775c);
        }
        Object objM25837f = c19478c.f62618c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c19478c.f62620e;
        if (i12 != 0) {
            if (i12 == 1) {
                ErrorCode errorCode2 = c19478c.f62617b;
                C19476a c19476a = c19478c.f62616a;
                C8541r.m11034b(objM25837f);
                errorCode = errorCode2;
                this = c19476a;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c19478c.f62616a;
                C8541r.m11034b(objM25837f);
            }
            errorCode = (ErrorCode) objM25837f;
            this.f62596b = c.Idle;
            return errorCode;
        }
        C8541r.m11034b(objM25837f);
        errorCode = new ErrorCode(Error.NotImplemented, (String) null, (Integer) null, 6, (C19976g) null);
        c cVar = this.f62596b;
        c cVar2 = c.Authenticating;
        if (cVar == cVar2) {
            return new ErrorCode(Error.AuthInProgress, (String) null, (Integer) null, 6, (C19976g) null);
        }
        C4446c.m6770h().m26780e().mo24814b(AbstractC20779a.a.Authenticating);
        this.f62596b = cVar2;
        if (z10 || C0767v.m1394e().m26791a().activeAccount() != null) {
            aVar = a.UseExisting;
            i10 = d.f62602a[aVar.ordinal()];
            if (i10 != 1) {
                errorCode = new ErrorCode(Error.AuthCancelled, (String) null, (Integer) null, 6, (C19976g) null);
            } else if (i10 != 2) {
                errorCode = new ErrorCode(Error.AuthCreateAccount, (String) null, (Integer) null, 6, (C19976g) null);
            } else if (i10 != 3) {
                c19478c.f62616a = this;
                c19478c.f62617b = null;
                c19478c.f62620e = 2;
                objM25837f = this.m25832a(null, c19478c);
            } else {
                if (i10 == 4) {
                    throw new C8537n();
                }
                C4060K.m6151c(Log.e(this.f62595a, "Create/Login dialog failed."));
            }
            this.f62596b = c.Idle;
            return errorCode;
        }
        c19478c.f62616a = this;
        c19478c.f62617b = errorCode;
        c19478c.f62620e = 1;
        objM25837f = m25837f(c19478c);
        return enumC18475a;
        aVar = (a) objM25837f;
        i10 = d.f62602a[aVar.ordinal()];
        if (i10 != 1) {
            errorCode = new ErrorCode(Error.AuthCancelled, (String) null, (Integer) null, 6, (C19976g) null);
        } else if (i10 != 2) {
            errorCode = new ErrorCode(Error.AuthCreateAccount, (String) null, (Integer) null, 6, (C19976g) null);
        } else if (i10 != 3) {
            c19478c.f62616a = this;
            c19478c.f62617b = null;
            c19478c.f62620e = 2;
            objM25837f = this.m25832a(null, c19478c);
        } else {
            if (i10 == 4) {
                throw new C8537n();
            }
            C4060K.m6151c(Log.e(this.f62595a, "Create/Login dialog failed."));
        }
        this.f62596b = c.Idle;
        return errorCode;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m25834c(C24657h c24657h, AbstractC18775c abstractC18775c) {
        C19479d c19479d;
        C25372d c25372d;
        String str;
        String str2;
        String str3;
        C25371c c25371c;
        ArrayList arrayList;
        C25370b c25370b;
        C25371c c25371c2;
        ArrayList arrayList2;
        C25370b c25370b2;
        C25371c c25371c3;
        C25371c c25371c4;
        if (abstractC18775c instanceof C19479d) {
            c19479d = (C19479d) abstractC18775c;
            int i10 = c19479d.f62624d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19479d.f62624d = i10 - Integer.MIN_VALUE;
            } else {
                c19479d = new C19479d(this, abstractC18775c);
            }
        } else {
            c19479d = new C19479d(this, abstractC18775c);
        }
        Object objM27367f = c19479d.f62622b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19479d.f62624d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM27367f);
                Objects.toString(c24657h);
                C25369a c25369a = new C25369a();
                Map<String, ? extends Object> map = ((C18684b) C4446c.m6770h().m26780e()).f60210b;
                if (map != null) {
                    c25369a.f87091h = map;
                }
                C25371c.b kind = C25371c.b.Authentication;
                C19981l.m26525g(kind, "kind");
                c25369a.f87084a = kind;
                String str4 = "";
                if (c24657h == null || (c25371c4 = c24657h.f84102a) == null) {
                    str = null;
                } else {
                    str = c25371c4.f87088e;
                    if (str == null) {
                        str = "";
                    }
                }
                c25369a.f87088e = str;
                if (c24657h == null || (c25371c3 = c24657h.f84102a) == null) {
                    str2 = "Apple ID Password";
                } else {
                    str2 = c25371c3.f87089f;
                    if (str2 == null) {
                        str2 = "";
                    }
                }
                c25369a.f87089f = str2;
                if (c24657h == null || (c25371c2 = c24657h.f84102a) == null || (arrayList2 = c25371c2.f87085b) == null || (c25370b2 = (C25370b) C10083v.m14449e0(0, arrayList2)) == null) {
                    str3 = "Cancel";
                } else {
                    str3 = c25370b2.f87080a;
                    if (str3 == null) {
                        str3 = "";
                    }
                }
                C25370b c25370b3 = new C25370b(str3, C25370b.b.Cancel, 0);
                ArrayList arrayList3 = c25369a.f87085b;
                arrayList3.add(c25370b3);
                if (c24657h == null || (c25371c = c24657h.f84102a) == null || (arrayList = c25371c.f87085b) == null || (c25370b = (C25370b) C10083v.m14449e0(1, arrayList)) == null) {
                    str4 = "Ok";
                } else {
                    String str5 = c25370b.f87080a;
                    if (str5 != null) {
                        str4 = str5;
                    }
                }
                arrayList3.add(new C25370b(str4, C25370b.b.Action, 0));
                AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
                c19479d.f62621a = this;
                c19479d.f62624d = 1;
                objM27367f = abstractC20779aM26780e.m27367f(c25369a, null, c19479d);
                if (objM27367f == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c19479d.f62621a;
                C8541r.m11034b(objM27367f);
            }
            c25372d = (C25372d) objM27367f;
            String str6 = this.f62595a;
        } catch (Exception unused) {
            String str7 = this.f62595a;
            c25372d = new C25372d();
            c25372d.f87095c = true;
        }
        if (!c25372d.f87095c) {
            C25370b c25370b4 = c25372d.f87093a;
            if ((c25370b4 != null ? c25370b4.f87083d : null) != C25370b.b.Cancel) {
                if ((c25370b4 != null ? c25370b4.f87083d : null) == C25370b.b.Action) {
                    LinkedHashMap linkedHashMap = c25372d.f87094b;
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
    /* JADX INFO: renamed from: d */
    public final Object m25835d(C2162x0 c2162x0, AbstractC18775c abstractC18775c) {
        C19480e c19480e;
        InterfaceC21222a interfaceC21222a;
        if (abstractC18775c instanceof C19480e) {
            c19480e = (C19480e) abstractC18775c;
            int i10 = c19480e.f62629e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19480e.f62629e = i10 - Integer.MIN_VALUE;
            } else {
                c19480e = new C19480e(this, abstractC18775c);
            }
        } else {
            c19480e = new C19480e(this, abstractC18775c);
        }
        Object objM27367f = c19480e.f62627c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19480e.f62629e;
        if (i11 == 0) {
            C8541r.m11034b(objM27367f);
            C25369a c25369a = new C25369a();
            C25371c.b kind = C25371c.b.HSA2Code;
            C19981l.m26525g(kind, "kind");
            c25369a.f87084a = kind;
            c25369a.f87088e = "Enter Code";
            c25369a.f87089f = "Code";
            C25370b c25370b = new C25370b("Cancel", C25370b.b.Cancel, 0);
            ArrayList arrayList = c25369a.f87085b;
            arrayList.add(c25370b);
            arrayList.add(new C25370b("Ok", C25370b.b.Action, 1));
            c25369a.f87086c.add(new C25373e(C25373e.a.Default, 8));
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            c19480e.f62625a = this;
            c19480e.f62626b = c2162x0;
            c19480e.f62629e = 1;
            objM27367f = abstractC20779aM26780e.m27367f(c25369a, null, c19480e);
            interfaceC21222a = c2162x0;
            if (objM27367f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC21222a interfaceC21222a2 = c19480e.f62626b;
            this = c19480e.f62625a;
            C8541r.m11034b(objM27367f);
            interfaceC21222a = interfaceC21222a2;
        }
        C25372d c25372d = (C25372d) objM27367f;
        String str = this.f62595a;
        if (c25372d.f87095c) {
            interfaceC21222a.invoke();
            return null;
        }
        C25370b c25370b2 = c25372d.f87093a;
        if ((c25370b2 != null ? c25370b2.f87083d : null) != C25370b.b.Cancel) {
            if ((c25370b2 != null ? c25370b2.f87083d : null) == C25370b.b.Action) {
                LinkedHashMap linkedHashMap = c25372d.f87094b;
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
    /* JADX INFO: renamed from: e */
    public final Object m25836e(AuthenticateStatus authenticateStatus, AbstractC18775c abstractC18775c) throws Throwable {
        C19481f c19481f;
        if (abstractC18775c instanceof C19481f) {
            c19481f = (C19481f) abstractC18775c;
            int i10 = c19481f.f62633d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19481f.f62633d = i10 - Integer.MIN_VALUE;
            } else {
                c19481f = new C19481f(this, abstractC18775c);
            }
        } else {
            c19481f = new C19481f(this, abstractC18775c);
        }
        Object objM27368g = c19481f.f62631b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19481f.f62633d;
        if (i11 == 0) {
            C8541r.m11034b(objM27368g);
            String customerMessage = authenticateStatus.getCustomerMessage();
            if (customerMessage == null || customerMessage.length() == 0) {
                return Boolean.TRUE;
            }
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            C25371c c25371c = new C25371c();
            c25371c.f87089f = authenticateStatus.getCustomerMessage();
            C25370b c25370b = new C25370b(abstractC20779aM26780e.mo24813a("AUTHENTICATE_RETRY_BUTTON_CANCEL"), C25370b.b.Cancel, 0);
            ArrayList arrayList = c25371c.f87085b;
            arrayList.add(c25370b);
            arrayList.add(new C25370b(abstractC20779aM26780e.mo24813a("AUTHENTICATE_RETRY_BUTTON_RETRY"), C25370b.b.Action, 0));
            c19481f.f62630a = this;
            c19481f.f62633d = 1;
            objM27368g = abstractC20779aM26780e.m27368g(c25371c, c19481f);
            if (objM27368g == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c19481f.f62630a;
            C8541r.m11034b(objM27368g);
        }
        C25372d c25372d = (C25372d) objM27368g;
        String str = this.f62595a;
        if (c25372d.f87095c) {
            return Boolean.TRUE;
        }
        C25370b c25370b2 = c25372d.f87093a;
        if (c25370b2 == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(c25370b2.f87083d == C25370b.b.Cancel);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m25837f(AbstractC18775c abstractC18775c) throws Throwable {
        C19482g c19482g;
        if (abstractC18775c instanceof C19482g) {
            c19482g = (C19482g) abstractC18775c;
            int i10 = c19482g.f62636c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19482g.f62636c = i10 - Integer.MIN_VALUE;
            } else {
                c19482g = new C19482g(this, abstractC18775c);
            }
        } else {
            c19482g = new C19482g(this, abstractC18775c);
        }
        Object objM27368g = c19482g.f62634a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19482g.f62636c;
        if (i11 == 0) {
            C8541r.m11034b(objM27368g);
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            String strMo24813a = abstractC20779aM26780e.mo24813a("EMPTY_ACCOUNT_BUTTON_USE_EXISTING");
            String strMo24813a2 = abstractC20779aM26780e.mo24813a("EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT");
            String strMo24813a3 = abstractC20779aM26780e.mo24813a("EMPTY_ACCOUNT_BUTTON_CANCEL");
            String strMo24813a4 = abstractC20779aM26780e.mo24813a("EMPTY_ACCOUNT_TITLE");
            C25371c c25371c = new C25371c();
            C25371c.c style = C25371c.c.Vertical;
            C19981l.m26525g(style, "style");
            c25371c.f87092i = style;
            C25370b.b bVar = C25370b.b.Action;
            C25370b c25370b = new C25370b(strMo24813a, bVar, a.UseExisting.ordinal());
            ArrayList arrayList = c25371c.f87085b;
            arrayList.add(c25370b);
            arrayList.add(new C25370b(strMo24813a2, bVar, a.CreateAccount.ordinal()));
            arrayList.add(new C25370b(strMo24813a3, C25370b.b.Cancel, a.Cancelled.ordinal()));
            c25371c.f87089f = strMo24813a4;
            c19482g.f62636c = 1;
            objM27368g = abstractC20779aM26780e.m27368g(c25371c, c19482g);
            if (objM27368g == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM27368g);
        }
        C25372d c25372d = (C25372d) objM27368g;
        if (c25372d.f87095c) {
            return a.Cancelled;
        }
        C25370b c25370b2 = c25372d.f87093a;
        return c25370b2 != null ? a.m25838a().get(c25370b2.f87082c) : a.Failed;
    }
}
