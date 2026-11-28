package bh;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.os.Build;
import bi.C10056H;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p215K2.InterfaceC3125i;
import p292Nj.C4101g;
import p352Qg.InterfaceC4796g;
import p534Zg.C8318b;
import p534Zg.C8331o;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: bh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10040b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f36713a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4796g f36714b;

    /* JADX INFO: renamed from: c */
    public final C10042d f36715c;

    /* JADX INFO: renamed from: d */
    public final C8543t f36716d;

    /* JADX INFO: renamed from: e */
    public final C8348c f36717e = C8349d.m10877a();

    /* JADX INFO: renamed from: bh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.RemoteSettings", m24904f = "RemoteSettings.kt", m24905l = {C13449BR.hideEllipse, 76, 94}, m24906m = "updateSettings")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f36718a;

        /* JADX INFO: renamed from: b */
        public InterfaceC8346a f36719b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f36720c;

        /* JADX INFO: renamed from: e */
        public int f36722e;

        public a(AbstractC18775c abstractC18775c) {
            super(abstractC18775c);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f36720c = obj;
            this.f36722e |= Integer.MIN_VALUE;
            return C10040b.this.m14308d(this);
        }
    }

    /* JADX INFO: renamed from: bh.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", m24904f = "RemoteSettings.kt", m24905l = {125, 128, 131, C13449BR.errorMode, 134, C13449BR.explanation}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<JSONObject, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f36723a;

        /* JADX INFO: renamed from: b */
        public C19964F f36724b;

        /* JADX INFO: renamed from: c */
        public int f36725c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f36726d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C10040b.this.new b(continuation);
            bVar.f36726d = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(JSONObject jSONObject, Continuation<? super Unit> continuation) {
            return ((b) create(jSONObject, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws JSONException {
            C19964F c19964f;
            Boolean bool;
            C19964F c19964f2;
            C19964F c19964f3;
            C19964F c19964f4;
            C19964F c19964f5;
            Object objM14314c;
            Object objM14314c2;
            Unit unit;
            Object objM14314c3;
            Object objM14314c4;
            Object objM14314c5;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f36725c;
            C10040b c10040b = C10040b.this;
            switch (i10) {
                case 0:
                    C8541r.m11034b(obj);
                    JSONObject jSONObject = (JSONObject) this.f36726d;
                    Objects.toString(jSONObject);
                    C19964F c19964f6 = new C19964F();
                    c19964f = new C19964F();
                    C19964F c19964f7 = new C19964F();
                    if (jSONObject.has("app_quality")) {
                        Object obj2 = jSONObject.get("app_quality");
                        C19981l.m26523e(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj2;
                        try {
                            bool = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                            try {
                                if (jSONObject2.has("sampling_rate")) {
                                    c19964f6.f64587a = (Double) jSONObject2.get("sampling_rate");
                                }
                                if (jSONObject2.has("session_timeout_seconds")) {
                                    c19964f.f64587a = (Integer) jSONObject2.get("session_timeout_seconds");
                                }
                                if (jSONObject2.has("cache_duration")) {
                                    c19964f7.f64587a = (Integer) jSONObject2.get("cache_duration");
                                }
                                break;
                            } catch (JSONException unused) {
                            }
                        } catch (JSONException unused2) {
                            bool = null;
                        }
                        break;
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        C10046h c10046hM14307b = c10040b.m14307b();
                        this.f36726d = c19964f6;
                        this.f36723a = c19964f;
                        this.f36724b = c19964f7;
                        this.f36725c = 1;
                        Object objM14314c6 = c10046hM14307b.m14314c(C10046h.f36752c, bool, this);
                        if (objM14314c6 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c6 = Unit.f64582a;
                        }
                        if (objM14314c6 != enumC18475a) {
                            c19964f4 = c19964f6;
                            c19964f5 = c19964f;
                            c19964f3 = c19964f7;
                            c19964f = c19964f5;
                            c19964f2 = c19964f4;
                            if (((Integer) c19964f.f64587a) != null) {
                                C10046h c10046hM14307b2 = c10040b.m14307b();
                                Integer num = (Integer) c19964f.f64587a;
                                this.f36726d = c19964f2;
                                this.f36723a = c19964f3;
                                this.f36724b = null;
                                this.f36725c = 2;
                                objM14314c = c10046hM14307b2.m14314c(C10046h.f36754e, num, this);
                                if (objM14314c != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c = Unit.f64582a;
                                }
                                if (objM14314c != enumC18475a) {
                                    if (((Double) c19964f2.f64587a) != null) {
                                        C10046h c10046hM14307b3 = c10040b.m14307b();
                                        Double d10 = (Double) c19964f2.f64587a;
                                        this.f36726d = c19964f3;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 3;
                                        objM14314c2 = c10046hM14307b3.m14314c(C10046h.f36753d, d10, this);
                                        if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c2 = Unit.f64582a;
                                        }
                                        if (objM14314c2 != enumC18475a) {
                                            if (((Integer) c19964f3.f64587a) != null) {
                                                unit = null;
                                                if (unit != null) {
                                                    C10046h c10046hM14307b4 = c10040b.m14307b();
                                                    Long l = new Long(System.currentTimeMillis());
                                                    this.f36726d = null;
                                                    this.f36723a = null;
                                                    this.f36724b = null;
                                                    this.f36725c = 6;
                                                    objM14314c5 = c10046hM14307b4.m14314c(C10046h.f36756g, l, this);
                                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                        objM14314c5 = Unit.f64582a;
                                                    }
                                                } else {
                                                    C10046h c10046hM14307b5 = c10040b.m14307b();
                                                    Integer num2 = new Integer(86400);
                                                    this.f36726d = null;
                                                    this.f36723a = null;
                                                    this.f36724b = null;
                                                    this.f36725c = 5;
                                                    objM14314c4 = c10046hM14307b5.m14314c(C10046h.f36755f, num2, this);
                                                    if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                        objM14314c4 = Unit.f64582a;
                                                    }
                                                    if (objM14314c4 != enumC18475a) {
                                                        C10046h c10046hM14307b6 = c10040b.m14307b();
                                                        Long l10 = new Long(System.currentTimeMillis());
                                                        this.f36726d = null;
                                                        this.f36723a = null;
                                                        this.f36724b = null;
                                                        this.f36725c = 6;
                                                        objM14314c5 = c10046hM14307b6.m14314c(C10046h.f36756g, l10, this);
                                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                            objM14314c5 = Unit.f64582a;
                                                        }
                                                    }
                                                }
                                            } else {
                                                C10046h c10046hM14307b7 = c10040b.m14307b();
                                                Integer num3 = (Integer) c19964f3.f64587a;
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 4;
                                                objM14314c3 = c10046hM14307b7.m14314c(C10046h.f36755f, num3, this);
                                                if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c3 = Unit.f64582a;
                                                }
                                            }
                                        }
                                    } else if (((Integer) c19964f3.f64587a) != null) {
                                        unit = null;
                                        if (unit != null) {
                                            C10046h c10046hM14307b8 = c10040b.m14307b();
                                            Long l11 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b8.m14314c(C10046h.f36756g, l11, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        } else {
                                            C10046h c10046hM14307b9 = c10040b.m14307b();
                                            Integer num4 = new Integer(86400);
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 5;
                                            objM14314c4 = c10046hM14307b9.m14314c(C10046h.f36755f, num4, this);
                                            if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c4 = Unit.f64582a;
                                            }
                                            if (objM14314c4 != enumC18475a) {
                                                C10046h c10046hM14307b10 = c10040b.m14307b();
                                                Long l12 = new Long(System.currentTimeMillis());
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 6;
                                                objM14314c5 = c10046hM14307b10.m14314c(C10046h.f36756g, l12, this);
                                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c5 = Unit.f64582a;
                                                }
                                            }
                                        }
                                    } else {
                                        C10046h c10046hM14307b11 = c10040b.m14307b();
                                        Integer num5 = (Integer) c19964f3.f64587a;
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 4;
                                        objM14314c3 = c10046hM14307b11.m14314c(C10046h.f36755f, num5, this);
                                        if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c3 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else if (((Double) c19964f2.f64587a) != null) {
                                C10046h c10046hM14307b12 = c10040b.m14307b();
                                Double d11 = (Double) c19964f2.f64587a;
                                this.f36726d = c19964f3;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 3;
                                objM14314c2 = c10046hM14307b12.m14314c(C10046h.f36753d, d11, this);
                                if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c2 = Unit.f64582a;
                                }
                                if (objM14314c2 != enumC18475a) {
                                    if (((Integer) c19964f3.f64587a) != null) {
                                        unit = null;
                                        if (unit != null) {
                                            C10046h c10046hM14307b13 = c10040b.m14307b();
                                            Long l13 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b13.m14314c(C10046h.f36756g, l13, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        } else {
                                            C10046h c10046hM14307b14 = c10040b.m14307b();
                                            Integer num6 = new Integer(86400);
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 5;
                                            objM14314c4 = c10046hM14307b14.m14314c(C10046h.f36755f, num6, this);
                                            if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c4 = Unit.f64582a;
                                            }
                                            if (objM14314c4 != enumC18475a) {
                                                C10046h c10046hM14307b15 = c10040b.m14307b();
                                                Long l14 = new Long(System.currentTimeMillis());
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 6;
                                                objM14314c5 = c10046hM14307b15.m14314c(C10046h.f36756g, l14, this);
                                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c5 = Unit.f64582a;
                                                }
                                            }
                                        }
                                    } else {
                                        C10046h c10046hM14307b16 = c10040b.m14307b();
                                        Integer num7 = (Integer) c19964f3.f64587a;
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 4;
                                        objM14314c3 = c10046hM14307b16.m14314c(C10046h.f36755f, num7, this);
                                        if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c3 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else if (((Integer) c19964f3.f64587a) != null) {
                                unit = null;
                                if (unit != null) {
                                    C10046h c10046hM14307b17 = c10040b.m14307b();
                                    Long l15 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b17.m14314c(C10046h.f36756g, l15, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                } else {
                                    C10046h c10046hM14307b18 = c10040b.m14307b();
                                    Integer num8 = new Integer(86400);
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 5;
                                    objM14314c4 = c10046hM14307b18.m14314c(C10046h.f36755f, num8, this);
                                    if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c4 = Unit.f64582a;
                                    }
                                    if (objM14314c4 != enumC18475a) {
                                        C10046h c10046hM14307b19 = c10040b.m14307b();
                                        Long l16 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b19.m14314c(C10046h.f36756g, l16, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else {
                                C10046h c10046hM14307b110 = c10040b.m14307b();
                                Integer num9 = (Integer) c19964f3.f64587a;
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 4;
                                objM14314c3 = c10046hM14307b110.m14314c(C10046h.f36755f, num9, this);
                                if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c3 = Unit.f64582a;
                                }
                            }
                        }
                        break;
                    } else {
                        c19964f2 = c19964f6;
                        c19964f3 = c19964f7;
                        if (((Integer) c19964f.f64587a) != null) {
                            C10046h c10046hM14307b20 = c10040b.m14307b();
                            Integer num10 = (Integer) c19964f.f64587a;
                            this.f36726d = c19964f2;
                            this.f36723a = c19964f3;
                            this.f36724b = null;
                            this.f36725c = 2;
                            objM14314c = c10046hM14307b20.m14314c(C10046h.f36754e, num10, this);
                            if (objM14314c != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c = Unit.f64582a;
                            }
                            if (objM14314c != enumC18475a) {
                                if (((Double) c19964f2.f64587a) != null) {
                                    C10046h c10046hM14307b111 = c10040b.m14307b();
                                    Double d12 = (Double) c19964f2.f64587a;
                                    this.f36726d = c19964f3;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 3;
                                    objM14314c2 = c10046hM14307b111.m14314c(C10046h.f36753d, d12, this);
                                    if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c2 = Unit.f64582a;
                                    }
                                    if (objM14314c2 != enumC18475a) {
                                        if (((Integer) c19964f3.f64587a) != null) {
                                            unit = null;
                                            if (unit != null) {
                                                C10046h c10046hM14307b112 = c10040b.m14307b();
                                                Long l17 = new Long(System.currentTimeMillis());
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 6;
                                                objM14314c5 = c10046hM14307b112.m14314c(C10046h.f36756g, l17, this);
                                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c5 = Unit.f64582a;
                                                }
                                            } else {
                                                C10046h c10046hM14307b113 = c10040b.m14307b();
                                                Integer num11 = new Integer(86400);
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 5;
                                                objM14314c4 = c10046hM14307b113.m14314c(C10046h.f36755f, num11, this);
                                                if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c4 = Unit.f64582a;
                                                }
                                                if (objM14314c4 != enumC18475a) {
                                                    C10046h c10046hM14307b114 = c10040b.m14307b();
                                                    Long l18 = new Long(System.currentTimeMillis());
                                                    this.f36726d = null;
                                                    this.f36723a = null;
                                                    this.f36724b = null;
                                                    this.f36725c = 6;
                                                    objM14314c5 = c10046hM14307b114.m14314c(C10046h.f36756g, l18, this);
                                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                        objM14314c5 = Unit.f64582a;
                                                    }
                                                }
                                            }
                                        } else {
                                            C10046h c10046hM14307b115 = c10040b.m14307b();
                                            Integer num12 = (Integer) c19964f3.f64587a;
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 4;
                                            objM14314c3 = c10046hM14307b115.m14314c(C10046h.f36755f, num12, this);
                                            if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c3 = Unit.f64582a;
                                            }
                                        }
                                    }
                                } else if (((Integer) c19964f3.f64587a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        C10046h c10046hM14307b116 = c10040b.m14307b();
                                        Long l19 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b116.m14314c(C10046h.f36756g, l19, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    } else {
                                        C10046h c10046hM14307b117 = c10040b.m14307b();
                                        Integer num13 = new Integer(86400);
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 5;
                                        objM14314c4 = c10046hM14307b117.m14314c(C10046h.f36755f, num13, this);
                                        if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c4 = Unit.f64582a;
                                        }
                                        if (objM14314c4 != enumC18475a) {
                                            C10046h c10046hM14307b118 = c10040b.m14307b();
                                            Long l110 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b118.m14314c(C10046h.f36756g, l110, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        }
                                    }
                                } else {
                                    C10046h c10046hM14307b119 = c10040b.m14307b();
                                    Integer num14 = (Integer) c19964f3.f64587a;
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 4;
                                    objM14314c3 = c10046hM14307b119.m14314c(C10046h.f36755f, num14, this);
                                    if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c3 = Unit.f64582a;
                                    }
                                }
                            }
                        } else if (((Double) c19964f2.f64587a) != null) {
                            C10046h c10046hM14307b1110 = c10040b.m14307b();
                            Double d13 = (Double) c19964f2.f64587a;
                            this.f36726d = c19964f3;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 3;
                            objM14314c2 = c10046hM14307b1110.m14314c(C10046h.f36753d, d13, this);
                            if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c2 = Unit.f64582a;
                            }
                            if (objM14314c2 != enumC18475a) {
                                if (((Integer) c19964f3.f64587a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        C10046h c10046hM14307b1111 = c10040b.m14307b();
                                        Long l111 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b1111.m14314c(C10046h.f36756g, l111, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    } else {
                                        C10046h c10046hM14307b1112 = c10040b.m14307b();
                                        Integer num15 = new Integer(86400);
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 5;
                                        objM14314c4 = c10046hM14307b1112.m14314c(C10046h.f36755f, num15, this);
                                        if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c4 = Unit.f64582a;
                                        }
                                        if (objM14314c4 != enumC18475a) {
                                            C10046h c10046hM14307b1113 = c10040b.m14307b();
                                            Long l112 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b1113.m14314c(C10046h.f36756g, l112, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        }
                                    }
                                } else {
                                    C10046h c10046hM14307b1114 = c10040b.m14307b();
                                    Integer num16 = (Integer) c19964f3.f64587a;
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 4;
                                    objM14314c3 = c10046hM14307b1114.m14314c(C10046h.f36755f, num16, this);
                                    if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c3 = Unit.f64582a;
                                    }
                                }
                            }
                        } else if (((Integer) c19964f3.f64587a) != null) {
                            unit = null;
                            if (unit != null) {
                                C10046h c10046hM14307b1115 = c10040b.m14307b();
                                Long l113 = new Long(System.currentTimeMillis());
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 6;
                                objM14314c5 = c10046hM14307b1115.m14314c(C10046h.f36756g, l113, this);
                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c5 = Unit.f64582a;
                                }
                            } else {
                                C10046h c10046hM14307b1116 = c10040b.m14307b();
                                Integer num17 = new Integer(86400);
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 5;
                                objM14314c4 = c10046hM14307b1116.m14314c(C10046h.f36755f, num17, this);
                                if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c4 = Unit.f64582a;
                                }
                                if (objM14314c4 != enumC18475a) {
                                    C10046h c10046hM14307b1117 = c10040b.m14307b();
                                    Long l114 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b1117.m14314c(C10046h.f36756g, l114, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                }
                            }
                        } else {
                            C10046h c10046hM14307b1118 = c10040b.m14307b();
                            Integer num18 = (Integer) c19964f3.f64587a;
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 4;
                            objM14314c3 = c10046hM14307b1118.m14314c(C10046h.f36755f, num18, this);
                            if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c3 = Unit.f64582a;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 1:
                    c19964f3 = this.f36724b;
                    c19964f5 = this.f36723a;
                    c19964f4 = (C19964F) this.f36726d;
                    C8541r.m11034b(obj);
                    c19964f = c19964f5;
                    c19964f2 = c19964f4;
                    if (((Integer) c19964f.f64587a) != null) {
                        C10046h c10046hM14307b21 = c10040b.m14307b();
                        Integer num19 = (Integer) c19964f.f64587a;
                        this.f36726d = c19964f2;
                        this.f36723a = c19964f3;
                        this.f36724b = null;
                        this.f36725c = 2;
                        objM14314c = c10046hM14307b21.m14314c(C10046h.f36754e, num19, this);
                        if (objM14314c != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c = Unit.f64582a;
                        }
                        if (objM14314c != enumC18475a) {
                            if (((Double) c19964f2.f64587a) != null) {
                                C10046h c10046hM14307b1119 = c10040b.m14307b();
                                Double d14 = (Double) c19964f2.f64587a;
                                this.f36726d = c19964f3;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 3;
                                objM14314c2 = c10046hM14307b1119.m14314c(C10046h.f36753d, d14, this);
                                if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c2 = Unit.f64582a;
                                }
                                if (objM14314c2 != enumC18475a) {
                                    if (((Integer) c19964f3.f64587a) != null) {
                                        unit = null;
                                        if (unit != null) {
                                            C10046h c10046hM14307b11110 = c10040b.m14307b();
                                            Long l115 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b11110.m14314c(C10046h.f36756g, l115, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        } else {
                                            C10046h c10046hM14307b11111 = c10040b.m14307b();
                                            Integer num110 = new Integer(86400);
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 5;
                                            objM14314c4 = c10046hM14307b11111.m14314c(C10046h.f36755f, num110, this);
                                            if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c4 = Unit.f64582a;
                                            }
                                            if (objM14314c4 != enumC18475a) {
                                                C10046h c10046hM14307b11112 = c10040b.m14307b();
                                                Long l116 = new Long(System.currentTimeMillis());
                                                this.f36726d = null;
                                                this.f36723a = null;
                                                this.f36724b = null;
                                                this.f36725c = 6;
                                                objM14314c5 = c10046hM14307b11112.m14314c(C10046h.f36756g, l116, this);
                                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                    objM14314c5 = Unit.f64582a;
                                                }
                                            }
                                        }
                                    } else {
                                        C10046h c10046hM14307b11113 = c10040b.m14307b();
                                        Integer num111 = (Integer) c19964f3.f64587a;
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 4;
                                        objM14314c3 = c10046hM14307b11113.m14314c(C10046h.f36755f, num111, this);
                                        if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c3 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else if (((Integer) c19964f3.f64587a) != null) {
                                unit = null;
                                if (unit != null) {
                                    C10046h c10046hM14307b11114 = c10040b.m14307b();
                                    Long l117 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b11114.m14314c(C10046h.f36756g, l117, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                } else {
                                    C10046h c10046hM14307b11115 = c10040b.m14307b();
                                    Integer num112 = new Integer(86400);
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 5;
                                    objM14314c4 = c10046hM14307b11115.m14314c(C10046h.f36755f, num112, this);
                                    if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c4 = Unit.f64582a;
                                    }
                                    if (objM14314c4 != enumC18475a) {
                                        C10046h c10046hM14307b11116 = c10040b.m14307b();
                                        Long l118 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b11116.m14314c(C10046h.f36756g, l118, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else {
                                C10046h c10046hM14307b11117 = c10040b.m14307b();
                                Integer num113 = (Integer) c19964f3.f64587a;
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 4;
                                objM14314c3 = c10046hM14307b11117.m14314c(C10046h.f36755f, num113, this);
                                if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c3 = Unit.f64582a;
                                }
                            }
                        }
                        break;
                    } else {
                        if (((Double) c19964f2.f64587a) != null) {
                            C10046h c10046hM14307b11118 = c10040b.m14307b();
                            Double d15 = (Double) c19964f2.f64587a;
                            this.f36726d = c19964f3;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 3;
                            objM14314c2 = c10046hM14307b11118.m14314c(C10046h.f36753d, d15, this);
                            if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c2 = Unit.f64582a;
                            }
                            if (objM14314c2 != enumC18475a) {
                                if (((Integer) c19964f3.f64587a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        C10046h c10046hM14307b11119 = c10040b.m14307b();
                                        Long l119 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b11119.m14314c(C10046h.f36756g, l119, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    } else {
                                        C10046h c10046hM14307b111110 = c10040b.m14307b();
                                        Integer num114 = new Integer(86400);
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 5;
                                        objM14314c4 = c10046hM14307b111110.m14314c(C10046h.f36755f, num114, this);
                                        if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c4 = Unit.f64582a;
                                        }
                                        if (objM14314c4 != enumC18475a) {
                                            C10046h c10046hM14307b111111 = c10040b.m14307b();
                                            Long l1110 = new Long(System.currentTimeMillis());
                                            this.f36726d = null;
                                            this.f36723a = null;
                                            this.f36724b = null;
                                            this.f36725c = 6;
                                            objM14314c5 = c10046hM14307b111111.m14314c(C10046h.f36756g, l1110, this);
                                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                                objM14314c5 = Unit.f64582a;
                                            }
                                        }
                                    }
                                } else {
                                    C10046h c10046hM14307b111112 = c10040b.m14307b();
                                    Integer num115 = (Integer) c19964f3.f64587a;
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 4;
                                    objM14314c3 = c10046hM14307b111112.m14314c(C10046h.f36755f, num115, this);
                                    if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c3 = Unit.f64582a;
                                    }
                                }
                            }
                        } else if (((Integer) c19964f3.f64587a) != null) {
                            unit = null;
                            if (unit != null) {
                                C10046h c10046hM14307b111113 = c10040b.m14307b();
                                Long l1111 = new Long(System.currentTimeMillis());
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 6;
                                objM14314c5 = c10046hM14307b111113.m14314c(C10046h.f36756g, l1111, this);
                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c5 = Unit.f64582a;
                                }
                            } else {
                                C10046h c10046hM14307b111114 = c10040b.m14307b();
                                Integer num116 = new Integer(86400);
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 5;
                                objM14314c4 = c10046hM14307b111114.m14314c(C10046h.f36755f, num116, this);
                                if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c4 = Unit.f64582a;
                                }
                                if (objM14314c4 != enumC18475a) {
                                    C10046h c10046hM14307b111115 = c10040b.m14307b();
                                    Long l1112 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b111115.m14314c(C10046h.f36756g, l1112, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                }
                            }
                        } else {
                            C10046h c10046hM14307b111116 = c10040b.m14307b();
                            Integer num117 = (Integer) c19964f3.f64587a;
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 4;
                            objM14314c3 = c10046hM14307b111116.m14314c(C10046h.f36755f, num117, this);
                            if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c3 = Unit.f64582a;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 2:
                    c19964f3 = this.f36723a;
                    c19964f2 = (C19964F) this.f36726d;
                    C8541r.m11034b(obj);
                    if (((Double) c19964f2.f64587a) != null) {
                        C10046h c10046hM14307b111117 = c10040b.m14307b();
                        Double d16 = (Double) c19964f2.f64587a;
                        this.f36726d = c19964f3;
                        this.f36723a = null;
                        this.f36724b = null;
                        this.f36725c = 3;
                        objM14314c2 = c10046hM14307b111117.m14314c(C10046h.f36753d, d16, this);
                        if (objM14314c2 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c2 = Unit.f64582a;
                        }
                        if (objM14314c2 != enumC18475a) {
                            if (((Integer) c19964f3.f64587a) != null) {
                                unit = null;
                                if (unit != null) {
                                    C10046h c10046hM14307b111118 = c10040b.m14307b();
                                    Long l1113 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b111118.m14314c(C10046h.f36756g, l1113, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                } else {
                                    C10046h c10046hM14307b111119 = c10040b.m14307b();
                                    Integer num118 = new Integer(86400);
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 5;
                                    objM14314c4 = c10046hM14307b111119.m14314c(C10046h.f36755f, num118, this);
                                    if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c4 = Unit.f64582a;
                                    }
                                    if (objM14314c4 != enumC18475a) {
                                        C10046h c10046hM14307b1111110 = c10040b.m14307b();
                                        Long l1114 = new Long(System.currentTimeMillis());
                                        this.f36726d = null;
                                        this.f36723a = null;
                                        this.f36724b = null;
                                        this.f36725c = 6;
                                        objM14314c5 = c10046hM14307b1111110.m14314c(C10046h.f36756g, l1114, this);
                                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                            objM14314c5 = Unit.f64582a;
                                        }
                                    }
                                }
                            } else {
                                C10046h c10046hM14307b1111111 = c10040b.m14307b();
                                Integer num119 = (Integer) c19964f3.f64587a;
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 4;
                                objM14314c3 = c10046hM14307b1111111.m14314c(C10046h.f36755f, num119, this);
                                if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c3 = Unit.f64582a;
                                }
                            }
                        }
                        break;
                    } else {
                        if (((Integer) c19964f3.f64587a) != null) {
                            unit = null;
                            if (unit != null) {
                                C10046h c10046hM14307b1111112 = c10040b.m14307b();
                                Long l1115 = new Long(System.currentTimeMillis());
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 6;
                                objM14314c5 = c10046hM14307b1111112.m14314c(C10046h.f36756g, l1115, this);
                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c5 = Unit.f64582a;
                                }
                            } else {
                                C10046h c10046hM14307b1111113 = c10040b.m14307b();
                                Integer num1110 = new Integer(86400);
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 5;
                                objM14314c4 = c10046hM14307b1111113.m14314c(C10046h.f36755f, num1110, this);
                                if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c4 = Unit.f64582a;
                                }
                                if (objM14314c4 != enumC18475a) {
                                    C10046h c10046hM14307b1111114 = c10040b.m14307b();
                                    Long l1116 = new Long(System.currentTimeMillis());
                                    this.f36726d = null;
                                    this.f36723a = null;
                                    this.f36724b = null;
                                    this.f36725c = 6;
                                    objM14314c5 = c10046hM14307b1111114.m14314c(C10046h.f36756g, l1116, this);
                                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                        objM14314c5 = Unit.f64582a;
                                    }
                                }
                            }
                        } else {
                            C10046h c10046hM14307b1111115 = c10040b.m14307b();
                            Integer num1111 = (Integer) c19964f3.f64587a;
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 4;
                            objM14314c3 = c10046hM14307b1111115.m14314c(C10046h.f36755f, num1111, this);
                            if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c3 = Unit.f64582a;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 3:
                    c19964f3 = (C19964F) this.f36726d;
                    C8541r.m11034b(obj);
                    if (((Integer) c19964f3.f64587a) != null) {
                        C10046h c10046hM14307b1111116 = c10040b.m14307b();
                        Integer num1112 = (Integer) c19964f3.f64587a;
                        this.f36726d = null;
                        this.f36723a = null;
                        this.f36724b = null;
                        this.f36725c = 4;
                        objM14314c3 = c10046hM14307b1111116.m14314c(C10046h.f36755f, num1112, this);
                        if (objM14314c3 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c3 = Unit.f64582a;
                        }
                        break;
                    } else {
                        unit = null;
                        if (unit != null) {
                            C10046h c10046hM14307b1111117 = c10040b.m14307b();
                            Long l1117 = new Long(System.currentTimeMillis());
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 6;
                            objM14314c5 = c10046hM14307b1111117.m14314c(C10046h.f36756g, l1117, this);
                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c5 = Unit.f64582a;
                            }
                        } else {
                            C10046h c10046hM14307b1111118 = c10040b.m14307b();
                            Integer num1113 = new Integer(86400);
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 5;
                            objM14314c4 = c10046hM14307b1111118.m14314c(C10046h.f36755f, num1113, this);
                            if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c4 = Unit.f64582a;
                            }
                            if (objM14314c4 != enumC18475a) {
                                C10046h c10046hM14307b1111119 = c10040b.m14307b();
                                Long l1118 = new Long(System.currentTimeMillis());
                                this.f36726d = null;
                                this.f36723a = null;
                                this.f36724b = null;
                                this.f36725c = 6;
                                objM14314c5 = c10046hM14307b1111119.m14314c(C10046h.f36756g, l1118, this);
                                if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                    objM14314c5 = Unit.f64582a;
                                }
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 4:
                    C8541r.m11034b(obj);
                    unit = Unit.f64582a;
                    if (unit != null) {
                        C10046h c10046hM14307b11111110 = c10040b.m14307b();
                        Integer num1114 = new Integer(86400);
                        this.f36726d = null;
                        this.f36723a = null;
                        this.f36724b = null;
                        this.f36725c = 5;
                        objM14314c4 = c10046hM14307b11111110.m14314c(C10046h.f36755f, num1114, this);
                        if (objM14314c4 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c4 = Unit.f64582a;
                        }
                        if (objM14314c4 != enumC18475a) {
                            C10046h c10046hM14307b11111111 = c10040b.m14307b();
                            Long l1119 = new Long(System.currentTimeMillis());
                            this.f36726d = null;
                            this.f36723a = null;
                            this.f36724b = null;
                            this.f36725c = 6;
                            objM14314c5 = c10046hM14307b11111111.m14314c(C10046h.f36756g, l1119, this);
                            if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                                objM14314c5 = Unit.f64582a;
                            }
                        }
                        break;
                    } else {
                        C10046h c10046hM14307b11111112 = c10040b.m14307b();
                        Long l11110 = new Long(System.currentTimeMillis());
                        this.f36726d = null;
                        this.f36723a = null;
                        this.f36724b = null;
                        this.f36725c = 6;
                        objM14314c5 = c10046hM14307b11111112.m14314c(C10046h.f36756g, l11110, this);
                        if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                            objM14314c5 = Unit.f64582a;
                        }
                        break;
                    }
                    return enumC18475a;
                case 5:
                    C8541r.m11034b(obj);
                    C10046h c10046hM14307b11111113 = c10040b.m14307b();
                    Long l11111 = new Long(System.currentTimeMillis());
                    this.f36726d = null;
                    this.f36723a = null;
                    this.f36724b = null;
                    this.f36725c = 6;
                    objM14314c5 = c10046hM14307b11111113.m14314c(C10046h.f36756g, l11111, this);
                    if (objM14314c5 != EnumC18475a.COROUTINE_SUSPENDED) {
                        objM14314c5 = Unit.f64582a;
                    }
                    break;
                case 6:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: bh.b$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", m24904f = "RemoteSettings.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f36728a;

        public c() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(2, continuation);
            cVar.f36728a = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((c) create(str, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    public C10040b(InterfaceC18310e interfaceC18310e, InterfaceC4796g interfaceC4796g, C8318b c8318b, C10042d c10042d, InterfaceC3125i interfaceC3125i) {
        this.f36713a = interfaceC18310e;
        this.f36714b = interfaceC4796g;
        this.f36715c = c10042d;
        this.f36716d = C8535l.m11031b(new C10039a(interfaceC3125i, 0));
    }

    /* JADX INFO: renamed from: c */
    public static String m14305c(String str) {
        Pattern patternCompile = Pattern.compile("/");
        C19981l.m26524f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m14306a() {
        C10043e c10043e = m14307b().f36758b;
        if (c10043e != null) {
            return c10043e.f36737a;
        }
        C19981l.m26531m("sessionConfigs");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final C10046h m14307b() {
        return (C10046h) this.f36716d.getValue();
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
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14308d(Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Throwable th2;
        ?? r14;
        InterfaceC8346a interfaceC8346a;
        ?? r15;
        ?? r10;
        InterfaceC8346a interfaceC8346a2;
        String str;
        Object objM6224f;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f36722e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f36722e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((AbstractC18775c) continuation);
            }
        } else {
            aVar = new a((AbstractC18775c) continuation);
        }
        Object obj = aVar.f36720c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f36722e;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    C8348c c8348c = this.f36717e;
                    if (!c8348c.m10875e() && !m14307b().m14313b()) {
                        return Unit.f64582a;
                    }
                    aVar.f36718a = this;
                    aVar.f36719b = c8348c;
                    aVar.f36722e = 1;
                    Object objMo10873a = c8348c.mo10873a(aVar);
                    this = this;
                    interfaceC8346a = c8348c;
                    if (objMo10873a != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    InterfaceC8346a interfaceC8346a3 = aVar.f36719b;
                    C10040b c10040b = (C10040b) aVar.f36718a;
                    C8541r.m11034b(obj);
                    interfaceC8346a = interfaceC8346a3;
                    r15 = c10040b;
                } else if (i11 == 2) {
                    InterfaceC8346a interfaceC8346a4 = aVar.f36719b;
                    C10040b c10040b2 = (C10040b) aVar.f36718a;
                    C8541r.m11034b(obj);
                    r10 = c10040b2;
                    interfaceC8346a2 = interfaceC8346a4;
                    str = ((C8331o) obj).f28941a;
                    if (str.equals("")) {
                        Unit unit = Unit.f64582a;
                        interfaceC8346a2.mo10874b(null);
                        return unit;
                    }
                    Pair pair = new Pair("X-Crashlytics-Installation-ID", str);
                    String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    r10.getClass();
                    Pair pair2 = new Pair("X-Crashlytics-Device-Model", m14305c(str2));
                    String INCREMENTAL = Build.VERSION.INCREMENTAL;
                    C19981l.m26524f(INCREMENTAL, "INCREMENTAL");
                    Pair pair3 = new Pair("X-Crashlytics-OS-Build-Version", m14305c(INCREMENTAL));
                    String RELEASE = Build.VERSION.RELEASE;
                    C19981l.m26524f(RELEASE, "RELEASE");
                    Map mapM14324s = C10056H.m14324s(pair, pair2, pair3, new Pair("X-Crashlytics-OS-Display-Version", m14305c(RELEASE)), new Pair("X-Crashlytics-API-Client-Version", "2.0.9"));
                    C10042d c10042d = r10.f36715c;
                    b bVar = new b(null);
                    c cVar = new c(2, null);
                    aVar.f36718a = interfaceC8346a2;
                    aVar.f36719b = null;
                    aVar.f36722e = 3;
                    objM6224f = C4101g.m6224f(c10042d.f36735b, new C10041c(c10042d, mapM14324s, bVar, cVar, null), aVar);
                    if (objM6224f == enumC18475a) {
                        objM6224f = Unit.f64582a;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8346a2 = (InterfaceC8346a) aVar.f36718a;
                    C8541r.m11034b(obj);
                }
                Unit unit2 = Unit.f64582a;
                interfaceC8346a2.mo10874b(null);
                return Unit.f64582a;
                if (!r15.m14307b().m14313b()) {
                    Unit unit3 = Unit.f64582a;
                    interfaceC8346a.mo10874b(null);
                    return unit3;
                }
                C8331o.a aVar2 = C8331o.f28940c;
                InterfaceC4796g interfaceC4796g = r15.f36714b;
                aVar.f36718a = r15;
                aVar.f36719b = interfaceC8346a;
                aVar.f36722e = 2;
                Object objM10864a = aVar2.m10864a(interfaceC4796g, aVar);
                if (objM10864a != enumC18475a) {
                    r10 = r15;
                    interfaceC8346a2 = interfaceC8346a;
                    obj = objM10864a;
                    str = ((C8331o) obj).f28941a;
                    if (str.equals("")) {
                        Unit unit4 = Unit.f64582a;
                        interfaceC8346a2.mo10874b(null);
                        return unit4;
                    }
                    Pair pair4 = new Pair("X-Crashlytics-Installation-ID", str);
                    String str3 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                    r10.getClass();
                    Pair pair5 = new Pair("X-Crashlytics-Device-Model", m14305c(str3));
                    String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
                    C19981l.m26524f(INCREMENTAL2, "INCREMENTAL");
                    Pair pair6 = new Pair("X-Crashlytics-OS-Build-Version", m14305c(INCREMENTAL2));
                    String RELEASE2 = Build.VERSION.RELEASE;
                    C19981l.m26524f(RELEASE2, "RELEASE");
                    Map mapM14324s2 = C10056H.m14324s(pair4, pair5, pair6, new Pair("X-Crashlytics-OS-Display-Version", m14305c(RELEASE2)), new Pair("X-Crashlytics-API-Client-Version", "2.0.9"));
                    C10042d c10042d2 = r10.f36715c;
                    b bVar2 = new b(null);
                    c cVar2 = new c(2, null);
                    aVar.f36718a = interfaceC8346a2;
                    aVar.f36719b = null;
                    aVar.f36722e = 3;
                    objM6224f = C4101g.m6224f(c10042d2.f36735b, new C10041c(c10042d2, mapM14324s2, bVar2, cVar2, null), aVar);
                    if (objM6224f == enumC18475a) {
                        objM6224f = Unit.f64582a;
                    }
                }
                return enumC18475a;
            } catch (Throwable th3) {
                InterfaceC8346a interfaceC8346a5 = interfaceC8346a;
                th2 = th3;
                r14 = interfaceC8346a5;
                r14.mo10874b(null);
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            this = this;
        }
    }
}
