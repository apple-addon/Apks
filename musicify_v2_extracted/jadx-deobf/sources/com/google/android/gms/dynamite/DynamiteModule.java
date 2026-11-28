package com.google.android.gms.dynamite;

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
import je.C19516f;
import ne.C20854l;
import ne.C20856m;
import p185Ie.C2391j;
import p934we.C24691b;
import p934we.C24692c;
import p934we.C24693d;
import p934we.C24694e;
import p934we.C24695f;
import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: e */
    public static Boolean f54282e = null;

    /* JADX INFO: renamed from: f */
    public static String f54283f = null;

    /* JADX INFO: renamed from: g */
    public static boolean f54284g = false;

    /* JADX INFO: renamed from: h */
    public static int f54285h = -1;

    /* JADX INFO: renamed from: i */
    public static Boolean f54286i;

    /* JADX INFO: renamed from: m */
    public static C24694e f54290m;

    /* JADX INFO: renamed from: n */
    public static C24695f f54291n;

    /* JADX INFO: renamed from: a */
    public final Context f54292a;

    /* JADX INFO: renamed from: j */
    public static final ThreadLocal f54287j = new ThreadLocal();

    /* JADX INFO: renamed from: k */
    public static final C24692c f54288k = new C24692c();

    /* JADX INFO: renamed from: l */
    public static final C16484a f54289l = new C16484a();

    /* JADX INFO: renamed from: b */
    public static final C16485b f54279b = new C16485b();

    /* JADX INFO: renamed from: c */
    public static final C16486c f54280c = new C16486c();

    /* JADX INFO: renamed from: d */
    public static final C16487d f54281d = new C16487d();

    /* JADX INFO: compiled from: MusicApp */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16482a extends Exception {
    }

    /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC16483b {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            /* JADX INFO: renamed from: a */
            int mo20363a(Context context, String str, boolean z10) throws C16482a;

            /* JADX INFO: renamed from: b */
            int mo20364b(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class b {

            /* JADX INFO: renamed from: a */
            public int f54293a = 0;

            /* JADX INFO: renamed from: b */
            public int f54294b = 0;

            /* JADX INFO: renamed from: c */
            public int f54295c = 0;
        }

        /* JADX INFO: renamed from: a */
        b mo20362a(Context context, String str, a aVar) throws C16482a;
    }

    public DynamiteModule(Context context) {
        this.f54292a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m20354a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(str.length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (C20854l.m27418a(declaredField.get(null), str)) {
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
    /* JADX INFO: renamed from: c */
    public static DynamiteModule m20355c(Context context, InterfaceC16483b interfaceC16483b, String str) throws Throwable {
        long j10;
        DynamiteModule dynamiteModule;
        Cursor cursor;
        int i10;
        Boolean bool;
        C24694e c24694eM20360h;
        int i11;
        InterfaceC23743a interfaceC23743aM30699j1;
        Object objM30098j1;
        C24693d c24693d;
        C24695f c24695f;
        C24693d c24693d2;
        boolean z10;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new C16482a("null application Context");
        }
        ThreadLocal threadLocal = f54287j;
        C24693d c24693d3 = (C24693d) threadLocal.get();
        C24693d c24693d4 = new C24693d();
        threadLocal.set(c24693d4);
        C24692c c24692c = f54288k;
        Long l = (Long) c24692c.get();
        long jLongValue = l.longValue();
        try {
            j10 = jLongValue;
            try {
                c24692c.set(Long.valueOf(SystemClock.uptimeMillis()));
                InterfaceC16483b.b bVarMo20362a = interfaceC16483b.mo20362a(context, str, f54289l);
                new StringBuilder(str.length() + 26 + String.valueOf(bVarMo20362a.f54293a).length() + 19 + str.length() + 1 + String.valueOf(bVarMo20362a.f54294b).length());
                int i12 = bVarMo20362a.f54295c;
                if (i12 != 0) {
                    if (i12 != -1) {
                        if (i12 == 1 || bVarMo20362a.f54294b != 0) {
                            if (i12 == -1) {
                                "Selected local version of ".concat(str);
                                DynamiteModule dynamiteModule2 = new DynamiteModule(applicationContext);
                                if (j10 == 0) {
                                    c24692c.remove();
                                } else {
                                    c24692c.set(l);
                                }
                                cursor2 = c24693d4.f84170a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(c24693d3);
                                return dynamiteModule2;
                            }
                            if (i12 == 1) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 36);
                                sb2.append("VersionPolicy returned invalid code:");
                                sb2.append(i12);
                                throw new C16482a(sb2.toString());
                            }
                            try {
                                i10 = bVarMo20362a.f54294b;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (m20357e(context)) {
                                            throw new C16482a("Remote loading disabled");
                                        }
                                        bool = f54282e;
                                    }
                                    if (bool != null) {
                                        throw new C16482a("Failed to determine which loading route to use.");
                                    }
                                    if (bool.booleanValue()) {
                                        new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                        synchronized (DynamiteModule.class) {
                                            c24695f = f54291n;
                                        }
                                        if (c24695f != null) {
                                            throw new C16482a("DynamiteLoaderV2 was not cached.");
                                        }
                                        c24693d2 = (C24693d) threadLocal.get();
                                        if (c24693d2 != null || c24693d2.f84170a == null) {
                                            throw new C16482a("No result cursor");
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = c24693d2.f84170a;
                                        new BinderC23744b(null);
                                        synchronized (DynamiteModule.class) {
                                            z10 = f54285h >= 2;
                                        }
                                        Context context2 = (Context) BinderC23744b.m30098j1(z10 ? c24695f.m30700M3(new BinderC23744b(applicationContext2), str, i10, new BinderC23744b(cursor3)) : c24695f.m30701j1(new BinderC23744b(applicationContext2), str, i10, new BinderC23744b(cursor3)));
                                        if (context2 == null) {
                                            throw new C16482a("Failed to get module context");
                                        }
                                        dynamiteModule = new DynamiteModule(context2);
                                    } else {
                                        new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                        c24694eM20360h = m20360h(context);
                                        if (c24694eM20360h != null) {
                                            throw new C16482a("Failed to create IDynamiteLoader.");
                                        }
                                        Parcel parcelM3751s = c24694eM20360h.m3751s(c24694eM20360h.m3750A(), 6);
                                        i11 = parcelM3751s.readInt();
                                        parcelM3751s.recycle();
                                        if (i11 >= 3) {
                                            c24693d = (C24693d) threadLocal.get();
                                            if (c24693d != null) {
                                                throw new C16482a("No cached result cursor holder");
                                            }
                                            interfaceC23743aM30699j1 = c24694eM20360h.m30698O3(new BinderC23744b(context), str, i10, new BinderC23744b(c24693d.f84170a));
                                        } else if (i11 == 2) {
                                            interfaceC23743aM30699j1 = c24694eM20360h.m30696M3(new BinderC23744b(context), str, i10);
                                        } else {
                                            interfaceC23743aM30699j1 = c24694eM20360h.m30699j1(new BinderC23744b(context), str, i10);
                                        }
                                        objM30098j1 = BinderC23744b.m30098j1(interfaceC23743aM30699j1);
                                        if (objM30098j1 != null) {
                                            throw new C16482a("Failed to load remote module.");
                                        }
                                        dynamiteModule = new DynamiteModule((Context) objM30098j1);
                                    }
                                    if (j10 == 0) {
                                        f54288k.remove();
                                    } else {
                                        f54288k.set(l);
                                    }
                                    cursor = c24693d4.f84170a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    f54287j.set(c24693d3);
                                    return dynamiteModule;
                                } catch (RemoteException e10) {
                                    throw new C16482a("Failed to load remote module.", e10);
                                } catch (C16482a e11) {
                                    throw e11;
                                } catch (Throwable th2) {
                                    throw new C16482a("Failed to load remote module.", th2);
                                }
                            } catch (C16482a e12) {
                                new StringBuilder(String.valueOf(e12.getMessage()).length() + 30);
                                int i13 = bVarMo20362a.f54293a;
                                if (i13 == 0 || interfaceC16483b.mo20362a(context, str, new C16488e(i13)).f54295c != -1) {
                                    throw new C16482a("Remote load failed. No local fallback found.", e12);
                                }
                                "Selected local version of ".concat(str);
                                dynamiteModule = new DynamiteModule(applicationContext);
                            }
                        }
                    } else if (bVarMo20362a.f54293a != 0) {
                        i12 = -1;
                        if (i12 == 1) {
                        }
                        if (i12 == -1) {
                            "Selected local version of ".concat(str);
                            DynamiteModule dynamiteModule3 = new DynamiteModule(applicationContext);
                            if (j10 == 0) {
                                c24692c.remove();
                            } else {
                                c24692c.set(l);
                            }
                            cursor2 = c24693d4.f84170a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(c24693d3);
                            return dynamiteModule3;
                        }
                        if (i12 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i12).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i12);
                            throw new C16482a(sb3.toString());
                        }
                        i10 = bVarMo20362a.f54294b;
                        synchronized (DynamiteModule.class) {
                            if (m20357e(context)) {
                                throw new C16482a("Remote loading disabled");
                            }
                            bool = f54282e;
                            if (bool != null) {
                                throw new C16482a("Failed to determine which loading route to use.");
                            }
                            if (bool.booleanValue()) {
                                new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                                synchronized (DynamiteModule.class) {
                                    c24695f = f54291n;
                                    if (c24695f != null) {
                                        throw new C16482a("DynamiteLoaderV2 was not cached.");
                                    }
                                    c24693d2 = (C24693d) threadLocal.get();
                                    if (c24693d2 != null) {
                                    }
                                    throw new C16482a("No result cursor");
                                }
                            }
                            new StringBuilder(str.length() + 40 + String.valueOf(i10).length());
                            c24694eM20360h = m20360h(context);
                            if (c24694eM20360h != null) {
                                throw new C16482a("Failed to create IDynamiteLoader.");
                            }
                            Parcel parcelM3751s2 = c24694eM20360h.m3751s(c24694eM20360h.m3750A(), 6);
                            i11 = parcelM3751s2.readInt();
                            parcelM3751s2.recycle();
                            if (i11 >= 3) {
                                c24693d = (C24693d) threadLocal.get();
                                if (c24693d != null) {
                                    throw new C16482a("No cached result cursor holder");
                                }
                                interfaceC23743aM30699j1 = c24694eM20360h.m30698O3(new BinderC23744b(context), str, i10, new BinderC23744b(c24693d.f84170a));
                            } else if (i11 == 2) {
                                interfaceC23743aM30699j1 = c24694eM20360h.m30696M3(new BinderC23744b(context), str, i10);
                            } else {
                                interfaceC23743aM30699j1 = c24694eM20360h.m30699j1(new BinderC23744b(context), str, i10);
                            }
                            objM30098j1 = BinderC23744b.m30098j1(interfaceC23743aM30699j1);
                            if (objM30098j1 != null) {
                                throw new C16482a("Failed to load remote module.");
                            }
                            dynamiteModule = new DynamiteModule((Context) objM30098j1);
                            if (j10 == 0) {
                                f54288k.remove();
                            } else {
                                f54288k.set(l);
                            }
                            cursor = c24693d4.f84170a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f54287j.set(c24693d3);
                            return dynamiteModule;
                        }
                    }
                }
                int i14 = bVarMo20362a.f54293a;
                int i15 = bVarMo20362a.f54294b;
                StringBuilder sb4 = new StringBuilder(str.length() + 46 + String.valueOf(i14).length() + 23 + String.valueOf(i15).length() + 1);
                sb4.append("No acceptable module ");
                sb4.append(str);
                sb4.append(" found. Local version is ");
                sb4.append(i14);
                sb4.append(" and remote version is ");
                sb4.append(i15);
                sb4.append(".");
                throw new C16482a(sb4.toString());
            } catch (Throwable th3) {
                th = th3;
                if (j10 == 0) {
                    f54288k.remove();
                } else {
                    f54288k.set(l);
                }
                Cursor cursor4 = c24693d4.f84170a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                f54287j.set(c24693d3);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j10 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0098 A[Catch: all -> 0x0037, TryCatch #4 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:48:0x00a1, B:16:0x003c, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:30:0x005c, B:32:0x0064, B:35:0x006b, B:39:0x0080, B:40:0x0088, B:38:0x0072, B:43:0x008b, B:46:0x008e, B:47:0x0098, B:17:0x003f), top: B:133:0x0027, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX INFO: renamed from: d */
    public static int m20356d(Context context, String str, boolean z10) {
        Throwable th2;
        RemoteException remoteException;
        int i10;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f54282e;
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
                                        if (!m20357e(context)) {
                                            return 0;
                                        }
                                        if (f54284g) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            Boolean bool2 = Boolean.TRUE;
                                            if (bool2.equals(null)) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            } else {
                                                try {
                                                    int iM20358f = m20358f(context, str, z10, true);
                                                    String str2 = f54283f;
                                                    if (str2 != null && !str2.isEmpty()) {
                                                        ClassLoader classLoaderM30695a = C24691b.m30695a();
                                                        if (classLoaderM30695a == null) {
                                                            String str3 = f54283f;
                                                            C20856m.m27427h(str3);
                                                            classLoaderM30695a = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                        }
                                                        m20359g(classLoaderM30695a);
                                                        declaredField.set(null, classLoaderM30695a);
                                                        f54282e = bool2;
                                                        return iM20358f;
                                                    }
                                                    return iM20358f;
                                                } catch (C16482a unused) {
                                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                        try {
                                            C20856m.m27427h(context);
                                            throw th;
                                        } catch (Exception unused2) {
                                            throw th;
                                        }
                                    }
                                    try {
                                        m20359g(classLoader);
                                    } catch (C16482a unused3) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                                f54282e = bool;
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
                        return m20358f(context, str, z10, false);
                    } catch (C16482a e11) {
                        new StringBuilder(String.valueOf(e11.getMessage()).length() + 42);
                        return 0;
                    }
                }
                C24694e c24694eM20360h = m20360h(context);
                try {
                    if (c24694eM20360h == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelM3751s = c24694eM20360h.m3751s(c24694eM20360h.m3750A(), 6);
                        int i11 = parcelM3751s.readInt();
                        parcelM3751s.recycle();
                        if (i11 >= 3) {
                            ThreadLocal threadLocal = f54287j;
                            C24693d c24693d = (C24693d) threadLocal.get();
                            if (c24693d != null && (cursor = c24693d.f84170a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) BinderC23744b.m30098j1(c24694eM20360h.m30697N3(new BinderC23744b(context), str, z10, ((Long) f54288k.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i10 = cursor3.getInt(0);
                                        if (i10 > 0) {
                                            C24693d c24693d2 = (C24693d) threadLocal.get();
                                            if (c24693d2 == null || c24693d2.f84170a != null) {
                                                z11 = false;
                                            } else {
                                                c24693d2.f84170a = cursor3;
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
                            BinderC23744b binderC23744b = new BinderC23744b(context);
                            Parcel parcelM3750A = c24694eM20360h.m3750A();
                            C2391j.m3763b(parcelM3750A, binderC23744b);
                            parcelM3750A.writeString(str);
                            parcelM3750A.writeInt(z10 ? 1 : 0);
                            Parcel parcelM3751s2 = c24694eM20360h.m3751s(parcelM3750A, 5);
                            i10 = parcelM3751s2.readInt();
                            parcelM3751s2.recycle();
                        } else {
                            BinderC23744b binderC23744b2 = new BinderC23744b(context);
                            Parcel parcelM3750A2 = c24694eM20360h.m3750A();
                            C2391j.m3763b(parcelM3750A2, binderC23744b2);
                            parcelM3750A2.writeString(str);
                            parcelM3750A2.writeInt(z10 ? 1 : 0);
                            Parcel parcelM3751s3 = c24694eM20360h.m3751s(parcelM3750A2, 3);
                            i10 = parcelM3751s3.readInt();
                            parcelM3751s3.recycle();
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
            C20856m.m27427h(context);
            throw th6;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m20357e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f54286i)) {
            return true;
        }
        boolean z10 = false;
        if (f54286i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 268435456);
            if (C19516f.f62744b.m25890b(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f54286i = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f54284g = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r14
      0x013a: PHI (r14v10 boolean) = (r14v6 boolean), (r14v14 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: f */
    public static int m20358f(Context context, String str, boolean z10, boolean z11) throws Throwable {
        Exception exc;
        Throwable th2;
        MatrixCursor matrixCursor;
        boolean z12;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z13 = true;
                Uri uriBuild = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f54288k.get()).longValue())).build();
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
                                        f54283f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f54285h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z12 = matrixCursor.getInt(columnIndex2) != 0;
                                            f54284g = z12;
                                        } else {
                                            z12 = false;
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                                C24693d c24693d = (C24693d) f54287j.get();
                                if (c24693d == null || c24693d.f84170a != null) {
                                    z13 = false;
                                } else {
                                    c24693d.f84170a = matrixCursor;
                                }
                                z14 = z12;
                                matrixCursor2 = z13 ? null : matrixCursor;
                            }
                            if (z11 && z14) {
                                throw new C16482a("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i12;
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        if (exc instanceof C16482a) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new C16482a(sb2.toString(), exc);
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
                throw new C16482a("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th8) {
                th2 = th8;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m20359g(ClassLoader classLoader) throws C16482a {
        C24695f c24695f;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                c24695f = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                c24695f = iInterfaceQueryLocalInterface instanceof C24695f ? (C24695f) iInterfaceQueryLocalInterface : new C24695f(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
            }
            f54291n = c24695f;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new C16482a("Failed to instantiate dynamite loader", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static C24694e m20360h(Context context) {
        C24694e c24694e;
        synchronized (DynamiteModule.class) {
            C24694e c24694e2 = f54290m;
            if (c24694e2 != null) {
                return c24694e2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c24694e = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c24694e = iInterfaceQueryLocalInterface instanceof C24694e ? (C24694e) iInterfaceQueryLocalInterface : new C24694e(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
                }
                if (c24694e != null) {
                    f54290m = c24694e;
                    return c24694e;
                }
            } catch (Exception e10) {
                new StringBuilder(String.valueOf(e10.getMessage()).length() + 45);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final IBinder m20361b(String str) throws C16482a {
        try {
            return (IBinder) this.f54292a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new C16482a("Failed to instantiate module class: ".concat(str), e10);
        }
    }
}
