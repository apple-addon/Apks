package p195J3;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.drm.C9203b;
import androidx.media3.exoplayer.drm.C9227z;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import com.google.android.exoplayer2.C16311C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p047C3.C0492F;
import p047C3.C0514b;
import p047C3.C0519d0;
import p060Cg.RunnableC0641d;
import p112F3.C1242D;
import p112F3.C1261s;
import p112F3.C1263u;
import p112F3.C1264v;
import p112F3.C1265w;
import p174I3.C2214e;
import p174I3.C2226k;
import p216K3.C3194s;
import p216K3.C3196u;
import p297O3.AbstractC4338u;
import p297O3.C4334q;
import p360R3.C4997t;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6765E;
import p987z3.AbstractC25712M;
import p987z3.C25701B;
import p987z3.C25703D;
import p987z3.C25716Q;
import p987z3.C25721W;
import p987z3.C25732k;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25744w;

/* JADX INFO: renamed from: J3.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2473O0 implements InterfaceC2489b {

    /* JADX INFO: renamed from: A */
    public int f8002A;

    /* JADX INFO: renamed from: B */
    public boolean f8003B;

    /* JADX INFO: renamed from: a */
    public final Context f8004a;

    /* JADX INFO: renamed from: c */
    public final C2468M f8006c;

    /* JADX INFO: renamed from: d */
    public final PlaybackSession f8007d;

    /* JADX INFO: renamed from: j */
    public String f8013j;

    /* JADX INFO: renamed from: k */
    public PlaybackMetrics.Builder f8014k;

    /* JADX INFO: renamed from: l */
    public int f8015l;

    /* JADX INFO: renamed from: o */
    public C25703D f8018o;

    /* JADX INFO: renamed from: p */
    public b f8019p;

    /* JADX INFO: renamed from: q */
    public b f8020q;

    /* JADX INFO: renamed from: r */
    public b f8021r;

    /* JADX INFO: renamed from: s */
    public C25739r f8022s;

    /* JADX INFO: renamed from: t */
    public C25739r f8023t;

    /* JADX INFO: renamed from: u */
    public C25739r f8024u;

    /* JADX INFO: renamed from: v */
    public boolean f8025v;

    /* JADX INFO: renamed from: w */
    public int f8026w;

    /* JADX INFO: renamed from: x */
    public boolean f8027x;

    /* JADX INFO: renamed from: y */
    public int f8028y;

    /* JADX INFO: renamed from: z */
    public int f8029z;

    /* JADX INFO: renamed from: b */
    public final Executor f8005b = C0514b.m947e();

    /* JADX INFO: renamed from: f */
    public final AbstractC25712M.d f8009f = new AbstractC25712M.d();

    /* JADX INFO: renamed from: g */
    public final AbstractC25712M.b f8010g = new AbstractC25712M.b();

    /* JADX INFO: renamed from: i */
    public final HashMap<String, Long> f8012i = new HashMap<>();

    /* JADX INFO: renamed from: h */
    public final HashMap<String, Long> f8011h = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public final long f8008e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m */
    public int f8016m = 0;

    /* JADX INFO: renamed from: n */
    public int f8017n = 0;

    /* JADX INFO: renamed from: J3.O0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f8030a;

        /* JADX INFO: renamed from: b */
        public final int f8031b;

        public a(int i10, int i11) {
            this.f8030a = i10;
            this.f8031b = i11;
        }
    }

    /* JADX INFO: renamed from: J3.O0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C25739r f8032a;

        /* JADX INFO: renamed from: b */
        public final int f8033b;

        /* JADX INFO: renamed from: c */
        public final String f8034c;

        public b(C25739r c25739r, int i10, String str) {
            this.f8032a = c25739r;
            this.f8033b = i10;
            this.f8034c = str;
        }
    }

    public C2473O0(Context context, PlaybackSession playbackSession) {
        this.f8004a = context.getApplicationContext();
        this.f8007d = playbackSession;
        C2468M c2468m = new C2468M();
        this.f8006c = c2468m;
        c2468m.f7986d = this;
    }

    @Override // p195J3.InterfaceC2489b
    /* JADX INFO: renamed from: a */
    public final void mo3935a(C2214e c2214e) {
        this.f8028y += c2214e.f7109g;
        this.f8029z += c2214e.f7107e;
    }

    @Override // p195J3.InterfaceC2489b
    /* JADX INFO: renamed from: b */
    public final void mo3936b(InterfaceC2489b.a aVar, C4997t c4997t) {
        InterfaceC4999v.b bVar = aVar.f8043d;
        if (bVar == null) {
            return;
        }
        C25739r c25739r = c4997t.f17033c;
        c25739r.getClass();
        bVar.getClass();
        b bVar2 = new b(c25739r, c4997t.f17034d, this.f8006c.m3923c(aVar.f8041b, bVar));
        int i10 = c4997t.f17032b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f8020q = bVar2;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f8021r = bVar2;
                return;
            }
        }
        this.f8019p = bVar2;
    }

    @Override // p195J3.InterfaceC2489b
    /* JADX INFO: renamed from: c */
    public final void mo3937c(InterfaceC2489b.a aVar, int i10, long j10) {
        InterfaceC4999v.b bVar = aVar.f8043d;
        if (bVar != null) {
            String strM3923c = this.f8006c.m3923c(aVar.f8041b, bVar);
            HashMap<String, Long> map = this.f8012i;
            Long l = map.get(strM3923c);
            HashMap<String, Long> map2 = this.f8011h;
            Long l10 = map2.get(strM3923c);
            map.put(strM3923c, Long.valueOf((l == null ? 0L : l.longValue()) + j10));
            map2.put(strM3923c, Long.valueOf((l10 != null ? l10.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // p195J3.InterfaceC2489b
    /* JADX INFO: renamed from: d */
    public final void mo3938d(C4997t c4997t) {
        this.f8026w = c4997t.f17031a;
    }

    /* JADX WARN: Code duplicated, block: B:253:0x0469  */
    /* JADX WARN: Code duplicated, block: B:386:0x0602  */
    /* JADX WARN: Code duplicated, block: B:389:0x062d  */
    /* JADX WARN: Code duplicated, block: B:393:0x063f A[Catch: all -> 0x064e, TryCatch #2 {all -> 0x064e, blocks: (B:391:0x063b, B:393:0x063f, B:396:0x0650, B:397:0x065a, B:399:0x0660, B:401:0x066d, B:403:0x0671), top: B:414:0x063b }] */
    /* JADX WARN: Code duplicated, block: B:399:0x0660 A[Catch: all -> 0x064e, TryCatch #2 {all -> 0x064e, blocks: (B:391:0x063b, B:393:0x063f, B:396:0x0650, B:397:0x065a, B:399:0x0660, B:401:0x066d, B:403:0x0671), top: B:414:0x063b }] */
    /* JADX WARN: Code duplicated, block: B:409:0x067b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:414:0x063b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v64 */
    @Override // p195J3.InterfaceC2489b
    /* JADX INFO: renamed from: e */
    public final void mo3939e(C9200c c9200c, InterfaceC2489b.b bVar) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        a aVar;
        a aVar2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        b bVar2;
        int i24;
        int i25;
        int i26;
        ?? r10;
        C2468M c2468m;
        String str;
        Iterator<C2468M.a> it;
        C2468M.a next;
        C2473O0 c2473o0;
        C25739r c25739r;
        C25737p c25737p;
        int i27;
        if (bVar.f8050a.f88763a.size() == 0) {
            return;
        }
        for (int i28 = 0; i28 < bVar.f8050a.f88763a.size(); i28++) {
            int iM32149b = bVar.f8050a.m32149b(i28);
            InterfaceC2489b.a aVar3 = bVar.f8051b.get(iM32149b);
            aVar3.getClass();
            if (iM32149b == 0) {
                C2468M c2468m2 = this.f8006c;
                synchronized (c2468m2) {
                    try {
                        c2468m2.f7986d.getClass();
                        AbstractC25712M abstractC25712M = c2468m2.f7987e;
                        c2468m2.f7987e = aVar3.f8041b;
                        Iterator<C2468M.a> it2 = c2468m2.f7985c.values().iterator();
                        while (it2.hasNext()) {
                            C2468M.a next2 = it2.next();
                            if (!next2.m3927b(abstractC25712M, c2468m2.f7987e) || next2.m3926a(aVar3)) {
                                it2.remove();
                                if (next2.f7990a.equals(c2468m2.f7988f)) {
                                    c2468m2.m3921a(next2);
                                }
                                if (next2.f7994e) {
                                    c2468m2.f7986d.m3943i(aVar3, next2.f7990a);
                                }
                            }
                        }
                        c2468m2.m3924d(aVar3);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else if (iM32149b == 11) {
                C2468M c2468m3 = this.f8006c;
                int i29 = this.f8015l;
                synchronized (c2468m3) {
                    try {
                        c2468m3.f7986d.getClass();
                        boolean z11 = i29 == 0;
                        Iterator<C2468M.a> it3 = c2468m3.f7985c.values().iterator();
                        while (it3.hasNext()) {
                            C2468M.a next3 = it3.next();
                            if (next3.m3926a(aVar3)) {
                                it3.remove();
                                boolean zEquals = next3.f7990a.equals(c2468m3.f7988f);
                                if (zEquals) {
                                    c2468m3.m3921a(next3);
                                }
                                if (next3.f7994e) {
                                    if (z11 && zEquals) {
                                        boolean z12 = next3.f7995f;
                                    }
                                    c2468m3.f7986d.m3943i(aVar3, next3.f7990a);
                                }
                            }
                        }
                        c2468m3.m3924d(aVar3);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } else {
                this.f8006c.m3925e(aVar3);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bVar.m3970a(0)) {
            InterfaceC2489b.a aVar4 = bVar.f8051b.get(0);
            aVar4.getClass();
            if (this.f8014k != null) {
                m3942h(aVar4.f8041b, aVar4.f8043d);
            }
        }
        if (bVar.m3970a(2) && this.f8014k != null) {
            AbstractC6765E.b bVarListIterator = c9200c.mo4070A().f88602a.listIterator(0);
            loop3: while (true) {
                if (!bVarListIterator.hasNext()) {
                    c25737p = null;
                    break;
                }
                C25716Q.a aVar5 = (C25716Q.a) bVarListIterator.next();
                for (int i30 = 0; i30 < aVar5.f88607a; i30++) {
                    if (aVar5.f88611e[i30] && (c25737p = aVar5.f88608b.f88475d[i30].f88851s) != null) {
                        break loop3;
                    }
                }
            }
            if (c25737p != null) {
                PlaybackMetrics.Builder builder = this.f8014k;
                int i31 = C0519d0.f1713a;
                PlaybackMetrics.Builder builderM3976a = C2492c0.m3976a(builder);
                int i32 = 0;
                while (true) {
                    if (i32 >= c25737p.f88754d) {
                        i27 = 1;
                        break;
                    }
                    UUID uuid = c25737p.f88751a[i32].f88756b;
                    if (uuid.equals(C25732k.f88697e)) {
                        i27 = 3;
                        break;
                    } else if (uuid.equals(C25732k.f88698f)) {
                        i27 = 2;
                        break;
                    } else {
                        if (uuid.equals(C25732k.f88696d)) {
                            i27 = 6;
                            break;
                        }
                        i32++;
                    }
                }
                builderM3976a.setDrmType(i27);
            }
        }
        if (bVar.m3970a(1011)) {
            this.f8002A++;
        }
        C25703D c25703d = this.f8018o;
        if (c25703d == null) {
            i12 = 4;
            i23 = 2;
            i11 = 8;
            i13 = 7;
            i14 = 6;
            i15 = 9;
            i22 = 1;
            i16 = 13;
        } else {
            boolean z13 = this.f8026w == 4;
            int i33 = c25703d.f88366a;
            if (i33 == 1001) {
                aVar = new a(20, 0);
                i12 = 4;
                i16 = 13;
                i11 = 8;
            } else {
                if (c25703d instanceof C2226k) {
                    C2226k c2226k = (C2226k) c25703d;
                    boolean z14 = c2226k.f7166k == 1;
                    i10 = c2226k.f7163H;
                    z10 = z14;
                } else {
                    z10 = false;
                    i10 = 0;
                }
                Throwable cause = c25703d.getCause();
                cause.getClass();
                int i34 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof C1265w) {
                        aVar = new a(5, ((C1265w) cause).f3823c);
                    } else {
                        if ((cause instanceof C1264v) || (cause instanceof C25701B)) {
                            i17 = 4;
                            i18 = 8;
                            i19 = 9;
                            i20 = 7;
                            i21 = 6;
                            aVar = new a(z13 ? 10 : 11, 0);
                        } else {
                            boolean z15 = cause instanceof C1263u;
                            if (z15 || (cause instanceof C1242D.a)) {
                                i19 = 9;
                                if (C0492F.m845a(this.f8004a).m846b() == 1) {
                                    aVar = new a(3, 0);
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        aVar = new a(6, 0);
                                        i15 = 9;
                                        i14 = 6;
                                        i16 = 13;
                                        i11 = 8;
                                        i12 = 4;
                                        i13 = 7;
                                    } else {
                                        i21 = 6;
                                        if (cause2 instanceof SocketTimeoutException) {
                                            aVar = new a(7, 0);
                                            i15 = 9;
                                            i13 = 7;
                                            i14 = 6;
                                            i16 = 13;
                                            i11 = 8;
                                            i12 = 4;
                                        } else {
                                            i20 = 7;
                                            if (z15 && ((C1263u) cause).f3822b == 1) {
                                                aVar = new a(4, 0);
                                                i12 = 4;
                                                i15 = 9;
                                                i13 = 7;
                                                i14 = 6;
                                                i16 = 13;
                                                i11 = 8;
                                            } else {
                                                i17 = 4;
                                                i18 = 8;
                                                aVar = new a(8, 0);
                                            }
                                        }
                                    }
                                }
                            } else if (i33 == 1002) {
                                aVar = new a(21, 0);
                            } else if (cause instanceof InterfaceC9207f.a) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                    int iM1010x = C0519d0.m1010x(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (C0519d0.m1009w(iM1010x)) {
                                        case 6002:
                                            i34 = 24;
                                            break;
                                        case 6003:
                                            i34 = 28;
                                            break;
                                        case 6004:
                                            i34 = 25;
                                            break;
                                        case 6005:
                                            i34 = 26;
                                            break;
                                    }
                                    aVar = new a(i34, iM1010x);
                                } else if (cause3 instanceof MediaDrmResetException) {
                                    aVar = new a(27, 0);
                                } else if (cause3 instanceof NotProvisionedException) {
                                    aVar = new a(24, 0);
                                } else if (cause3 instanceof DeniedByServerException) {
                                    aVar = new a(29, 0);
                                } else if (cause3 instanceof C9227z) {
                                    aVar = new a(23, 0);
                                } else {
                                    aVar = cause3 instanceof C9203b.c ? new a(28, 0) : new a(30, 0);
                                }
                            } else if ((cause instanceof C1261s.b) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                aVar = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
                            } else {
                                i19 = 9;
                                aVar = new a(9, 0);
                            }
                            i15 = i19;
                            i16 = 13;
                            i11 = 8;
                            i12 = 4;
                            i13 = 7;
                            i14 = 6;
                        }
                        i12 = i17;
                        i11 = i18;
                        i15 = i19;
                        i13 = i20;
                        i14 = i21;
                        i16 = 13;
                    }
                    i16 = 13;
                    i11 = 8;
                    i12 = 4;
                } else {
                    i11 = 8;
                    i12 = 4;
                    i13 = 7;
                    i14 = 6;
                    i15 = 9;
                    if (z10 && (i10 == 0 || i10 == 1)) {
                        aVar = new a(35, 0);
                    } else if (z10 && i10 == 3) {
                        aVar = new a(15, 0);
                    } else if (z10 && i10 == 2) {
                        aVar = new a(23, 0);
                    } else if (cause instanceof AbstractC4338u.a) {
                        i16 = 13;
                        aVar = new a(13, C0519d0.m1010x(((AbstractC4338u.a) cause).f14758d));
                    } else {
                        i16 = 13;
                        if (cause instanceof C4334q) {
                            aVar2 = new a(14, ((C4334q) cause).f14671a);
                        } else if (cause instanceof OutOfMemoryError) {
                            aVar2 = new a(14, 0);
                        } else if (cause instanceof C3194s) {
                            aVar = new a(17, 0);
                        } else if (cause instanceof C3196u) {
                            aVar = new a(18, ((C3196u) cause).f10541a);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (C0519d0.m1009w(errorCode)) {
                                case 6002:
                                    i34 = 24;
                                    break;
                                case 6003:
                                    i34 = 28;
                                    break;
                                case 6004:
                                    i34 = 25;
                                    break;
                                case 6005:
                                    i34 = 26;
                                    break;
                            }
                            aVar = new a(i34, errorCode);
                        } else {
                            aVar = new a(22, 0);
                        }
                        aVar = aVar2;
                    }
                    i16 = 13;
                }
                final PlaybackErrorEvent playbackErrorEventBuild = C2528u0.m4037b().setTimeSinceCreatedMillis(jElapsedRealtime - this.f8008e).setErrorCode(aVar.f8030a).setSubErrorCode(aVar.f8031b).setException(c25703d).build();
                this.f8005b.execute(new Runnable() { // from class: J3.M0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7997a.f8007d.reportPlaybackErrorEvent(playbackErrorEventBuild);
                    }
                });
                i22 = 1;
                this.f8003B = true;
                this.f8018o = null;
                i23 = 2;
            }
            i13 = 7;
            i14 = 6;
            i15 = 9;
            final PlaybackErrorEvent playbackErrorEventBuild2 = C2528u0.m4037b().setTimeSinceCreatedMillis(jElapsedRealtime - this.f8008e).setErrorCode(aVar.f8030a).setSubErrorCode(aVar.f8031b).setException(c25703d).build();
            this.f8005b.execute(new Runnable() { // from class: J3.M0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7997a.f8007d.reportPlaybackErrorEvent(playbackErrorEventBuild2);
                }
            });
            i22 = 1;
            this.f8003B = true;
            this.f8018o = null;
            i23 = 2;
        }
        if (bVar.m3970a(i23)) {
            C25716Q c25716qMo4070A = c9200c.mo4070A();
            boolean zM32111a = c25716qMo4070A.m32111a(i23);
            boolean zM32111a2 = c25716qMo4070A.m32111a(i22);
            boolean zM32111a3 = c25716qMo4070A.m32111a(3);
            if (zM32111a || zM32111a2 || zM32111a3) {
                if (zM32111a) {
                    c25739r = null;
                } else {
                    c25739r = null;
                    if (!Objects.equals(this.f8022s, null)) {
                        int i35 = this.f8022s == null ? 1 : 0;
                        this.f8022s = null;
                        m3944j(1, jElapsedRealtime, null, i35);
                    }
                }
                if (!zM32111a2 && !Objects.equals(this.f8023t, c25739r)) {
                    int i36 = this.f8023t == null ? 1 : 0;
                    this.f8023t = c25739r;
                    m3944j(0, jElapsedRealtime, c25739r, i36);
                }
                if (!zM32111a3 && !Objects.equals(this.f8024u, c25739r)) {
                    int i37 = this.f8024u == null ? 1 : 0;
                    this.f8024u = c25739r;
                    m3944j(2, jElapsedRealtime, c25739r, i37);
                }
                bVar2 = c25739r;
            } else {
                i12 = i12;
                bVar2 = 0;
            }
        } else {
            i12 = i12;
            bVar2 = 0;
        }
        if (m3940f(this.f8019p)) {
            b bVar3 = this.f8019p;
            C25739r c25739r2 = bVar3.f8032a;
            if (c25739r2.f88855w != -1) {
                int i38 = bVar3.f8033b;
                if (!Objects.equals(this.f8022s, c25739r2)) {
                    int i39 = (this.f8022s == null && i38 == 0) ? 1 : i38;
                    this.f8022s = c25739r2;
                    m3944j(1, jElapsedRealtime, c25739r2, i39);
                }
                this.f8019p = bVar2;
            }
        }
        if (m3940f(this.f8020q)) {
            b bVar4 = this.f8020q;
            C25739r c25739r3 = bVar4.f8032a;
            int i40 = bVar4.f8033b;
            if (!Objects.equals(this.f8023t, c25739r3)) {
                int i41 = (this.f8023t == null && i40 == 0) ? 1 : i40;
                this.f8023t = c25739r3;
                m3944j(0, jElapsedRealtime, c25739r3, i41);
            }
            this.f8020q = bVar2;
        }
        if (m3940f(this.f8021r)) {
            b bVar5 = this.f8021r;
            C25739r c25739r4 = bVar5.f8032a;
            int i42 = bVar5.f8033b;
            if (!Objects.equals(this.f8024u, c25739r4)) {
                int i43 = (this.f8024u == null && i42 == 0) ? 1 : i42;
                this.f8024u = c25739r4;
                m3944j(2, jElapsedRealtime, c25739r4, i43);
            }
            this.f8021r = bVar2;
        }
        switch (C0492F.m845a(this.f8004a).m846b()) {
            case 0:
                i24 = 0;
                break;
            case 1:
                i24 = i15;
                break;
            case 2:
                i24 = 2;
                break;
            case 3:
                i24 = i12;
                break;
            case 4:
                i24 = 5;
                break;
            case 5:
                i24 = i14;
                break;
            case 6:
            case 8:
            default:
                i24 = 1;
                break;
            case 7:
                i24 = 3;
                break;
            case 9:
                i24 = i11;
                break;
            case 10:
                i24 = i13;
                break;
        }
        if (i24 != this.f8017n) {
            this.f8017n = i24;
            this.f8005b.execute(new RunnableC2467L0(this, 0, C2526t0.m4035a().setNetworkType(i24).setTimeSinceCreatedMillis(jElapsedRealtime - this.f8008e).build()));
        }
        if (c9200c.getPlaybackState() != 2) {
            this.f8025v = false;
        }
        if (c9200c.mo4096a() == null) {
            this.f8027x = false;
            i25 = 10;
        } else {
            i25 = 10;
            if (bVar.m3970a(10)) {
                this.f8027x = true;
            }
        }
        int playbackState = c9200c.getPlaybackState();
        if (this.f8025v) {
            i26 = 5;
        } else if (this.f8027x) {
            i26 = i16;
        } else if (playbackState == i12) {
            i26 = 11;
        } else {
            i26 = 12;
            if (playbackState != 2) {
                if (playbackState != 3) {
                    r10 = 1;
                    r10 = 1;
                    if (playbackState != 1 || this.f8016m == 0) {
                        i26 = this.f8016m;
                    }
                } else if (c9200c.getPlayWhenReady()) {
                    i26 = c9200c.getPlaybackSuppressionReason() != 0 ? i15 : 3;
                } else {
                    i26 = i12;
                }
                if (this.f8016m != i26) {
                    this.f8016m = i26;
                    this.f8003B = r10;
                    this.f8005b.execute(new RunnableC0641d(this, r10, C2470N.m3929b().setState(this.f8016m).setTimeSinceCreatedMillis(jElapsedRealtime - this.f8008e).build()));
                }
                if (bVar.m3970a(1028)) {
                    c2468m = this.f8006c;
                    InterfaceC2489b.a aVar6 = bVar.f8051b.get(1028);
                    aVar6.getClass();
                    synchronized (c2468m) {
                        try {
                            str = c2468m.f7988f;
                            if (str != null) {
                                C2468M.a aVar7 = c2468m.f7985c.get(str);
                                aVar7.getClass();
                                c2468m.m3921a(aVar7);
                            }
                            it = c2468m.f7985c.values().iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                it.remove();
                                if (!next.f7994e && (c2473o0 = c2468m.f7986d) != null) {
                                    c2473o0.m3943i(aVar6, next.f7990a);
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            int i44 = this.f8016m;
            if (i44 == 0 || i44 == 2 || i44 == 12) {
                i26 = 2;
            } else if (c9200c.getPlayWhenReady()) {
                i26 = c9200c.getPlaybackSuppressionReason() != 0 ? i25 : i14;
            } else {
                i26 = i13;
            }
        }
        r10 = 1;
        if (this.f8016m != i26) {
            this.f8016m = i26;
            this.f8003B = r10;
            this.f8005b.execute(new RunnableC0641d(this, r10, C2470N.m3929b().setState(this.f8016m).setTimeSinceCreatedMillis(jElapsedRealtime - this.f8008e).build()));
        }
        if (bVar.m3970a(1028)) {
            c2468m = this.f8006c;
            InterfaceC2489b.a aVar8 = bVar.f8051b.get(1028);
            aVar8.getClass();
            synchronized (c2468m) {
                str = c2468m.f7988f;
                if (str != null) {
                    C2468M.a aVar9 = c2468m.f7985c.get(str);
                    aVar9.getClass();
                    c2468m.m3921a(aVar9);
                }
                it = c2468m.f7985c.values().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    it.remove();
                    if (!next.f7994e) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3940f(b bVar) {
        String str;
        if (bVar == null) {
            return false;
        }
        String str2 = bVar.f8034c;
        C2468M c2468m = this.f8006c;
        synchronized (c2468m) {
            str = c2468m.f7988f;
        }
        return str2.equals(str);
    }

    /* JADX INFO: renamed from: g */
    public final void m3941g() {
        PlaybackMetrics.Builder builder = this.f8014k;
        if (builder != null && this.f8003B) {
            builder.setAudioUnderrunCount(this.f8002A);
            this.f8014k.setVideoFramesDropped(this.f8028y);
            this.f8014k.setVideoFramesPlayed(this.f8029z);
            Long l = this.f8011h.get(this.f8013j);
            this.f8014k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l10 = this.f8012i.get(this.f8013j);
            this.f8014k.setNetworkBytesRead(l10 == null ? 0L : l10.longValue());
            this.f8014k.setStreamSource((l10 == null || l10.longValue() <= 0) ? 0 : 1);
            this.f8005b.execute(new RunnableC2471N0(this, 0, this.f8014k.build()));
        }
        this.f8014k = null;
        this.f8013j = null;
        this.f8002A = 0;
        this.f8028y = 0;
        this.f8029z = 0;
        this.f8022s = null;
        this.f8023t = null;
        this.f8024u = null;
        this.f8003B = false;
    }

    /* JADX INFO: renamed from: h */
    public final void m3942h(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar) {
        int iMo3564b;
        PlaybackMetrics.Builder builder = this.f8014k;
        if (bVar == null || (iMo3564b = abstractC25712M.mo3564b(bVar.f17038a)) == -1) {
            return;
        }
        AbstractC25712M.b bVar2 = this.f8010g;
        int i10 = 0;
        abstractC25712M.mo3567f(iMo3564b, bVar2, false);
        int i11 = bVar2.f88426c;
        AbstractC25712M.d dVar = this.f8009f;
        abstractC25712M.m32090n(i11, dVar);
        C25744w.g gVar = dVar.f88455c.f88926b;
        if (gVar != null) {
            int iM961F = C0519d0.m961F(gVar.f89022a, gVar.f89023b);
            if (iM961F == 0) {
                i10 = 3;
            } else if (iM961F != 1) {
                i10 = iM961F != 2 ? 1 : 4;
            } else {
                i10 = 5;
            }
        }
        builder.setStreamType(i10);
        if (dVar.f88466n != C16311C.TIME_UNSET && !dVar.f88464l && !dVar.f88462j && !dVar.m32101a()) {
            builder.setMediaDurationMillis(C0519d0.m991e0(dVar.f88466n));
        }
        builder.setPlaybackType(dVar.m32101a() ? 2 : 1);
        this.f8003B = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m3943i(InterfaceC2489b.a aVar, String str) {
        InterfaceC4999v.b bVar = aVar.f8043d;
        if ((bVar == null || !bVar.m7293b()) && str.equals(this.f8013j)) {
            m3941g();
        }
        this.f8011h.remove(str);
        this.f8012i.remove(str);
    }

    /* JADX INFO: renamed from: j */
    public final void m3944j(int i10, long j10, C25739r c25739r, int i11) {
        int i12;
        int i13 = 0;
        TrackChangeEvent.Builder timeSinceCreatedMillis = C2524s0.m4031a(i10).setTimeSinceCreatedMillis(j10 - this.f8008e);
        if (c25739r != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i11 != 1) {
                i12 = 3;
                if (i11 != 2) {
                    i12 = i11 != 3 ? 1 : 4;
                }
            } else {
                i12 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i12);
            String str = c25739r.f88846n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c25739r.f88847o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c25739r.f88843k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i14 = c25739r.f88842j;
            if (i14 != -1) {
                timeSinceCreatedMillis.setBitrate(i14);
            }
            int i15 = c25739r.f88854v;
            if (i15 != -1) {
                timeSinceCreatedMillis.setWidth(i15);
            }
            int i16 = c25739r.f88855w;
            if (i16 != -1) {
                timeSinceCreatedMillis.setHeight(i16);
            }
            int i17 = c25739r.f88816G;
            if (i17 != -1) {
                timeSinceCreatedMillis.setChannelCount(i17);
            }
            int i18 = c25739r.f88817H;
            if (i18 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i18);
            }
            String str4 = c25739r.f88836d;
            if (str4 != null) {
                int i19 = C0519d0.f1713a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = c25739r.f88858z;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f8003B = true;
        this.f8005b.execute(new RunnableC2465K0(this, i13, timeSinceCreatedMillis.build()));
    }

    @Override // p195J3.InterfaceC2489b
    public final void onPlayerError(C25703D c25703d) {
        this.f8018o = c25703d;
    }

    @Override // p195J3.InterfaceC2489b
    public final void onPositionDiscontinuity(int i10) {
        if (i10 == 1) {
            this.f8025v = true;
        }
        this.f8015l = i10;
    }

    @Override // p195J3.InterfaceC2489b
    public final void onVideoSizeChanged(C25721W c25721w) {
        b bVar = this.f8019p;
        if (bVar != null) {
            C25739r c25739r = bVar.f8032a;
            if (c25739r.f88855w == -1) {
                C25739r.a aVarM32155a = c25739r.m32155a();
                aVarM32155a.f88900u = c25721w.f88618a;
                aVarM32155a.f88901v = c25721w.f88619b;
                this.f8019p = new b(new C25739r(aVarM32155a), bVar.f8033b, bVar.f8034c);
            }
        }
    }
}
