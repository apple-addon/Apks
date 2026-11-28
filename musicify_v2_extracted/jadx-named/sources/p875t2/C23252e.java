package p875t2;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p108F.C1228w;
import p758m2.C20563e;
import p892u5.C23421a;

/* JADX INFO: renamed from: t2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23252e {

    /* JADX INFO: renamed from: a */
    public static final C1228w<a, ProviderInfo> f77567a = new C1228w<>(2);

    /* JADX INFO: renamed from: b */
    public static final C23251d f77568b = new C23251d();

    /* JADX INFO: renamed from: t2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f77569a;

        /* JADX INFO: renamed from: b */
        public String f77570b;

        /* JADX INFO: renamed from: c */
        public List<List<byte[]>> f77571c;

        public a() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f77569a, aVar.f77569a) && Objects.equals(this.f77570b, aVar.f77570b) && Objects.equals(this.f77571c, aVar.f77571c);
        }

        public final int hashCode() {
            return Objects.hash(this.f77569a, this.f77570b, this.f77571c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23259l m29550a(Context context, List list) throws PackageManager.NameNotFoundException {
        C23421a.m29714b("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                C23253f c23253f = (C23253f) list.get(i10);
                ProviderInfo providerInfoM29551b = m29551b(context.getPackageManager(), c23253f, context.getResources());
                if (providerInfoM29551b == null) {
                    return new C23259l();
                }
                arrayList.add(m29552c(context, c23253f, providerInfoM29551b.authority));
            }
            return new C23259l(arrayList);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: b */
    public static ProviderInfo m29551b(PackageManager packageManager, C23253f c23253f, Resources resources) throws PackageManager.NameNotFoundException {
        C23421a.m29714b("FontProvider.getProvider");
        try {
            List<List<byte[]>> listM27110b = c23253f.f77575d;
            String str = c23253f.f77572a;
            String str2 = c23253f.f77573b;
            if (listM27110b == null) {
                listM27110b = C20563e.m27110b(resources, 0);
            }
            a aVar = new a();
            aVar.f77569a = str;
            aVar.f77570b = str2;
            aVar.f77571c = listM27110b;
            C1228w<a, ProviderInfo> c1228w = f77567a;
            ProviderInfo providerInfoM2135c = c1228w.m2135c(aVar);
            if (providerInfoM2135c != null) {
                Trace.endSection();
                return providerInfoM2135c;
            }
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            C23251d c23251d = f77568b;
            Collections.sort(arrayList, c23251d);
            for (int i10 = 0; i10 < listM27110b.size(); i10++) {
                ArrayList arrayList2 = new ArrayList(listM27110b.get(i10));
                Collections.sort(arrayList2, c23251d);
                if (arrayList.size() == arrayList2.size()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayList.size()) {
                            c1228w.m2136d(aVar, providerInfoResolveContentProvider);
                            Trace.endSection();
                            return providerInfoResolveContentProvider;
                        }
                        if (!Arrays.equals((byte[]) arrayList.get(i11), (byte[]) arrayList2.get(i11))) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            Trace.endSection();
            return null;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static C23260m[] m29552c(Context context, C23253f c23253f, String str) {
        ContentProviderClient contentProviderClient;
        ContentProviderClient contentProviderClient2;
        C23421a.m29714b("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority(str).appendPath("file").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            Cursor cursorQuery = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                C23421a.m29714b("ContentQueryWrapper.query");
                try {
                    try {
                        String[] strArr2 = {c23253f.f77574c};
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            try {
                                cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                            } catch (RemoteException unused) {
                            }
                        }
                        Trace.endSection();
                        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                            contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                        } else {
                            int columnIndex = cursorQuery.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorQuery.getColumnIndex("_id");
                            int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                            int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                            int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                            while (cursorQuery.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                                arrayList2.add(new C23260m(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : C13449BR.sidePadding, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i10));
                                contentProviderClientAcquireUnstableContentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                            }
                            contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                            arrayList = arrayList2;
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (contentProviderClient2 != null) {
                            contentProviderClient2.close();
                        }
                        C23260m[] c23260mArr = (C23260m[]) arrayList.toArray(new C23260m[0]);
                        Trace.endSection();
                        return c23260mArr;
                    } catch (Throwable th2) {
                        th = th2;
                        contentProviderClient = context;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (contentProviderClient != 0) {
                            contentProviderClient.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            }
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }
}
