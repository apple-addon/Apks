package p420ub;

import D1.v;
import Gj.A;
import Gj.C1150b;
import Gj.q;
import Gj.w;
import J3.C1367y;
import Nj.K;
import android.net.Uri;
import android.util.Log;
import com.apple.android.music.model.SearchStorePageResponse;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p242la.C5335f0;
import p243lb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76525a = e.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.decorators.MescalRequestDecorator", f = "MescalRequestDecorator.kt", l = {28, 57, 60, 72, 84, 100}, m = "apply")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f76527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F f76528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Bag f76529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f76530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p301ob.e f76531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Iterator f76532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public F f76533h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public /* synthetic */ Object f76534j;
        public int l;

        public a(c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f76534j = obj;
            this.l |= Integer.MIN_VALUE;
            return e.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0374  */
    /* JADX WARN: Code duplicated, block: B:139:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:170:0x0413  */
    /* JADX WARN: Code duplicated, block: B:174:0x0448  */
    /* JADX WARN: Code duplicated, block: B:186:0x0484  */
    /* JADX WARN: Code duplicated, block: B:188:0x048f  */
    /* JADX WARN: Code duplicated, block: B:190:0x049e  */
    /* JADX WARN: Code duplicated, block: B:192:0x04be  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:198:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:200:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:203:0x050e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0458 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x036e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x036e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x012e  */
    /* JADX WARN: Code duplicated, block: B:28:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0448 -> B:175:0x044c). Please report as a decompilation issue!!! */
    @Override // p420ub.f
    public final Object a(Request request, Continuation<? super Unit> continuation) throws Exception {
        a aVar;
        F fA;
        Object obj;
        Request request2;
        Bag bag;
        Map map;
        ArrayList arrayList;
        Map map2;
        Map map3;
        String path;
        boolean z10;
        boolean z11;
        String path2;
        e eVar;
        F f10;
        Request request3;
        Bag bag2;
        T t9;
        F f11;
        Object obj2;
        Request request4;
        Iterator it;
        Bag bag3;
        p301ob.e eVar2;
        e eVar3;
        F f12;
        Uri uri;
        F f13;
        T t10;
        Request request5;
        F f14;
        T t11;
        String str;
        Boolean boolValueOf;
        Serializable serializableE;
        F f15;
        int iA;
        String path3;
        int i10;
        String[] strArr;
        String[] strArr2;
        Serializable serializableG;
        Uri uri2;
        T t12;
        F f16;
        T t13;
        e eVar4 = this;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.l = i11 - Integer.MIN_VALUE;
            } else {
                aVar = eVar4.new a((c) continuation);
            }
        } else {
            aVar = eVar4.new a((c) continuation);
        }
        Object obj3 = aVar.f76534j;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        Uri uri3 = null;
        switch (aVar.l) {
            case 0:
                fA = C1367y.a(obj3);
                b bVarE = v.e();
                aVar.f76526a = eVar4;
                aVar.f76527b = request;
                aVar.f76528c = fA;
                aVar.l = 1;
                Object objB = b.b(bVarE, null, aVar, 3);
                if (objB != aVar2) {
                    obj = objB;
                    request2 = request;
                    bag = (Bag) obj;
                    map = (Map) bag.valueFromPath((Object) null, "sign-sap-request");
                    arrayList = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", "actions"});
                    map2 = (Map) bag.valueFromPath((Object) null, new String[]{"signed-actions", "apiToken"});
                    ArrayList arrayList2 = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", "headers"});
                    ArrayList arrayList3 = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", SearchStorePageResponse.FIELDS});
                    map3 = (Map) bag.valueFromPath((Object) null, new String[]{"signed-actions"});
                    try {
                        uri3 = Uri.parse(String.valueOf(request2.getUri()));
                    } catch (Exception unused) {
                    }
                    if (uri3 == null) {
                        String str2 = eVar4.f76525a;
                        Objects.toString(request2.getUri());
                        return Unit.f62964a;
                    }
                    if (map != null || arrayList == null || map2 == null || map3 == null) {
                        String str3 = eVar4.f76525a;
                        Objects.toString(map);
                        Objects.toString(arrayList);
                        Objects.toString(map2);
                        Objects.toString(map3);
                        return Unit.f62964a;
                    }
                    p301ob.e eVar5 = new p301ob.e(v.e().h().f64311b);
                    boolean zI = p301ob.e.i(uri3, map);
                    Uri uri4 = uri3;
                    String[] actionsArray = (String[]) arrayList.toArray(new String[0]);
                    l.g(actionsArray, "actionsArray");
                    String lastPathSegment = uri4.getLastPathSegment();
                    if ((lastPathSegment == null || lastPathSegment.length() != 0) && ((path = uri4.getPath()) == null || path.length() != 0)) {
                        int length = actionsArray.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 < length) {
                                int i13 = i12;
                                z10 = zI;
                                if (w.y(lastPathSegment, actionsArray[i13], false)) {
                                    z11 = true;
                                } else {
                                    i12 = i13 + 1;
                                    zI = z10;
                                }
                            } else {
                                z10 = zI;
                                z11 = false;
                            }
                        }
                    } else {
                        z10 = zI;
                        z11 = false;
                    }
                    String lastPathSegment2 = uri4.getLastPathSegment();
                    boolean zContainsKey = ((lastPathSegment2 == null || lastPathSegment2.length() != 0) && ((path2 = uri4.getPath()) == null || path2.length() != 0)) ? map2.containsKey(lastPathSegment2) : false;
                    if (request2.getMethod() == Request.Method.GET && z11) {
                        if (arrayList2 == null || arrayList3 == null) {
                            eVar = eVar4;
                            f12 = fA;
                            request5 = request2;
                            if (f12.f62969a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    q option = q.IGNORE_CASE;
                                    l.g(option, "option");
                                    iA = option.a();
                                    if ((iA & 2) != 0) {
                                        iA |= 64;
                                    }
                                    Pattern patternCompile = Pattern.compile(str, iA);
                                    l.f(patternCompile, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                    p301ob.e eVar6 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                    ob.e.a aVar3 = ob.e.a.AccountCreation;
                                    aVar.f76526a = request5;
                                    aVar.f76527b = f12;
                                    aVar.f76528c = f12;
                                    aVar.f76529d = null;
                                    aVar.f76530e = null;
                                    aVar.f76531f = null;
                                    aVar.f76532g = null;
                                    aVar.f76533h = null;
                                    aVar.l = 6;
                                    serializableE = eVar6.e(aVar3, new byte[0], aVar);
                                    if (serializableE != aVar2) {
                                        f15 = f12;
                                        t13 = serializableE;
                                        f12.f62969a = t13;
                                        f12 = f15;
                                    }
                                }
                            } else {
                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                            }
                            if (((byte[]) f12.f62969a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                            }
                            return Unit.f62964a;
                        }
                        String strH = p301ob.e.h((String[]) arrayList2.toArray(new String[0]), (String[]) arrayList3.toArray(new String[0]), request2.getHeaders(), request2.getParams());
                        aVar.f76526a = eVar4;
                        aVar.f76527b = request2;
                        aVar.f76528c = fA;
                        aVar.f76529d = bag;
                        aVar.f76530e = fA;
                        aVar.l = 2;
                        byte[] bytes = strH.getBytes(C1150b.f5517b);
                        l.f(bytes, "getBytes(...)");
                        Serializable serializableG2 = eVar5.g(bytes, aVar);
                        if (serializableG2 != aVar2) {
                            eVar = eVar4;
                            f14 = fA;
                            request3 = request2;
                            bag2 = bag;
                            t11 = serializableG2;
                            f11 = f14;
                            f14.f62969a = t11;
                            bag = bag2;
                            f12 = f11;
                            request5 = request3;
                            if (f12.f62969a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    q option2 = q.IGNORE_CASE;
                                    l.g(option2, "option");
                                    iA = option2.a();
                                    if ((iA & 2) != 0) {
                                        iA |= 64;
                                    }
                                    Pattern patternCompile2 = Pattern.compile(str, iA);
                                    l.f(patternCompile2, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile2.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                    p301ob.e eVar7 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                    ob.e.a aVar4 = ob.e.a.AccountCreation;
                                    aVar.f76526a = request5;
                                    aVar.f76527b = f12;
                                    aVar.f76528c = f12;
                                    aVar.f76529d = null;
                                    aVar.f76530e = null;
                                    aVar.f76531f = null;
                                    aVar.f76532g = null;
                                    aVar.f76533h = null;
                                    aVar.l = 6;
                                    serializableE = eVar7.e(aVar4, new byte[0], aVar);
                                    if (serializableE != aVar2) {
                                        f15 = f12;
                                        t13 = serializableE;
                                        f12.f62969a = t13;
                                        f12 = f15;
                                    }
                                }
                            } else {
                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                            }
                            if (((byte[]) f12.f62969a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                            }
                            return Unit.f62964a;
                        }
                    } else if (z10 || z11) {
                        byte[] body = request2.getBody();
                        aVar.f76526a = eVar4;
                        aVar.f76527b = request2;
                        aVar.f76528c = fA;
                        aVar.f76529d = bag;
                        aVar.f76530e = fA;
                        aVar.l = 3;
                        Serializable serializableG3 = eVar5.g(body, aVar);
                        if (serializableG3 != aVar2) {
                            eVar = eVar4;
                            f10 = fA;
                            request3 = request2;
                            bag2 = bag;
                            t9 = serializableG3;
                            f11 = f10;
                            f10.f62969a = t9;
                            bag = bag2;
                            f12 = f11;
                            request5 = request3;
                            if (f12.f62969a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    q option3 = q.IGNORE_CASE;
                                    l.g(option3, "option");
                                    iA = option3.a();
                                    if ((iA & 2) != 0) {
                                        iA |= 64;
                                    }
                                    Pattern patternCompile3 = Pattern.compile(str, iA);
                                    l.f(patternCompile3, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile3.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                    p301ob.e eVar8 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                    ob.e.a aVar5 = ob.e.a.AccountCreation;
                                    aVar.f76526a = request5;
                                    aVar.f76527b = f12;
                                    aVar.f76528c = f12;
                                    aVar.f76529d = null;
                                    aVar.f76530e = null;
                                    aVar.f76531f = null;
                                    aVar.f76532g = null;
                                    aVar.f76533h = null;
                                    aVar.l = 6;
                                    serializableE = eVar8.e(aVar5, new byte[0], aVar);
                                    if (serializableE != aVar2) {
                                        f15 = f12;
                                        t13 = serializableE;
                                        f12.f62969a = t13;
                                        f12 = f15;
                                    }
                                }
                            } else {
                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                            }
                            if (((byte[]) f12.f62969a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                            }
                            return Unit.f62964a;
                        }
                    } else if (zContainsKey) {
                        Headers headers = request2.getHeaders();
                        String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ", Locale.US).format(new Date());
                        l.f(str4, "format(...)");
                        headers.set(AppleHeaderName.XRequestTimeStamp, str4);
                        Object obj4 = map2.get(uri4.getLastPathSegment());
                        Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                        if (map4 == null) {
                            K.c(Log.e(eVar4.f76525a, "Failed to get the apiSpecific Map."));
                            eVar = eVar4;
                            f12 = fA;
                            request5 = request2;
                            if (f12.f62969a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    q option4 = q.IGNORE_CASE;
                                    l.g(option4, "option");
                                    iA = option4.a();
                                    if ((iA & 2) != 0) {
                                        iA |= 64;
                                    }
                                    Pattern patternCompile4 = Pattern.compile(str, iA);
                                    l.f(patternCompile4, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile4.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                    p301ob.e eVar9 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                    ob.e.a aVar6 = ob.e.a.AccountCreation;
                                    aVar.f76526a = request5;
                                    aVar.f76527b = f12;
                                    aVar.f76528c = f12;
                                    aVar.f76529d = null;
                                    aVar.f76530e = null;
                                    aVar.f76531f = null;
                                    aVar.f76532g = null;
                                    aVar.f76533h = null;
                                    aVar.l = 6;
                                    serializableE = eVar9.e(aVar6, new byte[0], aVar);
                                    if (serializableE != aVar2) {
                                        f15 = f12;
                                        t13 = serializableE;
                                        f12.f62969a = t13;
                                        f12 = f15;
                                    }
                                }
                            } else {
                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                            }
                            if (((byte[]) f12.f62969a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                            }
                            return Unit.f62964a;
                        }
                        Headers headers2 = request2.getHeaders();
                        Map<String, String> params = request2.getParams();
                        l.g(headers2, "headers");
                        l.g(params, "params");
                        Object obj5 = map4.get("headers");
                        ArrayList<String> arrayList4 = obj5 instanceof ArrayList ? (ArrayList) obj5 : null;
                        Object obj6 = map4.get(SearchStorePageResponse.FIELDS);
                        ArrayList arrayList5 = obj6 instanceof ArrayList ? (ArrayList) obj6 : null;
                        String string = "";
                        if (arrayList4 != null) {
                            for (String str5 : arrayList4) {
                                for (Pair<? extends String, ? extends Object> pair : headers2) {
                                    ArrayList arrayList6 = arrayList5;
                                    if (w.t(str5, pair.getFirst()) == 0) {
                                        Object second = pair.getSecond();
                                        String str6 = second instanceof String ? (String) second : null;
                                        if (str6 != null) {
                                            string = ((Object) string) + A.k0(str6).toString();
                                        }
                                    }
                                    arrayList5 = arrayList6;
                                }
                            }
                        }
                        ArrayList<String> arrayList7 = arrayList5;
                        if (arrayList7 != null) {
                            for (String str7 : arrayList7) {
                                for (Map.Entry<String, String> entry : params.entrySet()) {
                                    if (w.t(str7, entry.getKey()) == 0) {
                                        String value = entry.getValue();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append((Object) string);
                                        sb2.append((Object) value);
                                        string = sb2.toString();
                                    }
                                }
                            }
                        }
                        aVar.f76526a = eVar4;
                        aVar.f76527b = request2;
                        aVar.f76528c = fA;
                        aVar.f76529d = bag;
                        aVar.f76530e = fA;
                        aVar.l = 4;
                        byte[] bytes2 = string.getBytes(C1150b.f5517b);
                        l.f(bytes2, "getBytes(...)");
                        Serializable serializableG4 = eVar5.g(bytes2, aVar);
                        if (serializableG4 != aVar2) {
                            eVar = eVar4;
                            f13 = fA;
                            request3 = request2;
                            bag2 = bag;
                            t10 = serializableG4;
                            f11 = f13;
                            f13.f62969a = t10;
                            bag = bag2;
                            f12 = f11;
                            request5 = request3;
                            if (f12.f62969a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    q option5 = q.IGNORE_CASE;
                                    l.g(option5, "option");
                                    iA = option5.a();
                                    if ((iA & 2) != 0) {
                                        iA |= 64;
                                    }
                                    Pattern patternCompile5 = Pattern.compile(str, iA);
                                    l.f(patternCompile5, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile5.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                    p301ob.e eVar10 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                    ob.e.a aVar7 = ob.e.a.AccountCreation;
                                    aVar.f76526a = request5;
                                    aVar.f76527b = f12;
                                    aVar.f76528c = f12;
                                    aVar.f76529d = null;
                                    aVar.f76530e = null;
                                    aVar.f76531f = null;
                                    aVar.f76532g = null;
                                    aVar.f76533h = null;
                                    aVar.l = 6;
                                    serializableE = eVar10.e(aVar7, new byte[0], aVar);
                                    if (serializableE != aVar2) {
                                        f15 = f12;
                                        t13 = serializableE;
                                        f12.f62969a = t13;
                                        f12 = f15;
                                    }
                                }
                            } else {
                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                            }
                            if (((byte[]) f12.f62969a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                            }
                            return Unit.f62964a;
                        }
                    } else {
                        obj2 = SearchStorePageResponse.FIELDS;
                        request4 = request2;
                        it = map3.entrySet().iterator();
                        bag3 = bag;
                        eVar2 = eVar5;
                        eVar3 = eVar4;
                        f12 = fA;
                        uri = uri4;
                        while (true) {
                            if (it.hasNext()) {
                                eVar = eVar3;
                                bag = bag3;
                                request5 = request4;
                                if (f12.f62969a == 0) {
                                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                    if (str != null) {
                                        q option6 = q.IGNORE_CASE;
                                        l.g(option6, "option");
                                        iA = option6.a();
                                        if ((iA & 2) != 0) {
                                            iA |= 64;
                                        }
                                        Pattern patternCompile6 = Pattern.compile(str, iA);
                                        l.f(patternCompile6, "compile(...)");
                                        boolValueOf = Boolean.valueOf(patternCompile6.matcher(String.valueOf(request5.getUri())).matches());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (l.c(boolValueOf, Boolean.TRUE)) {
                                        p301ob.e eVar11 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                        ob.e.a aVar8 = ob.e.a.AccountCreation;
                                        aVar.f76526a = request5;
                                        aVar.f76527b = f12;
                                        aVar.f76528c = f12;
                                        aVar.f76529d = null;
                                        aVar.f76530e = null;
                                        aVar.f76531f = null;
                                        aVar.f76532g = null;
                                        aVar.f76533h = null;
                                        aVar.l = 6;
                                        serializableE = eVar11.e(aVar8, new byte[0], aVar);
                                        if (serializableE != aVar2) {
                                            f15 = f12;
                                            t13 = serializableE;
                                            f12.f62969a = t13;
                                            f12 = f15;
                                        }
                                    }
                                } else {
                                    K.c(Log.i(eVar.f76525a, "Sig not needed"));
                                }
                                if (((byte[]) f12.f62969a) != null) {
                                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                                }
                                return Unit.f62964a;
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            path3 = uri.getPath();
                            if (path3 == null && A.F(path3, (CharSequence) entry2.getKey(), false)) {
                                Object value2 = entry2.getValue();
                                Map map5 = value2 instanceof Map ? (Map) value2 : null;
                                if (map5 != null) {
                                    Iterator it2 = map5.entrySet().iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Map.Entry entry3 = (Map.Entry) it2.next();
                                            String path4 = uri.getPath();
                                            if (path4 == null && A.F(path4, (CharSequence) entry3.getKey(), false)) {
                                                Object value3 = entry3.getValue();
                                                Map map6 = value3 instanceof Map ? (Map) value3 : null;
                                                Object obj7 = map6 != null ? map6.get("headers") : null;
                                                List list = obj7 instanceof List ? (List) obj7 : null;
                                                Object obj8 = map6 != null ? map6.get(obj2) : null;
                                                List list2 = obj8 instanceof List ? (List) obj8 : null;
                                                if (list != null) {
                                                    i10 = 0;
                                                    strArr = (String[]) list.toArray(new String[0]);
                                                    if (strArr == null) {
                                                    }
                                                    if (list2 != null || (strArr2 = (String[]) list2.toArray(new String[i10])) == null) {
                                                        strArr2 = new String[i10];
                                                    }
                                                    Headers headers3 = request4.getHeaders();
                                                    Map<String, String> params2 = request4.getParams();
                                                    eVar2.getClass();
                                                    String strH2 = p301ob.e.h(strArr, strArr2, headers3, params2);
                                                    aVar.f76526a = eVar3;
                                                    aVar.f76527b = request4;
                                                    aVar.f76528c = f12;
                                                    aVar.f76529d = bag3;
                                                    aVar.f76530e = uri;
                                                    aVar.f76531f = eVar2;
                                                    aVar.f76532g = it;
                                                    aVar.f76533h = f12;
                                                    aVar.l = 5;
                                                    byte[] bytes3 = strH2.getBytes(C1150b.f5517b);
                                                    l.f(bytes3, "getBytes(...)");
                                                    serializableG = eVar2.g(bytes3, aVar);
                                                    if (serializableG != aVar2) {
                                                        uri2 = uri;
                                                        t12 = serializableG;
                                                        f16 = f12;
                                                        f12.f62969a = t12;
                                                        uri = uri2;
                                                        f12 = f16;
                                                        if (it.hasNext()) {
                                                            eVar = eVar3;
                                                            bag = bag3;
                                                            request5 = request4;
                                                            if (f12.f62969a == 0) {
                                                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                                                if (str != null) {
                                                                    q option7 = q.IGNORE_CASE;
                                                                    l.g(option7, "option");
                                                                    iA = option7.a();
                                                                    if ((iA & 2) != 0) {
                                                                        iA |= 64;
                                                                    }
                                                                    Pattern patternCompile7 = Pattern.compile(str, iA);
                                                                    l.f(patternCompile7, "compile(...)");
                                                                    boolValueOf = Boolean.valueOf(patternCompile7.matcher(String.valueOf(request5.getUri())).matches());
                                                                } else {
                                                                    boolValueOf = null;
                                                                }
                                                                if (l.c(boolValueOf, Boolean.TRUE)) {
                                                                    p301ob.e eVar12 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                                                    ob.e.a aVar9 = ob.e.a.AccountCreation;
                                                                    aVar.f76526a = request5;
                                                                    aVar.f76527b = f12;
                                                                    aVar.f76528c = f12;
                                                                    aVar.f76529d = null;
                                                                    aVar.f76530e = null;
                                                                    aVar.f76531f = null;
                                                                    aVar.f76532g = null;
                                                                    aVar.f76533h = null;
                                                                    aVar.l = 6;
                                                                    serializableE = eVar12.e(aVar9, new byte[0], aVar);
                                                                    if (serializableE != aVar2) {
                                                                        f15 = f12;
                                                                        t13 = serializableE;
                                                                        f12.f62969a = t13;
                                                                        f12 = f15;
                                                                    }
                                                                }
                                                            } else {
                                                                K.c(Log.i(eVar.f76525a, "Sig not needed"));
                                                            }
                                                            if (((byte[]) f12.f62969a) != null) {
                                                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                                                            }
                                                            return Unit.f62964a;
                                                        }
                                                        Map.Entry entry4 = (Map.Entry) it.next();
                                                        path3 = uri.getPath();
                                                        if (path3 == null) {
                                                        }
                                                    }
                                                } else {
                                                    i10 = 0;
                                                }
                                                strArr = new String[i10];
                                                if (list2 != null) {
                                                    strArr2 = new String[i10];
                                                } else {
                                                    strArr2 = new String[i10];
                                                }
                                                Headers headers4 = request4.getHeaders();
                                                Map<String, String> params3 = request4.getParams();
                                                eVar2.getClass();
                                                String strH3 = p301ob.e.h(strArr, strArr2, headers4, params3);
                                                aVar.f76526a = eVar3;
                                                aVar.f76527b = request4;
                                                aVar.f76528c = f12;
                                                aVar.f76529d = bag3;
                                                aVar.f76530e = uri;
                                                aVar.f76531f = eVar2;
                                                aVar.f76532g = it;
                                                aVar.f76533h = f12;
                                                aVar.l = 5;
                                                byte[] bytes4 = strH3.getBytes(C1150b.f5517b);
                                                l.f(bytes4, "getBytes(...)");
                                                serializableG = eVar2.g(bytes4, aVar);
                                                if (serializableG != aVar2) {
                                                    uri2 = uri;
                                                    t12 = serializableG;
                                                    f16 = f12;
                                                    f12.f62969a = t12;
                                                    uri = uri2;
                                                    f12 = f16;
                                                    if (it.hasNext()) {
                                                        eVar = eVar3;
                                                        bag = bag3;
                                                        request5 = request4;
                                                        if (f12.f62969a == 0) {
                                                            str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                                            if (str != null) {
                                                                q option8 = q.IGNORE_CASE;
                                                                l.g(option8, "option");
                                                                iA = option8.a();
                                                                if ((iA & 2) != 0) {
                                                                    iA |= 64;
                                                                }
                                                                Pattern patternCompile8 = Pattern.compile(str, iA);
                                                                l.f(patternCompile8, "compile(...)");
                                                                boolValueOf = Boolean.valueOf(patternCompile8.matcher(String.valueOf(request5.getUri())).matches());
                                                            } else {
                                                                boolValueOf = null;
                                                            }
                                                            if (l.c(boolValueOf, Boolean.TRUE)) {
                                                                p301ob.e eVar13 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                                                ob.e.a aVar10 = ob.e.a.AccountCreation;
                                                                aVar.f76526a = request5;
                                                                aVar.f76527b = f12;
                                                                aVar.f76528c = f12;
                                                                aVar.f76529d = null;
                                                                aVar.f76530e = null;
                                                                aVar.f76531f = null;
                                                                aVar.f76532g = null;
                                                                aVar.f76533h = null;
                                                                aVar.l = 6;
                                                                serializableE = eVar13.e(aVar10, new byte[0], aVar);
                                                                if (serializableE != aVar2) {
                                                                    f15 = f12;
                                                                    t13 = serializableE;
                                                                    f12.f62969a = t13;
                                                                    f12 = f15;
                                                                }
                                                            }
                                                        } else {
                                                            K.c(Log.i(eVar.f76525a, "Sig not needed"));
                                                        }
                                                        if (((byte[]) f12.f62969a) != null) {
                                                            request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                                                        }
                                                        return Unit.f62964a;
                                                    }
                                                    Map.Entry entry5 = (Map.Entry) it.next();
                                                    path3 = uri.getPath();
                                                    if (path3 == null) {
                                                    }
                                                }
                                            } else {
                                                it2 = it2;
                                            }
                                            if (it2.hasNext()) {
                                                Map.Entry entry6 = (Map.Entry) it2.next();
                                                String path5 = uri.getPath();
                                                if (path5 == null) {
                                                }
                                                it2 = it2;
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
                return aVar2;
            case 1:
                F f17 = aVar.f76528c;
                request2 = (Request) aVar.f76527b;
                e eVar14 = (e) aVar.f76526a;
                r.b(obj3);
                fA = f17;
                eVar4 = eVar14;
                obj = obj3;
                bag = (Bag) obj;
                map = (Map) bag.valueFromPath((Object) null, "sign-sap-request");
                arrayList = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", "actions"});
                map2 = (Map) bag.valueFromPath((Object) null, new String[]{"signed-actions", "apiToken"});
                ArrayList arrayList8 = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", "headers"});
                ArrayList arrayList9 = (ArrayList) bag.valueFromPath((Object) null, new String[]{"musicCommon", "musicMescal", SearchStorePageResponse.FIELDS});
                map3 = (Map) bag.valueFromPath((Object) null, new String[]{"signed-actions"});
                uri3 = Uri.parse(String.valueOf(request2.getUri()));
                if (uri3 == null) {
                    String str8 = eVar4.f76525a;
                    Objects.toString(request2.getUri());
                    return Unit.f62964a;
                }
                if (map != null) {
                }
                String str9 = eVar4.f76525a;
                Objects.toString(map);
                Objects.toString(arrayList);
                Objects.toString(map2);
                Objects.toString(map3);
                return Unit.f62964a;
            case 2:
                f14 = (F) aVar.f76530e;
                bag2 = aVar.f76529d;
                f11 = aVar.f76528c;
                request3 = (Request) aVar.f76527b;
                eVar = (e) aVar.f76526a;
                r.b(obj3);
                t11 = obj3;
                f14.f62969a = t11;
                bag = bag2;
                f12 = f11;
                request5 = request3;
                if (f12.f62969a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        q option9 = q.IGNORE_CASE;
                        l.g(option9, "option");
                        iA = option9.a();
                        if ((iA & 2) != 0) {
                            iA |= 64;
                        }
                        Pattern patternCompile9 = Pattern.compile(str, iA);
                        l.f(patternCompile9, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile9.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (l.c(boolValueOf, Boolean.TRUE)) {
                        p301ob.e eVar15 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                        ob.e.a aVar11 = ob.e.a.AccountCreation;
                        aVar.f76526a = request5;
                        aVar.f76527b = f12;
                        aVar.f76528c = f12;
                        aVar.f76529d = null;
                        aVar.f76530e = null;
                        aVar.f76531f = null;
                        aVar.f76532g = null;
                        aVar.f76533h = null;
                        aVar.l = 6;
                        serializableE = eVar15.e(aVar11, new byte[0], aVar);
                        if (serializableE != aVar2) {
                            f15 = f12;
                            t13 = serializableE;
                            f12.f62969a = t13;
                            f12 = f15;
                        }
                        return aVar2;
                    }
                } else {
                    K.c(Log.i(eVar.f76525a, "Sig not needed"));
                }
                if (((byte[]) f12.f62969a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                }
                return Unit.f62964a;
            case 3:
                f10 = (F) aVar.f76530e;
                bag2 = aVar.f76529d;
                f11 = aVar.f76528c;
                request3 = (Request) aVar.f76527b;
                eVar = (e) aVar.f76526a;
                r.b(obj3);
                t9 = obj3;
                f10.f62969a = t9;
                bag = bag2;
                f12 = f11;
                request5 = request3;
                if (f12.f62969a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        q option10 = q.IGNORE_CASE;
                        l.g(option10, "option");
                        iA = option10.a();
                        if ((iA & 2) != 0) {
                            iA |= 64;
                        }
                        Pattern patternCompile10 = Pattern.compile(str, iA);
                        l.f(patternCompile10, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile10.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (l.c(boolValueOf, Boolean.TRUE)) {
                        p301ob.e eVar16 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                        ob.e.a aVar12 = ob.e.a.AccountCreation;
                        aVar.f76526a = request5;
                        aVar.f76527b = f12;
                        aVar.f76528c = f12;
                        aVar.f76529d = null;
                        aVar.f76530e = null;
                        aVar.f76531f = null;
                        aVar.f76532g = null;
                        aVar.f76533h = null;
                        aVar.l = 6;
                        serializableE = eVar16.e(aVar12, new byte[0], aVar);
                        if (serializableE != aVar2) {
                            f15 = f12;
                            t13 = serializableE;
                            f12.f62969a = t13;
                            f12 = f15;
                        }
                        return aVar2;
                    }
                } else {
                    K.c(Log.i(eVar.f76525a, "Sig not needed"));
                }
                if (((byte[]) f12.f62969a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                }
                return Unit.f62964a;
            case 4:
                f13 = (F) aVar.f76530e;
                bag2 = aVar.f76529d;
                f11 = aVar.f76528c;
                request3 = (Request) aVar.f76527b;
                eVar = (e) aVar.f76526a;
                r.b(obj3);
                t10 = obj3;
                f13.f62969a = t10;
                bag = bag2;
                f12 = f11;
                request5 = request3;
                if (f12.f62969a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        q option11 = q.IGNORE_CASE;
                        l.g(option11, "option");
                        iA = option11.a();
                        if ((iA & 2) != 0) {
                            iA |= 64;
                        }
                        Pattern patternCompile11 = Pattern.compile(str, iA);
                        l.f(patternCompile11, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile11.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (l.c(boolValueOf, Boolean.TRUE)) {
                        p301ob.e eVar17 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                        ob.e.a aVar13 = ob.e.a.AccountCreation;
                        aVar.f76526a = request5;
                        aVar.f76527b = f12;
                        aVar.f76528c = f12;
                        aVar.f76529d = null;
                        aVar.f76530e = null;
                        aVar.f76531f = null;
                        aVar.f76532g = null;
                        aVar.f76533h = null;
                        aVar.l = 6;
                        serializableE = eVar17.e(aVar13, new byte[0], aVar);
                        if (serializableE != aVar2) {
                            f15 = f12;
                            t13 = serializableE;
                            f12.f62969a = t13;
                            f12 = f15;
                        }
                        return aVar2;
                    }
                } else {
                    K.c(Log.i(eVar.f76525a, "Sig not needed"));
                }
                if (((byte[]) f12.f62969a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                }
                return Unit.f62964a;
            case 5:
                f12 = aVar.f76533h;
                it = aVar.f76532g;
                eVar2 = aVar.f76531f;
                Uri uri5 = (Uri) aVar.f76530e;
                bag3 = aVar.f76529d;
                f16 = aVar.f76528c;
                request4 = (Request) aVar.f76527b;
                eVar3 = (e) aVar.f76526a;
                r.b(obj3);
                uri2 = uri5;
                obj2 = SearchStorePageResponse.FIELDS;
                t12 = obj3;
                f12.f62969a = t12;
                uri = uri2;
                f12 = f16;
                while (true) {
                    if (it.hasNext()) {
                        eVar = eVar3;
                        bag = bag3;
                        request5 = request4;
                        if (f12.f62969a == 0) {
                            str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                            if (str != null) {
                                q option12 = q.IGNORE_CASE;
                                l.g(option12, "option");
                                iA = option12.a();
                                if ((iA & 2) != 0) {
                                    iA |= 64;
                                }
                                Pattern patternCompile12 = Pattern.compile(str, iA);
                                l.f(patternCompile12, "compile(...)");
                                boolValueOf = Boolean.valueOf(patternCompile12.matcher(String.valueOf(request5.getUri())).matches());
                            } else {
                                boolValueOf = null;
                            }
                            if (l.c(boolValueOf, Boolean.TRUE)) {
                                p301ob.e eVar18 = new p301ob.e(C5335f0.z().b("timeLimited"), ob.e.b.TimeLimited);
                                ob.e.a aVar14 = ob.e.a.AccountCreation;
                                aVar.f76526a = request5;
                                aVar.f76527b = f12;
                                aVar.f76528c = f12;
                                aVar.f76529d = null;
                                aVar.f76530e = null;
                                aVar.f76531f = null;
                                aVar.f76532g = null;
                                aVar.f76533h = null;
                                aVar.l = 6;
                                serializableE = eVar18.e(aVar14, new byte[0], aVar);
                                if (serializableE != aVar2) {
                                    f15 = f12;
                                    t13 = serializableE;
                                    f12.f62969a = t13;
                                    f12 = f15;
                                }
                            }
                        } else {
                            K.c(Log.i(eVar.f76525a, "Sig not needed"));
                        }
                        if (((byte[]) f12.f62969a) != null) {
                            request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                        }
                        return Unit.f62964a;
                    }
                    Map.Entry entry7 = (Map.Entry) it.next();
                    path3 = uri.getPath();
                    if (path3 == null) {
                    }
                    return aVar2;
                }
            case 6:
                f12 = aVar.f76528c;
                f15 = (F) aVar.f76527b;
                request5 = (Request) aVar.f76526a;
                r.b(obj3);
                t13 = obj3;
                f12.f62969a = t13;
                f12 = f15;
                if (((byte[]) f12.f62969a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(com.apple.android.music.storeapi.bplist.e.b((byte[]) f12.f62969a), C1150b.f5517b));
                }
                return Unit.f62964a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // p420ub.f
    public final void b(Request request) {
    }
}
