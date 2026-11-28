package com.google.android.gms.dynamite;

import Ie.j;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.gms.common.util.DynamiteApi;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import p206je.C5159f;
import p283ne.C5537l;
import p283ne.C5538m;
import p460we.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f52847e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f52848f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f52849g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f52850h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f52851i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static p460we.e f52854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static f f52855n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f52856a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadLocal f52852j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p460we.c f52853k = new p460we.c();
    public static final com.google.android.gms.dynamite.a l = new com.google.android.gms.dynamite.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.b f52844b = new com.google.android.gms.dynamite.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f52845c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f52846d = new d();

    /* JADX INFO: compiled from: MusicApp */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            int a(Context context, String str, boolean z10) throws a;

            int b(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0629b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52857a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f52858b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f52859c = 0;
        }

        C0629b a(Context context, String str, a aVar) throws a;
    }

    public DynamiteModule(Context context) {
        this.f52856a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(str.length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (C5537l.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            new StringBuilder(String.valueOf(declaredField.get(null)).length() + 50 + str.length() + 1);
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(str.length() + 45);
            return 0;
        } catch (Exception e10) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage()));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01dc A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01e4 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ee A[Catch: all -> 0x01ec, TRY_ENTER, TryCatch #4 {, blocks: (B:37:0x00bd, B:39:0x00c3, B:40:0x00c5, B:107:0x01ee, B:108:0x01f5), top: B:156:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:125:0x023e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0244  */
    /* JADX WARN: Code duplicated, block: B:129:0x024d  */
    /* JADX WARN: Code duplicated, block: B:134:0x025e A[Catch: all -> 0x0089, TryCatch #3 {all -> 0x0089, blocks: (B:7:0x003a, B:11:0x0082, B:18:0x008e, B:22:0x0095, B:34:0x00b8, B:111:0x01f8, B:112:0x01ff, B:115:0x0202, B:116:0x0203, B:117:0x020a, B:134:0x025e, B:135:0x027c, B:118:0x020b, B:120:0x0222, B:122:0x0230, B:132:0x0256, B:133:0x025d, B:136:0x027d, B:137:0x02c4), top: B:155:0x003a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0095 A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #3 {all -> 0x0089, blocks: (B:7:0x003a, B:11:0x0082, B:18:0x008e, B:22:0x0095, B:34:0x00b8, B:111:0x01f8, B:112:0x01ff, B:115:0x0202, B:116:0x0203, B:117:0x020a, B:134:0x025e, B:135:0x027c, B:118:0x020b, B:120:0x0222, B:122:0x0230, B:132:0x0256, B:133:0x025d, B:136:0x027d, B:137:0x02c4), top: B:155:0x003a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[Catch: all -> 0x01ec, TryCatch #4 {, blocks: (B:37:0x00bd, B:39:0x00c3, B:40:0x00c5, B:107:0x01ee, B:108:0x01f5), top: B:156:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0158 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0163 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:86:0x017d A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0190 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0198 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a9 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b3 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01bd A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01cc A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4 A[Catch: all -> 0x013c, a -> 0x013f, RemoteException -> 0x0142, TryCatch #8 {RemoteException -> 0x0142, a -> 0x013f, all -> 0x013c, blocks: (B:36:0x00bc, B:42:0x00c8, B:44:0x00cf, B:45:0x00e5, B:49:0x00eb, B:51:0x00f3, B:53:0x00f7, B:54:0x0105, B:61:0x0110, B:63:0x012d, B:65:0x0135, B:72:0x0145, B:73:0x014c, B:62:0x011f, B:76:0x014f, B:77:0x0150, B:78:0x0157, B:79:0x0158, B:80:0x015f, B:83:0x0162, B:84:0x0163, B:86:0x017d, B:88:0x0190, B:90:0x0198, B:96:0x01c6, B:98:0x01cc, B:99:0x01d4, B:100:0x01db, B:91:0x01a9, B:92:0x01b0, B:94:0x01b3, B:95:0x01bd, B:101:0x01dc, B:102:0x01e3, B:103:0x01e4, B:104:0x01eb, B:110:0x01f7), top: B:160:0x00bc }] */
    public static DynamiteModule c(Context context, b bVar, String str) throws Throwable {
        long j10;
        DynamiteModule dynamiteModule;
        Cursor cursor;
        int i10;
        Boolean bool;
        p460we.e eVarH;
        int i11;
        p441ve.a aVarJ1;
        Object objJ1;
        p460we.d dVar;
        f fVar;
        p460we.d dVar2;
        boolean z10;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new a("null application Context");
        }
        ThreadLocal threadLocal = f52852j;
        p460we.d dVar3 = (p460we.d) threadLocal.get();
        p460we.d dVar4 = new p460we.d();
        threadLocal.set(dVar4);
        p460we.c cVar = f52853k;
        Long l10 = (Long) cVar.get();
        long jLongValue = l10.longValue();
        try {
            j10 = jLongValue;
            try {
                cVar.set(Long.valueOf(SystemClock.uptimeMillis()));
                b.C0629b c0629bA = bVar.a(context, str, l);
                new StringBuilder(str.length() + 26 + String.valueOf(c0629bA.f52857a).length() + 19 + str.length() + 1 + String.valueOf(c0629bA.f52858b).length());
                int i12 = c0629bA.f52859c;
                if (i12 != 0) {
                    if (i12 != -1) {
                        if (i12 == 1 || c0629bA.f52858b != 0) {
                            if (i12 == -1) {
                                "Selected local version of ".concat(str);
                                DynamiteModule dynamiteModule2 = new DynamiteModule(applicationContext);
                                if (j10 == 0) {
                                    cVar.remove();
                                } else {
                                    cVar.set(l10);
                                }
                                cursor2 = dVar4.f82326a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(dVar3);
                                return dynamiteModule2;
                            }
                            if (i12 == 1) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 36);
                                sb2.append("VersionPolicy returned invalid code:");
                                sb2.append(i12);
                                throw new a(sb2.toString());
                            }
                            try {
                                i10 = c0629bA.f52858b;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (e(context)) {
                                            throw new a("Remote loading disabled");
                                        }
                                        bool = f52847e;
                                    }
                                    if (bool != null) {
                                        throw new a("Failed to determine which loading route to use.");
                                    }
                                    if (bool.booleanValue()) {
                                        new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                        synchronized (DynamiteModule.class) {
                                            fVar = f52855n;
                                        }
                                        if (fVar != null) {
                                            throw new a("DynamiteLoaderV2 was not cached.");
                                        }
                                        dVar2 = (p460we.d) threadLocal.get();
                                        if (dVar2 != null || dVar2.f82326a == null) {
                                            throw new a("No result cursor");
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = dVar2.f82326a;
                                        new p441ve.b(null);
                                        synchronized (DynamiteModule.class) {
                                            z10 = f52850h >= 2;
                                        }
                                        Context context2 = (Context) p441ve.b.j1(z10 ? fVar.M3(new p441ve.b(applicationContext2), str, i10, new p441ve.b(cursor3)) : fVar.j1(new p441ve.b(applicationContext2), str, i10, new p441ve.b(cursor3)));
                                        if (context2 == null) {
                                            throw new a("Failed to get module context");
                                        }
                                        dynamiteModule = new DynamiteModule(context2);
                                    } else {
                                        new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                        eVarH = h(context);
                                        if (eVarH != null) {
                                            throw new a("Failed to create IDynamiteLoader.");
                                        }
                                        Parcel parcelS = eVarH.s(eVarH.A(), 6);
                                        i11 = parcelS.readInt();
                                        parcelS.recycle();
                                        if (i11 >= 3) {
                                            dVar = (p460we.d) threadLocal.get();
                                            if (dVar != null) {
                                                throw new a("No cached result cursor holder");
                                            }
                                            aVarJ1 = eVarH.O3(new p441ve.b(context), str, i10, new p441ve.b(dVar.f82326a));
                                        } else if (i11 == 2) {
                                            aVarJ1 = eVarH.M3(new p441ve.b(context), str, i10);
                                        } else {
                                            aVarJ1 = eVarH.j1(new p441ve.b(context), str, i10);
                                        }
                                        objJ1 = p441ve.b.j1(aVarJ1);
                                        if (objJ1 != null) {
                                            throw new a("Failed to load remote module.");
                                        }
                                        dynamiteModule = new DynamiteModule((Context) objJ1);
                                    }
                                    if (j10 == 0) {
                                        f52853k.remove();
                                    } else {
                                        f52853k.set(l10);
                                    }
                                    cursor = dVar4.f82326a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    f52852j.set(dVar3);
                                    return dynamiteModule;
                                } catch (RemoteException e10) {
                                    throw new a("Failed to load remote module.", e10);
                                } catch (a e11) {
                                    throw e11;
                                } catch (Throwable th2) {
                                    throw new a("Failed to load remote module.", th2);
                                }
                            } catch (a e12) {
                                new StringBuilder(String.valueOf(e12.getMessage()).length() + 30);
                                int i13 = c0629bA.f52857a;
                                if (i13 == 0 || bVar.a(context, str, new e(i13)).f52859c != -1) {
                                    throw new a("Remote load failed. No local fallback found.", e12);
                                }
                                "Selected local version of ".concat(str);
                                dynamiteModule = new DynamiteModule(applicationContext);
                            }
                        }
                    } else if (c0629bA.f52857a != 0) {
                        i12 = -1;
                        if (i12 == 1) {
                        }
                        if (i12 == -1) {
                            "Selected local version of ".concat(str);
                            DynamiteModule dynamiteModule3 = new DynamiteModule(applicationContext);
                            if (j10 == 0) {
                                cVar.remove();
                            } else {
                                cVar.set(l10);
                            }
                            cursor2 = dVar4.f82326a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(dVar3);
                            return dynamiteModule3;
                        }
                        if (i12 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i12).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i12);
                            throw new a(sb3.toString());
                        }
                        i10 = c0629bA.f52858b;
                        synchronized (DynamiteModule.class) {
                            if (e(context)) {
                                throw new a("Remote loading disabled");
                            }
                            bool = f52847e;
                            if (bool != null) {
                                throw new a("Failed to determine which loading route to use.");
                            }
                            if (bool.booleanValue()) {
                                new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                synchronized (DynamiteModule.class) {
                                    fVar = f52855n;
                                    if (fVar != null) {
                                        throw new a("DynamiteLoaderV2 was not cached.");
                                    }
                                    dVar2 = (p460we.d) threadLocal.get();
                                    if (dVar2 != null) {
                                    }
                                    throw new a("No result cursor");
                                }
                            }
                            new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                            eVarH = h(context);
                            if (eVarH != null) {
                                throw new a("Failed to create IDynamiteLoader.");
                            }
                            Parcel parcelS2 = eVarH.s(eVarH.A(), 6);
                            i11 = parcelS2.readInt();
                            parcelS2.recycle();
                            if (i11 >= 3) {
                                dVar = (p460we.d) threadLocal.get();
                                if (dVar != null) {
                                    throw new a("No cached result cursor holder");
                                }
                                aVarJ1 = eVarH.O3(new p441ve.b(context), str, i10, new p441ve.b(dVar.f82326a));
                            } else if (i11 == 2) {
                                aVarJ1 = eVarH.M3(new p441ve.b(context), str, i10);
                            } else {
                                aVarJ1 = eVarH.j1(new p441ve.b(context), str, i10);
                            }
                            objJ1 = p441ve.b.j1(aVarJ1);
                            if (objJ1 != null) {
                                throw new a("Failed to load remote module.");
                            }
                            dynamiteModule = new DynamiteModule((Context) objJ1);
                            if (j10 == 0) {
                                f52853k.remove();
                            } else {
                                f52853k.set(l10);
                            }
                            cursor = dVar4.f82326a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f52852j.set(dVar3);
                            return dynamiteModule;
                        }
                    }
                }
                int i14 = c0629bA.f52857a;
                int i15 = c0629bA.f52858b;
                StringBuilder sb4 = new StringBuilder(str.length() + 46 + String.valueOf(i14).length() + 23 + String.valueOf(i15).length() + 1);
                sb4.append("No acceptable module ");
                sb4.append(str);
                sb4.append(" found. Local version is ");
                sb4.append(i14);
                sb4.append(" and remote version is ");
                sb4.append(i15);
                sb4.append(".");
                throw new a(sb4.toString());
            } catch (Throwable th3) {
                th = th3;
                if (j10 == 0) {
                    f52853k.remove();
                } else {
                    f52853k.set(l10);
                }
                Cursor cursor4 = dVar4.f82326a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                f52852j.set(dVar3);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j10 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0098 A[Catch: all -> 0x0037, TryCatch #4 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:48:0x00a1, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:39:0x0080, B:40:0x0088, B:38:0x0072, B:43:0x008b, B:46:0x008e, B:47:0x0098, B:17:0x003f), top: B:133:0x0027, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    public static int d(Context context, String str, boolean z10) {
        Throwable th2;
        RemoteException remoteException;
        int i10;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f52847e;
                boolean z11 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else {
                                    if (classLoader == null) {
                                        if (!e(context)) {
                                            return 0;
                                        }
                                        if (f52849g) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            Boolean bool2 = Boolean.TRUE;
                                            if (bool2.equals(null)) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            } else {
                                                try {
                                                    int iF = f(context, str, z10, true);
                                                    String str2 = f52848f;
                                                    if (str2 != null && !str2.isEmpty()) {
                                                        ClassLoader classLoaderA = p460we.b.a();
                                                        if (classLoaderA == null) {
                                                            String str3 = f52848f;
                                                            C5538m.h(str3);
                                                            classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                        }
                                                        g(classLoaderA);
                                                        declaredField.set(null, classLoaderA);
                                                        f52847e = bool2;
                                                        return iF;
                                                    }
                                                    return iF;
                                                } catch (a unused) {
                                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                        try {
                                            C5538m.h(context);
                                            throw th;
                                        } catch (Exception unused2) {
                                            throw th;
                                        }
                                    }
                                    try {
                                        g(classLoader);
                                    } catch (a unused3) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                                f52847e = bool;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                        new StringBuilder(e10.toString().length() + 30);
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z10, false);
                    } catch (a e11) {
                        new StringBuilder(String.valueOf(e11.getMessage()).length() + 42);
                        return 0;
                    }
                }
                p460we.e eVarH = h(context);
                try {
                    if (eVarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelS = eVarH.s(eVarH.A(), 6);
                        int i11 = parcelS.readInt();
                        parcelS.recycle();
                        if (i11 >= 3) {
                            ThreadLocal threadLocal = f52852j;
                            p460we.d dVar = (p460we.d) threadLocal.get();
                            if (dVar != null && (cursor = dVar.f82326a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) p441ve.b.j1(eVarH.N3(new p441ve.b(context), str, z10, ((Long) f52853k.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i10 = cursor3.getInt(0);
                                        if (i10 > 0) {
                                            p460we.d dVar2 = (p460we.d) threadLocal.get();
                                            if (dVar2 == null || dVar2.f82326a != null) {
                                                z11 = false;
                                            } else {
                                                dVar2.f82326a = cursor3;
                                            }
                                            cursor2 = z11 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e12) {
                                    remoteException = e12;
                                    cursor2 = cursor3;
                                    new StringBuilder(String.valueOf(remoteException.getMessage()).length() + 42);
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th2;
                                    }
                                    cursor2.close();
                                    throw th2;
                                }
                            }
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i11 == 2) {
                            p441ve.b bVar = new p441ve.b(context);
                            Parcel parcelA = eVarH.A();
                            j.b(parcelA, bVar);
                            parcelA.writeString(str);
                            parcelA.writeInt(z10 ? 1 : 0);
                            Parcel parcelS2 = eVarH.s(parcelA, 5);
                            i10 = parcelS2.readInt();
                            parcelS2.recycle();
                        } else {
                            p441ve.b bVar2 = new p441ve.b(context);
                            Parcel parcelA2 = eVarH.A();
                            j.b(parcelA2, bVar2);
                            parcelA2.writeString(str);
                            parcelA2.writeInt(z10 ? 1 : 0);
                            Parcel parcelS3 = eVarH.s(parcelA2, 3);
                            i10 = parcelS3.readInt();
                            parcelS3.recycle();
                        }
                        return i10;
                    } catch (RemoteException e13) {
                        remoteException = e13;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
        } catch (Throwable th6) {
            C5538m.h(context);
            throw th6;
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f52851i)) {
            return true;
        }
        boolean z10 = false;
        if (f52851i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 268435456);
            if (C5159f.f61155b.b(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f52851i = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f52849g = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r14
      0x013a: PHI (r14v10 boolean) = (r14v6 boolean), (r14v14 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    public static int f(Context context, String str, boolean z10, boolean z11) throws Throwable {
        Exception exc;
        Throwable th2;
        MatrixCursor matrixCursor;
        boolean z12;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z13 = true;
                Uri uriBuild = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f52853k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z14 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i10 = 0; i10 < count; i10++) {
                                    if (!cursorQuery.moveToPosition(i10)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i11 = 0; i11 < columnCount; i11++) {
                                        int type = cursorQuery.getType(i11);
                                        if (type == 0) {
                                            objArr[i11] = null;
                                        } else if (type == 1) {
                                            objArr[i11] = Long.valueOf(cursorQuery.getLong(i11));
                                        } else if (type == 2) {
                                            objArr[i11] = Double.valueOf(cursorQuery.getDouble(i11));
                                        } else if (type == 3) {
                                            objArr[i11] = cursorQuery.getString(i11);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i11] = cursorQuery.getBlob(i11);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th3) {
                                try {
                                    cursorQuery.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th5) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th5;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i12 = matrixCursor.getInt(0);
                            if (i12 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f52848f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f52850h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z12 = matrixCursor.getInt(columnIndex2) != 0;
                                            f52849g = z12;
                                        } else {
                                            z12 = false;
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                                p460we.d dVar = (p460we.d) f52852j.get();
                                if (dVar == null || dVar.f82326a != null) {
                                    z13 = false;
                                } else {
                                    dVar.f82326a = matrixCursor;
                                }
                                z14 = z12;
                                matrixCursor2 = z13 ? null : matrixCursor;
                            }
                            if (z11 && z14) {
                                throw new a("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i12;
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        if (exc instanceof a) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new a(sb2.toString(), exc);
                    } catch (Throwable th7) {
                        th2 = th7;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th2;
                        }
                        matrixCursor2.close();
                        throw th2;
                    }
                }
                throw new a("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th8) {
                th2 = th8;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public static void g(ClassLoader classLoader) throws a {
        f fVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                fVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                fVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new f(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
            }
            f52855n = fVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new a("Failed to instantiate dynamite loader", e10);
        }
    }

    public static p460we.e h(Context context) {
        p460we.e eVar;
        synchronized (DynamiteModule.class) {
            p460we.e eVar2 = f52854m;
            if (eVar2 != null) {
                return eVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    eVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    eVar = iInterfaceQueryLocalInterface instanceof p460we.e ? (p460we.e) iInterfaceQueryLocalInterface : new p460we.e(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
                }
                if (eVar != null) {
                    f52854m = eVar;
                    return eVar;
                }
            } catch (Exception e10) {
                new StringBuilder(String.valueOf(e10.getMessage()).length() + 45);
            }
            return null;
        }
    }

    public final IBinder b(String str) throws a {
        try {
            return (IBinder) this.f52856a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new a("Failed to instantiate module class: ".concat(str), e10);
        }
    }
}
