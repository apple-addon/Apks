package p883tb;

import ai.C8541r;
import android.net.Uri;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10087z;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p292Nj.C4078T0;
import p292Nj.C4101g;
import p306Oc.C4446c;
import p721jk.C19591l;
import p721jk.C19599t;
import p721jk.C19600u;
import p803oi.InterfaceC21238q;
import p896ub.C23438a;
import p896ub.C23439b;
import p896ub.C23440c;
import p896ub.C23442e;
import p896ub.InterfaceC23443f;
import p931wb.C24650a;
import p931wb.C24659j;
import p931wb.C24671v;
import p952xb.C25081a;
import p952xb.C25087g;
import p952xb.C25088h;
import p952xb.C25089i;
import p952xb.InterfaceC25084d;
import sb.C23150d;
import sb.InterfaceC23149c;

/* JADX INFO: renamed from: tb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC23310c {

    /* JADX INFO: renamed from: e */
    public C23314g f77932e;

    /* JADX INFO: renamed from: a */
    public final String f77928a = C19965G.f64588a.mo26494b(AbstractC23310c.class).mo26515i();

    /* JADX INFO: renamed from: b */
    public final int f77929b = 5;

    /* JADX INFO: renamed from: c */
    public final ArrayList f77930c = C10076o.m14392v(new C23439b());

    /* JADX INFO: renamed from: d */
    public List<? extends InterfaceC25084d.b> f77931d = C25088h.f85603a;

    /* JADX INFO: renamed from: f */
    public Set<String> f77933f = C10087z.f36821a;

    /* JADX INFO: renamed from: tb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f77934a;

        /* JADX INFO: renamed from: e */
        public boolean f77938e;

        /* JADX INFO: renamed from: f */
        public boolean f77939f;

        /* JADX INFO: renamed from: g */
        public C23314g f77940g;

        /* JADX INFO: renamed from: h */
        public InterfaceC21238q<? super Request, ? super Response, ? super List<? extends InterfaceC25084d>, Boolean> f77941h;

        /* JADX INFO: renamed from: b */
        public boolean f77935b = true;

        /* JADX INFO: renamed from: c */
        public boolean f77936c = true;

        /* JADX INFO: renamed from: d */
        public boolean f77937d = true;

        /* JADX INFO: renamed from: i */
        public Set<String> f77942i = C10087z.f36821a;

        /* JADX INFO: renamed from: j */
        public final Request.Builder f77943j = new Request.Builder();

        /* JADX INFO: renamed from: a */
        public final C23309b m29618a() {
            C23309b c23309b = new C23309b(this);
            boolean z10 = this.f77935b;
            ArrayList arrayList = c23309b.f77930c;
            if (z10) {
                arrayList.add(new C23442e());
            }
            if (this.f77936c) {
                arrayList.add(new C23438a());
            }
            if (this.f77937d) {
                arrayList.add(new C23440c());
            }
            if (this.f77938e) {
                List<? extends InterfaceC25084d.b> list = c23309b.f77931d;
                C24671v.a aVar = new C24671v.a();
                C19981l.m26525g(list, "<this>");
                ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
                arrayListM14428O0.add(aVar);
                c23309b.f77931d = arrayListM14428O0;
            }
            if (this.f77939f) {
                List<? extends InterfaceC25084d.b> list2 = c23309b.f77931d;
                C24671v.a aVar2 = new C24671v.a();
                C19981l.m26525g(list2, "<this>");
                ArrayList arrayListM14428O1 = C10083v.m14428O0(list2);
                arrayListM14428O1.add(aVar2);
                c23309b.f77931d = arrayListM14428O1;
            }
            C23314g c23314g = this.f77940g;
            if (c23314g != null) {
                c23309b.f77932e = c23314g;
            }
            c23309b.f77933f = this.f77942i;
            return c23309b;
        }

        /* JADX INFO: renamed from: b */
        public final void m29619b(byte[] body) {
            C19981l.m26525g(body, "body");
            this.f77943j.setBody(body);
        }

        /* JADX INFO: renamed from: c */
        public final void m29620c(String str, String value) {
            C19981l.m26525g(value, "value");
            this.f77943j.addHeader(str, value);
        }

        /* JADX INFO: renamed from: d */
        public final void m29621d(Map map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.f77943j.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m29622e(Request.Method method) {
            C19981l.m26525g(method, "method");
            this.f77943j.setMethod(method);
        }

        /* JADX INFO: renamed from: f */
        public final void m29623f(String url) {
            C19981l.m26525g(url, "url");
            this.f77943j.setUri(Uri.parse(url));
        }

        /* JADX INFO: renamed from: g */
        public final void m29624g(String name, String value) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(value, "value");
            this.f77943j.setParam(name, value);
        }

        /* JADX INFO: renamed from: h */
        public final void m29625h(HashMap map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.f77943j.setParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: tb.c$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.operations.AMOperation", m24904f = "AMOperation.kt", m24905l = {C13449BR.hideSchedule, 200, C13449BR.isActivated, C13449BR.isGroup}, m24906m = "execute$suspendImpl")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AbstractC23310c f77944a;

        /* JADX INFO: renamed from: b */
        public Object f77945b;

        /* JADX INFO: renamed from: c */
        public Object f77946c;

        /* JADX INFO: renamed from: d */
        public C19960B f77947d;

        /* JADX INFO: renamed from: e */
        public ArrayList f77948e;

        /* JADX INFO: renamed from: f */
        public int f77949f;

        /* JADX INFO: renamed from: g */
        public /* synthetic */ Object f77950g;

        /* JADX INFO: renamed from: j */
        public int f77952j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f77950g = obj;
            this.f77952j |= Integer.MIN_VALUE;
            return AbstractC23310c.m29616a(AbstractC23310c.this, this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:18|19|78|(1:84)(1:83)|85|(2:87|(3:150|89|(1:93)(1:94))(1:95))|96|(2:99|(3:102|(1:104)(1:105)|(1:107)(1:108))(1:101))(1:98)|109|(2:112|110)|160|113|(2:116|114)|161|117|152|118|121|(2:124|122)|162|125|(1:128)|127) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:150|89|(1:93)(1:94)) */
    /* JADX WARN: Code duplicated, block: B:101:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ef A[LOOP:3: B:110:0x02e9->B:112:0x02ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0324 A[LOOP:4: B:114:0x031e->B:116:0x0324, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x036a A[LOOP:5: B:122:0x0364->B:124:0x036a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:139:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ec A[LOOP:0: B:140:0x03e6->B:142:0x03ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x0267 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[LOOP:2: B:69:0x01f8->B:159:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x010a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:52:0x017e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x01df A[LOOP:1: B:65:0x01d9->B:67:0x01df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0236  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x024b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0256  */
    /* JADX WARN: Code duplicated, block: B:87:0x025b  */
    /* JADX WARN: Code duplicated, block: B:93:0x026f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0288  */
    /* JADX WARN: Code duplicated, block: B:95:0x028d  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a6  */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x034d, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x026c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x03b4 -> B:15:0x004a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m29616a(AbstractC23310c abstractC23310c, Continuation<? super C23313f<? extends Response>> continuation) throws IOException {
        b bVar;
        long j10;
        Request.Builder builder;
        AbstractC23310c abstractC23310c2;
        Request requestBuild;
        int i10;
        AbstractC23310c abstractC23310c3;
        Request request;
        int i11;
        int i12;
        Response response;
        C19960B c19960b;
        boolean z10;
        ArrayList arrayListM31182a;
        C24659j c24659j;
        Account accountActiveAccount;
        C24650a c24650a;
        Long l;
        long jLongValue;
        ArrayList<Pair> arrayList;
        Iterator<T> it;
        boolean z11;
        C19599t.a aVar;
        Request request2;
        Response response2;
        Enum enumM31181a;
        ArrayList arrayList2;
        int i13;
        String str;
        Uri uri;
        AbstractC23310c abstractC23310c4;
        Iterator it2;
        Request request3;
        Object objMo29469a;
        InterfaceC23443f interfaceC23443f;
        AbstractC23310c abstractC23310c5;
        long jDsid;
        Long lValueOf;
        String strM26782g;
        String cookieForHttpHeader$default;
        Account accountActiveAccount2;
        String str2;
        Iterator<T> it3;
        AbstractC23310c abstractC23310c6;
        AbstractC23310c abstractC23310c7;
        boolean z12;
        Iterator it4;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i14 = bVar.f77952j;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                bVar.f77952j = i14 - Integer.MIN_VALUE;
            } else {
                bVar = abstractC23310c.new b(continuation);
            }
        } else {
            bVar = abstractC23310c.new b(continuation);
        }
        Object obj = bVar.f77950g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i15 = bVar.f77952j;
        boolean z13 = false;
        int i16 = 3;
        int i17 = 2;
        boolean z14 = true;
        if (i15 == 0) {
            j10 = 0;
            C8541r.m11034b(obj);
            Request.Builder builder2 = new Request.Builder();
            bVar.f77944a = abstractC23310c;
            bVar.f77945b = builder2;
            bVar.f77952j = 1;
            C23309b c23309b = (C23309b) abstractC23310c;
            if (c23309b.m29615d(builder2, bVar) != enumC18475a) {
                builder = builder2;
                abstractC23310c2 = c23309b;
            }
            return enumC18475a;
        }
        if (i15 == 1) {
            j10 = 0;
            builder = (Request.Builder) bVar.f77945b;
            AbstractC23310c abstractC23310c8 = bVar.f77944a;
            C8541r.m11034b(obj);
            abstractC23310c2 = abstractC23310c8;
        } else {
            if (i15 == 2) {
                j10 = 0;
                i11 = bVar.f77949f;
                it2 = (Iterator) bVar.f77946c;
                Request request4 = (Request) bVar.f77945b;
                AbstractC23310c abstractC23310c9 = bVar.f77944a;
                C8541r.m11034b(obj);
                request3 = request4;
                abstractC23310c4 = abstractC23310c9;
                while (it2.hasNext()) {
                    interfaceC23443f = (InterfaceC23443f) it2.next();
                    bVar.f77944a = abstractC23310c4;
                    bVar.f77945b = request3;
                    bVar.f77946c = it2;
                    bVar.f77947d = null;
                    bVar.f77948e = null;
                    bVar.f77949f = i11;
                    bVar.f77952j = i17;
                    if (interfaceC23443f.mo29726a(request3, bVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                C23150d.b bVar2 = C23150d.f77308a;
                InterfaceC23149c interfaceC23149cM29470a = C23150d.a.m29470a();
                bVar.f77944a = abstractC23310c4;
                bVar.f77945b = request3;
                bVar.f77946c = null;
                bVar.f77947d = null;
                bVar.f77948e = null;
                bVar.f77949f = i11;
                bVar.f77952j = i16;
                objMo29469a = interfaceC23149cM29470a.mo29469a(request3, bVar);
                if (objMo29469a != enumC18475a) {
                    request = request3;
                    obj = objMo29469a;
                    abstractC23310c3 = abstractC23310c4;
                    i12 = i11;
                    response = (Response) obj;
                    c19960b = new C19960B();
                    if (response.getStatusCode() != 302) {
                        z10 = z14;
                    } else {
                        z10 = z14;
                    }
                    c19960b.f64583a = z10;
                    if (z10) {
                        str = response.getHeaders().get("location");
                        if (str != null) {
                            uri = Uri.parse(str);
                            if (uri != null) {
                                String str3 = abstractC23310c3.f77928a;
                                Objects.toString(request.getUri());
                                uri.toString();
                                request.setUri(uri);
                                request.getHeaders().remove("host");
                            } else {
                                String str4 = abstractC23310c3.f77928a;
                                c19960b.f64583a = z13;
                            }
                        } else {
                            String str5 = abstractC23310c3.f77928a;
                            c19960b.f64583a = z13;
                        }
                    }
                    List<InterfaceC25084d.b> list = C25088h.f85603a;
                    arrayListM31182a = C25088h.m31182a(abstractC23310c3.f77931d, response);
                    c24659j = (C24659j) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.DeviceLinkCreateAccount);
                    if (c24659j == null) {
                        accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                        if (accountActiveAccount == null) {
                            c24650a = (C24650a) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.CreateAccount);
                            if (c24650a != null) {
                                l = c24650a.f84068c;
                            } else {
                                l = null;
                            }
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = j10;
                            }
                        } else {
                            jLongValue = accountActiveAccount.getDsid();
                        }
                    } else {
                        jLongValue = c24659j.f84106a;
                    }
                    List<Pair<String, Object>> headers$StoreApi_musicRelease = response.getHeaders().getHeaders$StoreApi_musicRelease();
                    arrayList = new ArrayList(C10077p.m14397A(headers$StoreApi_musicRelease, 10));
                    it = headers$StoreApi_musicRelease.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        arrayList.add(new Pair(pair.getFirst(), pair.getSecond()));
                        z14 = z14;
                    }
                    z11 = z14;
                    String strValueOf = String.valueOf(request.getUri());
                    aVar = new C19599t.a();
                    for (Pair pair2 : arrayList) {
                        aVar.m26028a((String) pair2.getFirst(), pair2.getSecond().toString());
                    }
                    C19599t c19599tM26032e = aVar.m26032e();
                    C19600u.a aVar2 = new C19600u.a();
                    aVar2.m26050d(null, strValueOf);
                    C19600u c19600uM26048b = aVar2.m26048b();
                    Pattern pattern = C19591l.f63006j;
                    List<C19591l> listM26013c = C19591l.b.m26013c(c19600uM26048b, c19599tM26032e);
                    String.valueOf(request.getUri());
                    listM26013c.size();
                    for (C19591l c19591l : listM26013c) {
                        Objects.toString(c19591l);
                        C0767v.m1394e().m26793e().setCookieFromHeaderValue(c19591l.toString(), jLongValue);
                    }
                    Request request5 = request;
                    C25081a c25081a = new C25081a(request5, response, i12, abstractC23310c3.f77932e, null);
                    request2 = request5;
                    response2 = response;
                    C25087g c25087g = new C25087g();
                    bVar.f77944a = abstractC23310c3;
                    bVar.f77945b = request2;
                    bVar.f77946c = response2;
                    bVar.f77947d = c19960b;
                    bVar.f77948e = arrayListM31182a;
                    bVar.f77949f = i12;
                    bVar.f77952j = 4;
                    enumM31181a = c25087g.m31181a(arrayListM31182a, c25081a, bVar);
                    if (enumM31181a != enumC18475a) {
                        arrayList2 = arrayListM31182a;
                        i13 = i12;
                        obj = enumM31181a;
                        abstractC23310c6 = abstractC23310c3;
                    }
                }
                return enumC18475a;
            }
            if (i15 == 3) {
                j10 = 0;
                i11 = bVar.f77949f;
                request = (Request) bVar.f77945b;
                AbstractC23310c abstractC23310c10 = bVar.f77944a;
                C8541r.m11034b(obj);
                abstractC23310c3 = abstractC23310c10;
                i12 = i11;
                response = (Response) obj;
                c19960b = new C19960B();
                if (response.getStatusCode() != 302 || response.getStatusCode() == 307) {
                    z10 = z14;
                } else {
                    z10 = z13;
                }
                c19960b.f64583a = z10;
                if (z10) {
                    str = response.getHeaders().get("location");
                    if (str != null) {
                        uri = Uri.parse(str);
                        if (uri != null) {
                            String str6 = abstractC23310c3.f77928a;
                            Objects.toString(request.getUri());
                            uri.toString();
                            request.setUri(uri);
                            request.getHeaders().remove("host");
                        } else {
                            String str7 = abstractC23310c3.f77928a;
                            c19960b.f64583a = z13;
                        }
                    } else {
                        String str8 = abstractC23310c3.f77928a;
                        c19960b.f64583a = z13;
                    }
                }
                List<InterfaceC25084d.b> list2 = C25088h.f85603a;
                arrayListM31182a = C25088h.m31182a(abstractC23310c3.f77931d, response);
                c24659j = (C24659j) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.DeviceLinkCreateAccount);
                if (c24659j == null) {
                    accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                    if (accountActiveAccount == null) {
                        c24650a = (C24650a) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.CreateAccount);
                        if (c24650a != null) {
                            l = c24650a.f84068c;
                        } else {
                            l = null;
                        }
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = j10;
                        }
                    } else {
                        jLongValue = accountActiveAccount.getDsid();
                    }
                } else {
                    jLongValue = c24659j.f84106a;
                }
                List<Pair<String, Object>> headers$StoreApi_musicRelease2 = response.getHeaders().getHeaders$StoreApi_musicRelease();
                arrayList = new ArrayList(C10077p.m14397A(headers$StoreApi_musicRelease2, 10));
                it = headers$StoreApi_musicRelease2.iterator();
                while (it.hasNext()) {
                    Pair pair3 = (Pair) it.next();
                    arrayList.add(new Pair(pair3.getFirst(), pair3.getSecond()));
                    z14 = z14;
                }
                z11 = z14;
                String strValueOf2 = String.valueOf(request.getUri());
                aVar = new C19599t.a();
                while (r6.hasNext()) {
                    aVar.m26028a((String) pair2.getFirst(), pair2.getSecond().toString());
                }
                C19599t c19599tM26032e2 = aVar.m26032e();
                C19600u.a aVar3 = new C19600u.a();
                aVar3.m26050d(null, strValueOf2);
                C19600u c19600uM26048b2 = aVar3.m26048b();
                Pattern pattern2 = C19591l.f63006j;
                List<C19591l> listM26013c2 = C19591l.b.m26013c(c19600uM26048b2, c19599tM26032e2);
                String.valueOf(request.getUri());
                listM26013c2.size();
                while (r6.hasNext()) {
                    Objects.toString(c19591l);
                    C0767v.m1394e().m26793e().setCookieFromHeaderValue(c19591l.toString(), jLongValue);
                }
                Request request6 = request;
                C25081a c25081a2 = new C25081a(request6, response, i12, abstractC23310c3.f77932e, null);
                request2 = request6;
                response2 = response;
                C25087g c25087g2 = new C25087g();
                bVar.f77944a = abstractC23310c3;
                bVar.f77945b = request2;
                bVar.f77946c = response2;
                bVar.f77947d = c19960b;
                bVar.f77948e = arrayListM31182a;
                bVar.f77949f = i12;
                bVar.f77952j = 4;
                enumM31181a = c25087g2.m31181a(arrayListM31182a, c25081a2, bVar);
                if (enumM31181a != enumC18475a) {
                    arrayList2 = arrayListM31182a;
                    i13 = i12;
                    obj = enumM31181a;
                    abstractC23310c6 = abstractC23310c3;
                }
                return enumC18475a;
            }
            if (i15 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i13 = bVar.f77949f;
            ArrayList arrayList3 = bVar.f77948e;
            c19960b = bVar.f77947d;
            response2 = (Response) bVar.f77946c;
            request2 = (Request) bVar.f77945b;
            j10 = 0;
            AbstractC23310c abstractC23310c11 = bVar.f77944a;
            C8541r.m11034b(obj);
            arrayList2 = arrayList3;
            z11 = true;
            abstractC23310c6 = abstractC23310c11;
        }
        abstractC23310c7 = abstractC23310c6;
        InterfaceC25084d.a aVar4 = (InterfaceC25084d.a) obj;
        int i18 = i13 + 1;
        boolean zMo29614c = abstractC23310c7.mo29614c(request2, response2, arrayList2);
        if (!c19960b.f64583a || aVar4 == InterfaceC25084d.a.ReExecute || zMo29614c) {
            z12 = z11;
        } else {
            z12 = false;
        }
        Objects.toString(aVar4);
        if (z12) {
            request2.getHeaders().set(AppleHeaderName.XAppleAnisetteRetry, "true");
            it4 = abstractC23310c7.f77930c.iterator();
            while (it4.hasNext()) {
                ((InterfaceC23443f) it4.next()).mo29727b(request2);
            }
        }
        if (z12 || i18 >= abstractC23310c7.f77929b) {
            return new C23313f(request2, response2);
        }
        i10 = i18;
        requestBuild = request2;
        z14 = z11;
        z13 = false;
        i16 = 3;
        i17 = 2;
        abstractC23310c5 = abstractC23310c7;
        Headers headers = requestBuild.getHeaders();
        C4446c.m6770h();
        headers.set(AppleHeaderName.UserAgent, C20306a.m26775j());
        jDsid = C0767v.m1394e().m26791a().dsid();
        lValueOf = Long.valueOf(jDsid);
        if (jDsid == j10) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            requestBuild.getHeaders().set(AppleHeaderName.XDsid, Long.valueOf(lValueOf.longValue()));
        }
        requestBuild.getHeaders().set("Accept", "*/*");
        Headers headers2 = requestBuild.getHeaders();
        strM26782g = C4446c.m6770h().m26782g();
        if (C1708A.m2849F(strM26782g, "_", z13)) {
            strM26782g = C1732w.m2970B(strM26782g, "_", "-");
            if (strM26782g.equalsIgnoreCase("zh-CN")) {
                strM26782g = "zh-Hans";
            } else if (!strM26782g.equalsIgnoreCase("zh-TW") || strM26782g.equalsIgnoreCase("zh-HK")) {
                strM26782g = "zh-Hant";
            }
        }
        headers2.set(AppleHeaderName.AcceptLanguage, strM26782g);
        if (C0767v.m1394e().m26799k().length() > 0) {
            requestBuild.getHeaders().set(AppleHeaderName.XAppleStoreFront, C0767v.m1394e().m26799k());
        }
        cookieForHttpHeader$default = CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(C0767v.m1394e().m26793e(), String.valueOf(requestBuild.getUri()), C0767v.m1394e().m26791a().dsid(), null, 4, null);
        if (cookieForHttpHeader$default.length() <= 0) {
            cookieForHttpHeader$default = null;
        }
        if (cookieForHttpHeader$default != null) {
            requestBuild.getHeaders().set(AppleHeaderName.Cookie, cookieForHttpHeader$default);
        }
        accountActiveAccount2 = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount2 != null || (str2 = accountActiveAccount2.getxToken(C0767v.m1394e().m26794f())) == null) {
            str2 = "";
        }
        if (str2.length() > 0) {
            requestBuild.getHeaders().set(AppleHeaderName.XToken, str2);
        }
        requestBuild.getHeaders().get(AppleHeaderName.Cookie);
        C10083v.m14454j0(abstractC23310c5.f77933f, ", ", null, null, null, 62);
        it3 = abstractC23310c5.f77933f.iterator();
        while (it3.hasNext()) {
            requestBuild.getHeaders().remove((String) it3.next());
        }
        int i19 = i10;
        request3 = requestBuild;
        i11 = i19;
        abstractC23310c4 = abstractC23310c5;
        it2 = abstractC23310c5.f77930c.iterator();
        while (it2.hasNext()) {
            interfaceC23443f = (InterfaceC23443f) it2.next();
            bVar.f77944a = abstractC23310c4;
            bVar.f77945b = request3;
            bVar.f77946c = it2;
            bVar.f77947d = null;
            bVar.f77948e = null;
            bVar.f77949f = i11;
            bVar.f77952j = i17;
            if (interfaceC23443f.mo29726a(request3, bVar) == enumC18475a) {
                return enumC18475a;
            }
        }
        C23150d.b bVar3 = C23150d.f77308a;
        InterfaceC23149c interfaceC23149cM29470a2 = C23150d.a.m29470a();
        bVar.f77944a = abstractC23310c4;
        bVar.f77945b = request3;
        bVar.f77946c = null;
        bVar.f77947d = null;
        bVar.f77948e = null;
        bVar.f77949f = i11;
        bVar.f77952j = i16;
        objMo29469a = interfaceC23149cM29470a2.mo29469a(request3, bVar);
        if (objMo29469a != enumC18475a) {
            request = request3;
            obj = objMo29469a;
            abstractC23310c3 = abstractC23310c4;
            i12 = i11;
            response = (Response) obj;
            c19960b = new C19960B();
            if (response.getStatusCode() != 302) {
                z10 = z14;
            } else {
                z10 = z14;
            }
            c19960b.f64583a = z10;
            if (z10) {
                str = response.getHeaders().get("location");
                if (str != null) {
                    uri = Uri.parse(str);
                    if (uri != null) {
                        String str9 = abstractC23310c3.f77928a;
                        Objects.toString(request.getUri());
                        uri.toString();
                        request.setUri(uri);
                        request.getHeaders().remove("host");
                    } else {
                        String str10 = abstractC23310c3.f77928a;
                        c19960b.f64583a = z13;
                    }
                } else {
                    String str11 = abstractC23310c3.f77928a;
                    c19960b.f64583a = z13;
                }
            }
            List<InterfaceC25084d.b> list3 = C25088h.f85603a;
            arrayListM31182a = C25088h.m31182a(abstractC23310c3.f77931d, response);
            c24659j = (C24659j) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.DeviceLinkCreateAccount);
            if (c24659j == null) {
                accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                if (accountActiveAccount == null) {
                    c24650a = (C24650a) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.CreateAccount);
                    if (c24650a != null) {
                        l = c24650a.f84068c;
                    } else {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = j10;
                    }
                } else {
                    jLongValue = accountActiveAccount.getDsid();
                }
            } else {
                jLongValue = c24659j.f84106a;
            }
            List<Pair<String, Object>> headers$StoreApi_musicRelease3 = response.getHeaders().getHeaders$StoreApi_musicRelease();
            arrayList = new ArrayList(C10077p.m14397A(headers$StoreApi_musicRelease3, 10));
            it = headers$StoreApi_musicRelease3.iterator();
            while (it.hasNext()) {
                Pair pair4 = (Pair) it.next();
                arrayList.add(new Pair(pair4.getFirst(), pair4.getSecond()));
                z14 = z14;
            }
            z11 = z14;
            String strValueOf3 = String.valueOf(request.getUri());
            aVar = new C19599t.a();
            while (r6.hasNext()) {
                aVar.m26028a((String) pair2.getFirst(), pair2.getSecond().toString());
            }
            C19599t c19599tM26032e3 = aVar.m26032e();
            C19600u.a aVar5 = new C19600u.a();
            aVar5.m26050d(null, strValueOf3);
            C19600u c19600uM26048b3 = aVar5.m26048b();
            Pattern pattern3 = C19591l.f63006j;
            List<C19591l> listM26013c3 = C19591l.b.m26013c(c19600uM26048b3, c19599tM26032e3);
            String.valueOf(request.getUri());
            listM26013c3.size();
            while (r6.hasNext()) {
                Objects.toString(c19591l);
                C0767v.m1394e().m26793e().setCookieFromHeaderValue(c19591l.toString(), jLongValue);
            }
            Request request7 = request;
            C25081a c25081a3 = new C25081a(request7, response, i12, abstractC23310c3.f77932e, null);
            request2 = request7;
            response2 = response;
            C25087g c25087g3 = new C25087g();
            bVar.f77944a = abstractC23310c3;
            bVar.f77945b = request2;
            bVar.f77946c = response2;
            bVar.f77947d = c19960b;
            bVar.f77948e = arrayListM31182a;
            bVar.f77949f = i12;
            bVar.f77952j = 4;
            enumM31181a = c25087g3.m31181a(arrayListM31182a, c25081a3, bVar);
            if (enumM31181a != enumC18475a) {
                arrayList2 = arrayListM31182a;
                i13 = i12;
                obj = enumM31181a;
                abstractC23310c6 = abstractC23310c3;
                abstractC23310c7 = abstractC23310c6;
                InterfaceC25084d.a aVar6 = (InterfaceC25084d.a) obj;
                int i110 = i13 + 1;
                boolean zMo29614c2 = abstractC23310c7.mo29614c(request2, response2, arrayList2);
                if (c19960b.f64583a) {
                    z12 = z11;
                } else {
                    z12 = z11;
                }
                Objects.toString(aVar6);
                if (z12) {
                    request2.getHeaders().set(AppleHeaderName.XAppleAnisetteRetry, "true");
                    it4 = abstractC23310c7.f77930c.iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC23443f) it4.next()).mo29727b(request2);
                    }
                }
                if (z12) {
                }
                return new C23313f(request2, response2);
            }
        }
        return enumC18475a;
        requestBuild = builder.build();
        String str12 = abstractC23310c2.f77928a;
        Uri uri2 = requestBuild.getUri();
        if (uri2 != null) {
            uri2.toString();
        }
        i10 = 0;
        abstractC23310c5 = abstractC23310c2;
        Headers headers3 = requestBuild.getHeaders();
        C4446c.m6770h();
        headers3.set(AppleHeaderName.UserAgent, C20306a.m26775j());
        jDsid = C0767v.m1394e().m26791a().dsid();
        lValueOf = Long.valueOf(jDsid);
        if (jDsid == j10) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            requestBuild.getHeaders().set(AppleHeaderName.XDsid, Long.valueOf(lValueOf.longValue()));
        }
        requestBuild.getHeaders().set("Accept", "*/*");
        Headers headers4 = requestBuild.getHeaders();
        strM26782g = C4446c.m6770h().m26782g();
        if (C1708A.m2849F(strM26782g, "_", z13)) {
            strM26782g = C1732w.m2970B(strM26782g, "_", "-");
            if (strM26782g.equalsIgnoreCase("zh-CN")) {
                if (!strM26782g.equalsIgnoreCase("zh-TW")) {
                }
                strM26782g = "zh-Hant";
            } else {
                strM26782g = "zh-Hans";
            }
        }
        headers4.set(AppleHeaderName.AcceptLanguage, strM26782g);
        if (C0767v.m1394e().m26799k().length() > 0) {
            requestBuild.getHeaders().set(AppleHeaderName.XAppleStoreFront, C0767v.m1394e().m26799k());
        }
        cookieForHttpHeader$default = CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(C0767v.m1394e().m26793e(), String.valueOf(requestBuild.getUri()), C0767v.m1394e().m26791a().dsid(), null, 4, null);
        if (cookieForHttpHeader$default.length() <= 0) {
            cookieForHttpHeader$default = null;
        }
        if (cookieForHttpHeader$default != null) {
            requestBuild.getHeaders().set(AppleHeaderName.Cookie, cookieForHttpHeader$default);
        }
        accountActiveAccount2 = C0767v.m1394e().m26791a().activeAccount();
        if (accountActiveAccount2 != null) {
            str2 = "";
        } else {
            str2 = "";
        }
        if (str2.length() > 0) {
            requestBuild.getHeaders().set(AppleHeaderName.XToken, str2);
        }
        requestBuild.getHeaders().get(AppleHeaderName.Cookie);
        C10083v.m14454j0(abstractC23310c5.f77933f, ", ", null, null, null, 62);
        it3 = abstractC23310c5.f77933f.iterator();
        while (it3.hasNext()) {
            requestBuild.getHeaders().remove((String) it3.next());
        }
        int i111 = i10;
        request3 = requestBuild;
        i11 = i111;
        abstractC23310c4 = abstractC23310c5;
        it2 = abstractC23310c5.f77930c.iterator();
        while (it2.hasNext()) {
            interfaceC23443f = (InterfaceC23443f) it2.next();
            bVar.f77944a = abstractC23310c4;
            bVar.f77945b = request3;
            bVar.f77946c = it2;
            bVar.f77947d = null;
            bVar.f77948e = null;
            bVar.f77949f = i11;
            bVar.f77952j = i17;
            if (interfaceC23443f.mo29726a(request3, bVar) == enumC18475a) {
                return enumC18475a;
            }
        }
        C23150d.b bVar4 = C23150d.f77308a;
        InterfaceC23149c interfaceC23149cM29470a3 = C23150d.a.m29470a();
        bVar.f77944a = abstractC23310c4;
        bVar.f77945b = request3;
        bVar.f77946c = null;
        bVar.f77947d = null;
        bVar.f77948e = null;
        bVar.f77949f = i11;
        bVar.f77952j = i16;
        objMo29469a = interfaceC23149cM29470a3.mo29469a(request3, bVar);
        if (objMo29469a != enumC18475a) {
            request = request3;
            obj = objMo29469a;
            abstractC23310c3 = abstractC23310c4;
            i12 = i11;
            response = (Response) obj;
            c19960b = new C19960B();
            if (response.getStatusCode() != 302) {
                z10 = z14;
            } else {
                z10 = z14;
            }
            c19960b.f64583a = z10;
            if (z10) {
                str = response.getHeaders().get("location");
                if (str != null) {
                    uri = Uri.parse(str);
                    if (uri != null) {
                        String str13 = abstractC23310c3.f77928a;
                        Objects.toString(request.getUri());
                        uri.toString();
                        request.setUri(uri);
                        request.getHeaders().remove("host");
                    } else {
                        String str14 = abstractC23310c3.f77928a;
                        c19960b.f64583a = z13;
                    }
                } else {
                    String str15 = abstractC23310c3.f77928a;
                    c19960b.f64583a = z13;
                }
            }
            List<InterfaceC25084d.b> list4 = C25088h.f85603a;
            arrayListM31182a = C25088h.m31182a(abstractC23310c3.f77931d, response);
            c24659j = (C24659j) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.DeviceLinkCreateAccount);
            if (c24659j == null) {
                accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                if (accountActiveAccount == null) {
                    c24650a = (C24650a) C25089i.m31183a(arrayListM31182a, InterfaceC25084d.c.CreateAccount);
                    if (c24650a != null) {
                        l = c24650a.f84068c;
                    } else {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = j10;
                    }
                } else {
                    jLongValue = accountActiveAccount.getDsid();
                }
            } else {
                jLongValue = c24659j.f84106a;
            }
            List<Pair<String, Object>> headers$StoreApi_musicRelease4 = response.getHeaders().getHeaders$StoreApi_musicRelease();
            arrayList = new ArrayList(C10077p.m14397A(headers$StoreApi_musicRelease4, 10));
            it = headers$StoreApi_musicRelease4.iterator();
            while (it.hasNext()) {
                Pair pair5 = (Pair) it.next();
                arrayList.add(new Pair(pair5.getFirst(), pair5.getSecond()));
                z14 = z14;
            }
            z11 = z14;
            String strValueOf4 = String.valueOf(request.getUri());
            aVar = new C19599t.a();
            while (r6.hasNext()) {
                aVar.m26028a((String) pair2.getFirst(), pair2.getSecond().toString());
            }
            C19599t c19599tM26032e4 = aVar.m26032e();
            C19600u.a aVar7 = new C19600u.a();
            aVar7.m26050d(null, strValueOf4);
            C19600u c19600uM26048b4 = aVar7.m26048b();
            Pattern pattern4 = C19591l.f63006j;
            List<C19591l> listM26013c4 = C19591l.b.m26013c(c19600uM26048b4, c19599tM26032e4);
            String.valueOf(request.getUri());
            listM26013c4.size();
            while (r6.hasNext()) {
                Objects.toString(c19591l);
                C0767v.m1394e().m26793e().setCookieFromHeaderValue(c19591l.toString(), jLongValue);
            }
            Request request8 = request;
            C25081a c25081a4 = new C25081a(request8, response, i12, abstractC23310c3.f77932e, null);
            request2 = request8;
            response2 = response;
            C25087g c25087g4 = new C25087g();
            bVar.f77944a = abstractC23310c3;
            bVar.f77945b = request2;
            bVar.f77946c = response2;
            bVar.f77947d = c19960b;
            bVar.f77948e = arrayListM31182a;
            bVar.f77949f = i12;
            bVar.f77952j = 4;
            enumM31181a = c25087g4.m31181a(arrayListM31182a, c25081a4, bVar);
            if (enumM31181a != enumC18475a) {
                arrayList2 = arrayListM31182a;
                i13 = i12;
                obj = enumM31181a;
                abstractC23310c6 = abstractC23310c3;
                abstractC23310c7 = abstractC23310c6;
                InterfaceC25084d.a aVar8 = (InterfaceC25084d.a) obj;
                int i112 = i13 + 1;
                boolean zMo29614c3 = abstractC23310c7.mo29614c(request2, response2, arrayList2);
                if (c19960b.f64583a) {
                    z12 = z11;
                } else {
                    z12 = z11;
                }
                Objects.toString(aVar8);
                if (z12) {
                    request2.getHeaders().set(AppleHeaderName.XAppleAnisetteRetry, "true");
                    it4 = abstractC23310c7.f77930c.iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC23443f) it4.next()).mo29727b(request2);
                    }
                }
                if (z12) {
                }
                return new C23313f(request2, response2);
            }
        }
        return enumC18475a;
    }

    /* JADX INFO: renamed from: b */
    public final C23313f m29617b(C4078T0 dispatcher) {
        C19981l.m26525g(dispatcher, "dispatcher");
        return (C23313f) C4101g.m6222d(dispatcher, new C23311d(this, null));
    }

    /* JADX INFO: renamed from: c */
    public boolean mo29614c(Request request, Response response, List<? extends InterfaceC25084d> protocolActions) {
        C19981l.m26525g(request, "request");
        C19981l.m26525g(response, "response");
        C19981l.m26525g(protocolActions, "protocolActions");
        return false;
    }
}
