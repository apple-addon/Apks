package p896ub;

import ai.C8541r;
import android.net.Uri;
import android.util.Log;
import com.apple.android.music.model.SearchStorePageResponse;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p149Gj.EnumC1726q;
import p195J3.C2535y;
import p292Nj.C4060K;
import p796ob.C21172e;

/* JADX INFO: renamed from: ub.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23442e implements InterfaceC23443f {

    /* JADX INFO: renamed from: a */
    public final String f78273a = C23442e.class.getSimpleName();

    /* JADX INFO: renamed from: ub.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.decorators.MescalRequestDecorator", m24904f = "MescalRequestDecorator.kt", m24905l = {28, 57, 60, 72, 84, 100}, m24906m = "apply")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f78274a;

        /* JADX INFO: renamed from: b */
        public Object f78275b;

        /* JADX INFO: renamed from: c */
        public C19964F f78276c;

        /* JADX INFO: renamed from: d */
        public Bag f78277d;

        /* JADX INFO: renamed from: e */
        public Object f78278e;

        /* JADX INFO: renamed from: f */
        public C21172e f78279f;

        /* JADX INFO: renamed from: g */
        public Iterator f78280g;

        /* JADX INFO: renamed from: h */
        public C19964F f78281h;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f78282j;

        /* JADX INFO: renamed from: l */
        public int f78284l;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f78282j = obj;
            this.f78284l |= Integer.MIN_VALUE;
            return C23442e.this.mo29726a(null, this);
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
    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: a */
    public final Object mo29726a(Request request, Continuation<? super Unit> continuation) throws Exception {
        a aVar;
        C19964F c19964fM4050a;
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
        C23442e c23442e;
        C19964F c19964f;
        Request request3;
        Bag bag2;
        T t9;
        C19964F c19964f2;
        Object obj2;
        Request request4;
        Iterator it;
        Bag bag3;
        C21172e c21172e;
        C23442e c23442e2;
        C19964F c19964f3;
        Uri uri;
        C19964F c19964f4;
        T t10;
        Request request5;
        C19964F c19964f5;
        T t11;
        String str;
        Boolean boolValueOf;
        Serializable serializableM27871e;
        C19964F c19964f6;
        int iM2951a;
        String path3;
        int i10;
        String[] strArr;
        String[] strArr2;
        Serializable serializableM27873g;
        Uri uri2;
        T t12;
        C19964F c19964f7;
        T t13;
        C23442e c23442e3 = this;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.f78284l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f78284l = i11 - Integer.MIN_VALUE;
            } else {
                aVar = c23442e3.new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = c23442e3.new a((AbstractC18775c) continuation);
        }
        Object obj3 = aVar.f78282j;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        Uri uri3 = null;
        switch (aVar.f78284l) {
            case 0:
                c19964fM4050a = C2535y.m4050a(obj3);
                C20307b c20307bM1394e = C0767v.m1394e();
                aVar.f78274a = c23442e3;
                aVar.f78275b = request;
                aVar.f78276c = c19964fM4050a;
                aVar.f78284l = 1;
                Object objM26789b = C20307b.m26789b(c20307bM1394e, null, aVar, 3);
                if (objM26789b != enumC18475a) {
                    obj = objM26789b;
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
                        String str2 = c23442e3.f78273a;
                        Objects.toString(request2.getUri());
                        return Unit.f64582a;
                    }
                    if (map != null || arrayList == null || map2 == null || map3 == null) {
                        String str3 = c23442e3.f78273a;
                        Objects.toString(map);
                        Objects.toString(arrayList);
                        Objects.toString(map2);
                        Objects.toString(map3);
                        return Unit.f64582a;
                    }
                    C21172e c21172e2 = new C21172e(C0767v.m1394e().m26796h().f65953b);
                    boolean zM27866i = C21172e.m27866i(uri3, map);
                    Uri uri4 = uri3;
                    String[] actionsArray = (String[]) arrayList.toArray(new String[0]);
                    C19981l.m26525g(actionsArray, "actionsArray");
                    String lastPathSegment = uri4.getLastPathSegment();
                    if ((lastPathSegment == null || lastPathSegment.length() != 0) && ((path = uri4.getPath()) == null || path.length() != 0)) {
                        int length = actionsArray.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 < length) {
                                int i13 = i12;
                                z10 = zM27866i;
                                if (C1732w.m2980y(lastPathSegment, actionsArray[i13], false)) {
                                    z11 = true;
                                } else {
                                    i12 = i13 + 1;
                                    zM27866i = z10;
                                }
                            } else {
                                z10 = zM27866i;
                                z11 = false;
                            }
                        }
                    } else {
                        z10 = zM27866i;
                        z11 = false;
                    }
                    String lastPathSegment2 = uri4.getLastPathSegment();
                    boolean zContainsKey = ((lastPathSegment2 == null || lastPathSegment2.length() != 0) && ((path2 = uri4.getPath()) == null || path2.length() != 0)) ? map2.containsKey(lastPathSegment2) : false;
                    if (request2.getMethod() == Request.Method.GET && z11) {
                        if (arrayList2 == null || arrayList3 == null) {
                            c23442e = c23442e3;
                            c19964f3 = c19964fM4050a;
                            request5 = request2;
                            if (c19964f3.f64587a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    EnumC1726q option = EnumC1726q.IGNORE_CASE;
                                    C19981l.m26525g(option, "option");
                                    iM2951a = option.m2951a();
                                    if ((iM2951a & 2) != 0) {
                                        iM2951a |= 64;
                                    }
                                    Pattern patternCompile = Pattern.compile(str, iM2951a);
                                    C19981l.m26524f(patternCompile, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    C21172e c21172e3 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                    C21172e.a aVar2 = C21172e.a.AccountCreation;
                                    aVar.f78274a = request5;
                                    aVar.f78275b = c19964f3;
                                    aVar.f78276c = c19964f3;
                                    aVar.f78277d = null;
                                    aVar.f78278e = null;
                                    aVar.f78279f = null;
                                    aVar.f78280g = null;
                                    aVar.f78281h = null;
                                    aVar.f78284l = 6;
                                    serializableM27871e = c21172e3.m27871e(aVar2, new byte[0], aVar);
                                    if (serializableM27871e != enumC18475a) {
                                        c19964f6 = c19964f3;
                                        t13 = serializableM27871e;
                                        c19964f3.f64587a = t13;
                                        c19964f3 = c19964f6;
                                    }
                                }
                            } else {
                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                            }
                            if (((byte[]) c19964f3.f64587a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                            }
                            return Unit.f64582a;
                        }
                        String strM27865h = C21172e.m27865h((String[]) arrayList2.toArray(new String[0]), (String[]) arrayList3.toArray(new String[0]), request2.getHeaders(), request2.getParams());
                        aVar.f78274a = c23442e3;
                        aVar.f78275b = request2;
                        aVar.f78276c = c19964fM4050a;
                        aVar.f78277d = bag;
                        aVar.f78278e = c19964fM4050a;
                        aVar.f78284l = 2;
                        byte[] bytes = strM27865h.getBytes(C1711b.f5563b);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        Serializable serializableM27873g2 = c21172e2.m27873g(bytes, aVar);
                        if (serializableM27873g2 != enumC18475a) {
                            c23442e = c23442e3;
                            c19964f5 = c19964fM4050a;
                            request3 = request2;
                            bag2 = bag;
                            t11 = serializableM27873g2;
                            c19964f2 = c19964f5;
                            c19964f5.f64587a = t11;
                            bag = bag2;
                            c19964f3 = c19964f2;
                            request5 = request3;
                            if (c19964f3.f64587a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    EnumC1726q option2 = EnumC1726q.IGNORE_CASE;
                                    C19981l.m26525g(option2, "option");
                                    iM2951a = option2.m2951a();
                                    if ((iM2951a & 2) != 0) {
                                        iM2951a |= 64;
                                    }
                                    Pattern patternCompile2 = Pattern.compile(str, iM2951a);
                                    C19981l.m26524f(patternCompile2, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile2.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    C21172e c21172e4 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                    C21172e.a aVar3 = C21172e.a.AccountCreation;
                                    aVar.f78274a = request5;
                                    aVar.f78275b = c19964f3;
                                    aVar.f78276c = c19964f3;
                                    aVar.f78277d = null;
                                    aVar.f78278e = null;
                                    aVar.f78279f = null;
                                    aVar.f78280g = null;
                                    aVar.f78281h = null;
                                    aVar.f78284l = 6;
                                    serializableM27871e = c21172e4.m27871e(aVar3, new byte[0], aVar);
                                    if (serializableM27871e != enumC18475a) {
                                        c19964f6 = c19964f3;
                                        t13 = serializableM27871e;
                                        c19964f3.f64587a = t13;
                                        c19964f3 = c19964f6;
                                    }
                                }
                            } else {
                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                            }
                            if (((byte[]) c19964f3.f64587a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                            }
                            return Unit.f64582a;
                        }
                    } else if (z10 || z11) {
                        byte[] body = request2.getBody();
                        aVar.f78274a = c23442e3;
                        aVar.f78275b = request2;
                        aVar.f78276c = c19964fM4050a;
                        aVar.f78277d = bag;
                        aVar.f78278e = c19964fM4050a;
                        aVar.f78284l = 3;
                        Serializable serializableM27873g3 = c21172e2.m27873g(body, aVar);
                        if (serializableM27873g3 != enumC18475a) {
                            c23442e = c23442e3;
                            c19964f = c19964fM4050a;
                            request3 = request2;
                            bag2 = bag;
                            t9 = serializableM27873g3;
                            c19964f2 = c19964f;
                            c19964f.f64587a = t9;
                            bag = bag2;
                            c19964f3 = c19964f2;
                            request5 = request3;
                            if (c19964f3.f64587a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    EnumC1726q option3 = EnumC1726q.IGNORE_CASE;
                                    C19981l.m26525g(option3, "option");
                                    iM2951a = option3.m2951a();
                                    if ((iM2951a & 2) != 0) {
                                        iM2951a |= 64;
                                    }
                                    Pattern patternCompile3 = Pattern.compile(str, iM2951a);
                                    C19981l.m26524f(patternCompile3, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile3.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    C21172e c21172e5 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                    C21172e.a aVar4 = C21172e.a.AccountCreation;
                                    aVar.f78274a = request5;
                                    aVar.f78275b = c19964f3;
                                    aVar.f78276c = c19964f3;
                                    aVar.f78277d = null;
                                    aVar.f78278e = null;
                                    aVar.f78279f = null;
                                    aVar.f78280g = null;
                                    aVar.f78281h = null;
                                    aVar.f78284l = 6;
                                    serializableM27871e = c21172e5.m27871e(aVar4, new byte[0], aVar);
                                    if (serializableM27871e != enumC18475a) {
                                        c19964f6 = c19964f3;
                                        t13 = serializableM27871e;
                                        c19964f3.f64587a = t13;
                                        c19964f3 = c19964f6;
                                    }
                                }
                            } else {
                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                            }
                            if (((byte[]) c19964f3.f64587a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                            }
                            return Unit.f64582a;
                        }
                    } else if (zContainsKey) {
                        Headers headers = request2.getHeaders();
                        String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ", Locale.US).format(new Date());
                        C19981l.m26524f(str4, "format(...)");
                        headers.set(AppleHeaderName.XRequestTimeStamp, str4);
                        Object obj4 = map2.get(uri4.getLastPathSegment());
                        Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                        if (map4 == null) {
                            C4060K.m6151c(Log.e(c23442e3.f78273a, "Failed to get the apiSpecific Map."));
                            c23442e = c23442e3;
                            c19964f3 = c19964fM4050a;
                            request5 = request2;
                            if (c19964f3.f64587a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    EnumC1726q option4 = EnumC1726q.IGNORE_CASE;
                                    C19981l.m26525g(option4, "option");
                                    iM2951a = option4.m2951a();
                                    if ((iM2951a & 2) != 0) {
                                        iM2951a |= 64;
                                    }
                                    Pattern patternCompile4 = Pattern.compile(str, iM2951a);
                                    C19981l.m26524f(patternCompile4, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile4.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    C21172e c21172e6 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                    C21172e.a aVar5 = C21172e.a.AccountCreation;
                                    aVar.f78274a = request5;
                                    aVar.f78275b = c19964f3;
                                    aVar.f78276c = c19964f3;
                                    aVar.f78277d = null;
                                    aVar.f78278e = null;
                                    aVar.f78279f = null;
                                    aVar.f78280g = null;
                                    aVar.f78281h = null;
                                    aVar.f78284l = 6;
                                    serializableM27871e = c21172e6.m27871e(aVar5, new byte[0], aVar);
                                    if (serializableM27871e != enumC18475a) {
                                        c19964f6 = c19964f3;
                                        t13 = serializableM27871e;
                                        c19964f3.f64587a = t13;
                                        c19964f3 = c19964f6;
                                    }
                                }
                            } else {
                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                            }
                            if (((byte[]) c19964f3.f64587a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                            }
                            return Unit.f64582a;
                        }
                        Headers headers2 = request2.getHeaders();
                        Map<String, String> params = request2.getParams();
                        C19981l.m26525g(headers2, "headers");
                        C19981l.m26525g(params, "params");
                        Object obj5 = map4.get("headers");
                        ArrayList<String> arrayList4 = obj5 instanceof ArrayList ? (ArrayList) obj5 : null;
                        Object obj6 = map4.get(SearchStorePageResponse.FIELDS);
                        ArrayList arrayList5 = obj6 instanceof ArrayList ? (ArrayList) obj6 : null;
                        String string = "";
                        if (arrayList4 != null) {
                            for (String str5 : arrayList4) {
                                for (Pair<? extends String, ? extends Object> pair : headers2) {
                                    ArrayList arrayList6 = arrayList5;
                                    if (C1732w.m2975t(str5, pair.getFirst()) == 0) {
                                        Object second = pair.getSecond();
                                        String str6 = second instanceof String ? (String) second : null;
                                        if (str6 != null) {
                                            string = ((Object) string) + C1708A.m2880k0(str6).toString();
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
                                    if (C1732w.m2975t(str7, entry.getKey()) == 0) {
                                        String value = entry.getValue();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append((Object) string);
                                        sb2.append((Object) value);
                                        string = sb2.toString();
                                    }
                                }
                            }
                        }
                        aVar.f78274a = c23442e3;
                        aVar.f78275b = request2;
                        aVar.f78276c = c19964fM4050a;
                        aVar.f78277d = bag;
                        aVar.f78278e = c19964fM4050a;
                        aVar.f78284l = 4;
                        byte[] bytes2 = string.getBytes(C1711b.f5563b);
                        C19981l.m26524f(bytes2, "getBytes(...)");
                        Serializable serializableM27873g4 = c21172e2.m27873g(bytes2, aVar);
                        if (serializableM27873g4 != enumC18475a) {
                            c23442e = c23442e3;
                            c19964f4 = c19964fM4050a;
                            request3 = request2;
                            bag2 = bag;
                            t10 = serializableM27873g4;
                            c19964f2 = c19964f4;
                            c19964f4.f64587a = t10;
                            bag = bag2;
                            c19964f3 = c19964f2;
                            request5 = request3;
                            if (c19964f3.f64587a == 0) {
                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                if (str != null) {
                                    EnumC1726q option5 = EnumC1726q.IGNORE_CASE;
                                    C19981l.m26525g(option5, "option");
                                    iM2951a = option5.m2951a();
                                    if ((iM2951a & 2) != 0) {
                                        iM2951a |= 64;
                                    }
                                    Pattern patternCompile5 = Pattern.compile(str, iM2951a);
                                    C19981l.m26524f(patternCompile5, "compile(...)");
                                    boolValueOf = Boolean.valueOf(patternCompile5.matcher(String.valueOf(request5.getUri())).matches());
                                } else {
                                    boolValueOf = null;
                                }
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    C21172e c21172e7 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                    C21172e.a aVar6 = C21172e.a.AccountCreation;
                                    aVar.f78274a = request5;
                                    aVar.f78275b = c19964f3;
                                    aVar.f78276c = c19964f3;
                                    aVar.f78277d = null;
                                    aVar.f78278e = null;
                                    aVar.f78279f = null;
                                    aVar.f78280g = null;
                                    aVar.f78281h = null;
                                    aVar.f78284l = 6;
                                    serializableM27871e = c21172e7.m27871e(aVar6, new byte[0], aVar);
                                    if (serializableM27871e != enumC18475a) {
                                        c19964f6 = c19964f3;
                                        t13 = serializableM27871e;
                                        c19964f3.f64587a = t13;
                                        c19964f3 = c19964f6;
                                    }
                                }
                            } else {
                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                            }
                            if (((byte[]) c19964f3.f64587a) != null) {
                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                            }
                            return Unit.f64582a;
                        }
                    } else {
                        obj2 = SearchStorePageResponse.FIELDS;
                        request4 = request2;
                        it = map3.entrySet().iterator();
                        bag3 = bag;
                        c21172e = c21172e2;
                        c23442e2 = c23442e3;
                        c19964f3 = c19964fM4050a;
                        uri = uri4;
                        while (true) {
                            if (it.hasNext()) {
                                c23442e = c23442e2;
                                bag = bag3;
                                request5 = request4;
                                if (c19964f3.f64587a == 0) {
                                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                    if (str != null) {
                                        EnumC1726q option6 = EnumC1726q.IGNORE_CASE;
                                        C19981l.m26525g(option6, "option");
                                        iM2951a = option6.m2951a();
                                        if ((iM2951a & 2) != 0) {
                                            iM2951a |= 64;
                                        }
                                        Pattern patternCompile6 = Pattern.compile(str, iM2951a);
                                        C19981l.m26524f(patternCompile6, "compile(...)");
                                        boolValueOf = Boolean.valueOf(patternCompile6.matcher(String.valueOf(request5.getUri())).matches());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                        C21172e c21172e8 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                        C21172e.a aVar7 = C21172e.a.AccountCreation;
                                        aVar.f78274a = request5;
                                        aVar.f78275b = c19964f3;
                                        aVar.f78276c = c19964f3;
                                        aVar.f78277d = null;
                                        aVar.f78278e = null;
                                        aVar.f78279f = null;
                                        aVar.f78280g = null;
                                        aVar.f78281h = null;
                                        aVar.f78284l = 6;
                                        serializableM27871e = c21172e8.m27871e(aVar7, new byte[0], aVar);
                                        if (serializableM27871e != enumC18475a) {
                                            c19964f6 = c19964f3;
                                            t13 = serializableM27871e;
                                            c19964f3.f64587a = t13;
                                            c19964f3 = c19964f6;
                                        }
                                    }
                                } else {
                                    C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                                }
                                if (((byte[]) c19964f3.f64587a) != null) {
                                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                                }
                                return Unit.f64582a;
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            path3 = uri.getPath();
                            if (path3 == null && C1708A.m2849F(path3, (CharSequence) entry2.getKey(), false)) {
                                Object value2 = entry2.getValue();
                                Map map5 = value2 instanceof Map ? (Map) value2 : null;
                                if (map5 != null) {
                                    Iterator it2 = map5.entrySet().iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Map.Entry entry3 = (Map.Entry) it2.next();
                                            String path4 = uri.getPath();
                                            if (path4 == null && C1708A.m2849F(path4, (CharSequence) entry3.getKey(), false)) {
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
                                                    c21172e.getClass();
                                                    String strM27865h2 = C21172e.m27865h(strArr, strArr2, headers3, params2);
                                                    aVar.f78274a = c23442e2;
                                                    aVar.f78275b = request4;
                                                    aVar.f78276c = c19964f3;
                                                    aVar.f78277d = bag3;
                                                    aVar.f78278e = uri;
                                                    aVar.f78279f = c21172e;
                                                    aVar.f78280g = it;
                                                    aVar.f78281h = c19964f3;
                                                    aVar.f78284l = 5;
                                                    byte[] bytes3 = strM27865h2.getBytes(C1711b.f5563b);
                                                    C19981l.m26524f(bytes3, "getBytes(...)");
                                                    serializableM27873g = c21172e.m27873g(bytes3, aVar);
                                                    if (serializableM27873g != enumC18475a) {
                                                        uri2 = uri;
                                                        t12 = serializableM27873g;
                                                        c19964f7 = c19964f3;
                                                        c19964f3.f64587a = t12;
                                                        uri = uri2;
                                                        c19964f3 = c19964f7;
                                                        if (it.hasNext()) {
                                                            c23442e = c23442e2;
                                                            bag = bag3;
                                                            request5 = request4;
                                                            if (c19964f3.f64587a == 0) {
                                                                str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                                                if (str != null) {
                                                                    EnumC1726q option7 = EnumC1726q.IGNORE_CASE;
                                                                    C19981l.m26525g(option7, "option");
                                                                    iM2951a = option7.m2951a();
                                                                    if ((iM2951a & 2) != 0) {
                                                                        iM2951a |= 64;
                                                                    }
                                                                    Pattern patternCompile7 = Pattern.compile(str, iM2951a);
                                                                    C19981l.m26524f(patternCompile7, "compile(...)");
                                                                    boolValueOf = Boolean.valueOf(patternCompile7.matcher(String.valueOf(request5.getUri())).matches());
                                                                } else {
                                                                    boolValueOf = null;
                                                                }
                                                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                                                    C21172e c21172e9 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                                                    C21172e.a aVar8 = C21172e.a.AccountCreation;
                                                                    aVar.f78274a = request5;
                                                                    aVar.f78275b = c19964f3;
                                                                    aVar.f78276c = c19964f3;
                                                                    aVar.f78277d = null;
                                                                    aVar.f78278e = null;
                                                                    aVar.f78279f = null;
                                                                    aVar.f78280g = null;
                                                                    aVar.f78281h = null;
                                                                    aVar.f78284l = 6;
                                                                    serializableM27871e = c21172e9.m27871e(aVar8, new byte[0], aVar);
                                                                    if (serializableM27871e != enumC18475a) {
                                                                        c19964f6 = c19964f3;
                                                                        t13 = serializableM27871e;
                                                                        c19964f3.f64587a = t13;
                                                                        c19964f3 = c19964f6;
                                                                    }
                                                                }
                                                            } else {
                                                                C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                                                            }
                                                            if (((byte[]) c19964f3.f64587a) != null) {
                                                                request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                                                            }
                                                            return Unit.f64582a;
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
                                                c21172e.getClass();
                                                String strM27865h3 = C21172e.m27865h(strArr, strArr2, headers4, params3);
                                                aVar.f78274a = c23442e2;
                                                aVar.f78275b = request4;
                                                aVar.f78276c = c19964f3;
                                                aVar.f78277d = bag3;
                                                aVar.f78278e = uri;
                                                aVar.f78279f = c21172e;
                                                aVar.f78280g = it;
                                                aVar.f78281h = c19964f3;
                                                aVar.f78284l = 5;
                                                byte[] bytes4 = strM27865h3.getBytes(C1711b.f5563b);
                                                C19981l.m26524f(bytes4, "getBytes(...)");
                                                serializableM27873g = c21172e.m27873g(bytes4, aVar);
                                                if (serializableM27873g != enumC18475a) {
                                                    uri2 = uri;
                                                    t12 = serializableM27873g;
                                                    c19964f7 = c19964f3;
                                                    c19964f3.f64587a = t12;
                                                    uri = uri2;
                                                    c19964f3 = c19964f7;
                                                    if (it.hasNext()) {
                                                        c23442e = c23442e2;
                                                        bag = bag3;
                                                        request5 = request4;
                                                        if (c19964f3.f64587a == 0) {
                                                            str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                                                            if (str != null) {
                                                                EnumC1726q option8 = EnumC1726q.IGNORE_CASE;
                                                                C19981l.m26525g(option8, "option");
                                                                iM2951a = option8.m2951a();
                                                                if ((iM2951a & 2) != 0) {
                                                                    iM2951a |= 64;
                                                                }
                                                                Pattern patternCompile8 = Pattern.compile(str, iM2951a);
                                                                C19981l.m26524f(patternCompile8, "compile(...)");
                                                                boolValueOf = Boolean.valueOf(patternCompile8.matcher(String.valueOf(request5.getUri())).matches());
                                                            } else {
                                                                boolValueOf = null;
                                                            }
                                                            if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                                                C21172e c21172e10 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                                                C21172e.a aVar9 = C21172e.a.AccountCreation;
                                                                aVar.f78274a = request5;
                                                                aVar.f78275b = c19964f3;
                                                                aVar.f78276c = c19964f3;
                                                                aVar.f78277d = null;
                                                                aVar.f78278e = null;
                                                                aVar.f78279f = null;
                                                                aVar.f78280g = null;
                                                                aVar.f78281h = null;
                                                                aVar.f78284l = 6;
                                                                serializableM27871e = c21172e10.m27871e(aVar9, new byte[0], aVar);
                                                                if (serializableM27871e != enumC18475a) {
                                                                    c19964f6 = c19964f3;
                                                                    t13 = serializableM27871e;
                                                                    c19964f3.f64587a = t13;
                                                                    c19964f3 = c19964f6;
                                                                }
                                                            }
                                                        } else {
                                                            C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                                                        }
                                                        if (((byte[]) c19964f3.f64587a) != null) {
                                                            request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                                                        }
                                                        return Unit.f64582a;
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
                return enumC18475a;
            case 1:
                C19964F c19964f8 = aVar.f78276c;
                request2 = (Request) aVar.f78275b;
                C23442e c23442e4 = (C23442e) aVar.f78274a;
                C8541r.m11034b(obj3);
                c19964fM4050a = c19964f8;
                c23442e3 = c23442e4;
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
                    String str8 = c23442e3.f78273a;
                    Objects.toString(request2.getUri());
                    return Unit.f64582a;
                }
                if (map != null) {
                }
                String str9 = c23442e3.f78273a;
                Objects.toString(map);
                Objects.toString(arrayList);
                Objects.toString(map2);
                Objects.toString(map3);
                return Unit.f64582a;
            case 2:
                c19964f5 = (C19964F) aVar.f78278e;
                bag2 = aVar.f78277d;
                c19964f2 = aVar.f78276c;
                request3 = (Request) aVar.f78275b;
                c23442e = (C23442e) aVar.f78274a;
                C8541r.m11034b(obj3);
                t11 = obj3;
                c19964f5.f64587a = t11;
                bag = bag2;
                c19964f3 = c19964f2;
                request5 = request3;
                if (c19964f3.f64587a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        EnumC1726q option9 = EnumC1726q.IGNORE_CASE;
                        C19981l.m26525g(option9, "option");
                        iM2951a = option9.m2951a();
                        if ((iM2951a & 2) != 0) {
                            iM2951a |= 64;
                        }
                        Pattern patternCompile9 = Pattern.compile(str, iM2951a);
                        C19981l.m26524f(patternCompile9, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile9.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                        C21172e c21172e11 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                        C21172e.a aVar10 = C21172e.a.AccountCreation;
                        aVar.f78274a = request5;
                        aVar.f78275b = c19964f3;
                        aVar.f78276c = c19964f3;
                        aVar.f78277d = null;
                        aVar.f78278e = null;
                        aVar.f78279f = null;
                        aVar.f78280g = null;
                        aVar.f78281h = null;
                        aVar.f78284l = 6;
                        serializableM27871e = c21172e11.m27871e(aVar10, new byte[0], aVar);
                        if (serializableM27871e != enumC18475a) {
                            c19964f6 = c19964f3;
                            t13 = serializableM27871e;
                            c19964f3.f64587a = t13;
                            c19964f3 = c19964f6;
                        }
                        return enumC18475a;
                    }
                } else {
                    C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                }
                if (((byte[]) c19964f3.f64587a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                }
                return Unit.f64582a;
            case 3:
                c19964f = (C19964F) aVar.f78278e;
                bag2 = aVar.f78277d;
                c19964f2 = aVar.f78276c;
                request3 = (Request) aVar.f78275b;
                c23442e = (C23442e) aVar.f78274a;
                C8541r.m11034b(obj3);
                t9 = obj3;
                c19964f.f64587a = t9;
                bag = bag2;
                c19964f3 = c19964f2;
                request5 = request3;
                if (c19964f3.f64587a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        EnumC1726q option10 = EnumC1726q.IGNORE_CASE;
                        C19981l.m26525g(option10, "option");
                        iM2951a = option10.m2951a();
                        if ((iM2951a & 2) != 0) {
                            iM2951a |= 64;
                        }
                        Pattern patternCompile10 = Pattern.compile(str, iM2951a);
                        C19981l.m26524f(patternCompile10, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile10.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                        C21172e c21172e12 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                        C21172e.a aVar11 = C21172e.a.AccountCreation;
                        aVar.f78274a = request5;
                        aVar.f78275b = c19964f3;
                        aVar.f78276c = c19964f3;
                        aVar.f78277d = null;
                        aVar.f78278e = null;
                        aVar.f78279f = null;
                        aVar.f78280g = null;
                        aVar.f78281h = null;
                        aVar.f78284l = 6;
                        serializableM27871e = c21172e12.m27871e(aVar11, new byte[0], aVar);
                        if (serializableM27871e != enumC18475a) {
                            c19964f6 = c19964f3;
                            t13 = serializableM27871e;
                            c19964f3.f64587a = t13;
                            c19964f3 = c19964f6;
                        }
                        return enumC18475a;
                    }
                } else {
                    C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                }
                if (((byte[]) c19964f3.f64587a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                }
                return Unit.f64582a;
            case 4:
                c19964f4 = (C19964F) aVar.f78278e;
                bag2 = aVar.f78277d;
                c19964f2 = aVar.f78276c;
                request3 = (Request) aVar.f78275b;
                c23442e = (C23442e) aVar.f78274a;
                C8541r.m11034b(obj3);
                t10 = obj3;
                c19964f4.f64587a = t10;
                bag = bag2;
                c19964f3 = c19964f2;
                request5 = request3;
                if (c19964f3.f64587a == 0) {
                    str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                    if (str != null) {
                        EnumC1726q option11 = EnumC1726q.IGNORE_CASE;
                        C19981l.m26525g(option11, "option");
                        iM2951a = option11.m2951a();
                        if ((iM2951a & 2) != 0) {
                            iM2951a |= 64;
                        }
                        Pattern patternCompile11 = Pattern.compile(str, iM2951a);
                        C19981l.m26524f(patternCompile11, "compile(...)");
                        boolValueOf = Boolean.valueOf(patternCompile11.matcher(String.valueOf(request5.getUri())).matches());
                    } else {
                        boolValueOf = null;
                    }
                    if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                        C21172e c21172e13 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                        C21172e.a aVar12 = C21172e.a.AccountCreation;
                        aVar.f78274a = request5;
                        aVar.f78275b = c19964f3;
                        aVar.f78276c = c19964f3;
                        aVar.f78277d = null;
                        aVar.f78278e = null;
                        aVar.f78279f = null;
                        aVar.f78280g = null;
                        aVar.f78281h = null;
                        aVar.f78284l = 6;
                        serializableM27871e = c21172e13.m27871e(aVar12, new byte[0], aVar);
                        if (serializableM27871e != enumC18475a) {
                            c19964f6 = c19964f3;
                            t13 = serializableM27871e;
                            c19964f3.f64587a = t13;
                            c19964f3 = c19964f6;
                        }
                        return enumC18475a;
                    }
                } else {
                    C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                }
                if (((byte[]) c19964f3.f64587a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                }
                return Unit.f64582a;
            case 5:
                c19964f3 = aVar.f78281h;
                it = aVar.f78280g;
                c21172e = aVar.f78279f;
                Uri uri5 = (Uri) aVar.f78278e;
                bag3 = aVar.f78277d;
                c19964f7 = aVar.f78276c;
                request4 = (Request) aVar.f78275b;
                c23442e2 = (C23442e) aVar.f78274a;
                C8541r.m11034b(obj3);
                uri2 = uri5;
                obj2 = SearchStorePageResponse.FIELDS;
                t12 = obj3;
                c19964f3.f64587a = t12;
                uri = uri2;
                c19964f3 = c19964f7;
                while (true) {
                    if (it.hasNext()) {
                        c23442e = c23442e2;
                        bag = bag3;
                        request5 = request4;
                        if (c19964f3.f64587a == 0) {
                            str = (String) bag.valueFromPath((Object) null, "account-flow-url-patterns");
                            if (str != null) {
                                EnumC1726q option12 = EnumC1726q.IGNORE_CASE;
                                C19981l.m26525g(option12, "option");
                                iM2951a = option12.m2951a();
                                if ((iM2951a & 2) != 0) {
                                    iM2951a |= 64;
                                }
                                Pattern patternCompile12 = Pattern.compile(str, iM2951a);
                                C19981l.m26524f(patternCompile12, "compile(...)");
                                boolValueOf = Boolean.valueOf(patternCompile12.matcher(String.valueOf(request5.getUri())).matches());
                            } else {
                                boolValueOf = null;
                            }
                            if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                C21172e c21172e14 = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
                                C21172e.a aVar13 = C21172e.a.AccountCreation;
                                aVar.f78274a = request5;
                                aVar.f78275b = c19964f3;
                                aVar.f78276c = c19964f3;
                                aVar.f78277d = null;
                                aVar.f78278e = null;
                                aVar.f78279f = null;
                                aVar.f78280g = null;
                                aVar.f78281h = null;
                                aVar.f78284l = 6;
                                serializableM27871e = c21172e14.m27871e(aVar13, new byte[0], aVar);
                                if (serializableM27871e != enumC18475a) {
                                    c19964f6 = c19964f3;
                                    t13 = serializableM27871e;
                                    c19964f3.f64587a = t13;
                                    c19964f3 = c19964f6;
                                }
                            }
                        } else {
                            C4060K.m6151c(Log.i(c23442e.f78273a, "Sig not needed"));
                        }
                        if (((byte[]) c19964f3.f64587a) != null) {
                            request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                        }
                        return Unit.f64582a;
                    }
                    Map.Entry entry7 = (Map.Entry) it.next();
                    path3 = uri.getPath();
                    if (path3 == null) {
                    }
                    return enumC18475a;
                }
            case 6:
                c19964f3 = aVar.f78276c;
                c19964f6 = (C19964F) aVar.f78275b;
                request5 = (Request) aVar.f78274a;
                C8541r.m11034b(obj3);
                t13 = obj3;
                c19964f3.f64587a = t13;
                c19964f3 = c19964f6;
                if (((byte[]) c19964f3.f64587a) != null) {
                    request5.getHeaders().set(AppleHeaderName.XAppleActionSignature, new String(C15329e.m19205b((byte[]) c19964f3.f64587a), C1711b.f5563b));
                }
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: b */
    public final void mo29727b(Request request) {
    }
}
