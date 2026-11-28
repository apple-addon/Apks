package p796ob;

import ai.C8541r;
import android.net.Uri;
import bi.C10055G;
import bi.C10076o;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.FPSAPContextRef;
import com.apple.android.music.foothill.javanative.FairPlayHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15332h;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.xml.sax.SAXException;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p152H1.C1865a;
import p326Pb.C4603e;
import p365R8.C5043b;
import p365R8.EnumC5042a;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p679hi.InterfaceC18961a;
import sb.C23150d;
import sb.InterfaceC23149c;

/* JADX INFO: renamed from: ob.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21172e {

    /* JADX INFO: renamed from: d */
    public static final C8348c f68938d = C8349d.m10877a();

    /* JADX INFO: renamed from: a */
    public final C12383e f68939a;

    /* JADX INFO: renamed from: b */
    public final b f68940b;

    /* JADX INFO: renamed from: c */
    public final String f68941c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ob.e$a[], still in use, count: 1, list:
      (r0v1 ob.e$a[]) from 0x000d: INVOKE (r0v1 ob.e$a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: ob.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        AccountCreation;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int value;

        static {
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            super("AccountCreation", 0);
            this.value = 100;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final int m27874a() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ob.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Default;
        public static final b TimeLimited;

        static {
            b bVar = new b("Default", 0);
            Default = bVar;
            b bVar2 = new b("TimeLimited", 1);
            TimeLimited = bVar2;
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

    public C21172e(C12383e c12383e, b type) {
        C19981l.m26525g(type, "type");
        this.f68939a = c12383e;
        this.f68940b = type;
        this.f68941c = C21172e.class.getSimpleName();
    }

    /* JADX INFO: renamed from: h */
    public static String m27865h(String[] bagHeadersArray, String[] bagParamsArray, Headers headers, Map params) {
        C19981l.m26525g(bagHeadersArray, "bagHeadersArray");
        C19981l.m26525g(bagParamsArray, "bagParamsArray");
        C19981l.m26525g(headers, "headers");
        C19981l.m26525g(params, "params");
        String str = "";
        for (String str2 : bagHeadersArray) {
            for (Pair<? extends String, ? extends Object> pair : headers) {
                if (C1732w.m2980y(str2, C1708A.m2880k0(pair.getFirst()).toString(), true)) {
                    str = ((Object) str) + C1708A.m2880k0(pair.getSecond().toString()).toString();
                }
            }
        }
        for (String str3 : bagParamsArray) {
            for (Map.Entry entry : params.entrySet()) {
                if (C1732w.m2980y(str3, C1708A.m2880k0((String) entry.getKey()).toString(), true)) {
                    str = ((Object) str) + C1708A.m2880k0((String) entry.getValue()).toString();
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m27866i(Uri uri, Map map) {
        String path;
        String lastPathSegment = uri.getLastPathSegment();
        if ((lastPathSegment == null || lastPathSegment.length() != 0) && ((path = uri.getPath()) == null || path.length() != 0)) {
            Object obj = map.get("MZDaap");
            List list = C19968J.m26508f(obj) ? (List) obj : null;
            if (list != null) {
                int i10 = 0;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    String str = (String) obj2;
                    if (C19981l.m26521c(str, "cloudArtworkInfo")) {
                        list.set(i10, "cloud-artwork-info");
                    } else if (C19981l.m26521c(str, "cloudLyricsInfo")) {
                        list.set(i10, "cloud-lyrics-info");
                    }
                    i10 = i11;
                }
            }
            for (String str2 : map.keySet()) {
                String path2 = uri.getPath();
                if (path2 != null && C1708A.m2849F(path2, str2, false)) {
                    Object obj3 = map.get(str2);
                    ArrayList<String> arrayList = obj3 instanceof ArrayList ? (ArrayList) obj3 : null;
                    if (arrayList != null) {
                        for (String str3 : arrayList) {
                            if (C1732w.m2980y(lastPathSegment, str3, false) || C1732w.m2980y(lastPathSegment, C1732w.m2970B(str3, "([A-Z])", " $1"), false)) {
                                return true;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: b -> 0x00a1, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: b -> 0x00a1, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[Catch: b -> 0x00a1, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3 A[Catch: b -> 0x00cf, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00be A[Catch: b -> 0x00cf, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7 A[Catch: b -> 0x00cf, all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:33:0x007c, B:34:0x007f, B:36:0x0085, B:37:0x008a, B:39:0x0090, B:40:0x0093, B:42:0x0099, B:43:0x009c, B:48:0x00aa, B:49:0x00ad, B:51:0x00b3, B:52:0x00b8, B:54:0x00be, B:55:0x00c1, B:57:0x00c7, B:58:0x00ca, B:59:0x00cf), top: B:72:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, ob.e] */
    /* JADX WARN: Type inference failed for: r0v14, types: [ob.e] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, ob.e] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ob.e] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [ob.e] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: a */
    public final Object m27867a(AbstractC18775c abstractC18775c) throws Throwable {
        C21173f c21173f;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        ?? r11;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        FPSAPContextRef fPSAPContextRef;
        FairPlayHWInfo fairPlayHWInfo;
        FPSAPContextRef fPSAPContextRef2;
        FPSAPContextRef fPSAPContextRef3;
        FairPlayHWInfo fairPlayHWInfo2;
        FPSAPContextRef fPSAPContextRef4;
        if (abstractC18775c instanceof C21173f) {
            c21173f = (C21173f) abstractC18775c;
            int i10 = c21173f.f68946e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21173f.f68946e = i10 - Integer.MIN_VALUE;
            } else {
                c21173f = new C21173f(this, abstractC18775c);
            }
        } else {
            c21173f = new C21173f(this, abstractC18775c);
        }
        Object obj = c21173f.f68944c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21173f.f68946e;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    if (!this.f68939a.f44325d) {
                        c21173f.f68942a = this;
                        interfaceC8346a = f68938d;
                        c21173f.f68943b = interfaceC8346a;
                        c21173f.f68946e = 1;
                        this = this;
                        if (interfaceC8346a.mo10873a(c21173f) != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    return Unit.f64582a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8346a2 = c21173f.f68943b;
                    r11 = c21173f.f68942a;
                    try {
                        C8541r.m11034b(obj);
                        r11 = r11;
                        if (!((Boolean) obj).booleanValue()) {
                            r11.getClass();
                            try {
                                C12383e c12383e = r11.f68939a;
                                fPSAPContextRef3 = c12383e.f44323b;
                                if (fPSAPContextRef3 != null) {
                                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef3);
                                }
                                c12383e.f44325d = false;
                                fairPlayHWInfo2 = c12383e.f44324c;
                                if (fairPlayHWInfo2 != null) {
                                    fairPlayHWInfo2.deallocate();
                                }
                                c12383e.f44324c = null;
                                fPSAPContextRef4 = c12383e.f44323b;
                                if (fPSAPContextRef4 != null) {
                                    fPSAPContextRef4.deallocate();
                                }
                                c12383e.f44323b = null;
                                c12383e.m16351f();
                            } catch (C5043b unused) {
                            }
                        }
                        interfaceC8346a = interfaceC8346a2;
                        Unit unit = Unit.f64582a;
                        interfaceC8346a.mo10874b(null);
                        return Unit.f64582a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r11.getClass();
                        try {
                            C12383e c12383e2 = r11.f68939a;
                            fPSAPContextRef = c12383e2.f44323b;
                            if (fPSAPContextRef != null) {
                                FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                            }
                            c12383e2.f44325d = false;
                            fairPlayHWInfo = c12383e2.f44324c;
                            if (fairPlayHWInfo != null) {
                                fairPlayHWInfo.deallocate();
                            }
                            c12383e2.f44324c = null;
                            fPSAPContextRef2 = c12383e2.f44323b;
                            if (fPSAPContextRef2 != null) {
                                fPSAPContextRef2.deallocate();
                            }
                            c12383e2.f44323b = null;
                            c12383e2.m16351f();
                        } catch (C5043b unused2) {
                        }
                        throw th2;
                    }
                }
                InterfaceC8346a interfaceC8346a3 = c21173f.f68943b;
                C21172e c21172e = c21173f.f68942a;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a3;
                r10 = c21172e;
                if (!r10.f68939a.f44325d) {
                    try {
                        c21173f.f68942a = r10;
                        c21173f.f68943b = interfaceC8346a;
                        c21173f.f68946e = 2;
                        Object objM27868b = r10.m27868b(c21173f);
                        if (objM27868b != enumC18475a) {
                            r11 = r10;
                            interfaceC8346a2 = interfaceC8346a;
                            obj = objM27868b;
                            if (!((Boolean) obj).booleanValue()) {
                                r11.getClass();
                                C12383e c12383e3 = r11.f68939a;
                                fPSAPContextRef3 = c12383e3.f44323b;
                                if (fPSAPContextRef3 != null) {
                                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef3);
                                }
                                c12383e3.f44325d = false;
                                fairPlayHWInfo2 = c12383e3.f44324c;
                                if (fairPlayHWInfo2 != null) {
                                    fairPlayHWInfo2.deallocate();
                                }
                                c12383e3.f44324c = null;
                                fPSAPContextRef4 = c12383e3.f44323b;
                                if (fPSAPContextRef4 != null) {
                                    fPSAPContextRef4.deallocate();
                                }
                                c12383e3.f44323b = null;
                                c12383e3.m16351f();
                            }
                            interfaceC8346a = interfaceC8346a2;
                        }
                        return enumC18475a;
                    } catch (Throwable th4) {
                        r11 = r10;
                        th2 = th4;
                        r11.getClass();
                        C12383e c12383e4 = r11.f68939a;
                        fPSAPContextRef = c12383e4.f44323b;
                        if (fPSAPContextRef != null) {
                            FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                        }
                        c12383e4.f44325d = false;
                        fairPlayHWInfo = c12383e4.f44324c;
                        if (fairPlayHWInfo != null) {
                            fairPlayHWInfo.deallocate();
                        }
                        c12383e4.f44324c = null;
                        fPSAPContextRef2 = c12383e4.f44323b;
                        if (fPSAPContextRef2 != null) {
                            fPSAPContextRef2.deallocate();
                        }
                        c12383e4.f44323b = null;
                        c12383e4.m16351f();
                        throw th2;
                    }
                }
                Unit unit2 = Unit.f64582a;
                interfaceC8346a.mo10874b(null);
                return Unit.f64582a;
            } catch (Throwable th5) {
                InterfaceC8346a interfaceC8346a4 = interfaceC8346a;
                th = th5;
                this = interfaceC8346a4;
                this.mo10874b(null);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0117, code lost:
    
        if (r1 == r3) goto L43;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x01ad, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0117 -> B:44:0x011a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m27868b(AbstractC18775c abstractC18775c) throws Exception {
        C21174g c21174g;
        C21172e c21172e;
        Bag bag;
        byte[] bArr;
        int i10;
        BytePointer bytePointer;
        IntPointer intPointer;
        IntPointer intPointer2;
        FootHillPublic.Companion companion;
        int i11;
        C21172e c21172e2;
        byte[] bArr2;
        String str;
        int i12;
        int i13;
        Throwable th2;
        C21172e c21172e3 = this;
        if (abstractC18775c instanceof C21174g) {
            c21174g = (C21174g) abstractC18775c;
            int i14 = c21174g.f68954h;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c21174g.f68954h = i14 - Integer.MIN_VALUE;
            } else {
                c21174g = new C21174g(c21172e3, abstractC18775c);
            }
        } else {
            c21174g = new C21174g(c21172e3, abstractC18775c);
        }
        Object objM26789b = c21174g.f68952f;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = c21174g.f68954h;
        int i16 = 3;
        Throwable th3 = null;
        if (i15 == 0) {
            C8541r.m11034b(objM26789b);
            C20307b c20307bM1394e = C0767v.m1394e();
            c21174g.f68947a = c21172e3;
            c21174g.f68954h = 1;
            objM26789b = C20307b.m26789b(c20307bM1394e, null, c21174g, 3);
            if (objM26789b != obj) {
            }
            return obj;
        }
        if (i15 == 1) {
            c21172e3 = c21174g.f68947a;
            C8541r.m11034b(objM26789b);
        } else {
            if (i15 == 2) {
                bag = (Bag) c21174g.f68948b;
                c21172e = c21174g.f68947a;
                C8541r.m11034b(objM26789b);
                bArr = (byte[]) objM26789b;
                if (bArr != null) {
                    String str2 = c21172e.f68941c;
                    return Boolean.FALSE;
                }
                String str3 = c21172e.f68941c;
                if (c21172e.f68940b == b.TimeLimited) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                C12383e c12383e = c21172e.f68939a;
                c12383e.getClass();
                bytePointer = new BytePointer();
                intPointer = new IntPointer(1);
                intPointer2 = new IntPointer(1);
                companion = FootHillPublic.INSTANCE;
                companion.getClass();
                if (i10 != 0) {
                    i11 = FootHillPublic.kFPSAP_STORE_PRIME;
                } else {
                    i11 = FootHillPublic.kFPSAP_STORE;
                }
                C1865a.m3098n(companion.FairPlaySAPExchange(i11, c12383e.f44324c, c12383e.f44323b, bArr, bArr.length, bytePointer, intPointer, intPointer2));
                if (intPointer2.get() == FootHillPublic.kFPSAPMSGNegotiating) {
                    C1865a.m3097m(EnumC5042a.UnexpectedState, "Must be negotiating, but instead is " + intPointer2.get());
                    throw null;
                }
                byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
                companion.FairPlayDisposeStorage(bytePointer);
                c21172e2 = c21172e;
                bArr2 = bArrM6905f;
                str = (String) bag.valueFromPath((Object) null, "sign-sap-setup");
                i12 = i10;
                i13 = 0;
                if (!c21172e2.f68939a.f44325d && str != null) {
                    int length = bArr2.length;
                    c21174g.f68947a = c21172e2;
                    c21174g.f68948b = bArr2;
                    c21174g.f68949c = str;
                    c21174g.f68950d = i12;
                    c21174g.f68951e = i13;
                    c21174g.f68954h = i16;
                    objM26789b = c21172e2.m27870d(c21174g, str, bArr2);
                }
                return c21172e2.f68939a.f44325d ? Boolean.TRUE : Boolean.FALSE;
            }
            if (i15 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i13 = c21174g.f68951e;
            i12 = c21174g.f68950d;
            str = c21174g.f68949c;
            bArr2 = (byte[]) c21174g.f68948b;
            c21172e2 = c21174g.f68947a;
            C8541r.m11034b(objM26789b);
        }
        byte[] bArr3 = (byte[]) objM26789b;
        if (bArr3 != null) {
            C12383e c12383e2 = c21172e2.f68939a;
            boolean z10 = i12 != 0;
            c12383e2.getClass();
            BytePointer bytePointer2 = new BytePointer();
            IntPointer intPointer3 = new IntPointer(1);
            IntPointer intPointer4 = new IntPointer(1);
            FootHillPublic.Companion companion2 = FootHillPublic.INSTANCE;
            companion2.getClass();
            th2 = th3;
            C1865a.m3098n(companion2.FairPlaySAPExchange(z10 ? FootHillPublic.kFPSAP_STORE_PRIME : FootHillPublic.kFPSAP_STORE, c12383e2.f44324c, c12383e2.f44323b, bArr3, bArr3.length, bytePointer2, intPointer3, intPointer4));
            if (intPointer4.get() != FootHillPublic.kFPSAPComplete) {
                C1865a.m3097m(EnumC5042a.UnexpectedState, "Must be complete, but instead is " + intPointer4.get());
                throw th2;
            }
            companion2.FairPlayDisposeStorage(bytePointer2);
            c12383e2.f44325d = true;
        } else {
            th2 = th3;
        }
        if (i13 > 5) {
            String str4 = c21172e2.f68941c;
        } else {
            i13++;
            th3 = th2;
            i16 = 3;
            if (!c21172e2.f68939a.f44325d) {
                int length2 = bArr2.length;
                c21174g.f68947a = c21172e2;
                c21174g.f68948b = bArr2;
                c21174g.f68949c = str;
                c21174g.f68950d = i12;
                c21174g.f68951e = i13;
                c21174g.f68954h = i16;
                objM26789b = c21172e2.m27870d(c21174g, str, bArr2);
            }
        }
        if (c21172e2.f68939a.f44325d) {
        }
        Bag bag2 = (Bag) objM26789b;
        String str5 = (String) bag2.valueFromPath((Object) null, "sign-sap-setup-cert");
        c21174g.f68947a = c21172e3;
        c21174g.f68948b = bag2;
        c21174g.f68954h = 2;
        Object objM27869c = c21172e3.m27869c(str5, c21174g);
        if (objM27869c != obj) {
            c21172e = c21172e3;
            bag = bag2;
            objM26789b = objM27869c;
            bArr = (byte[]) objM26789b;
            if (bArr != null) {
                String str6 = c21172e.f68941c;
                return Boolean.FALSE;
            }
            String str7 = c21172e.f68941c;
            if (c21172e.f68940b == b.TimeLimited) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            C12383e c12383e3 = c21172e.f68939a;
            c12383e3.getClass();
            bytePointer = new BytePointer();
            intPointer = new IntPointer(1);
            intPointer2 = new IntPointer(1);
            companion = FootHillPublic.INSTANCE;
            companion.getClass();
            if (i10 != 0) {
                i11 = FootHillPublic.kFPSAP_STORE_PRIME;
            } else {
                i11 = FootHillPublic.kFPSAP_STORE;
            }
            C1865a.m3098n(companion.FairPlaySAPExchange(i11, c12383e3.f44324c, c12383e3.f44323b, bArr, bArr.length, bytePointer, intPointer, intPointer2));
            if (intPointer2.get() == FootHillPublic.kFPSAPMSGNegotiating) {
                C1865a.m3097m(EnumC5042a.UnexpectedState, "Must be negotiating, but instead is " + intPointer2.get());
                throw null;
            }
            byte[] bArrM6905f2 = C4603e.m6905f(bytePointer, intPointer.get());
            companion.FairPlayDisposeStorage(bytePointer);
            c21172e2 = c21172e;
            bArr2 = bArrM6905f2;
            str = (String) bag.valueFromPath((Object) null, "sign-sap-setup");
            i12 = i10;
            i13 = 0;
            if (!c21172e2.f68939a.f44325d) {
                int length3 = bArr2.length;
                c21174g.f68947a = c21172e2;
                c21174g.f68948b = bArr2;
                c21174g.f68949c = str;
                c21174g.f68950d = i12;
                c21174g.f68951e = i13;
                c21174g.f68954h = i16;
                objM26789b = c21172e2.m27870d(c21174g, str, bArr2);
            }
            if (c21172e2.f68939a.f44325d) {
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX INFO: renamed from: c */
    public final Serializable m27869c(String str, AbstractC18775c abstractC18775c) throws ParserConfigurationException, SAXException, IOException {
        C21175h c21175h;
        Uri uri;
        if (abstractC18775c instanceof C21175h) {
            c21175h = (C21175h) abstractC18775c;
            int i10 = c21175h.f68958d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21175h.f68958d = i10 - Integer.MIN_VALUE;
            } else {
                c21175h = new C21175h(this, abstractC18775c);
            }
        } else {
            c21175h = new C21175h(this, abstractC18775c);
        }
        Object objMo29469a = c21175h.f68956b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21175h.f68958d;
        if (i11 == 0) {
            C8541r.m11034b(objMo29469a);
            try {
                uri = Uri.parse(str);
            } catch (Exception unused) {
                uri = null;
            }
            if (uri == null) {
                return null;
            }
            Request requestBuild = new Request.Builder().setUri(uri).build();
            C23150d.b bVar = C23150d.f77308a;
            InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
            c21175h.f68955a = this;
            c21175h.f68958d = 1;
            objMo29469a = interfaceC23149cM29470a.mo29469a(requestBuild, c21175h);
            if (objMo29469a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c21175h.f68955a;
            C8541r.m11034b(objMo29469a);
        }
        C15325a c15325aM19207a = C15332h.m19207a(new ByteArrayInputStream(((Response) objMo29469a).getBody()));
        if (c15325aM19207a.f51927a.size() > 0) {
            ArrayList arrayList = c15325aM19207a.f51927a;
            if (arrayList.get(0) instanceof Map) {
                Object obj = arrayList.get(0);
                Map map = obj instanceof Map ? (Map) obj : null;
                if (map != null && map.containsKey("sign-sap-setup-cert")) {
                    Object obj2 = map.get("sign-sap-setup-cert");
                    ?? r10 = obj2 instanceof byte[] ? (byte[]) obj2 : 0;
                    if (r10 != 0) {
                        return r10;
                    }
                }
            }
        }
        String str2 = this.f68941c;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: d */
    public final Serializable m27870d(AbstractC18775c abstractC18775c, String str, byte[] bArr) throws ParserConfigurationException, SAXException, IOException {
        C21176i c21176i;
        Uri uri;
        if (abstractC18775c instanceof C21176i) {
            c21176i = (C21176i) abstractC18775c;
            int i10 = c21176i.f68961c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21176i.f68961c = i10 - Integer.MIN_VALUE;
            } else {
                c21176i = new C21176i(this, abstractC18775c);
            }
        } else {
            c21176i = new C21176i(this, abstractC18775c);
        }
        Object objMo29469a = c21176i.f68959a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21176i.f68961c;
        if (i11 == 0) {
            C8541r.m11034b(objMo29469a);
            try {
                uri = Uri.parse(str);
            } catch (Exception unused) {
                uri = null;
            }
            if (uri == null) {
                return null;
            }
            Request requestBuild = new Request.Builder().setMethod(Request.Method.POST).setUri(uri).addHeader("Content-Type", AppleHeaderName.ContentTypeForm).build();
            C15325a c15325a = new C15325a();
            c15325a.m19187a(C10055G.m14318o(new Pair("sign-sap-setup-buffer", bArr)));
            String strM19208a = C15333i.m19208a(c15325a);
            C19981l.m26524f(strM19208a, "serialize(...)");
            byte[] bytes = strM19208a.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            requestBuild.setBody(bytes);
            C23150d.b bVar = C23150d.f77308a;
            InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
            c21176i.f68961c = 1;
            objMo29469a = interfaceC23149cM29470a.mo29469a(requestBuild, c21176i);
            if (objMo29469a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo29469a);
        }
        Response response = (Response) objMo29469a;
        if (response.getBody().length == 0) {
            return null;
        }
        C15325a c15325aM19207a = C15332h.m19207a(new ByteArrayInputStream(response.getBody()));
        if (c15325aM19207a.f51927a.size() <= 0) {
            return null;
        }
        ArrayList arrayList = c15325aM19207a.f51927a;
        if (!(arrayList.get(0) instanceof Map)) {
            return null;
        }
        Object obj = arrayList.get(0);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null || !map.containsKey("sign-sap-setup-buffer")) {
            return null;
        }
        Object obj2 = map.get("sign-sap-setup-buffer");
        if (obj2 instanceof byte[]) {
            return (byte[]) obj2;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v7, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX INFO: renamed from: e */
    public final Serializable m27871e(a aVar, byte[] bArr, AbstractC18775c abstractC18775c) {
        C21177j c21177j;
        if (abstractC18775c instanceof C21177j) {
            c21177j = (C21177j) abstractC18775c;
            int i10 = c21177j.f68967f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21177j.f68967f = i10 - Integer.MIN_VALUE;
            } else {
                c21177j = new C21177j(this, abstractC18775c);
            }
        } else {
            c21177j = new C21177j(this, abstractC18775c);
        }
        Object obj = c21177j.f68965d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21177j.f68967f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c21177j.f68962a = this;
            c21177j.f68963b = aVar;
            c21177j.f68964c = bArr;
            c21177j.f68967f = 1;
            if (m27867a(c21177j) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r12 = (byte[]) c21177j.f68962a;
            C8541r.m11034b(obj);
            return r12;
        }
        bArr = c21177j.f68964c;
        aVar = c21177j.f68963b;
        this = (C21172e) c21177j.f68962a;
        C8541r.m11034b(obj);
        byte[] data = bArr;
        C12383e c12383e = this.f68939a;
        int iM27874a = aVar.m27874a();
        c12383e.getClass();
        C19981l.m26525g(data, "data");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlaySAPPrimeForAction(c12383e.f44323b, iM27874a, data, data.length, bytePointer, intPointer));
        ?? M6905f = C4603e.m6905f(bytePointer, intPointer.get());
        if (M6905f.length == 0) {
            c21177j.f68962a = M6905f;
            c21177j.f68963b = null;
            c21177j.f68964c = null;
            c21177j.f68967f = 2;
            if (this.m27872f(c21177j) == enumC18475a) {
                return enumC18475a;
            }
        }
        return M6905f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m27872f(AbstractC18775c abstractC18775c) {
        C21178k c21178k;
        C8348c c8348c;
        if (abstractC18775c instanceof C21178k) {
            c21178k = (C21178k) abstractC18775c;
            int i10 = c21178k.f68972e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21178k.f68972e = i10 - Integer.MIN_VALUE;
            } else {
                c21178k = new C21178k(this, abstractC18775c);
            }
        } else {
            c21178k = new C21178k(this, abstractC18775c);
        }
        Object obj = c21178k.f68970c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21178k.f68972e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c21178k.f68968a = this;
            c8348c = f68938d;
            c21178k.f68969b = c8348c;
            c21178k.f68972e = 1;
            if (c8348c.mo10873a(c21178k) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c21178k.f68969b;
            C21172e c21172e = c21178k.f68968a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            this = c21172e;
        }
        try {
            this.getClass();
            try {
                C12383e c12383e = this.f68939a;
                FPSAPContextRef fPSAPContextRef = c12383e.f44323b;
                if (fPSAPContextRef != null) {
                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                }
                c12383e.f44325d = false;
                FairPlayHWInfo fairPlayHWInfo = c12383e.f44324c;
                if (fairPlayHWInfo != null) {
                    fairPlayHWInfo.deallocate();
                }
                c12383e.f44324c = null;
                FPSAPContextRef fPSAPContextRef2 = c12383e.f44323b;
                if (fPSAPContextRef2 != null) {
                    fPSAPContextRef2.deallocate();
                }
                c12383e.f44323b = null;
                c12383e.m16351f();
            } catch (C5043b unused) {
            }
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v7, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public final Serializable m27873g(byte[] bArr, AbstractC18775c abstractC18775c) {
        C21179l c21179l;
        if (abstractC18775c instanceof C21179l) {
            c21179l = (C21179l) abstractC18775c;
            int i10 = c21179l.f68977e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21179l.f68977e = i10 - Integer.MIN_VALUE;
            } else {
                c21179l = new C21179l(this, abstractC18775c);
            }
        } else {
            c21179l = new C21179l(this, abstractC18775c);
        }
        Object obj = c21179l.f68975c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21179l.f68977e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c21179l.f68973a = this;
            c21179l.f68974b = bArr;
            c21179l.f68977e = 1;
            if (m27867a(c21179l) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r10 = (byte[]) c21179l.f68973a;
            C8541r.m11034b(obj);
            return r10;
        }
        bArr = c21179l.f68974b;
        this = (C21172e) c21179l.f68973a;
        C8541r.m11034b(obj);
        ?? M16354i = this.f68939a.m16354i(bArr);
        if (M16354i.length == 0) {
            c21179l.f68973a = M16354i;
            c21179l.f68974b = null;
            c21179l.f68977e = 2;
            if (this.m27872f(c21179l) == enumC18475a) {
                return enumC18475a;
            }
        }
        return M16354i;
    }

    public /* synthetic */ C21172e(C12383e c12383e) {
        this(c12383e, b.Default);
    }
}
