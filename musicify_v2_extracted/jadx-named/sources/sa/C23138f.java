package sa;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0331q;
import p149Gj.C1710a;
import p169Hj.EnumC2037c;
import p292Nj.C4059J0;
import p292Nj.C4125s;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4066N;
import p437V.C6948t;
import p679hi.InterfaceC18961a;
import p851ra.C22941a;
import p932wc.C24676a;
import p932wc.InterfaceC24677b;
import pa.C21546a;
import pa.C21550e;

/* JADX INFO: renamed from: sa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23138f {

    /* JADX INFO: renamed from: a */
    public final C23144l f77237a;

    /* JADX INFO: renamed from: b */
    public final C21550e.a f77238b;

    /* JADX INFO: renamed from: c */
    public final String f77239c = C23138f.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public a f77240d = a.Disconnected;

    /* JADX INFO: renamed from: e */
    public final C22941a f77241e;

    /* JADX INFO: renamed from: f */
    public SupportedCommandsProtobuf f77242f;

    /* JADX INFO: renamed from: g */
    public C24676a[] f77243g;

    /* JADX INFO: renamed from: h */
    public int f77244h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f77245i;

    /* JADX INFO: renamed from: j */
    public C21546a f77246j;

    /* JADX INFO: renamed from: k */
    public C4059J0 f77247k;

    /* JADX INFO: renamed from: l */
    public PlayerClientParticipantsUpdateMessageProtobuf f77248l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: sa.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Connected;
        public static final a Disconnected;
        public static final a Negotiating;
        public static final a ReConnecting;

        static {
            a aVar = new a("Disconnected", 0);
            Disconnected = aVar;
            a aVar2 = new a("Negotiating", 1);
            Negotiating = aVar2;
            a aVar3 = new a("Connected", 2);
            Connected = aVar3;
            a aVar4 = new a("ReConnecting", 3);
            ReConnecting = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C23138f(C23144l c23144l, C21550e.a aVar) {
        this.f77237a = c23144l;
        this.f77238b = aVar;
        C22941a c22941a = new C22941a(0);
        this.f77241e = c22941a;
        this.f77242f = SupportedCommandsProtobuf.newBuilder().build();
        this.f77243g = new C24676a[0];
        this.f77244h = 3;
        this.f77245i = new ArrayList();
        this.f77248l = PlayerClientParticipantsUpdateMessageProtobuf.newBuilder().build();
        c23144l.f77274g = this;
        PlaybackStateProtobuf playbackStateProtobuf = PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown;
        C19981l.m26525g(playbackStateProtobuf, "<set-?>");
        c22941a.f76616a = playbackStateProtobuf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r11 == r1) goto L30;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m29456a(C23138f c23138f, UUID uuid, String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C23139g c23139g;
        c23138f.getClass();
        if (abstractC18775c instanceof C23139g) {
            c23139g = (C23139g) abstractC18775c;
            int i10 = c23139g.f77252d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23139g.f77252d = i10 - Integer.MIN_VALUE;
            } else {
                c23139g = new C23139g(c23138f, abstractC18775c);
            }
        } else {
            c23139g = new C23139g(c23138f, abstractC18775c);
        }
        Object objM29463b = c23139g.f77250b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23139g.f77252d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29463b);
                a aVar = a.Negotiating;
                a aVar2 = c23138f.f77240d;
                c23138f.f77240d = aVar;
                c23138f.f77238b.m28263a(aVar2, aVar);
                String string = uuid.toString();
                C19981l.m26524f(string, "toString(...)");
                MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29445d = C23137e.m29445d(string, str, str2);
                C23144l c23144l = c23138f.f77237a;
                c23139g.f77249a = c23138f;
                c23139g.f77252d = 1;
                objM29463b = c23144l.m29463b(mediaRemoteMessageProtobufM29445d, C1710a.m2907u(7, EnumC2037c.SECONDS), c23139g);
                if (objM29463b == obj) {
                }
                return obj;
            }
            if (i11 == 1) {
                c23138f = c23139g.f77249a;
                C8541r.m11034b(objM29463b);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c23138f = c23139g.f77249a;
                C8541r.m11034b(objM29463b);
            }
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = (MediaRemoteMessageProtobuf) objM29463b;
            if (mediaRemoteMessageProtobuf.hasError()) {
                throw new RuntimeException("Handshake failed " + mediaRemoteMessageProtobuf.getError());
            }
            InterfaceC24677b interfaceC24677b = c23138f.f77237a.f77271d;
            if (interfaceC24677b == null) {
                C19981l.m26531m("groupActivities");
                throw null;
            }
            InterfaceC24677b.b bVarState = interfaceC24677b.state();
            InterfaceC24677b.b bVar = InterfaceC24677b.b.CONNECTED;
            if (!(bVarState == bVar)) {
                throw new RuntimeException("Session ended while establishing the connection");
            }
            a aVar3 = a.Connected;
            a aVar4 = c23138f.f77240d;
            c23138f.f77240d = aVar3;
            c23138f.f77238b.m28263a(aVar4, aVar3);
            InterfaceC24677b interfaceC24677b2 = c23138f.f77237a.f77271d;
            if (interfaceC24677b2 != null) {
                return Boolean.valueOf(interfaceC24677b2.state() == bVar);
            }
            C19981l.m26531m("groupActivities");
            throw null;
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf2 = (MediaRemoteMessageProtobuf) objM29463b;
            if (mediaRemoteMessageProtobuf2.hasError()) {
                throw new RuntimeException("Handshake failed " + mediaRemoteMessageProtobuf2.getError());
            }
            c23138f.f77237a.m29462a(C23137e.m29444c(ConnectionStateProtobuf.ConnectionStateProtobuf_Connected));
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobufM29443b = C23137e.m29443b();
            C23144l c23144l2 = c23138f.f77237a;
            c23139g.f77249a = c23138f;
            c23139g.f77252d = 2;
            objM29463b = c23144l2.m29463b(mediaRemoteMessageProtobufM29443b, C1710a.m2907u(7, EnumC2037c.SECONDS), c23139g);
        } catch (Exception e10) {
            String str3 = c23138f.f77239c;
            a aVar5 = a.Disconnected;
            a aVar6 = c23138f.f77240d;
            c23138f.f77240d = aVar5;
            c23138f.f77238b.m28263a(aVar6, aVar5);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29457b(C21546a withJoinParams) {
        C19981l.m26525g(withJoinParams, "withJoinParams");
        withJoinParams.toString();
        C4059J0 c4059j0 = this.f77247k;
        if (c4059j0 != null) {
            C4130u0.m6262f(c4059j0, "Cancel old join process because a new join arrived.");
        }
        this.f77246j = withJoinParams;
        C23144l c23144l = this.f77237a;
        withJoinParams.toString();
        C0331q c0331q = new C0331q(9);
        C6948t c6948t = new C6948t(c23144l, 4, withJoinParams);
        ArrayList arrayList = c23144l.f77276i;
        arrayList.size();
        if (c23144l.f77275h.mo6136z()) {
            InterfaceC24677b interfaceC24677b = c23144l.f77271d;
            if (interfaceC24677b == null) {
                C19981l.m26531m("groupActivities");
                throw null;
            }
            if (((Boolean) c0331q.invoke(interfaceC24677b.state())).booleanValue()) {
                c6948t.invoke();
                return;
            }
        }
        arrayList.add(new C23144l.b(c0331q, c6948t));
    }

    /* JADX INFO: renamed from: c */
    public final void m29458c() {
        a aVar = a.Disconnected;
        a aVar2 = this.f77240d;
        this.f77240d = aVar;
        this.f77238b.m28263a(aVar2, aVar);
        C23144l c23144l = this.f77237a;
        InterfaceC24677b interfaceC24677b = c23144l.f77271d;
        if (interfaceC24677b == null) {
            C19981l.m26531m("groupActivities");
            throw null;
        }
        interfaceC24677b.mo30687c();
        ((ArrayList) c23144l.f77272e.f77236b).clear();
        ArrayList arrayList = c23144l.f77276i;
        arrayList.size();
        arrayList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0081 -> B:25:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m29459d(gi.AbstractC18775c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof sa.C23142j
            if (r0 == 0) goto L13
            r0 = r8
            sa.j r0 = (sa.C23142j) r0
            int r1 = r0.f77262f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77262f = r1
            goto L18
        L13:
            sa.j r0 = new sa.j
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f77260d
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f77262f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.Pair r7 = r0.f77259c
            java.util.Iterator r2 = r0.f77258b
            sa.f r4 = r0.f77257a
            ai.C8541r.m11034b(r8)
            goto L85
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            ai.C8541r.m11034b(r8)
            java.util.ArrayList r8 = r7.f77245i
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.C19981l.m26525g(r8, r2)
            monitor-enter(r8)
            java.util.List r2 = bi.C10083v.m14426M0(r8)     // Catch: java.lang.Throwable -> L95
            r8.clear()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r8)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
            r2 = r8
        L4f:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L92
            java.lang.Object r8 = r2.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.String r4 = r7.f77239c
            java.lang.Object r4 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r4
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r4 = r4.getType()
            r4.name()
            sa.l r4 = r7.f77237a
            java.lang.Object r5 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r5
            r0.f77257a = r7
            r0.f77258b = r2
            r0.f77259c = r8
            r0.f77262f = r3
            java.io.Serializable r4 = sa.C23144l.m29461c(r4, r5, r0)
            if (r4 != r1) goto L81
            return r1
        L81:
            r6 = r4
            r4 = r7
            r7 = r8
            r8 = r6
        L85:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8
            java.lang.Object r7 = r7.getSecond()
            Nj.r r7 = (p292Nj.InterfaceC4123r) r7
            r7.m6253u(r8)
            r7 = r4
            goto L4f
        L92:
            kotlin.Unit r7 = kotlin.Unit.f64582a
            return r7
        L95:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: sa.C23138f.m29459d(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m29460e(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, AbstractC18775c abstractC18775c) {
        C23143k c23143k;
        if (abstractC18775c instanceof C23143k) {
            c23143k = (C23143k) abstractC18775c;
            int i10 = c23143k.f77267e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23143k.f77267e = i10 - Integer.MIN_VALUE;
            } else {
                c23143k = new C23143k(this, abstractC18775c);
            }
        } else {
            c23143k = new C23143k(this, abstractC18775c);
        }
        Object objM29463b = c23143k.f77265c;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23143k.f77267e;
        if (i11 != 0) {
            if (i11 == 1) {
                mediaRemoteMessageProtobuf = c23143k.f77264b;
                this = c23143k.f77263a;
                C8541r.m11034b(objM29463b);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM29463b);
            }
            C4125s c4125s = new C4125s();
            c4125s.m6292m0((MediaRemoteMessageProtobuf) objM29463b);
            return c4125s;
        }
        C8541r.m11034b(objM29463b);
        this.f77240d.name();
        ArrayList arrayList = this.f77245i;
        arrayList.size();
        if (this.f77240d == a.ReConnecting) {
            arrayList.add(new Pair(mediaRemoteMessageProtobuf, new C4125s()));
            return (InterfaceC4066N) ((Pair) C10083v.m14456l0(arrayList)).getSecond();
        }
        c23143k.f77263a = this;
        c23143k.f77264b = mediaRemoteMessageProtobuf;
        c23143k.f77267e = 1;
        if (m29459d(c23143k) != obj) {
        }
        return obj;
        C23144l c23144l = this.f77237a;
        c23143k.f77263a = null;
        c23143k.f77264b = null;
        c23143k.f77267e = 2;
        objM29463b = c23144l.m29463b(mediaRemoteMessageProtobuf, C1710a.m2907u(7, EnumC2037c.SECONDS), c23143k);
    }
}
