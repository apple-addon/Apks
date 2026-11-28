package p041bh;

import K2.InterfaceC1581i;
import Qg.g;
import Zg.C2810b;
import Zj.d;
import com.apple.android.music.playback.BR;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import org.json.JSONObject;
import p020ai.l;
import p020ai.r;
import p020ai.t;
import p108ei.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f36152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f36153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f36154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f36155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f36156e = d.a();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {BR.hideEllipse, 76, 94}, m = "updateSettings")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f36157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Zj.a f36158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f36159c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36161e;

        public a(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f36159c = obj;
            this.f36161e |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    /* JADX INFO: renamed from: bh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, BR.errorMode, 134, BR.explanation}, m = "invokeSuspend")
    public static final class C0432b extends i implements p<JSONObject, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f36162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public F f36163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f36165d;

        public C0432b(Continuation<? super C0432b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0432b c0432b = b.this.new C0432b(continuation);
            c0432b.f36165d = obj;
            return c0432b;
        }

        @Override // p308oi.p
        public final Object invoke(JSONObject jSONObject, Continuation<? super Unit> continuation) {
            return ((C0432b) create(jSONObject, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00de  */
        /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:49:0x0100 A[PHI: r0 r1
          0x0100: PHI (r0v9 kotlin.jvm.internal.F) = (r0v6 kotlin.jvm.internal.F), (r0v6 kotlin.jvm.internal.F), (r0v10 kotlin.jvm.internal.F) binds: [B:42:0x00dc, B:47:0x00fc, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
          0x0100: PHI (r1v10 kotlin.jvm.internal.F) = (r1v6 kotlin.jvm.internal.F), (r1v6 kotlin.jvm.internal.F), (r1v15 kotlin.jvm.internal.F) binds: [B:42:0x00dc, B:47:0x00fc, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:51:0x0106  */
        /* JADX WARN: Code duplicated, block: B:54:0x0122  */
        /* JADX WARN: Code duplicated, block: B:57:0x0128 A[PHI: r0
          0x0128: PHI (r0v11 kotlin.jvm.internal.F) = (r0v9 kotlin.jvm.internal.F), (r0v9 kotlin.jvm.internal.F), (r0v16 kotlin.jvm.internal.F) binds: [B:50:0x0104, B:55:0x0124, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:59:0x012e  */
        /* JADX WARN: Code duplicated, block: B:62:0x014a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0152  */
        /* JADX WARN: Code duplicated, block: B:68:0x0155  */
        /* JADX WARN: Code duplicated, block: B:71:0x0175  */
        /* JADX WARN: Code duplicated, block: B:74:0x017a  */
        /* JADX WARN: Code duplicated, block: B:77:0x019b  */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x014c, code lost:
        
            if (r13 == r4) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x019d, code lost:
        
            if (r12 == r4) goto L79;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v10, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 438
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p041bh.b.C0432b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f36167a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(2, continuation);
            cVar.f36167a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((c) create(str, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Unit.f62964a;
        }
    }

    public b(e eVar, g gVar, C2810b c2810b, d dVar, InterfaceC1581i interfaceC1581i) {
        this.f36152a = eVar;
        this.f36153b = gVar;
        this.f36154c = dVar;
        this.f36155d = l.b(new p041bh.a(interfaceC1581i, 0));
    }

    public static String c(String str) {
        Pattern patternCompile = Pattern.compile("/");
        kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        kotlin.jvm.internal.l.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final Boolean a() {
        e eVar = b().f36197b;
        if (eVar != null) {
            return eVar.f36176a;
        }
        kotlin.jvm.internal.l.m("sessionConfigs");
        throw null;
    }

    public final h b() {
        return (h) this.f36155d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b7 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:55:0x013f, B:21:0x0047, B:44:0x00ab, B:46:0x00b7, B:49:0x00bd, B:52:0x013a), top: B:60:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:55:0x013f, B:21:0x0047, B:44:0x00ab, B:46:0x00b7, B:49:0x00bd, B:52:0x013a), top: B:60:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0139  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:55:0x013f, B:21:0x0047, B:44:0x00ab, B:46:0x00b7, B:49:0x00bd, B:52:0x013a), top: B:60:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013c, code lost:
    
        if (r15 == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v3, types: [bh.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r2v10, types: [bh.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041bh.b.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
