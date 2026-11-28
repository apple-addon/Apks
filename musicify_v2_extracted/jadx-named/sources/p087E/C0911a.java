package p087E;

import ai.C8541r;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import androidx.cardview.widget.CardView;
import androidx.glance.session.SessionWorker;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9189w;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17033O4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17053R4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p025B3.C0230b;
import p047C3.C0519d0;
import p084Di.C0896s;
import p118F9.C1361g;
import p149Gj.C1725p;
import p195J3.C2519q;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p371Re.InterfaceC5193Q;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p528Za.C8253b;
import p625ei.InterfaceC18310e;
import p705j3.C19267E;
import p705j3.C19270H;
import p705j3.C19271I;
import p713jb.C19489n;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: E.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0911a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f2995b = 0;

    /* JADX INFO: renamed from: c */
    public static C24445Q f2996c;

    /* JADX INFO: renamed from: d */
    public static C24445Q f2997d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2998a;

    public /* synthetic */ C0911a(int i10) {
        this.f2998a = i10;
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
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m1570b(p683i1.InterfaceC19060c r7, gi.AbstractC18773a r8) {
        /*
            boolean r0 = r8 instanceof p629f0.C18352a
            if (r0 == 0) goto L13
            r0 = r8
            f0.a r0 = (p629f0.C18352a) r0
            int r1 = r0.f58989c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f58989c = r1
            goto L18
        L13:
            f0.a r0 = new f0.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f58988b
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f58989c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f58987a
            ai.C8541r.m11034b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            ai.C8541r.m11034b(r8)
        L34:
            r0.f58987a = r7
            r0.f58989c = r3
            i1.p r8 = p683i1.EnumC19073p.Main
            java.lang.Object r8 = r7.mo25269H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p683i1.C19072o) r8
            int r2 = r8.f61083d
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r8 = r8.f61080a
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L54:
            if (r5 >= r2) goto L66
            java.lang.Object r6 = r8.get(r5)
            i1.x r6 = (p683i1.C19081x) r6
            boolean r6 = p306Oc.C4446c.m6766d(r6)
            if (r6 != 0) goto L63
            goto L34
        L63:
            int r5 = r5 + 1
            goto L54
        L66:
            java.lang.Object r7 = r8.get(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p087E.C0911a.m1570b(i1.c, gi.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final void m1571c(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException((i10 != i11 ? C0230b.m479a("Both size ", i10, " and step ", i11, " must be greater than zero.") : C2519q.m4021d(i10, "size ", " must be greater than zero.")).toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1572d(SQLiteDatabase sQLiteDatabase) {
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

    /* JADX INFO: renamed from: e */
    public static final void m1573e(File file) {
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            C19981l.m26524f(UTF_8, "UTF_8");
            String strM26884j = C20405d.m26884j(file, UTF_8);
            C19489n.f62662a.getClass();
            C19489n c19489n = C19489n.f62662a;
            StringBuilder sb2 = new StringBuilder("DumpStore ");
            sb2.append(file);
            sb2.append("\n----------\n");
            sb2.append(strM26884j);
            sb2.append("\n----------");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static C0913c m1574f(InterfaceC0912b interfaceC0912b) {
        return (C0913c) ((CardView.C8811a) interfaceC0912b).f30406a;
    }

    /* JADX INFO: renamed from: g */
    public static final C9190x m1575g(InterfaceC9131C interfaceC9131C) {
        C19981l.m26525g(interfaceC9131C, "<this>");
        AbstractC9187u lifecycle = interfaceC9131C.getLifecycle();
        C19981l.m26525g(lifecycle, "<this>");
        while (true) {
            C0896s c0896s = lifecycle.f32057a;
            C9190x c9190x = (C9190x) ((AtomicReference) c0896s.f2955b).get();
            if (c9190x != null) {
                return c9190x;
            }
            C4063L0 c4063l0M2943c = C1725p.m2943c();
            C7858c c7858c = C4087Y.f13770a;
            C9190x c9190x2 = new C9190x(lifecycle, InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0()));
            AtomicReference atomicReference = (AtomicReference) c0896s.f2955b;
            do {
                if (atomicReference.compareAndSet(null, c9190x2)) {
                    C7858c c7858c2 = C4087Y.f13770a;
                    C4101g.m6221c(c9190x2, C6890q.f23247a.mo6852z0(), null, new C9189w(c9190x2, null), 2);
                    return c9190x2;
                }
            } while (atomicReference.get() == null);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC24474a m1576h() {
        synchronized (C19965G.f64588a.mo26494b(C24445Q.class)) {
            try {
                if (f2997d == null) {
                    f2997d = new C24445Q(false);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C24445Q c24445q = f2997d;
        if (c24445q != null) {
            return c24445q;
        }
        C19981l.m26531m("INSTANCE");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC24474a m1577i() {
        synchronized (C19965G.f64588a.mo26494b(C24445Q.class)) {
            try {
                if (f2996c == null) {
                    f2996c = new C24445Q(true);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C24445Q c24445q = f2996c;
        if (c24445q != null) {
            return c24445q;
        }
        C19981l.m26531m("INSTANCE_WITH_CACHE");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static String m1578k(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(C16311C.UTF8_NAME));
            return C8253b.m10803d(messageDigest.digest());
        } catch (IOException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m1579l(String message) {
        C19981l.m26525g(message, "message");
        throw new IllegalArgumentException(message);
    }

    /* JADX INFO: renamed from: m */
    public static final void m1580m(String message) {
        C19981l.m26525g(message, "message");
        throw new IndexOutOfBoundsException(message);
    }

    /* JADX INFO: renamed from: n */
    public static final void m1581n(String message) {
        C19981l.m26525g(message, "message");
        throw new NoSuchElementException(message);
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m1582o(InputStream inputStream) throws Throwable {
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

    /* JADX INFO: renamed from: p */
    public static String m1583p(int i10) {
        Object[] objArr = {Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(((double) Color.alpha(i10)) / 255.0d)};
        int i11 = C0519d0.f1713a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public static final Object m1584r(C1361g c1361g, SessionWorker.C9127d c9127d, AbstractC18775c abstractC18775c) {
        C19271I c19271i;
        if (abstractC18775c instanceof C19271I) {
            c19271i = (C19271I) abstractC18775c;
            int i10 = c19271i.f61607c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19271i.f61607c = i10 - Integer.MIN_VALUE;
            } else {
                c19271i = new C19271I(abstractC18775c);
            }
        } else {
            c19271i = new C19271I(abstractC18775c);
        }
        Object obj = c19271i.f61606b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19271i.f61607c;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC21237p interfaceC21237p = c19271i.f61605a;
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            c19271i.f61605a = c9127d;
            c19271i.f61607c = 1;
            Object objM6146e = C4054H.m6146e(new C19270H(c9127d, c1361g, null), c19271i);
            return objM6146e == enumC18475a ? enumC18475a : objM6146e;
        } catch (C19267E e10) {
            if (e10.f61579b == c9127d.hashCode()) {
                return null;
            }
            throw e10;
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f2998a) {
            case 4:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20953v());
            default:
                return Boolean.valueOf(((InterfaceC17053R4) C17033O4.f55019b.get()).mo21252b());
        }
    }

    /* JADX INFO: renamed from: j */
    public void m1585j(InterfaceC0912b interfaceC0912b, float f10) {
        C0913c c0913cM1574f = m1574f(interfaceC0912b);
        CardView.C8811a c8811a = (CardView.C8811a) interfaceC0912b;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean preventCornerOverlap = CardView.this.getPreventCornerOverlap();
        if (f10 != c0913cM1574f.f3003e || c0913cM1574f.f3004f != useCompatPadding || c0913cM1574f.f3005g != preventCornerOverlap) {
            c0913cM1574f.f3003e = f10;
            c0913cM1574f.f3004f = useCompatPadding;
            c0913cM1574f.f3005g = preventCornerOverlap;
            c0913cM1574f.m1588b(null);
            c0913cM1574f.invalidateSelf();
        }
        m1586q(interfaceC0912b);
    }

    /* JADX INFO: renamed from: q */
    public void m1586q(InterfaceC0912b interfaceC0912b) {
        CardView.C8811a c8811a = (CardView.C8811a) interfaceC0912b;
        if (!CardView.this.getUseCompatPadding()) {
            c8811a.m11444a(0, 0, 0, 0);
            return;
        }
        float f10 = m1574f(interfaceC0912b).f3003e;
        float f11 = m1574f(interfaceC0912b).f2999a;
        CardView cardView = CardView.this;
        int iCeil = (int) Math.ceil(C0914d.m1589a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(C0914d.m1590b(f10, f11, cardView.getPreventCornerOverlap()));
        c8811a.m11444a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
