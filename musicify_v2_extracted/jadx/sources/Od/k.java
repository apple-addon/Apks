package Od;

import C3.InterfaceC0997o;
import R3.C1867q;
import R3.C1869t;
import R3.z;
import android.database.Cursor;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements m.a, InterfaceC0997o, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15033d;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, int i10) {
        this.f15030a = i10;
        this.f15031b = obj;
        this.f15032c = obj2;
        this.f15033d = obj3;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        Object obj2 = this.f15033d;
        Object obj3 = this.f15032c;
        Object obj4 = this.f15031b;
        switch (this.f15030a) {
            case 1:
                z.a aVar = (z.a) obj4;
                ((z) obj).m(aVar.f16842a, aVar.f16843b, (C1867q) obj3, (C1869t) obj2);
                break;
            default:
                int i10 = StoreBaseActivity.f39972n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj4;
                storeBaseActivity.getClass();
                ((G7.a) obj3).getClass();
                storeBaseActivity.r0((String) obj2, true, null);
                break;
        }
    }

    @Override // Od.m.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        m mVar = (m) this.f15031b;
        mVar.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            Hd.j.a aVar = new Hd.j.a();
            aVar.f6263f = new HashMap();
            String string = cursor.getString(1);
            if (string == null) {
                throw new NullPointerException("Null transportName");
            }
            aVar.f6258a = string;
            aVar.f6261d = Long.valueOf(cursor.getLong(2));
            aVar.f6262e = Long.valueOf(cursor.getLong(3));
            if (z10) {
                String string2 = cursor.getString(4);
                aVar.f6260c = new Hd.o(string2 == null ? m.f15037f : new Ed.c(string2), cursor.getBlob(5));
            } else {
                String string3 = cursor.getString(4);
                Ed.c cVar = string3 == null ? m.f15037f : new Ed.c(string3);
                Cursor cursorQuery = mVar.i().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num");
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = 0;
                    while (cursorQuery.moveToNext()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        arrayList.add(blob);
                        length += blob.length;
                    }
                    byte[] bArr = new byte[length];
                    int length2 = 0;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        byte[] bArr2 = (byte[]) arrayList.get(i10);
                        System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                        length2 += bArr2.length;
                    }
                    cursorQuery.close();
                    aVar.f6260c = new Hd.o(cVar, bArr);
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!cursor.isNull(6)) {
                aVar.f6259b = Integer.valueOf(cursor.getInt(6));
            }
            if (!cursor.isNull(8)) {
                aVar.f6264g = Integer.valueOf(cursor.getInt(8));
            }
            if (!cursor.isNull(9)) {
                aVar.f6265h = cursor.getString(9);
            }
            if (!cursor.isNull(10)) {
                aVar.f6266i = cursor.getBlob(10);
            }
            if (!cursor.isNull(11)) {
                aVar.f6267j = cursor.getBlob(11);
            }
            ((ArrayList) this.f15032c).add(new b(j10, (Hd.l) this.f15033d, aVar.b()));
        }
        return null;
    }
}
