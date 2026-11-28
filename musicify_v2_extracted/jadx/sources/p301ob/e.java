package p301ob;

import Gj.A;
import Gj.C1150b;
import Gj.w;
import Zj.c;
import Zj.d;
import android.net.Uri;
import com.apple.android.music.foothill.javanative.FPSAPContextRef;
import com.apple.android.music.foothill.javanative.FairPlayHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.storeapi.bplist.h;
import com.apple.android.music.storeapi.bplist.i;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.xml.sax.SAXException;
import p020ai.r;
import p042bi.G;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f67263d = d.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.foothill.impl.e f67264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f67265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f67266c;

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
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        AccountCreation;

        private static final /* synthetic */ p169hi.a $ENTRIES;
        private final int value;

        static {
            $ENTRIES = C4609h0.e(aVarArr);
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

        public final int a() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(bVarArr);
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

    public e(com.apple.android.music.foothill.impl.e eVar, b type) {
        l.g(type, "type");
        this.f67264a = eVar;
        this.f67265b = type;
        this.f67266c = e.class.getSimpleName();
    }

    public static String h(String[] bagHeadersArray, String[] bagParamsArray, Headers headers, Map params) {
        l.g(bagHeadersArray, "bagHeadersArray");
        l.g(bagParamsArray, "bagParamsArray");
        l.g(headers, "headers");
        l.g(params, "params");
        String str = "";
        for (String str2 : bagHeadersArray) {
            for (Pair<? extends String, ? extends Object> pair : headers) {
                if (w.y(str2, A.k0(pair.getFirst()).toString(), true)) {
                    str = ((Object) str) + A.k0(pair.getSecond().toString()).toString();
                }
            }
        }
        for (String str3 : bagParamsArray) {
            for (Map.Entry entry : params.entrySet()) {
                if (w.y(str3, A.k0((String) entry.getKey()).toString(), true)) {
                    str = ((Object) str) + A.k0((String) entry.getValue()).toString();
                }
            }
        }
        return str;
    }

    public static boolean i(Uri uri, Map map) {
        String path;
        String lastPathSegment = uri.getLastPathSegment();
        if ((lastPathSegment == null || lastPathSegment.length() != 0) && ((path = uri.getPath()) == null || path.length() != 0)) {
            Object obj = map.get("MZDaap");
            List list = J.f(obj) ? (List) obj : null;
            if (list != null) {
                int i10 = 0;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        o.z();
                        throw null;
                    }
                    String str = (String) obj2;
                    if (l.c(str, "cloudArtworkInfo")) {
                        list.set(i10, "cloud-artwork-info");
                    } else if (l.c(str, "cloudLyricsInfo")) {
                        list.set(i10, "cloud-lyrics-info");
                    }
                    i10 = i11;
                }
            }
            for (String str2 : map.keySet()) {
                String path2 = uri.getPath();
                if (path2 != null && A.F(path2, str2, false)) {
                    Object obj3 = map.get(str2);
                    ArrayList<String> arrayList = obj3 instanceof ArrayList ? (ArrayList) obj3 : null;
                    if (arrayList != null) {
                        for (String str3 : arrayList) {
                            if (w.y(lastPathSegment, str3, false) || w.y(lastPathSegment, w.B(str3, "([A-Z])", " $1"), false)) {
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
    public final Object a(p150gi.c cVar) throws Throwable {
        f fVar;
        Zj.a aVar;
        ?? r10;
        ?? r11;
        Throwable th2;
        Zj.a aVar2;
        FPSAPContextRef fPSAPContextRef;
        FairPlayHWInfo fairPlayHWInfo;
        FPSAPContextRef fPSAPContextRef2;
        FPSAPContextRef fPSAPContextRef3;
        FairPlayHWInfo fairPlayHWInfo2;
        FPSAPContextRef fPSAPContextRef4;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f67271e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f67271e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj = fVar.f67269c;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f67271e;
        try {
            try {
                if (i11 == 0) {
                    r.b(obj);
                    if (!this.f67264a.f43111d) {
                        fVar.f67267a = this;
                        aVar = f67263d;
                        fVar.f67268b = aVar;
                        fVar.f67271e = 1;
                        this = this;
                        if (aVar.a(fVar) != aVar3) {
                        }
                        return aVar3;
                    }
                    return Unit.f62964a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = fVar.f67268b;
                    r11 = fVar.f67267a;
                    try {
                        r.b(obj);
                        r11 = r11;
                        if (!((Boolean) obj).booleanValue()) {
                            r11.getClass();
                            try {
                                com.apple.android.music.foothill.impl.e eVar = r11.f67264a;
                                fPSAPContextRef3 = eVar.f43109b;
                                if (fPSAPContextRef3 != null) {
                                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef3);
                                }
                                eVar.f43111d = false;
                                fairPlayHWInfo2 = eVar.f43110c;
                                if (fairPlayHWInfo2 != null) {
                                    fairPlayHWInfo2.deallocate();
                                }
                                eVar.f43110c = null;
                                fPSAPContextRef4 = eVar.f43109b;
                                if (fPSAPContextRef4 != null) {
                                    fPSAPContextRef4.deallocate();
                                }
                                eVar.f43109b = null;
                                eVar.f();
                            } catch (R8.b unused) {
                            }
                        }
                        aVar = aVar2;
                        Unit unit = Unit.f62964a;
                        aVar.b(null);
                        return Unit.f62964a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        r11.getClass();
                        try {
                            com.apple.android.music.foothill.impl.e eVar2 = r11.f67264a;
                            fPSAPContextRef = eVar2.f43109b;
                            if (fPSAPContextRef != null) {
                                FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                            }
                            eVar2.f43111d = false;
                            fairPlayHWInfo = eVar2.f43110c;
                            if (fairPlayHWInfo != null) {
                                fairPlayHWInfo.deallocate();
                            }
                            eVar2.f43110c = null;
                            fPSAPContextRef2 = eVar2.f43109b;
                            if (fPSAPContextRef2 != null) {
                                fPSAPContextRef2.deallocate();
                            }
                            eVar2.f43109b = null;
                            eVar2.f();
                        } catch (R8.b unused2) {
                        }
                        throw th2;
                    }
                }
                Zj.a aVar4 = fVar.f67268b;
                e eVar3 = fVar.f67267a;
                r.b(obj);
                aVar = aVar4;
                r10 = eVar3;
                if (!r10.f67264a.f43111d) {
                    try {
                        fVar.f67267a = r10;
                        fVar.f67268b = aVar;
                        fVar.f67271e = 2;
                        Object objB = r10.b(fVar);
                        if (objB != aVar3) {
                            r11 = r10;
                            aVar2 = aVar;
                            obj = objB;
                            if (!((Boolean) obj).booleanValue()) {
                                r11.getClass();
                                com.apple.android.music.foothill.impl.e eVar4 = r11.f67264a;
                                fPSAPContextRef3 = eVar4.f43109b;
                                if (fPSAPContextRef3 != null) {
                                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef3);
                                }
                                eVar4.f43111d = false;
                                fairPlayHWInfo2 = eVar4.f43110c;
                                if (fairPlayHWInfo2 != null) {
                                    fairPlayHWInfo2.deallocate();
                                }
                                eVar4.f43110c = null;
                                fPSAPContextRef4 = eVar4.f43109b;
                                if (fPSAPContextRef4 != null) {
                                    fPSAPContextRef4.deallocate();
                                }
                                eVar4.f43109b = null;
                                eVar4.f();
                            }
                            aVar = aVar2;
                        }
                        return aVar3;
                    } catch (Throwable th4) {
                        r11 = r10;
                        th2 = th4;
                        r11.getClass();
                        com.apple.android.music.foothill.impl.e eVar5 = r11.f67264a;
                        fPSAPContextRef = eVar5.f43109b;
                        if (fPSAPContextRef != null) {
                            FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                        }
                        eVar5.f43111d = false;
                        fairPlayHWInfo = eVar5.f43110c;
                        if (fairPlayHWInfo != null) {
                            fairPlayHWInfo.deallocate();
                        }
                        eVar5.f43110c = null;
                        fPSAPContextRef2 = eVar5.f43109b;
                        if (fPSAPContextRef2 != null) {
                            fPSAPContextRef2.deallocate();
                        }
                        eVar5.f43109b = null;
                        eVar5.f();
                        throw th2;
                    }
                }
                Unit unit2 = Unit.f62964a;
                aVar.b(null);
                return Unit.f62964a;
            } catch (Throwable th5) {
                Zj.a aVar5 = aVar;
                th = th5;
                this = aVar5;
                this.b(null);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(p150gi.c r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p301ob.e.b(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v17 */
    public final Serializable c(String str, p150gi.c cVar) throws ParserConfigurationException, SAXException, IOException {
        h hVar;
        Uri uri;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f67283d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f67283d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objA = hVar.f67281b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f67283d;
        if (i11 == 0) {
            r.b(objA);
            try {
                uri = Uri.parse(str);
            } catch (Exception unused) {
                uri = null;
            }
            if (uri == null) {
                return null;
            }
            Request requestBuild = new Request.Builder().setUri(uri).build();
            sb.d.b bVar = p382sb.d.f75574a;
            p382sb.c cVarA = sb.d.a.a();
            hVar.f67280a = this;
            hVar.f67283d = 1;
            objA = cVarA.a(requestBuild, hVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = hVar.f67280a;
            r.b(objA);
        }
        com.apple.android.music.storeapi.bplist.a aVarA = h.a(new ByteArrayInputStream(((Response) objA).getBody()));
        if (aVarA.f50556a.size() > 0) {
            ArrayList arrayList = aVarA.f50556a;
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
        String str2 = this.f67266c;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    public final Serializable d(p150gi.c cVar, String str, byte[] bArr) throws ParserConfigurationException, SAXException, IOException {
        i iVar;
        Uri uri;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f67286c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f67286c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objA = iVar.f67284a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f67286c;
        if (i11 == 0) {
            r.b(objA);
            try {
                uri = Uri.parse(str);
            } catch (Exception unused) {
                uri = null;
            }
            if (uri == null) {
                return null;
            }
            Request requestBuild = new Request.Builder().setMethod(Request.Method.POST).setUri(uri).addHeader("Content-Type", AppleHeaderName.ContentTypeForm).build();
            com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a();
            aVar2.a(G.o(new Pair("sign-sap-setup-buffer", bArr)));
            String strA = i.a(aVar2);
            l.f(strA, "serialize(...)");
            byte[] bytes = strA.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            requestBuild.setBody(bytes);
            sb.d.b bVar = p382sb.d.f75574a;
            p382sb.c cVarA = sb.d.a.a();
            iVar.f67286c = 1;
            objA = cVarA.a(requestBuild, iVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        Response response = (Response) objA;
        if (response.getBody().length == 0) {
            return null;
        }
        com.apple.android.music.storeapi.bplist.a aVarA = h.a(new ByteArrayInputStream(response.getBody()));
        if (aVarA.f50556a.size() <= 0) {
            return null;
        }
        ArrayList arrayList = aVarA.f50556a;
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
    public final Serializable e(a aVar, byte[] bArr, p150gi.c cVar) {
        j jVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f67292f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f67292f = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f67290d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f67292f;
        if (i11 == 0) {
            r.b(obj);
            jVar.f67287a = this;
            jVar.f67288b = aVar;
            jVar.f67289c = bArr;
            jVar.f67292f = 1;
            if (a(jVar) != aVar2) {
            }
            return aVar2;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r12 = (byte[]) jVar.f67287a;
            r.b(obj);
            return r12;
        }
        bArr = jVar.f67289c;
        aVar = jVar.f67288b;
        this = (e) jVar.f67287a;
        r.b(obj);
        byte[] data = bArr;
        com.apple.android.music.foothill.impl.e eVar = this.f67264a;
        int iA = aVar.a();
        eVar.getClass();
        l.g(data, "data");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        H1.a.n(FootHillPublic.INSTANCE.FairPlaySAPPrimeForAction(eVar.f43109b, iA, data, data.length, bytePointer, intPointer));
        ?? F10 = Pb.e.f(bytePointer, intPointer.get());
        if (F10.length == 0) {
            jVar.f67287a = F10;
            jVar.f67288b = null;
            jVar.f67289c = null;
            jVar.f67292f = 2;
            if (this.f(jVar) == aVar2) {
                return aVar2;
            }
        }
        return F10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p150gi.c cVar) {
        k kVar;
        c cVar2;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f67297e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f67297e = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object obj = kVar.f67295c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f67297e;
        if (i11 == 0) {
            r.b(obj);
            kVar.f67293a = this;
            cVar2 = f67263d;
            kVar.f67294b = cVar2;
            kVar.f67297e = 1;
            if (cVar2.a(kVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c cVar3 = kVar.f67294b;
            e eVar = kVar.f67293a;
            r.b(obj);
            cVar2 = cVar3;
            this = eVar;
        }
        try {
            this.getClass();
            try {
                com.apple.android.music.foothill.impl.e eVar2 = this.f67264a;
                FPSAPContextRef fPSAPContextRef = eVar2.f43109b;
                if (fPSAPContextRef != null) {
                    FootHillPublic.INSTANCE.FairPlaySAPTeardown(fPSAPContextRef);
                }
                eVar2.f43111d = false;
                FairPlayHWInfo fairPlayHWInfo = eVar2.f43110c;
                if (fairPlayHWInfo != null) {
                    fairPlayHWInfo.deallocate();
                }
                eVar2.f43110c = null;
                FPSAPContextRef fPSAPContextRef2 = eVar2.f43109b;
                if (fPSAPContextRef2 != null) {
                    fPSAPContextRef2.deallocate();
                }
                eVar2.f43109b = null;
                eVar2.f();
            } catch (R8.b unused) {
            }
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v7, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [byte[], java.io.Serializable, java.lang.Object] */
    public final Serializable g(byte[] bArr, p150gi.c cVar) {
        l lVar;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f67302e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f67302e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj = lVar.f67300c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f67302e;
        if (i11 == 0) {
            r.b(obj);
            lVar.f67298a = this;
            lVar.f67299b = bArr;
            lVar.f67302e = 1;
            if (a(lVar) != aVar) {
            }
            return aVar;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r10 = (byte[]) lVar.f67298a;
            r.b(obj);
            return r10;
        }
        bArr = lVar.f67299b;
        this = (e) lVar.f67298a;
        r.b(obj);
        ?? I10 = this.f67264a.i(bArr);
        if (I10.length == 0) {
            lVar.f67298a = I10;
            lVar.f67299b = null;
            lVar.f67302e = 2;
            if (this.f(lVar) == aVar) {
                return aVar;
            }
        }
        return I10;
    }

    public /* synthetic */ e(com.apple.android.music.foothill.impl.e eVar) {
        this(eVar, b.Default);
    }
}
