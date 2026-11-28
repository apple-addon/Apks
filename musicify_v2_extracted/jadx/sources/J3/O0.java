package J3;

import C3.C0984b;
import I3.C1284e;
import I3.C1290k;
import K3.C1615s;
import K3.C1617u;
import R3.C1869t;
import R3.InterfaceC1871v;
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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p509z3.C7048k;
import p509z3.C7053p;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements InterfaceC1328b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f7913A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7914B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7915a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f7917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PlaybackSession f7918d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f7924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PlaybackMetrics.Builder f7925k;
    public int l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p509z3.D f7928o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f7929p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f7930q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f7931r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p509z3.r f7932s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p509z3.r f7933t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p509z3.r f7934u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7935v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7936x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7937y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7938z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7916b = C0984b.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z3.M.d f7920f = new z3.M.d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z3.M.b f7921g = new z3.M.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<String, Long> f7923i = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, Long> f7922h = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7919e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7926m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7927n = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7940b;

        public a(int i10, int i11) {
            this.f7939a = i10;
            this.f7940b = i11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f7941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f7943c;

        public b(p509z3.r rVar, int i10, String str) {
            this.f7941a = rVar;
            this.f7942b = i10;
            this.f7943c = str;
        }
    }

    public O0(Context context, PlaybackSession playbackSession) {
        this.f7915a = context.getApplicationContext();
        this.f7918d = playbackSession;
        M m10 = new M();
        this.f7917c = m10;
        m10.f7897d = this;
    }

    @Override // J3.InterfaceC1328b
    public final void a(C1284e c1284e) {
        this.f7937y += c1284e.f7040g;
        this.f7938z += c1284e.f7038e;
    }

    @Override // J3.InterfaceC1328b
    public final void b(InterfaceC1328b.a aVar, C1869t c1869t) {
        InterfaceC1871v.b bVar = aVar.f7952d;
        if (bVar == null) {
            return;
        }
        p509z3.r rVar = c1869t.f16820c;
        rVar.getClass();
        bVar.getClass();
        b bVar2 = new b(rVar, c1869t.f16821d, this.f7917c.c(aVar.f7950b, bVar));
        int i10 = c1869t.f16819b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f7930q = bVar2;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f7931r = bVar2;
                return;
            }
        }
        this.f7929p = bVar2;
    }

    @Override // J3.InterfaceC1328b
    public final void c(InterfaceC1328b.a aVar, int i10, long j10) {
        InterfaceC1871v.b bVar = aVar.f7952d;
        if (bVar != null) {
            String strC = this.f7917c.c(aVar.f7950b, bVar);
            HashMap<String, Long> map = this.f7923i;
            Long l = map.get(strC);
            HashMap<String, Long> map2 = this.f7922h;
            Long l10 = map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j10));
            map2.put(strC, Long.valueOf((l10 != null ? l10.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // J3.InterfaceC1328b
    public final void d(C1869t c1869t) {
        this.w = c1869t.f16818a;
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
    @Override // J3.InterfaceC1328b
    public final void e(androidx.media3.exoplayer.c cVar, InterfaceC1328b.C0071b c0071b) {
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
        b bVar;
        int i24;
        int i25;
        int i26;
        ?? r10;
        M m10;
        String str;
        Iterator<M.a> it;
        M.a next;
        O0 o10;
        p509z3.r rVar;
        C7053p c7053p;
        int i27;
        if (c0071b.f7959a.f86832a.size() == 0) {
            return;
        }
        for (int i28 = 0; i28 < c0071b.f7959a.f86832a.size(); i28++) {
            int iB = c0071b.f7959a.b(i28);
            InterfaceC1328b.a aVar3 = c0071b.f7960b.get(iB);
            aVar3.getClass();
            if (iB == 0) {
                M m11 = this.f7917c;
                synchronized (m11) {
                    try {
                        m11.f7897d.getClass();
                        p509z3.M m12 = m11.f7898e;
                        m11.f7898e = aVar3.f7950b;
                        Iterator<M.a> it2 = m11.f7896c.values().iterator();
                        while (it2.hasNext()) {
                            M.a next2 = it2.next();
                            if (!next2.b(m12, m11.f7898e) || next2.a(aVar3)) {
                                it2.remove();
                                if (next2.f7901a.equals(m11.f7899f)) {
                                    m11.a(next2);
                                }
                                if (next2.f7905e) {
                                    m11.f7897d.i(aVar3, next2.f7901a);
                                }
                            }
                        }
                        m11.d(aVar3);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else if (iB == 11) {
                M m13 = this.f7917c;
                int i29 = this.l;
                synchronized (m13) {
                    try {
                        m13.f7897d.getClass();
                        boolean z11 = i29 == 0;
                        Iterator<M.a> it3 = m13.f7896c.values().iterator();
                        while (it3.hasNext()) {
                            M.a next3 = it3.next();
                            if (next3.a(aVar3)) {
                                it3.remove();
                                boolean zEquals = next3.f7901a.equals(m13.f7899f);
                                if (zEquals) {
                                    m13.a(next3);
                                }
                                if (next3.f7905e) {
                                    if (z11 && zEquals) {
                                        boolean z12 = next3.f7906f;
                                    }
                                    m13.f7897d.i(aVar3, next3.f7901a);
                                }
                            }
                        }
                        m13.d(aVar3);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } else {
                this.f7917c.e(aVar3);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c0071b.a(0)) {
            InterfaceC1328b.a aVar4 = c0071b.f7960b.get(0);
            aVar4.getClass();
            if (this.f7925k != null) {
                h(aVar4.f7950b, aVar4.f7952d);
            }
        }
        if (c0071b.a(2) && this.f7925k != null) {
            Uf.E.b bVarListIterator = cVar.A().f86676a.listIterator(0);
            loop3: while (true) {
                if (!bVarListIterator.hasNext()) {
                    c7053p = null;
                    break;
                }
                z3.Q.a aVar5 = (z3.Q.a) bVarListIterator.next();
                for (int i30 = 0; i30 < aVar5.f86681a; i30++) {
                    if (aVar5.f86685e[i30] && (c7053p = aVar5.f86682b.f86553d[i30].f86919s) != null) {
                        break loop3;
                    }
                }
            }
            if (c7053p != null) {
                PlaybackMetrics.Builder builder = this.f7925k;
                int i31 = C3.d0.f1720a;
                PlaybackMetrics.Builder builderA = C1331c0.a(builder);
                int i32 = 0;
                while (true) {
                    if (i32 >= c7053p.f86823d) {
                        i27 = 1;
                        break;
                    }
                    UUID uuid = c7053p.f86820a[i32].f86825b;
                    if (uuid.equals(C7048k.f86768e)) {
                        i27 = 3;
                        break;
                    } else if (uuid.equals(C7048k.f86769f)) {
                        i27 = 2;
                        break;
                    } else {
                        if (uuid.equals(C7048k.f86767d)) {
                            i27 = 6;
                            break;
                        }
                        i32++;
                    }
                }
                builderA.setDrmType(i27);
            }
        }
        if (c0071b.a(1011)) {
            this.f7913A++;
        }
        p509z3.D d10 = this.f7928o;
        if (d10 == null) {
            i12 = 4;
            i23 = 2;
            i11 = 8;
            i13 = 7;
            i14 = 6;
            i15 = 9;
            i22 = 1;
            i16 = 13;
        } else {
            boolean z13 = this.w == 4;
            int i33 = d10.f86448a;
            if (i33 == 1001) {
                aVar = new a(20, 0);
                i12 = 4;
                i16 = 13;
                i11 = 8;
            } else {
                if (d10 instanceof C1290k) {
                    C1290k c1290k = (C1290k) d10;
                    boolean z14 = c1290k.f7095k == 1;
                    i10 = c1290k.f7092H;
                    z10 = z14;
                } else {
                    z10 = false;
                    i10 = 0;
                }
                Throwable cause = d10.getCause();
                cause.getClass();
                int i34 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof F3.w) {
                        aVar = new a(5, ((F3.w) cause).f3811c);
                    } else {
                        if ((cause instanceof F3.v) || (cause instanceof p509z3.B)) {
                            i17 = 4;
                            i18 = 8;
                            i19 = 9;
                            i20 = 7;
                            i21 = 6;
                            aVar = new a(z13 ? 10 : 11, 0);
                        } else {
                            boolean z15 = cause instanceof F3.u;
                            if (z15 || (cause instanceof F3.D.a)) {
                                i19 = 9;
                                if (C3.F.a(this.f7915a).b() == 1) {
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
                                            if (z15 && ((F3.u) cause).f3810b == 1) {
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
                            } else if (cause instanceof androidx.media3.exoplayer.drm.f.a) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                    int iX = C3.d0.x(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (C3.d0.w(iX)) {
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
                                    aVar = new a(i34, iX);
                                } else if (cause3 instanceof MediaDrmResetException) {
                                    aVar = new a(27, 0);
                                } else if (cause3 instanceof NotProvisionedException) {
                                    aVar = new a(24, 0);
                                } else if (cause3 instanceof DeniedByServerException) {
                                    aVar = new a(29, 0);
                                } else if (cause3 instanceof androidx.media3.exoplayer.drm.z) {
                                    aVar = new a(23, 0);
                                } else {
                                    aVar = cause3 instanceof androidx.media3.exoplayer.drm.b.c ? new a(28, 0) : new a(30, 0);
                                }
                            } else if ((cause instanceof F3.s.b) && (cause.getCause() instanceof FileNotFoundException)) {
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
                    } else if (cause instanceof O3.u.a) {
                        i16 = 13;
                        aVar = new a(13, C3.d0.x(((O3.u.a) cause).f14572d));
                    } else {
                        i16 = 13;
                        if (cause instanceof O3.q) {
                            aVar2 = new a(14, ((O3.q) cause).f14486a);
                        } else if (cause instanceof OutOfMemoryError) {
                            aVar2 = new a(14, 0);
                        } else if (cause instanceof C1615s) {
                            aVar = new a(17, 0);
                        } else if (cause instanceof C1617u) {
                            aVar = new a(18, ((C1617u) cause).f10422a);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (C3.d0.w(errorCode)) {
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
                final PlaybackErrorEvent playbackErrorEventBuild = u0.b().setTimeSinceCreatedMillis(jElapsedRealtime - this.f7919e).setErrorCode(aVar.f7939a).setSubErrorCode(aVar.f7940b).setException(d10).build();
                this.f7916b.execute(new Runnable() { // from class: J3.M0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7908a.f7918d.reportPlaybackErrorEvent(playbackErrorEventBuild);
                    }
                });
                i22 = 1;
                this.f7914B = true;
                this.f7928o = null;
                i23 = 2;
            }
            i13 = 7;
            i14 = 6;
            i15 = 9;
            final PlaybackErrorEvent playbackErrorEventBuild2 = u0.b().setTimeSinceCreatedMillis(jElapsedRealtime - this.f7919e).setErrorCode(aVar.f7939a).setSubErrorCode(aVar.f7940b).setException(d10).build();
            this.f7916b.execute(new Runnable() { // from class: J3.M0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7908a.f7918d.reportPlaybackErrorEvent(playbackErrorEventBuild2);
                }
            });
            i22 = 1;
            this.f7914B = true;
            this.f7928o = null;
            i23 = 2;
        }
        if (c0071b.a(i23)) {
            p509z3.Q qA = cVar.A();
            boolean zA = qA.a(i23);
            boolean zA2 = qA.a(i22);
            boolean zA3 = qA.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    rVar = null;
                } else {
                    rVar = null;
                    if (!Objects.equals(this.f7932s, null)) {
                        int i35 = this.f7932s == null ? 1 : 0;
                        this.f7932s = null;
                        j(1, jElapsedRealtime, null, i35);
                    }
                }
                if (!zA2 && !Objects.equals(this.f7933t, rVar)) {
                    int i36 = this.f7933t == null ? 1 : 0;
                    this.f7933t = rVar;
                    j(0, jElapsedRealtime, rVar, i36);
                }
                if (!zA3 && !Objects.equals(this.f7934u, rVar)) {
                    int i37 = this.f7934u == null ? 1 : 0;
                    this.f7934u = rVar;
                    j(2, jElapsedRealtime, rVar, i37);
                }
                bVar = rVar;
            } else {
                i12 = i12;
                bVar = 0;
            }
        } else {
            i12 = i12;
            bVar = 0;
        }
        if (f(this.f7929p)) {
            b bVar2 = this.f7929p;
            p509z3.r rVar2 = bVar2.f7941a;
            if (rVar2.w != -1) {
                int i38 = bVar2.f7942b;
                if (!Objects.equals(this.f7932s, rVar2)) {
                    int i39 = (this.f7932s == null && i38 == 0) ? 1 : i38;
                    this.f7932s = rVar2;
                    j(1, jElapsedRealtime, rVar2, i39);
                }
                this.f7929p = bVar;
            }
        }
        if (f(this.f7930q)) {
            b bVar3 = this.f7930q;
            p509z3.r rVar3 = bVar3.f7941a;
            int i40 = bVar3.f7942b;
            if (!Objects.equals(this.f7933t, rVar3)) {
                int i41 = (this.f7933t == null && i40 == 0) ? 1 : i40;
                this.f7933t = rVar3;
                j(0, jElapsedRealtime, rVar3, i41);
            }
            this.f7930q = bVar;
        }
        if (f(this.f7931r)) {
            b bVar4 = this.f7931r;
            p509z3.r rVar4 = bVar4.f7941a;
            int i42 = bVar4.f7942b;
            if (!Objects.equals(this.f7934u, rVar4)) {
                int i43 = (this.f7934u == null && i42 == 0) ? 1 : i42;
                this.f7934u = rVar4;
                j(2, jElapsedRealtime, rVar4, i43);
            }
            this.f7931r = bVar;
        }
        switch (C3.F.a(this.f7915a).b()) {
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
        if (i24 != this.f7927n) {
            this.f7927n = i24;
            this.f7916b.execute(new L0(this, 0, t0.a().setNetworkType(i24).setTimeSinceCreatedMillis(jElapsedRealtime - this.f7919e).build()));
        }
        if (cVar.getPlaybackState() != 2) {
            this.f7935v = false;
        }
        if (cVar.a() == null) {
            this.f7936x = false;
            i25 = 10;
        } else {
            i25 = 10;
            if (c0071b.a(10)) {
                this.f7936x = true;
            }
        }
        int playbackState = cVar.getPlaybackState();
        if (this.f7935v) {
            i26 = 5;
        } else if (this.f7936x) {
            i26 = i16;
        } else if (playbackState == i12) {
            i26 = 11;
        } else {
            i26 = 12;
            if (playbackState != 2) {
                if (playbackState != 3) {
                    r10 = 1;
                    r10 = 1;
                    if (playbackState != 1 || this.f7926m == 0) {
                        i26 = this.f7926m;
                    }
                } else if (cVar.getPlayWhenReady()) {
                    i26 = cVar.getPlaybackSuppressionReason() != 0 ? i15 : 3;
                } else {
                    i26 = i12;
                }
                if (this.f7926m != i26) {
                    this.f7926m = i26;
                    this.f7914B = r10;
                    this.f7916b.execute(new Cg.d(this, r10, N.b().setState(this.f7926m).setTimeSinceCreatedMillis(jElapsedRealtime - this.f7919e).build()));
                }
                if (c0071b.a(1028)) {
                    m10 = this.f7917c;
                    InterfaceC1328b.a aVar6 = c0071b.f7960b.get(1028);
                    aVar6.getClass();
                    synchronized (m10) {
                        try {
                            str = m10.f7899f;
                            if (str != null) {
                                M.a aVar7 = m10.f7896c.get(str);
                                aVar7.getClass();
                                m10.a(aVar7);
                            }
                            it = m10.f7896c.values().iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                it.remove();
                                if (!next.f7905e && (o10 = m10.f7897d) != null) {
                                    o10.i(aVar6, next.f7901a);
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            int i44 = this.f7926m;
            if (i44 == 0 || i44 == 2 || i44 == 12) {
                i26 = 2;
            } else if (cVar.getPlayWhenReady()) {
                i26 = cVar.getPlaybackSuppressionReason() != 0 ? i25 : i14;
            } else {
                i26 = i13;
            }
        }
        r10 = 1;
        if (this.f7926m != i26) {
            this.f7926m = i26;
            this.f7914B = r10;
            this.f7916b.execute(new Cg.d(this, r10, N.b().setState(this.f7926m).setTimeSinceCreatedMillis(jElapsedRealtime - this.f7919e).build()));
        }
        if (c0071b.a(1028)) {
            m10 = this.f7917c;
            InterfaceC1328b.a aVar8 = c0071b.f7960b.get(1028);
            aVar8.getClass();
            synchronized (m10) {
                str = m10.f7899f;
                if (str != null) {
                    M.a aVar9 = m10.f7896c.get(str);
                    aVar9.getClass();
                    m10.a(aVar9);
                }
                it = m10.f7896c.values().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    it.remove();
                    if (!next.f7905e) {
                    }
                }
            }
        }
    }

    public final boolean f(b bVar) {
        String str;
        if (bVar == null) {
            return false;
        }
        String str2 = bVar.f7943c;
        M m10 = this.f7917c;
        synchronized (m10) {
            str = m10.f7899f;
        }
        return str2.equals(str);
    }

    public final void g() {
        PlaybackMetrics.Builder builder = this.f7925k;
        if (builder != null && this.f7914B) {
            builder.setAudioUnderrunCount(this.f7913A);
            this.f7925k.setVideoFramesDropped(this.f7937y);
            this.f7925k.setVideoFramesPlayed(this.f7938z);
            Long l = this.f7922h.get(this.f7924j);
            this.f7925k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l10 = this.f7923i.get(this.f7924j);
            this.f7925k.setNetworkBytesRead(l10 == null ? 0L : l10.longValue());
            this.f7925k.setStreamSource((l10 == null || l10.longValue() <= 0) ? 0 : 1);
            this.f7916b.execute(new N0(this, 0, this.f7925k.build()));
        }
        this.f7925k = null;
        this.f7924j = null;
        this.f7913A = 0;
        this.f7937y = 0;
        this.f7938z = 0;
        this.f7932s = null;
        this.f7933t = null;
        this.f7934u = null;
        this.f7914B = false;
    }

    public final void h(p509z3.M m10, InterfaceC1871v.b bVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.f7925k;
        if (bVar == null || (iB = m10.b(bVar.f16825a)) == -1) {
            return;
        }
        z3.M.b bVar2 = this.f7921g;
        int i10 = 0;
        m10.f(iB, bVar2, false);
        int i11 = bVar2.f86506c;
        z3.M.d dVar = this.f7920f;
        m10.n(i11, dVar);
        C7059w.g gVar = dVar.f86534c.f86990b;
        if (gVar != null) {
            int iF = C3.d0.F(gVar.f87082a, gVar.f87083b);
            if (iF == 0) {
                i10 = 3;
            } else if (iF != 1) {
                i10 = iF != 2 ? 1 : 4;
            } else {
                i10 = 5;
            }
        }
        builder.setStreamType(i10);
        if (dVar.f86544n != com.google.android.exoplayer2.C.TIME_UNSET && !dVar.l && !dVar.f86541j && !dVar.a()) {
            builder.setMediaDurationMillis(C3.d0.e0(dVar.f86544n));
        }
        builder.setPlaybackType(dVar.a() ? 2 : 1);
        this.f7914B = true;
    }

    public final void i(InterfaceC1328b.a aVar, String str) {
        InterfaceC1871v.b bVar = aVar.f7952d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f7924j)) {
            g();
        }
        this.f7922h.remove(str);
        this.f7923i.remove(str);
    }

    public final void j(int i10, long j10, p509z3.r rVar, int i11) {
        int i12;
        int i13 = 0;
        TrackChangeEvent.Builder timeSinceCreatedMillis = s0.a(i10).setTimeSinceCreatedMillis(j10 - this.f7919e);
        if (rVar != null) {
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
            String str = rVar.f86914n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = rVar.f86915o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = rVar.f86912k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i14 = rVar.f86911j;
            if (i14 != -1) {
                timeSinceCreatedMillis.setBitrate(i14);
            }
            int i15 = rVar.f86922v;
            if (i15 != -1) {
                timeSinceCreatedMillis.setWidth(i15);
            }
            int i16 = rVar.w;
            if (i16 != -1) {
                timeSinceCreatedMillis.setHeight(i16);
            }
            int i17 = rVar.f86885G;
            if (i17 != -1) {
                timeSinceCreatedMillis.setChannelCount(i17);
            }
            int i18 = rVar.f86886H;
            if (i18 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i18);
            }
            String str4 = rVar.f86905d;
            if (str4 != null) {
                int i19 = C3.d0.f1720a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = rVar.f86925z;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f7914B = true;
        this.f7916b.execute(new K0(this, i13, timeSinceCreatedMillis.build()));
    }

    @Override // J3.InterfaceC1328b
    public final void onPlayerError(p509z3.D d10) {
        this.f7928o = d10;
    }

    @Override // J3.InterfaceC1328b
    public final void onPositionDiscontinuity(int i10) {
        if (i10 == 1) {
            this.f7935v = true;
        }
        this.l = i10;
    }

    @Override // J3.InterfaceC1328b
    public final void onVideoSizeChanged(p509z3.W w) {
        b bVar = this.f7929p;
        if (bVar != null) {
            p509z3.r rVar = bVar.f7941a;
            if (rVar.w == -1) {
                z3.r.a aVarA = rVar.a();
                aVarA.f86966u = w.f86692a;
                aVarA.f86967v = w.f86693b;
                this.f7929p = new b(new p509z3.r(aVarA), bVar.f7942b, bVar.f7943c);
            }
        }
    }
}
