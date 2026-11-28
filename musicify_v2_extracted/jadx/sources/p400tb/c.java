package p400tb;

import Nj.C1699g;
import Nj.T0;
import android.net.Uri;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.z;
import p308oi.q;
import p420ub.e;
import p457wb.v;
import p476xb.d;
import p476xb.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f76187e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76183a = G.f62970a.b(c.class).i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76184b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f76185c = o.v(new p420ub.b());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends d.b> f76186d = h.f83749a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Set<String> f76188f = z.f36260a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f76189a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f76193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f76194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public g f76195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public q<? super Request, ? super Response, ? super List<? extends d>, Boolean> f76196h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f76190b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f76191c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f76192d = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Set<String> f76197i = z.f36260a;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Request.Builder f76198j = new Request.Builder();

        public final p400tb.b a() {
            p400tb.b bVar = new p400tb.b(this);
            boolean z10 = this.f76190b;
            ArrayList arrayList = bVar.f76185c;
            if (z10) {
                arrayList.add(new e());
            }
            if (this.f76191c) {
                arrayList.add(new p420ub.a());
            }
            if (this.f76192d) {
                arrayList.add(new p420ub.c());
            }
            if (this.f76193e) {
                List<? extends d.b> list = bVar.f76186d;
                v.a aVar = new v.a();
                l.g(list, "<this>");
                ArrayList arrayListO0 = p042bi.v.O0(list);
                arrayListO0.add(aVar);
                bVar.f76186d = arrayListO0;
            }
            if (this.f76194f) {
                List<? extends d.b> list2 = bVar.f76186d;
                v.a aVar2 = new v.a();
                l.g(list2, "<this>");
                ArrayList arrayListO1 = p042bi.v.O0(list2);
                arrayListO1.add(aVar2);
                bVar.f76186d = arrayListO1;
            }
            g gVar = this.f76195g;
            if (gVar != null) {
                bVar.f76187e = gVar;
            }
            bVar.f76188f = this.f76197i;
            return bVar;
        }

        public final void b(byte[] body) {
            l.g(body, "body");
            this.f76198j.setBody(body);
        }

        public final void c(String str, String value) {
            l.g(value, "value");
            this.f76198j.addHeader(str, value);
        }

        public final void d(Map map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.f76198j.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }

        public final void e(Request.Method method) {
            l.g(method, "method");
            this.f76198j.setMethod(method);
        }

        public final void f(String url) {
            l.g(url, "url");
            this.f76198j.setUri(Uri.parse(url));
        }

        public final void g(String name, String value) {
            l.g(name, "name");
            l.g(value, "value");
            this.f76198j.setParam(name, value);
        }

        public final void h(HashMap map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    this.f76198j.setParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.operations.AMOperation", f = "AMOperation.kt", l = {BR.hideSchedule, 200, BR.isActivated, BR.isGroup}, m = "execute$suspendImpl")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f76199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f76200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f76201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public B f76202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ArrayList f76203e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f76204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f76205g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f76207j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f76205g = obj;
            this.f76207j |= Integer.MIN_VALUE;
            return c.a(c.this, this);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(p400tb.c r26, kotlin.coroutines.Continuation<? super p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response>> r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p400tb.c.a(tb.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final f b(T0 dispatcher) {
        l.g(dispatcher, "dispatcher");
        return (f) C1699g.d(dispatcher, new d(this, null));
    }

    public boolean c(Request request, Response response, List<? extends d> protocolActions) {
        l.g(request, "request");
        l.g(response, "response");
        l.g(protocolActions, "protocolActions");
        return false;
    }
}
