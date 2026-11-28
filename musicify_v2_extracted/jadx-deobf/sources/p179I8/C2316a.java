package p179I8;

import android.database.Cursor;
import android.util.Base64;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.download.p585v3.repair.AssetSanitizerException;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p163Hd.AbstractC1958u;
import p163Hd.C1949l;
import p195J3.InterfaceC2489b;
import p307Od.C4482m;
import p370Rd.C5112a;
import p773n4.C20742g;
import p910v5.AbstractC23659p;

/* JADX INFO: renamed from: I8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2316a implements InterfaceC0873e, C0549w.a, C4482m.a, C20742g.a, AbstractC23659p.e {
    /* JADX INFO: renamed from: a */
    public static String m3648a(StringBuilder sb2, boolean z10, char c10) {
        sb2.append(z10);
        sb2.append(c10);
        return sb2.toString();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l it = (AbstractC10525l) obj;
        C19981l.m26525g(it, "it");
        C2318c c2318cM3649a = CallableC2317b.a.m3649a(it);
        if (c2318cM3649a.f7461f.isEmpty()) {
            return;
        }
        FirebaseCrashlytics.getInstance().recordException(new AssetSanitizerException("AuditTool totalDownloadedItems: " + c2318cM3649a.f7456a + " numOfMissingAssets: " + c2318cM3649a.f7457b + " numOfCorruptAssets: " + c2318cM3649a.f7458c + " numOfInvalidAssetSize " + c2318cM3649a.f7460e));
    }

    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            C1949l.a aVarM3265a = AbstractC1958u.m3265a();
            aVarM3265a.m3258b(cursor.getString(1));
            aVarM3265a.f6332c = C5112a.m7409b(cursor.getInt(2));
            String string = cursor.getString(3);
            aVarM3265a.f6331b = string == null ? null : Base64.decode(string, 0);
            arrayList.add(aVarM3265a.m3257a());
        }
        return arrayList;
    }

    @Override // p910v5.AbstractC23659p.e
    /* JADX INFO: renamed from: e */
    public void mo136e(AbstractC23659p.d dVar, AbstractC23659p abstractC23659p) {
        dVar.m30035g(abstractC23659p);
    }

    @Override // p773n4.C20742g.a
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
