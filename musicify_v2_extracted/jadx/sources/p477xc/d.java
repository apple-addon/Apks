package p477xc;

import A6.m;
import Gj.w;
import H1.n;
import I3.C1283d;
import J3.C1358q;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.S;
import Nj.Y;
import Pj.k;
import Re.J1;
import S.Q;
import Uj.C2505d;
import android.content.Context;
import android.util.Base64;
import com.apple.android.svgroupactivities.generated.GroupSessionFastSyncMessageProtobufKt;
import com.apple.android.svgroupactivities.generated.GroupSessionIdentityShareMessageProtobufKt;
import com.apple.android.svgroupactivities.generated.GroupSessionJoinRequestProtobufKt;
import com.apple.android.svgroupactivities.generated.MRGroupSessions;
import com.apple.android.svgroupactivities.generated.MRUserIdentity;
import com.apple.android.svgroupactivities.generated.UserIdentityProtobufKt;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p458wc.b, WebViewHolder.Listener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f83753o = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebViewHolder f83754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2505d f83755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p458wc.b.EnumC0873b f83756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f83758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f83759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MRUserIdentity.UserIdentityProtobuf f83760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MRGroupSessions.GroupSessionParticipantProtobuf f83761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MRGroupSessions.GroupSessionParticipantProtobuf f83762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p458wc.a[] f83763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J0 f83764k;
    public final LinkedHashSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f83765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Pj.c f83766n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(Context context, p150gi.c cVar) {
            p477xc.c cVar2;
            if (cVar instanceof p477xc.c) {
                cVar2 = (p477xc.c) cVar;
                int i10 = cVar2.f83752c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar2.f83752c = i10 - Integer.MIN_VALUE;
                } else {
                    cVar2 = new p477xc.c(this, cVar);
                }
            } else {
                cVar2 = new p477xc.c(this, cVar);
            }
            Object objCreate = cVar2.f83750a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = cVar2.f83752c;
            if (i11 == 0) {
                r.b(objCreate);
                WebViewHolderImpl.Companion companion = WebViewHolderImpl.INSTANCE;
                cVar2.f83752c = 1;
                objCreate = companion.create(context, "SVGroupActivities", cVar2);
                if (objCreate == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objCreate);
            }
            return new d((WebViewHolder) objCreate);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f83768b;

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
            f83767a = iArr;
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
            f83768b = iArr2;
        }
    }

    /* JADX INFO: renamed from: xc.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifySessionEnded$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C0888d extends i implements p<G, Continuation<? super Unit>, Object> {
        public C0888d(Continuation<? super C0888d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new C0888d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0888d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            d dVar = d.this;
            dVar.f83766n.e(new n(11));
            Iterator it = dVar.f83759f.iterator();
            while (it.hasNext()) {
                ((wc.b.a) it.next()).a();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$startLeaderDiscoveryTimer$1", f = "SVGroupActivitiesImpl.kt", l = {387}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83770a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f83770a;
            if (i10 == 0) {
                r.b(obj);
                this.f83770a = 1;
                if (S.b(15000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            d.this.c();
            return Unit.f62964a;
        }
    }

    public d(WebViewHolder webViewHolder) {
        this.f83754a = webViewHolder;
        Xj.c cVar = Y.f13596a;
        this.f83755b = H.a(Xj.b.f26480b.v0(1, null));
        this.f83756c = p458wc.b.EnumC0873b.IDLE;
        this.f83757d = -1;
        this.f83758e = b.CLOSED;
        this.f83759f = new LinkedHashSet();
        this.f83763j = new p458wc.a[0];
        this.l = new LinkedHashSet();
        this.f83766n = k.a(0, 7, null);
        webViewHolder.addListener(this);
    }

    @Override // p458wc.b
    public final void a(byte[] bArr) {
        GroupSessionFastSyncMessageProtobufKt.Dsl.Companion companion = GroupSessionFastSyncMessageProtobufKt.Dsl.INSTANCE;
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf.Builder builderNewBuilder = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder();
        l.f(builderNewBuilder, "newBuilder(...)");
        GroupSessionFastSyncMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMessageType(MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.RemoteControl);
        dsl_create.setPayload(AbstractC4890h.f(bArr, 0, bArr.length));
        byte[] byteArray = dsl_create._build().toByteArray();
        l.f(byteArray, "toByteArray(...)");
        f(byteArray);
    }

    @Override // p458wc.b
    public final void b(String str, String str2, String str3, String str4) {
        Objects.toString(this.f83756c);
        if (this.f83756c == p458wc.b.EnumC0873b.INITIALIZED) {
            UserIdentityProtobufKt.Dsl.Companion companion = UserIdentityProtobufKt.Dsl.INSTANCE;
            MRUserIdentity.UserIdentityProtobuf.Builder builderNewBuilder = MRUserIdentity.UserIdentityProtobuf.newBuilder();
            l.f(builderNewBuilder, "newBuilder(...)");
            UserIdentityProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setIdentifier(str4);
            dsl_create.setType(MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity);
            dsl_create.setDisplayName(str3);
            this.f83760g = dsl_create._build();
            GroupSessionJoinRequestProtobufKt.Dsl.Companion companion2 = GroupSessionJoinRequestProtobufKt.Dsl.INSTANCE;
            MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder builderNewBuilder2 = MRGroupSessions.GroupSessionJoinRequestProtobuf.newBuilder();
            l.f(builderNewBuilder2, "newBuilder(...)");
            GroupSessionJoinRequestProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.f83760g;
            l.d(userIdentityProtobuf);
            dsl_create2.setIdentity(userIdentityProtobuf);
            this.f83754a.evaluateJavaScript(C1283d.e(m.b("FasySyncConnectionWrapper.createSession(\"", str, "\", \"", str2, "\", \""), str3, "\", \"com.apple.private.alloy.groupRemoteControl.cloud\", \"com.apple.private.alloy.groupRemoteControl.session\", \"", Base64.encodeToString(dsl_create2._build().toByteArray(), 2), "\", \"\")"), new Q(this, 6));
            g(p458wc.b.EnumC0873b.CONNECTING);
        }
    }

    @Override // p458wc.b
    public final void c() {
        Objects.toString(this.f83756c);
        p458wc.b.EnumC0873b enumC0873b = this.f83756c;
        if (enumC0873b == p458wc.b.EnumC0873b.CONNECTING || enumC0873b == p458wc.b.EnumC0873b.CONNECTED) {
            this.f83763j = new p458wc.a[0];
            this.f83760g = null;
            this.f83761h = null;
            this.f83762i = null;
            this.f83765m = null;
            J0 j10 = this.f83764k;
            if (j10 != null) {
                j10.a(null);
            }
            this.l.clear();
            this.f83754a.evaluateJavaScript(C1358q.d(this.f83757d, "FasySyncConnectionWrapper.close(", ")"), new p035bb.a(this, 9));
            this.f83757d = -1;
        }
    }

    @Override // p458wc.b
    public final void d(wc.b.a aVar) {
        synchronized (this.f83759f) {
            this.f83759f.add(aVar);
            this.f83759f.size();
        }
    }

    public final void e() {
        synchronized (this.f83759f) {
            C1699g.c(this.f83755b, null, null, new C0888d(null), 3);
        }
    }

    public final void f(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        this.f83754a.evaluateJavaScript("FasySyncConnectionWrapper.sendMessage(" + this.f83757d + ", \"" + strEncodeToString + "\")");
    }

    public final void g(p458wc.b.EnumC0873b enumC0873b) {
        p458wc.b.EnumC0873b enumC0873b2 = this.f83756c;
        if (enumC0873b2 != enumC0873b) {
            this.f83756c = enumC0873b;
            synchronized (this.f83759f) {
                C1699g.c(this.f83755b, null, null, new g(enumC0873b2, enumC0873b, this, null), 3);
            }
        }
    }

    public final void h() {
        Objects.toString(this.f83758e);
        if (this.f83758e == b.OPEN && this.f83764k == null) {
            this.f83764k = C1699g.c(this.f83755b, Y.f13596a, null, new e(null), 2);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleError(String error) {
        l.g(error, "error");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleEvent(String event) {
        b bVar;
        l.g(event, "event");
        int iHashCode = event.hashCode();
        if (iHashCode != -1357520532) {
            if (iHashCode != -775651656) {
                if (iHashCode == 3417674 && event.equals("open")) {
                    bVar = b.OPEN;
                } else {
                    bVar = this.f83758e;
                }
            } else if (event.equals("connecting")) {
                bVar = b.CONNECTING;
            } else {
                bVar = this.f83758e;
            }
        } else if (event.equals("closed")) {
            bVar = b.CLOSED;
        } else {
            bVar = this.f83758e;
        }
        this.f83758e = bVar;
        int i10 = c.f83768b[bVar.ordinal()];
        if (i10 == 1) {
            h();
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            c();
        }
        Objects.toString(this.f83758e);
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleMessage(String participantId, String message) throws L {
        p458wc.a aVar;
        MRUserIdentity.UserIdentityProtobuf identity;
        l.g(participantId, "participantId");
        l.g(message, "message");
        int i10 = 0;
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf from = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.parseFrom(Base64.decode(message, 0));
        Objects.toString(from.getMessageType());
        String str = this.f83765m;
        if (str == null || str.length() == 0) {
            this.f83765m = participantId;
        }
        MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType messageType = from.getMessageType();
        int i11 = messageType == null ? -1 : c.f83767a[messageType.ordinal()];
        if (i11 == 1) {
            MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf from2 = MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf.parseFrom(from.getPayload());
            l.f(from2, "parseFrom(...)");
            Objects.toString(from2);
            J0 j10 = this.f83764k;
            if (j10 != null) {
                j10.a(null);
            }
            this.f83764k = null;
            Objects.toString(this.f83760g);
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.f83760g;
            if (userIdentityProtobuf != null) {
                GroupSessionFastSyncMessageProtobufKt.Dsl.Companion companion = GroupSessionFastSyncMessageProtobufKt.Dsl.INSTANCE;
                MRGroupSessions.GroupSessionFastSyncMessageProtobuf.Builder builderNewBuilder = MRGroupSessions.GroupSessionFastSyncMessageProtobuf.newBuilder();
                l.f(builderNewBuilder, "newBuilder(...)");
                GroupSessionFastSyncMessageProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setMessageType(MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.IdentityShare);
                GroupSessionIdentityShareMessageProtobufKt.Dsl.Companion companion2 = GroupSessionIdentityShareMessageProtobufKt.Dsl.INSTANCE;
                MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.Builder builderNewBuilder2 = MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.newBuilder();
                l.f(builderNewBuilder2, "newBuilder(...)");
                GroupSessionIdentityShareMessageProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                dsl_create2.setIdentity(userIdentityProtobuf);
                dsl_create.setPayload(dsl_create2._build().toByteString());
                byte[] byteArray = dsl_create._build().toByteArray();
                l.f(byteArray, "toByteArray(...)");
                f(byteArray);
                return;
            }
            return;
        }
        if (i11 == 3) {
            Objects.toString(this.f83756c);
            MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf from3 = MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf.parseFrom(from.getPayload());
            l.f(from3, "parseFrom(...)");
            this.f83762i = from3.getLeaderParticipant();
            this.f83761h = from3.getLocalParticipant();
            from3.toString();
            if (this.f83756c == p458wc.b.EnumC0873b.CONNECTING) {
                g(p458wc.b.EnumC0873b.CONNECTED);
                if (this.f83762i != null) {
                    J0 j11 = this.f83764k;
                    if (j11 != null) {
                        j11.a(null);
                    }
                    this.f83764k = null;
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
                Objects.toString(this.f83756c);
                if (this.f83756c == p458wc.b.EnumC0873b.CONNECTED) {
                    byte[] bArrA = from.getPayload().A();
                    l.f(bArrA, "toByteArray(...)");
                    synchronized (this.f83759f) {
                        C1699g.c(this.f83755b, null, null, new f(bArrA, this, null), 3);
                    }
                    return;
                }
                return;
            }
            p458wc.b.EnumC0873b enumC0873b = this.f83756c;
            from.getPayload().size();
            Objects.toString(enumC0873b);
            p458wc.b.EnumC0873b enumC0873b2 = this.f83756c;
            if (enumC0873b2 == p458wc.b.EnumC0873b.CONNECTING || enumC0873b2 == p458wc.b.EnumC0873b.CONNECTED) {
                e();
                c();
                g(p458wc.b.EnumC0873b.INITIALIZED);
                return;
            }
            return;
        }
        Objects.toString(this.f83756c);
        MRGroupSessions.GroupSessionMemberSyncMessageProtobuf from4 = MRGroupSessions.GroupSessionMemberSyncMessageProtobuf.parseFrom(from.getPayload());
        l.f(from4, "parseFrom(...)");
        from4.toString();
        if (this.f83756c == p458wc.b.EnumC0873b.CONNECTING) {
            g(p458wc.b.EnumC0873b.CONNECTED);
        }
        List<MRGroupSessions.GroupSessionParticipantProtobuf> participantsList = from4.getParticipantsList();
        l.f(participantsList, "getParticipantsList(...)");
        ArrayList<MRGroupSessions.GroupSessionParticipantProtobuf> arrayList = new ArrayList();
        for (Object obj : participantsList) {
            String identifier = ((MRGroupSessions.GroupSessionParticipantProtobuf) obj).getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.f83762i;
            if (l.c(identifier, groupSessionParticipantProtobuf != null ? groupSessionParticipantProtobuf.getIdentifier() : null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        for (MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2 : arrayList) {
            String identifier2 = groupSessionParticipantProtobuf2.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf3 = this.f83761h;
            arrayList2.add(p477xc.b.a(groupSessionParticipantProtobuf2, l.c(identifier2, groupSessionParticipantProtobuf3 != null ? groupSessionParticipantProtobuf3.getIdentifier() : null) ? 3 : 1, false));
        }
        from4.getPendingParticipantsList().size();
        List<MRGroupSessions.GroupSessionParticipantProtobuf> pendingParticipantsList = from4.getPendingParticipantsList();
        l.f(pendingParticipantsList, "getPendingParticipantsList(...)");
        List<MRGroupSessions.GroupSessionParticipantProtobuf> list = pendingParticipantsList;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            int i12 = 2;
            if (!it.hasNext()) {
                break;
            }
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf4 = (MRGroupSessions.GroupSessionParticipantProtobuf) it.next();
            String identifier3 = groupSessionParticipantProtobuf4.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf5 = this.f83761h;
            if (!l.c(identifier3, groupSessionParticipantProtobuf5 != null ? groupSessionParticipantProtobuf5.getIdentifier() : null)) {
                i12 = 0;
            }
            arrayList3.add(p477xc.b.a(groupSessionParticipantProtobuf4, i12, true));
        }
        List listE0 = v.E0(arrayList3, new p477xc.e());
        from4.getParticipantsList().size();
        List<MRGroupSessions.GroupSessionParticipantProtobuf> participantsList2 = from4.getParticipantsList();
        l.f(participantsList2, "getParticipantsList(...)");
        ArrayList<MRGroupSessions.GroupSessionParticipantProtobuf> arrayList4 = new ArrayList();
        for (Object obj2 : participantsList2) {
            String identifier4 = ((MRGroupSessions.GroupSessionParticipantProtobuf) obj2).getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf6 = this.f83762i;
            if (!l.c(identifier4, groupSessionParticipantProtobuf6 != null ? groupSessionParticipantProtobuf6.getIdentifier() : null)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(p042bi.p.A(arrayList4, 10));
        for (MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf7 : arrayList4) {
            String identifier5 = groupSessionParticipantProtobuf7.getIdentifier();
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf8 = this.f83761h;
            arrayList5.add(p477xc.b.a(groupSessionParticipantProtobuf7, l.c(identifier5, groupSessionParticipantProtobuf8 != null ? groupSessionParticipantProtobuf8.getIdentifier() : null) ? 2 : 0, false));
        }
        p458wc.a[] aVarArr = (p458wc.a[]) v.u0(v.E0(arrayList5, new J1(1)), v.u0(listE0, arrayList2)).toArray(new p458wc.a[0]);
        if (!Arrays.equals(this.f83763j, aVarArr)) {
            this.f83763j = aVarArr;
            synchronized (this.f83759f) {
                C1699g.c(this.f83755b, null, null, new h(this, null), 3);
            }
        }
        p458wc.a[] aVarArr2 = this.f83763j;
        int length = aVarArr2.length;
        while (true) {
            if (i10 >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArr2[i10];
            String str2 = aVar.f82298a;
            MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf9 = this.f83762i;
            if (l.c(str2, (groupSessionParticipantProtobuf9 == null || (identity = groupSessionParticipantProtobuf9.getIdentity()) == null) ? null : identity.getIdentifier())) {
                break;
            } else {
                i10++;
            }
        }
        if (aVar == null) {
            h();
            return;
        }
        J0 j12 = this.f83764k;
        if (j12 != null) {
            j12.a(null);
        }
        this.f83764k = null;
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsAdded(List<String> participants) {
        l.g(participants, "participants");
        participants.size();
        Iterator<String> it = participants.iterator();
        while (it.hasNext()) {
            this.l.add(it.next());
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onHandleParticipantsRemoved(List<String> participants) {
        l.g(participants, "participants");
        participants.size();
        for (String str : participants) {
            this.l.remove(str);
            if (w.y(this.f83765m, str, false)) {
                this.f83765m = null;
                h();
            }
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadComplete() {
        Objects.toString(this.f83756c);
        if (this.f83756c == p458wc.b.EnumC0873b.IDLE) {
            g(p458wc.b.EnumC0873b.INITIALIZED);
        }
    }

    @Override // com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener
    public final void onPageLoadError() {
        Objects.toString(this.f83756c);
    }

    @Override // p458wc.b
    public final p458wc.b.EnumC0873b state() {
        return this.f83756c;
    }
}
