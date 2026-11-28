package p953xc;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.util.Base64;
import bb.C9907a;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt;
import com.apple.android.svgroupactivities.generated.GroupSessionIdentityShareMessageProtobufKt;
import com.apple.android.svgroupactivities.generated.GroupSessionJoinRequestProtobufKt;
import com.apple.android.svgroupactivities.generated.MRGroupSessions;
import com.apple.android.svgroupactivities.generated.MRUserIdentity;
import com.apple.android.svgroupactivities.generated.UserIdentityProtobufKt;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.C17951L;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p149Gj.C1732w;
import p152H1.C1878n;
import p174I3.C2212d;
import p195J3.C2519q;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p371Re.C5160J1;
import p377S.C5553Q;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p932wc.C24676a;
import p932wc.InterfaceC24677b;

/* JADX INFO: renamed from: xc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25093d implements InterfaceC24677b, WebViewHolder.Listener {

    /* JADX INFO: renamed from: o */
    public static final a f85607o = new a();

    /* JADX INFO: renamed from: a */
    public final WebViewHolder f85608a;

    /* JADX INFO: renamed from: b */
    public final C6877d f85609b;

    /* JADX INFO: renamed from: c */
    public InterfaceC24677b.b f85610c;

    /* JADX INFO: renamed from: d */
    public int f85611d;

    /* JADX INFO: renamed from: e */
    public b f85612e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f85613f;

    /* JADX INFO: renamed from: g */
    public MRUserIdentity.UserIdentityProtobuf f85614g;

    /* JADX INFO: renamed from: h */
    public MRGroupSessions.GroupSessionParticipantProtobuf f85615h;

    /* JADX INFO: renamed from: i */
    public MRGroupSessions.GroupSessionParticipantProtobuf f85616i;

    /* JADX INFO: renamed from: j */
    public C24676a[] f85617j;

    /* JADX INFO: renamed from: k */
    public C4059J0 f85618k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashSet f85619l;

    /* JADX INFO: renamed from: m */
    public String f85620m;

    /* JADX INFO: renamed from: n */
    public final C4677c f85621n;

    /* JADX INFO: renamed from: xc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: a */
        public final Object m31190a(Context context, AbstractC18775c abstractC18775c) {
            C25092c c25092c;
            if (abstractC18775c instanceof C25092c) {
                c25092c = (C25092c) abstractC18775c;
                int i10 = c25092c.f85606c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c25092c.f85606c = i10 - Integer.MIN_VALUE;
                } else {
                    c25092c = new C25092c(this, abstractC18775c);
                }
            } else {
                c25092c = new C25092c(this, abstractC18775c);
            }
            Object objCreate = c25092c.f85604a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c25092c.f85606c;
            if (i11 == 0) {
                C8541r.m11034b(objCreate);
                WebViewHolderImpl.Companion companion = WebViewHolderImpl.INSTANCE;
                c25092c.f85606c = 1;
                objCreate = companion.create(context, "SVGroupActivities", c25092c);
                if (objCreate == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objCreate);
            }
            return new C25093d((WebViewHolder) objCreate);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: xc.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CLOSED;
        public static final b CONNECTING;
        public static final b OPEN;

        static {
            b bVar = new b("CONNECTING", 0);
            CONNECTING = bVar;
            b bVar2 = new b("OPEN", 1);
            OPEN = bVar2;
            b bVar3 = new b("CLOSED", 2);
            CLOSED = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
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

    /* JADX INFO: renamed from: xc.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f85622a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f85623b;

        static {
            int[] iArr = new int[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.values().length];
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.LeaderDiscovery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShare.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShareReply.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.MemberSync.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.SessionEnd.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.RemoteControl.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f85622a = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[b.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[b.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f85623b = iArr2;
        }
    }

    /* JADX INFO: renamed from: xc.d$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifySessionEnded$1$1", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C25093d.this.new d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C25093d c25093d = C25093d.this;
            c25093d.f85621n.mo6950e(new C1878n(11));
            Iterator it = c25093d.f85613f.iterator();
            while (it.hasNext()) {
                ((InterfaceC24677b.a) it.next()).mo29464a();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: xc.d$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$startLeaderDiscoveryTimer$1", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {387}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f85625a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C25093d.this.new e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f85625a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f85625a = 1;
                if (C4075S.m6178b(15000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C25093d.this.mo30687c();
            return Unit.f64582a;
        }
    }

    public C25093d(WebViewHolder webViewHolder) {
        this.f85608a = webViewHolder;
        C7858c c7858c = C4087Y.f13770a;
        this.f85609b = C4054H.m6142a(ExecutorC7857b.f26834b.mo6127v0(1, null));
        this.f85610c = InterfaceC24677b.b.IDLE;
        this.f85611d = -1;
        this.f85612e = b.CLOSED;
        this.f85613f = new LinkedHashSet();
        this.f85617j = new C24676a[0];
        this.f85619l = new LinkedHashSet();
        this.f85621n = C4685k.m6971a(0, 7, null);
        webViewHolder.addListener(this);
    }

    @Override // p932wc.InterfaceC24677b
    /* JADX INFO: renamed from: a */
    public final void mo30685a(byte[] bArr) {
        GroupSessionFastSyncMessageProtobufKt.Dsl.Companion companion = GroupSessionFastSyncMessageProtobufKt.Dsl.INSTANCE;
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf.Builder builderNewBuilder = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        GroupSessionFastSyncMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMessageType(MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.RemoteControl);
        dsl_create.setPayload(AbstractC17989h.m23435f(bArr, 0, bArr.length));
        byte[] byteArray = dsl_create._build().toByteArray();
        C19981l.m26524f(byteArray, "toByteArray(...)");
        m31187f(byteArray);
    }

    @Override // p932wc.InterfaceC24677b
    /* JADX INFO: renamed from: b */
    public final void mo30686b(String str, String str2, String str3, String str4) {
        Objects.toString(this.f85610c);
        if (this.f85610c == InterfaceC24677b.b.INITIALIZED) {
            UserIdentityProtobufKt.Dsl.Companion companion = UserIdentityProtobufKt.Dsl.INSTANCE;
            MRUserIdentity.UserIdentityProtobuf.Builder builderNewBuilder = MRUserIdentity.UserIdentityProtobuf.newBuilder();
            C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
            UserIdentityProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setIdentifier(str4);
            dsl_create.setType(MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity);
            dsl_create.setDisplayName(str3);
            this.f85614g = dsl_create._build();
            GroupSessionJoinRequestProtobufKt.Dsl.Companion companion2 = GroupSessionJoinRequestProtobufKt.Dsl.INSTANCE;
            MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder builderNewBuilder2 = MRGroupSessions.GroupSessionJoinRequestProtobuf.newBuilder();
            C19981l.m26524f(builderNewBuilder2, "newBuilder(...)");
            GroupSessionJoinRequestProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.f85614g;
            C19981l.m26522d(userIdentityProtobuf);
            dsl_create2.setIdentity(userIdentityProtobuf);
            this.f85608a.evaluateJavaScript(C2212d.m3578e(C0087m.m226b("FasySyncConnectionWrapper.createSession(\"", str, "\", \"", str2, "\", \""), str3, "\", \"com.apple.private.alloy.groupRemoteControl.cloud\", \"com.apple.private.alloy.groupRemoteControl.session\", \"", Base64.encodeToString(dsl_create2._build().toByteArray(), 2), "\", \"\")"), new C5553Q(this, 6));
            m31188g(InterfaceC24677b.b.CONNECTING);
        }
    }

    @Override // p932wc.InterfaceC24677b
    /* JADX INFO: renamed from: c */
    public final void mo30687c() {
        Objects.toString(this.f85610c);
        InterfaceC24677b.b bVar = this.f85610c;
        if (bVar == InterfaceC24677b.b.CONNECTING || bVar == InterfaceC24677b.b.CONNECTED) {
            this.f85617j = new C24676a[0];
            this.f85614g = null;
            this.f85615h = null;
            this.f85616i = null;
            this.f85620m = null;
            C4059J0 c4059j0 = this.f85618k;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            this.f85619l.clear();
            this.f85608a.evaluateJavaScript(C2519q.m4021d(this.f85611d, "FasySyncConnectionWrapper.close(", ")"), new C9907a(this, 9));
            this.f85611d = -1;
        }
    }

    @Override // p932wc.InterfaceC24677b
    /* JADX INFO: renamed from: d */
    public final void mo30688d(InterfaceC24677b.a aVar) {
        synchronized (this.f85613f) {
            this.f85613f.add(aVar);
            this.f85613f.size();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m31186e() {
        synchronized (this.f85613f) {
            C4101g.m6221c(this.f85609b, null, null, new d(null), 3);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m31187f(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        this.f85608a.evaluateJavaScript("FasySyncConnectionWrapper.sendMessage(" + this.f85611d + ", \"" + strEncodeToString + "\")");
    }

    /* JADX INFO: renamed from: g */
    public final void m31188g(InterfaceC24677b.b bVar) {
        InterfaceC24677b.b bVar2 = this.f85610c;
        if (bVar2 != bVar) {
            this.f85610c = bVar;
            synchronized (this.f85613f) {
                C4101g.m6221c(this.f85609b, null, null, new C25096g(bVar2, bVar, this, null), 3);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m31189h() {
        Objects.toString(this.f85612e);
        if (this.f85612e == b.OPEN && this.f85618k == null) {
            this.f85618k = C4101g.m6221c(this.f85609b, C4087Y.f13770a, null, new e(null), 2);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleError(String error) {
        C19981l.m26525g(error, "error");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleEvent(String event) {
        b bVar;
        C19981l.m26525g(event, "event");
        int iHashCode = event.hashCode();
        if (iHashCode != -1357520532) {
            if (iHashCode != -775651656) {
                if (iHashCode == 3417674 && event.equals("open")) {
                    bVar = b.OPEN;
                } else {
                    bVar = this.f85612e;
                }
            } else if (event.equals("connecting")) {
                bVar = b.CONNECTING;
            } else {
                bVar = this.f85612e;
            }
        } else if (event.equals("closed")) {
            bVar = b.CLOSED;
        } else {
            bVar = this.f85612e;
        }
        this.f85612e = bVar;
        int i10 = c.f85623b[bVar.ordinal()];
        if (i10 == 1) {
            m31189h();
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C8537n();
            }
            mo30687c();
        }
        Objects.toString(this.f85612e);
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleMessage(String participantId, String message) throws C17951L {
        C24676a c24676a;
        MRUserIdentity.UserIdentityProtobuf identity;
        C19981l.m26525g(participantId, "participantId");
        C19981l.m26525g(message, "message");
        int i10 = 0;
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf from = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.parseFrom(Base64.decode(message, 0));
        Objects.toString(from.getMessageType());
        String str = this.f85620m;
        if (str == null || str.length() == 0) {
            this.f85620m = participantId;
        }
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType messageType = from.getMessageType();
        int i11 = messageType == null ? -1 : c.f85622a[messageType.ordinal()];
        if (i11 == 1) {
            MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf from2 = MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf.parseFrom(from.getPayload());
            C19981l.m26524f(from2, "parseFrom(...)");
            Objects.toString(from2);
            C4059J0 c4059j0 = this.f85618k;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            this.f85618k = null;
            Objects.toString(this.f85614g);
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.f85614g;
            if (userIdentityProtobuf != null) {
                GroupSessionFastSyncMessageProtobufKt.Dsl.Companion companion = GroupSessionFastSyncMessageProtobufKt.Dsl.INSTANCE;
                MRGroupSessions.GroupSessionFastSyncMessageProtobuf.Builder builderNewBuilder = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
                GroupSessionFastSyncMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setMessageType(MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShare);
                GroupSessionIdentityShareMessageProtobufKt.Dsl.Companion companion2 = GroupSessionIdentityShareMessageProtobufKt.Dsl.INSTANCE;
                MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.Builder builderNewBuilder2 = MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.newBuilder();
                C19981l.m26524f(builderNewBuilder2, "newBuilder(...)");
                GroupSessionIdentityShareMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                dsl_create2.setIdentity(userIdentityProtobuf);
                dsl_create.setPayload(dsl_create2._build().toByteString());
                byte[] byteArray = dsl_create._build().toByteArray();
                C19981l.m26524f(byteArray, "toByteArray(...)");
                m31187f(byteArray);
                return;
            }
            return;
        }
        if (i11 == 3) {
            Objects.toString(this.f85610c);
            MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf from3 = MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf.parseFrom(from.getPayload());
            C19981l.m26524f(from3, "parseFrom(...)");
            this.f85616i = from3.getLeaderParticipant();
            this.f85615h = from3.getLocalParticipant();
            from3.toString();
            if (this.f85610c == InterfaceC24677b.b.CONNECTING) {
                m31188g(InterfaceC24677b.b.CONNECTED);
                if (this.f85616i != null) {
                    C4059J0 c4059j1 = this.f85618k;
                    if (c4059j1 != null) {
                        c4059j1.mo6132a(null);
                    }
                    this.f85618k = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i11 != 4) {
            if (i11 != 5) {
                if (i11 != 6) {
                    return;
                }
                Objects.toString(this.f85610c);
                if (this.f85610c == InterfaceC24677b.b.CONNECTED) {
                    byte[] bArrM23437A = from.getPayload().m23437A();
                    C19981l.m26524f(bArrM23437A, "toByteArray(...)");
                    synchronized (this.f85613f) {
                        C4101g.m6221c(this.f85609b, null, null, new C25095f(bArrM23437A, this, null), 3);
                    }
                    return;
                }
                return;
            }
            InterfaceC24677b.b bVar = this.f85610c;
            from.getPayload().size();
            Objects.toString(bVar);
            InterfaceC24677b.b bVar2 = this.f85610c;
            if (bVar2 == InterfaceC24677b.b.CONNECTING || bVar2 == InterfaceC24677b.b.CONNECTED) {
                m31186e();
                mo30687c();
                m31188g(InterfaceC24677b.b.INITIALIZED);
                return;
            }
            return;
        }
        Objects.toString(this.f85610c);
        MRGroupSessions.GroupSessionMemberSyncMessageProtobuf from4 = MRGroupSessions.GroupSessionMemberSyncMessageProtobuf.parseFrom(from.getPayload());
        C19981l.m26524f(from4, "parseFrom(...)");
        from4.toString();
        if (this.f85610c == InterfaceC24677b.b.CONNECTING) {
            m31188g(InterfaceC24677b.b.CONNECTED);
        }
        List<MRGroupSessions.GroupSessionParticipantProtobuf> participantsList = from4.getParticipantsList();
        C19981l.m26524f(participantsList, "getParticipantsList(...)");
        ArrayList<MRGroupSessions.GroupSessionParticipantProtobuf> arrayList = new ArrayList();
        for (Object obj : participantsList) {
            String identifier = ((MRGroupSessions.GroupSessionParticipantProtobuf) obj).getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.f85616i;
            if (C19981l.m26521c(identifier, groupSessionParticipantProtobuf != null ? groupSessionParticipantProtobuf.getIdentifier() : null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        for (MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2 : arrayList) {
            String identifier2 = groupSessionParticipantProtobuf2.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf3 = this.f85615h;
            arrayList2.add(C25091b.m31185a(groupSessionParticipantProtobuf2, C19981l.m26521c(identifier2, groupSessionParticipantProtobuf3 != null ? groupSessionParticipantProtobuf3.getIdentifier() : null) ? 3 : 1, false));
        }
        from4.getPendingParticipantsList().size();
        List<MRGroupSessions.GroupSessionParticipantProtobuf> pendingParticipantsList = from4.getPendingParticipantsList();
        C19981l.m26524f(pendingParticipantsList, "getPendingParticipantsList(...)");
        List<MRGroupSessions.GroupSessionParticipantProtobuf> list = pendingParticipantsList;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            int i12 = 2;
            if (!it.hasNext()) {
                break;
            }
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf4 = (MRGroupSessions.GroupSessionParticipantProtobuf) it.next();
            String identifier3 = groupSessionParticipantProtobuf4.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf5 = this.f85615h;
            if (!C19981l.m26521c(identifier3, groupSessionParticipantProtobuf5 != null ? groupSessionParticipantProtobuf5.getIdentifier() : null)) {
                i12 = 0;
            }
            arrayList3.add(C25091b.m31185a(groupSessionParticipantProtobuf4, i12, true));
        }
        List listM14418E0 = C10083v.m14418E0(arrayList3, new C25094e());
        from4.getParticipantsList().size();
        List<MRGroupSessions.GroupSessionParticipantProtobuf> participantsList2 = from4.getParticipantsList();
        C19981l.m26524f(participantsList2, "getParticipantsList(...)");
        ArrayList<MRGroupSessions.GroupSessionParticipantProtobuf> arrayList4 = new ArrayList();
        for (Object obj2 : participantsList2) {
            String identifier4 = ((MRGroupSessions.GroupSessionParticipantProtobuf) obj2).getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf6 = this.f85616i;
            if (!C19981l.m26521c(identifier4, groupSessionParticipantProtobuf6 != null ? groupSessionParticipantProtobuf6.getIdentifier() : null)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(C10077p.m14397A(arrayList4, 10));
        for (MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf7 : arrayList4) {
            String identifier5 = groupSessionParticipantProtobuf7.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf8 = this.f85615h;
            arrayList5.add(C25091b.m31185a(groupSessionParticipantProtobuf7, C19981l.m26521c(identifier5, groupSessionParticipantProtobuf8 != null ? groupSessionParticipantProtobuf8.getIdentifier() : null) ? 2 : 0, false));
        }
        C24676a[] c24676aArr = (C24676a[]) C10083v.m14465u0(C10083v.m14418E0(arrayList5, new C5160J1(1)), C10083v.m14465u0(listM14418E0, arrayList2)).toArray(new C24676a[0]);
        if (!Arrays.equals(this.f85617j, c24676aArr)) {
            this.f85617j = c24676aArr;
            synchronized (this.f85613f) {
                C4101g.m6221c(this.f85609b, null, null, new C25097h(this, null), 3);
            }
        }
        C24676a[] c24676aArr2 = this.f85617j;
        int length = c24676aArr2.length;
        while (true) {
            if (i10 >= length) {
                c24676a = null;
                break;
            }
            c24676a = c24676aArr2[i10];
            String str2 = c24676a.f84142a;
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf9 = this.f85616i;
            if (C19981l.m26521c(str2, (groupSessionParticipantProtobuf9 == null || (identity = groupSessionParticipantProtobuf9.getIdentity()) == null) ? null : identity.getIdentifier())) {
                break;
            } else {
                i10++;
            }
        }
        if (c24676a == null) {
            m31189h();
            return;
        }
        C4059J0 c4059j2 = this.f85618k;
        if (c4059j2 != null) {
            c4059j2.mo6132a(null);
        }
        this.f85618k = null;
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsAdded(List<String> participants) {
        C19981l.m26525g(participants, "participants");
        participants.size();
        Iterator<String> it = participants.iterator();
        while (it.hasNext()) {
            this.f85619l.add(it.next());
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsRemoved(List<String> participants) {
        C19981l.m26525g(participants, "participants");
        participants.size();
        for (String str : participants) {
            this.f85619l.remove(str);
            if (C1732w.m2980y(this.f85620m, str, false)) {
                this.f85620m = null;
                m31189h();
            }
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadComplete() {
        Objects.toString(this.f85610c);
        if (this.f85610c == InterfaceC24677b.b.IDLE) {
            m31188g(InterfaceC24677b.b.INITIALIZED);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadError() {
        Objects.toString(this.f85610c);
    }

    @Override // p932wc.InterfaceC24677b
    public final InterfaceC24677b.b state() {
        return this.f85610c;
    }
}
