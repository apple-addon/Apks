package E;

import C3.d0;
import Di.s;
import F9.g;
import Gj.p;
import J3.C1358q;
import Nj.C1699g;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Re.Q;
import Uj.q;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import androidx.cardview.widget.CardView;
import androidx.glance.session.SessionWorker;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.C2924w;
import androidx.lifecycle.C2925x;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.O4;
import com.google.android.gms.internal.measurement.R4;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.r;
import p108ei.e;
import p195j3.E;
import p195j3.I;
import p203jb.n;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2992b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p455w9.Q f2993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p455w9.Q f2994d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2995a;

    public /* synthetic */ a(int i10) {
        this.f2995a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063 A[LOOP:0: B:21:0x0054->B:25:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p173i1.InterfaceC5046c r7, p150gi.a r8) {
        /*
            boolean r0 = r8 instanceof p111f0.a
            if (r0 == 0) goto L13
            r0 = r8
            f0.a r0 = (p111f0.a) r0
            int r1 = r0.f57468c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57468c = r1
            goto L18
        L13:
            f0.a r0 = new f0.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f57467b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57468c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f57466a
            p020ai.r.b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
        L34:
            r0.f57466a = r7
            r0.f57468c = r3
            i1.p r8 = p173i1.EnumC5059p.Main
            java.lang.Object r8 = r7.H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p173i1.C5058o) r8
            int r2 = r8.f59521d
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r8 = r8.f59518a
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L54:
            if (r5 >= r2) goto L66
            java.lang.Object r6 = r8.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = Oc.c.d(r6)
            if (r6 != 0) goto L63
            goto L34
        L63:
            int r5 = r5 + 1
            goto L54
        L66:
            java.lang.Object r7 = r8.get(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: E.a.b(i1.c, gi.a):java.lang.Object");
    }

    public static final void c(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException((i10 != i11 ? B3.b.a("Both size ", i10, " and step ", i11, " must be greater than zero.") : C1358q.d(i10, "size ", " must be greater than zero.")).toString());
        }
    }

    public static void d(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS downloadable_item (\n\tpersistent_id INT PRIMARY KEY, \n\tplayback_id INTEGER,\n\tplayback_endpoint_type INTEGER,\n\tmedia_type INTEGER,\n\ttitle TEXT,\n\talbum_persistent_id INTEGER,\n\tplaylist_persistent_id INTEGER,\n\tartist_persistent_id INTEGER,\n\tartist_id INTEGER, \n\tartist_name TEXT, \n\ttrack_number INTEGER, \n\tdisc_number INTEGER,\n\tdownload_state INTEGER,\n\tdownload_progress INTEGER,\n\tfile_size INTEGER,\n\tretry_count INTEGER,\n\tartwork_token TEXT,\tasset_downloaded INTEGER,\tartwork_downloaded INTEGER,\texplicit_content INTEGER,\tdownload_params TEXT,\n\tstart_timestamp INTEGER,\tprepared_timestamp INTEGER,\tdownload_timestamp INTEGER,\tdownload_complete_timestamp INTEGER,\thas_lyrics INTEGER\n)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS downloadable_item_playback_id ON downloadable_item(playback_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS downloadable_item_album_id ON downloadable_item(album_persistent_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS downloadable_item_playlist_id ON downloadable_item(playlist_persistent_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS downloadable_item_artist_id ON downloadable_item(artist_persistent_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS max_retry_count AFTER UPDATE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_item WHERE downloadable_item.retry_count >= 3;\n\tEND;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS downloadable_artist (\n\tpersistent_id INT PRIMARY KEY, \n\tstore_id INTEGER,\n\ttitle TEXT,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS downloadable_artist_id ON downloadable_artist(store_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_artist AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_artist WHERE downloadable_artist.persistent_id IN (\n\t\t\tSELECT downloadable_artist.persistent_id \n\t\t\tFROM downloadable_artist \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_artist.persistent_id == downloadable_item.artist_persistent_id \n\t\t\tWHERE downloadable_item.artist_persistent_id IS NULL);\n\tEND;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS downloadable_album (\n\tpersistent_id INT PRIMARY KEY, \n\tstore_id INTEGER,\n\ttitle TEXT,\n\tartist_name TEXT,\n\ttrack_count INTEGER,\n\tdisc_count INTEGER,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS downloadable_album_id ON downloadable_album(store_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_album AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_album WHERE downloadable_album.persistent_id IN (\n\t\t\tSELECT downloadable_album.persistent_id \n\t\t\tFROM downloadable_album \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_album.persistent_id == downloadable_item.album_persistent_id \n\t\t\tWHERE downloadable_item.album_persistent_id IS NULL);\n\tEND;");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS downloadable_playlist (\n\tpersistent_id INT PRIMARY KEY,\n\tsubscription_global_id TEXT,\n\ttitle  TEXT,\n\ttrack_count INTEGER,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS downloadable_playlist_global_id ON downloadable_playlist(subscription_global_id)");
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_playlist AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_playlist WHERE downloadable_playlist.persistent_id IN (\n\t\t\tSELECT downloadable_playlist.persistent_id \n\t\t\tFROM downloadable_playlist \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_playlist.persistent_id == downloadable_item.playlist_persistent_id \n\t\t\tWHERE downloadable_item.persistent_id IS NULL);\n\tEND;");
        }
    }

    public static final void e(File file) {
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            l.f(UTF_8, "UTF_8");
            String strJ = li.d.j(file, UTF_8);
            n.f61073a.getClass();
            n nVar = n.f61073a;
            StringBuilder sb2 = new StringBuilder("DumpStore ");
            sb2.append(file);
            sb2.append("\n----------\n");
            sb2.append(strJ);
            sb2.append("\n----------");
        } catch (Exception unused) {
        }
    }

    public static c f(b bVar) {
        return (c) ((CardView.a) bVar).f29969a;
    }

    public static final C2925x g(C c10) {
        l.g(c10, "<this>");
        AbstractC2922u lifecycle = c10.getLifecycle();
        l.g(lifecycle, "<this>");
        while (true) {
            s sVar = lifecycle.f31592a;
            C2925x c2925x = (C2925x) ((AtomicReference) sVar.f2952b).get();
            if (c2925x != null) {
                return c2925x;
            }
            L0 l0C = p.c();
            Xj.c cVar = Y.f13596a;
            C2925x c2925x2 = new C2925x(lifecycle, e.a.C0675a.c(l0C, q.f22955a.z0()));
            AtomicReference atomicReference = (AtomicReference) sVar.f2952b;
            do {
                if (atomicReference.compareAndSet(null, c2925x2)) {
                    Xj.c cVar2 = Y.f13596a;
                    C1699g.c(c2925x2, q.f22955a.z0(), null, new C2924w(c2925x2, null), 2);
                    return c2925x2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final InterfaceC6589a h() {
        synchronized (G.f62970a.b(p455w9.Q.class)) {
            try {
                if (f2994d == null) {
                    f2994d = new p455w9.Q(false);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p455w9.Q q2 = f2994d;
        if (q2 != null) {
            return q2;
        }
        l.m("INSTANCE");
        throw null;
    }

    public static final InterfaceC6589a i() {
        synchronized (G.f62970a.b(p455w9.Q.class)) {
            try {
                if (f2993c == null) {
                    f2993c = new p455w9.Q(true);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p455w9.Q q2 = f2993c;
        if (q2 != null) {
            return q2;
        }
        l.m("INSTANCE_WITH_CACHE");
        throw null;
    }

    public static String k(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME));
            return Za.b.d(messageDigest.digest());
        } catch (IOException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final void l(String message) {
        l.g(message, "message");
        throw new IllegalArgumentException(message);
    }

    public static final void m(String message) {
        l.g(message, "message");
        throw new IndexOutOfBoundsException(message);
    }

    public static final void n(String message) {
        l.g(message, "message");
        throw new NoSuchElementException(message);
    }

    public static byte[] o(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th2;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    byte[] bArr = new byte[512];
                    while (true) {
                        int i10 = inputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                        th2 = th;
                        try {
                            inputStream.close();
                        } catch (Exception unused) {
                        }
                        if (byteArrayOutputStream == null) {
                            throw th2;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th2;
                        } catch (Exception unused2) {
                            throw th2;
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused4) {
                    }
                    return byteArray;
                } catch (IOException e10) {
                    e = e10;
                    e.printStackTrace();
                    try {
                        inputStream.close();
                    } catch (Exception unused5) {
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused6) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (IOException e11) {
            e = e11;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th2 = th4;
        }
    }

    public static String p(int i10) {
        Object[] objArr = {Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(((double) Color.alpha(i10)) / 255.0d)};
        int i11 = d0.f1720a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object r(g gVar, SessionWorker.d dVar, p150gi.c cVar) {
        I i10;
        if (cVar instanceof I) {
            i10 = (I) cVar;
            int i11 = i10.f60037c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f60037c = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new I(cVar);
            }
        } else {
            i10 = new I(cVar);
        }
        Object obj = i10.f60036b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = i10.f60037c;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p308oi.p pVar = i10.f60035a;
                r.b(obj);
                return obj;
            }
            r.b(obj);
            i10.f60035a = dVar;
            i10.f60037c = 1;
            Object objE = H.e(new p195j3.H(dVar, gVar, null), i10);
            return objE == aVar ? aVar : objE;
        } catch (E e10) {
            if (e10.f60009b == dVar.hashCode()) {
                return null;
            }
            throw e10;
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f2995a) {
            case 4:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).v());
            default:
                return Boolean.valueOf(((R4) O4.f53576b.get()).b());
        }
    }

    public void j(b bVar, float f10) {
        c cVarF = f(bVar);
        CardView.a aVar = (CardView.a) bVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean preventCornerOverlap = CardView.this.getPreventCornerOverlap();
        if (f10 != cVarF.f3000e || cVarF.f3001f != useCompatPadding || cVarF.f3002g != preventCornerOverlap) {
            cVarF.f3000e = f10;
            cVarF.f3001f = useCompatPadding;
            cVarF.f3002g = preventCornerOverlap;
            cVarF.b(null);
            cVarF.invalidateSelf();
        }
        q(bVar);
    }

    public void q(b bVar) {
        CardView.a aVar = (CardView.a) bVar;
        if (!CardView.this.getUseCompatPadding()) {
            aVar.a(0, 0, 0, 0);
            return;
        }
        float f10 = f(bVar).f3000e;
        float f11 = f(bVar).f2996a;
        CardView cardView = CardView.this;
        int iCeil = (int) Math.ceil(d.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(d.b(f10, f11, cardView.getPreventCornerOverlap()));
        aVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
