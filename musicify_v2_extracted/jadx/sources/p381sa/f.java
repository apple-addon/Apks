package p381sa;

import Ba.C0974q;
import Nj.C1727u0;
import Nj.J0;
import V.C2528t;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p320pa.e;
import p458wc.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f75505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e.a f75506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75507c = f.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f75508d = a.Disconnected;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p360ra.a f75509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SupportedCommandsProtobuf f75510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p458wc.a[] f75511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f75512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f75513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p320pa.a f75514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J0 f75515k;
    public PlayerClientParticipantsUpdateMessageProtobuf l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

    public f(l lVar, e.a aVar) {
        this.f75505a = lVar;
        this.f75506b = aVar;
        p360ra.a aVar2 = new p360ra.a(0);
        this.f75509e = aVar2;
        this.f75510f = SupportedCommandsProtobuf.newBuilder().build();
        this.f75511g = new p458wc.a[0];
        this.f75512h = 3;
        this.f75513i = new ArrayList();
        this.l = PlayerClientParticipantsUpdateMessageProtobuf.newBuilder().build();
        lVar.f75541g = this;
        PlaybackStateProtobuf playbackStateProtobuf = PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown;
        l.g(playbackStateProtobuf, "<set-?>");
        aVar2.f74894a = playbackStateProtobuf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r11 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(p381sa.f r7, java.util.UUID r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p381sa.f.a(sa.f, java.util.UUID, java.lang.String, java.lang.String, gi.c):java.lang.Object");
    }

    public final void b(p320pa.a withJoinParams) {
        l.g(withJoinParams, "withJoinParams");
        withJoinParams.toString();
        J0 j10 = this.f75515k;
        if (j10 != null) {
            C1727u0.f(j10, "Cancel old join process because a new join arrived.");
        }
        this.f75514j = withJoinParams;
        l lVar = this.f75505a;
        withJoinParams.toString();
        C0974q c0974q = new C0974q(9);
        C2528t c2528t = new C2528t(lVar, 4, withJoinParams);
        ArrayList arrayList = lVar.f75543i;
        arrayList.size();
        if (lVar.f75542h.z()) {
            b bVar = lVar.f75538d;
            if (bVar == null) {
                l.m("groupActivities");
                throw null;
            }
            if (((Boolean) c0974q.invoke(bVar.state())).booleanValue()) {
                c2528t.invoke();
                return;
            }
        }
        arrayList.add(new l.b(c0974q, c2528t));
    }

    public final void c() {
        a aVar = a.Disconnected;
        a aVar2 = this.f75508d;
        this.f75508d = aVar;
        this.f75506b.a(aVar2, aVar);
        l lVar = this.f75505a;
        b bVar = lVar.f75538d;
        if (bVar == null) {
            l.m("groupActivities");
            throw null;
        }
        bVar.c();
        ((ArrayList) lVar.f75539e.f75504b).clear();
        ArrayList arrayList = lVar.f75543i;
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
    public final java.lang.Object d(p150gi.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p381sa.j
            if (r0 == 0) goto L13
            r0 = r8
            sa.j r0 = (p381sa.j) r0
            int r1 = r0.f75529f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75529f = r1
            goto L18
        L13:
            sa.j r0 = new sa.j
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f75527d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75529f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.Pair r7 = r0.f75526c
            java.util.Iterator r2 = r0.f75525b
            sa.f r4 = r0.f75524a
            p020ai.r.b(r8)
            goto L85
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            p020ai.r.b(r8)
            java.util.ArrayList r8 = r7.f75513i
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r8, r2)
            monitor-enter(r8)
            java.util.List r2 = p042bi.v.M0(r8)     // Catch: java.lang.Throwable -> L95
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
            java.lang.String r4 = r7.f75507c
            java.lang.Object r4 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r4
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r4 = r4.getType()
            r4.name()
            sa.l r4 = r7.f75505a
            java.lang.Object r5 = r8.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r5
            r0.f75524a = r7
            r0.f75525b = r2
            r0.f75526c = r8
            r0.f75529f = r3
            java.io.Serializable r4 = p381sa.l.c(r4, r5, r0)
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
            Nj.r r7 = (Nj.r) r7
            r7.u(r8)
            r7 = r4
            goto L4f
        L92:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L95:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p381sa.f.d(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7, p150gi.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p381sa.k
            if (r0 == 0) goto L13
            r0 = r8
            sa.k r0 = (p381sa.k) r0
            int r1 = r0.f75534e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75534e = r1
            goto L18
        L13:
            sa.k r0 = new sa.k
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f75532c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f75534e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L84
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = r0.f75531b
            sa.f r6 = r0.f75530a
            p020ai.r.b(r8)
            goto L74
        L3a:
            p020ai.r.b(r8)
            sa.f$a r8 = r6.f75508d
            r8.name()
            java.util.ArrayList r8 = r6.f75513i
            r8.size()
            sa.f$a r2 = r6.f75508d
            sa.f$a r5 = sa.f.a.ReConnecting
            if (r2 != r5) goto L67
            kotlin.Pair r6 = new kotlin.Pair
            Nj.s r0 = new Nj.s
            r0.<init>()
            r6.<init>(r7, r0)
            r8.add(r6)
            java.lang.Object r6 = p042bi.v.l0(r8)
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.getSecond()
            Nj.N r6 = (Nj.N) r6
            return r6
        L67:
            r0.f75530a = r6
            r0.f75531b = r7
            r0.f75534e = r4
            java.lang.Object r8 = r6.d(r0)
            if (r8 != r1) goto L74
            goto L83
        L74:
            sa.l r6 = r6.f75505a
            r8 = 0
            r0.f75530a = r8
            r0.f75531b = r8
            r0.f75534e = r3
            java.io.Serializable r8 = p381sa.l.c(r6, r7, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r8 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r8
            Nj.s r6 = new Nj.s
            r6.<init>()
            r6.m0(r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p381sa.f.e(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf, gi.c):java.lang.Object");
    }
}
