package I8;

import C3.C1004w;
import Dh.e;
import Hd.u;
import J3.InterfaceC1328b;
import Od.m;
import android.database.Cursor;
import android.util.Base64;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.download.v3.repair.AssetSanitizerException;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import p274n4.g;
import p433v5.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements e, C1004w.a, m.a, g.a, p.e {
    public static String a(StringBuilder sb2, boolean z10, char c10) {
        sb2.append(z10);
        sb2.append(c10);
        return sb2.toString();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        l it = (l) obj;
        kotlin.jvm.internal.l.g(it, "it");
        c cVarA = b.a.a(it);
        if (cVarA.f7384f.isEmpty()) {
            return;
        }
        FirebaseCrashlytics.getInstance().recordException(new AssetSanitizerException("AuditTool totalDownloadedItems: " + cVarA.f7379a + " numOfMissingAssets: " + cVarA.f7380b + " numOfCorruptAssets: " + cVarA.f7381c + " numOfInvalidAssetSize " + cVarA.f7383e));
    }

    @Override // Od.m.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            Hd.l.a aVarA = u.a();
            aVarA.b(cursor.getString(1));
            aVarA.f6278c = Rd.a.b(cursor.getInt(2));
            String string = cursor.getString(3);
            aVarA.f6277b = string == null ? null : Base64.decode(string, 0);
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    @Override // v5.p.e
    public void e(p.d dVar, p pVar) {
        dVar.g(pVar);
    }

    @Override // n4.g.a
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
