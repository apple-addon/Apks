package p307Od;

import android.database.Cursor;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import java.util.ArrayList;
import java.util.HashMap;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p101Ed.C1061c;
import p137G7.C1573a;
import p163Hd.C1947j;
import p163Hd.C1949l;
import p163Hd.C1952o;
import p360R3.C4994q;
import p360R3.C4997t;
import p360R3.InterfaceC5003z;

/* JADX INFO: renamed from: Od.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4480k implements C4482m.a, InterfaceC0540o, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15219a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15220b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15221c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15222d;

    public /* synthetic */ C4480k(Object obj, Object obj2, Object obj3, int i10) {
        this.f15219a = i10;
        this.f15220b = obj;
        this.f15221c = obj2;
        this.f15222d = obj3;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        Object obj2 = this.f15222d;
        Object obj3 = this.f15221c;
        Object obj4 = this.f15220b;
        switch (this.f15219a) {
            case 1:
                InterfaceC5003z.a aVar = (InterfaceC5003z.a) obj4;
                ((InterfaceC5003z) obj).mo3903m(aVar.f17055a, aVar.f17056b, (C4994q) obj3, (C4997t) obj2);
                break;
            default:
                int i10 = StoreBaseActivity.f41152n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj4;
                storeBaseActivity.getClass();
                ((C1573a) obj3).getClass();
                storeBaseActivity.m15652r0((String) obj2, true, null);
                break;
        }
    }

    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        C4482m c4482m = (C4482m) this.f15220b;
        c4482m.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            C1947j.a aVar = new C1947j.a();
            aVar.f6317f = new HashMap();
            String string = cursor.getString(1);
            if (string == null) {
                throw new NullPointerException("Null transportName");
            }
            aVar.f6312a = string;
            aVar.f6315d = Long.valueOf(cursor.getLong(2));
            aVar.f6316e = Long.valueOf(cursor.getLong(3));
            if (z10) {
                String string2 = cursor.getString(4);
                aVar.f6314c = new C1952o(string2 == null ? C4482m.f15226f : new C1061c(string2), cursor.getBlob(5));
            } else {
                String string3 = cursor.getString(4);
                C1061c c1061c = string3 == null ? C4482m.f15226f : new C1061c(string3);
                Cursor cursorQuery = c4482m.m6820i().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num");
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
                    aVar.f6314c = new C1952o(c1061c, bArr);
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!cursor.isNull(6)) {
                aVar.f6313b = Integer.valueOf(cursor.getInt(6));
            }
            if (!cursor.isNull(8)) {
                aVar.f6318g = Integer.valueOf(cursor.getInt(8));
            }
            if (!cursor.isNull(9)) {
                aVar.f6319h = cursor.getString(9);
            }
            if (!cursor.isNull(10)) {
                aVar.f6320i = cursor.getBlob(10);
            }
            if (!cursor.isNull(11)) {
                aVar.f6321j = cursor.getBlob(11);
            }
            ((ArrayList) this.f15221c).add(new C4471b(j10, (C1949l) this.f15222d, aVar.m3248b()));
        }
        return null;
    }
}
