package p796ob;

import ai.C8541r;
import com.apple.android.music.foothill.impl.C12380b;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.model.responses.p1004private.FpdiInitStatus;
import com.apple.android.music.storeapi.model.responses.p1004private.FpdiSetupStatus;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.annotation.Cast;
import p149Gj.C1711b;
import p152H1.C1865a;
import p161Hb.C1923k;
import p161Hb.C1925m;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p326Pb.C4603e;
import p365R8.C5043b;
import p365R8.EnumC5042a;
import p386S8.EnumC5753b;
import p386S8.EnumC5754c;
import p386S8.EnumC5755d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: ob.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21169b implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final C12380b f68920a;

    /* JADX INFO: renamed from: b */
    public final a f68921b;

    /* JADX INFO: renamed from: c */
    public final String f68922c;

    /* JADX INFO: renamed from: d */
    public FPDIInterface.FPDIContextRef f68923d;

    /* JADX INFO: renamed from: e */
    public b f68924e;

    /* JADX INFO: renamed from: f */
    public volatile Exception f68925f;

    /* JADX INFO: renamed from: g */
    public final C8348c f68926g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ob.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Basic;
        public static final a Basic_Prime;
        public static final a Full;

        static {
            a aVar = new a("Basic", 0);
            Basic = aVar;
            a aVar2 = new a("Full", 1);
            Full = aVar2;
            a aVar3 = new a("Basic_Prime", 2);
            Basic_Prime = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ob.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Established;
        public static final b Invalid;

        static {
            b bVar = new b("Invalid", 0);
            Invalid = bVar;
            b bVar2 = new b("Established", 1);
            Established = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public C21169b(C12380b c12380b, a sessionType) {
        C19981l.m26525g(sessionType, "sessionType");
        this.f68920a = c12380b;
        this.f68921b = sessionType;
        this.f68922c = C21169b.class.getSimpleName();
        this.f68924e = b.Invalid;
        this.f68926g = C8349d.m10877a();
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C21168a(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015c, code lost:
    
        if (r15 == r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m27863a(a aVar, AbstractC18775c abstractC18775c) {
        C21170c c21170c;
        Exception exc;
        C21169b c21169b;
        FPDIInterface.FPDIContextRef session;
        ?? r13;
        if (abstractC18775c instanceof C21170c) {
            c21170c = (C21170c) abstractC18775c;
            int i10 = c21170c.f68931e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21170c.f68931e = i10 - Integer.MIN_VALUE;
            } else {
                c21170c = new C21170c(this, abstractC18775c);
            }
        } else {
            c21170c = new C21170c(this, abstractC18775c);
        }
        Object objM3220a = c21170c.f68929c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21170c.f68931e;
        if (i11 != 0) {
            try {
                if (i11 == 1) {
                    FPDIInterface.FPDIContextRef fPDIContextRef = c21170c.f68928b;
                    C21169b c21169b2 = c21170c.f68927a;
                    C8541r.m11034b(objM3220a);
                    session = fPDIContextRef;
                    r13 = c21169b2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    FPDIInterface.FPDIContextRef fPDIContextRef2 = c21170c.f68928b;
                    C21169b c21169b3 = c21170c.f68927a;
                    C8541r.m11034b(objM3220a);
                    session = fPDIContextRef2;
                    this = c21169b3;
                }
                byte[] bytes = ((FpdiSetupStatus) objM3220a).getData().getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                byte[] bArrM19204a = C15329e.m19204a(bytes);
                C12380b c12380b = this.f68920a;
                C19981l.m26522d(bArrM19204a);
                C19981l.m26525g(session, "session");
                C1865a.m3098n(FPDIInterface.f44337a.FPDISetup(session, bArrM19204a, bArrM19204a.length));
                this.f68924e = b.Established;
                this.f68925f = null;
            } catch (Exception e10) {
                exc = e10;
                c21169b = aVar;
                String str = c21169b.f68922c;
                c21169b.f68925f = exc;
                FirebaseCrashlytics.getInstance().recordException(new C5043b(EnumC5042a.Failed, "Failed to establish the FPDI session!", null, exc, 4));
                c21169b.close();
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(objM3220a);
        Objects.toString(aVar);
        try {
            close();
            Unit unit = Unit.f64582a;
        } catch (Exception unused) {
        }
        try {
            FPDIInterface.FPDIAttrRef fPDIAttrRef = new FPDIInterface.FPDIAttrRef();
            FPDIInterface.FPDIContextRef fPDIContextRef3 = new FPDIInterface.FPDIContextRef();
            this.f68923d = fPDIContextRef3;
            a aVar2 = a.Full;
            if (aVar == aVar2) {
                final C12380b c12380b2 = this.f68920a;
                FPDIInterface.FPDIFunctionPointers fPDIFunctionPointers = new FPDIInterface.FPDIFunctionPointers();
                fPDIFunctionPointers.getPlatformID(new FPDIInterface.FPDIFunctionPointers.PlatformIDCallback() { // from class: com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$1
                    @Override // com.apple.android.music.foothill.javanative.FPDIInterface.FPDIFunctionPointers.PlatformIDCallback
                    public int call(@Cast({"UInt8 *"}) BytePointer uniqueId, IntPointer uniqueIdLength) {
                        int i12;
                        C19981l.m26525g(uniqueIdLength, "uniqueIdLength");
                        C12380b c12380b3 = c12380b2;
                        String str2 = c12380b3.f44319c;
                        try {
                            byte[] bArrM24818a = c12380b3.f44317a.m24818a();
                            i12 = 0;
                            if (uniqueId != null) {
                                uniqueId.put(bArrM24818a, 0, bArrM24818a.length);
                            }
                            uniqueIdLength.put(bArrM24818a.length);
                            String str3 = c12380b2.f44319c;
                        } catch (Exception e11) {
                            String str4 = c12380b2.f44319c;
                            e11.getMessage();
                            FirebaseCrashlytics.getInstance().recordException(new C5043b(EnumC5042a.Failed, "Failed to get platform ID", null, e11, 4));
                            i12 = -1;
                        }
                        String str5 = c12380b2.f44319c;
                        return i12;
                    }
                });
                fPDIFunctionPointers.getDRMLicenseChallenge(new FPDIInterface.FPDIFunctionPointers.DRMLicenseChallengeCallback() { // from class: com.apple.android.music.foothill.impl.FPDIImpl$FPDIPlatformInit$2
                    @Override // com.apple.android.music.foothill.javanative.FPDIInterface.FPDIFunctionPointers.DRMLicenseChallengeCallback
                    public int call(BytePointer pushBox, int pushBoxSize, BytePointer drmLicenseChallenge, IntPointer drmLicenseChallengeSize) {
                        int i12;
                        C19981l.m26525g(drmLicenseChallengeSize, "drmLicenseChallengeSize");
                        C12380b c12380b3 = c12380b2;
                        String str2 = c12380b3.f44319c;
                        long j10 = pushBoxSize;
                        try {
                            if (pushBox != null) {
                                byte[] bArrM24301a = c12380b3.f44318b.m24301a(C4603e.m6905f(pushBox, j10));
                                i12 = 0;
                                if (drmLicenseChallenge != null) {
                                    drmLicenseChallenge.put(bArrM24301a, 0, bArrM24301a.length);
                                }
                                drmLicenseChallengeSize.put(bArrM24301a.length);
                            } else {
                                FirebaseCrashlytics.getInstance().recordException(new C5043b(EnumC5042a.Failed, "Null PSSH Box", null, null, 12));
                                i12 = -1;
                            }
                        } catch (Exception e11) {
                            String str3 = c12380b2.f44319c;
                            e11.getMessage();
                            FirebaseCrashlytics.getInstance().recordException(new C5043b(EnumC5042a.Failed, "License request failed", null, e11, 4));
                        }
                        String str4 = c12380b2.f44319c;
                        return i12;
                    }
                });
                C1865a.m3098n(FPDIInterface.f44337a.FPDIPlatformInit(fPDIFunctionPointers));
            }
            FPDIInterface.Companion companion = FPDIInterface.f44337a;
            C1865a.m3098n(companion.FPDIAttrInit(fPDIAttrRef));
            EnumC5755d privacyLevel = EnumC5755d.Low;
            C19981l.m26525g(privacyLevel, "privacyLevel");
            C1865a.m3098n(companion.FPDIAttrSetPrivacyLevel(fPDIAttrRef, privacyLevel.m8304a()));
            EnumC5753b attestationMode = aVar == aVar2 ? EnumC5753b.Full : EnumC5753b.Basic;
            C19981l.m26525g(attestationMode, "attestationMode");
            C1865a.m3098n(companion.FPDIAttrSetAttestationMode(fPDIAttrRef, attestationMode.m8302a()));
            if (aVar == a.Basic_Prime) {
                EnumC5754c primeMode = EnumC5754c.Twenty;
                C19981l.m26525g(primeMode, "primeMode");
                C1865a.m3098n(companion.FPDIAttrSetPrimeMode(fPDIAttrRef, primeMode.m8303a()));
            }
            BytePointer bytePointer = new BytePointer();
            IntPointer intPointer = new IntPointer(1);
            C1865a.m3098n(companion.FPDICreate(fPDIContextRef3, fPDIAttrRef, bytePointer, intPointer));
            byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
            companion.FPDIDataDestroy(bytePointer);
            C1865a.m3098n(companion.FPDIAttrDestroy(fPDIAttrRef));
            PrivateStoreApi.Companion companion2 = PrivateStoreApi.INSTANCE;
            c21170c.f68927a = this;
            c21170c.f68928b = fPDIContextRef3;
            c21170c.f68931e = 1;
            objM3220a = C1923k.m3219a(bArrM6905f, c21170c);
            if (objM3220a != enumC18475a) {
                session = fPDIContextRef3;
                this = this;
            }
            return enumC18475a;
        } catch (Exception e11) {
            exc = e11;
            c21169b = this;
            String str2 = c21169b.f68922c;
            c21169b.f68925f = exc;
            FirebaseCrashlytics.getInstance().recordException(new C5043b(EnumC5042a.Failed, "Failed to establish the FPDI session!", null, exc, 4));
            c21169b.close();
        }
        byte[] bytes2 = ((FpdiInitStatus) objM3220a).getData().getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes2, "getBytes(...)");
        byte[] bArrM19204a2 = C15329e.m19204a(bytes2);
        C12380b c12380b3 = r13.f68920a;
        C19981l.m26522d(bArrM19204a2);
        C19981l.m26525g(session, "session");
        BytePointer bytePointer2 = new BytePointer();
        IntPointer intPointer2 = new IntPointer(0);
        FPDIInterface.Companion companion3 = FPDIInterface.f44337a;
        C1865a.m3098n(companion3.FPDIInit(session, bArrM19204a2, bArrM19204a2.length, bytePointer2, intPointer2));
        byte[] bArrM6905f2 = C4603e.m6905f(bytePointer2, intPointer2.get());
        companion3.FPDIDataDestroy(bytePointer2);
        PrivateStoreApi.Companion companion4 = PrivateStoreApi.INSTANCE;
        c21170c.f68927a = r13;
        c21170c.f68928b = session;
        c21170c.f68931e = 2;
        objM3220a = C1925m.m3220a(bArrM6905f2, c21170c);
        this = r13;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: Exception -> 0x008c, all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:31:0x0078, B:32:0x0081, B:34:0x0085), top: B:52:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: b */
    public final Serializable m27864b(byte[] bArr, AbstractC18775c abstractC18775c) throws Throwable {
        C21171d c21171d;
        InterfaceC8346a interfaceC8346a;
        C21169b c21169b;
        InterfaceC8346a interfaceC8346a2;
        ?? M16342a;
        FPDIInterface.FPDIContextRef fPDIContextRef;
        if (abstractC18775c instanceof C21171d) {
            c21171d = (C21171d) abstractC18775c;
            int i10 = c21171d.f68937f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21171d.f68937f = i10 - Integer.MIN_VALUE;
            } else {
                c21171d = new C21171d(this, abstractC18775c);
            }
        } else {
            c21171d = new C21171d(this, abstractC18775c);
        }
        Object obj = c21171d.f68935d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21171d.f68937f;
        try {
            try {
                try {
                    if (i11 == 0) {
                        C8541r.m11034b(obj);
                        c21171d.f68932a = this;
                        c21171d.f68933b = bArr;
                        interfaceC8346a = this.f68926g;
                        c21171d.f68934c = interfaceC8346a;
                        c21171d.f68937f = 1;
                        if (interfaceC8346a.mo10873a(c21171d) != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i11 == 1) {
                        InterfaceC8346a interfaceC8346a3 = c21171d.f68934c;
                        bArr = c21171d.f68933b;
                        C21169b c21169b2 = c21171d.f68932a;
                        C8541r.m11034b(obj);
                        interfaceC8346a = interfaceC8346a3;
                        this = c21169b2;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC8346a2 = c21171d.f68934c;
                        bArr = c21171d.f68933b;
                        c21169b = c21171d.f68932a;
                        try {
                            C8541r.m11034b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC8346a2.mo10874b(null);
                            throw th;
                        }
                    }
                    interfaceC8346a = interfaceC8346a2;
                    this = c21169b;
                    this.getClass();
                    int length = bArr.length;
                    Objects.toString(this.f68921b);
                    fPDIContextRef = this.f68923d;
                    if (fPDIContextRef != null) {
                        M16342a = this.f68920a.m16342a(fPDIContextRef, bArr);
                    } else {
                        M16342a = 0;
                    }
                    interfaceC8346a.mo10874b(null);
                    return M16342a;
                    fPDIContextRef = this.f68923d;
                    if (fPDIContextRef != null) {
                        M16342a = this.f68920a.m16342a(fPDIContextRef, bArr);
                    } else {
                        M16342a = 0;
                    }
                } catch (Exception unused) {
                }
                this.getClass();
                int length2 = bArr.length;
                Objects.toString(this.f68921b);
                interfaceC8346a.mo10874b(null);
                return M16342a;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                interfaceC8346a2 = interfaceC8346a;
                interfaceC8346a2.mo10874b(null);
                throw th;
            }
            if (this.f68924e != b.Established) {
                try {
                    a aVar = this.f68921b;
                    c21171d.f68932a = this;
                    c21171d.f68933b = bArr;
                    c21171d.f68934c = interfaceC8346a;
                    c21171d.f68937f = 2;
                    if (this.m27863a(aVar, c21171d) != enumC18475a) {
                        c21169b = this;
                        interfaceC8346a2 = interfaceC8346a;
                        interfaceC8346a = interfaceC8346a2;
                        this = c21169b;
                    }
                    return enumC18475a;
                } catch (Throwable th4) {
                    th = th4;
                    interfaceC8346a2 = interfaceC8346a;
                    interfaceC8346a2.mo10874b(null);
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            interfaceC8346a2 = interfaceC8346a;
            interfaceC8346a2.mo10874b(null);
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        try {
            FPDIInterface.FPDIContextRef fPDIContextRef = this.f68923d;
            if (fPDIContextRef != null) {
                C1865a.m3098n(FPDIInterface.f44337a.FPDIDestroy(fPDIContextRef));
            }
        } catch (C5043b e10) {
            e10.getMessage();
            e10.f17174a.name();
            FirebaseCrashlytics.getInstance().recordException(e10);
        } finally {
            this.f68923d = null;
            this.f68924e = b.Invalid;
        }
    }
}
