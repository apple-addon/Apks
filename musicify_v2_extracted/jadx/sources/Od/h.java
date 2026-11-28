package Od;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.X;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements m.a, b0, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f15023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15024b;

    public /* synthetic */ h(Object obj, Object obj2) {
        this.f15023a = obj;
        this.f15024b = obj2;
    }

    @Override // Od.m.a
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        m mVar = (m) this.f15023a;
        e eVar = mVar.f15041d;
        int iC = eVar.c();
        Hd.l lVar = (Hd.l) this.f15024b;
        ArrayList arrayListL = mVar.l(sQLiteDatabase, lVar, iC);
        for (Ed.e eVar2 : Ed.e.values()) {
            if (eVar2 != lVar.f6275c) {
                int iC2 = eVar.c() - arrayListL.size();
                if (iC2 <= 0) {
                    break;
                }
                arrayListL.addAll(mVar.l(sQLiteDatabase, lVar.e(eVar2), iC2));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < arrayListL.size(); i10++) {
            sb2.append(((f) arrayListL.get(i10)).b());
            if (i10 < arrayListL.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j10 = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j10));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j10), hashSet);
                }
                hashSet.add(new m.b(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListL.listIterator();
        while (listIterator.hasNext()) {
            f fVar = (f) listIterator.next();
            if (map.containsKey(Long.valueOf(fVar.b()))) {
                Hd.j.a aVarM = fVar.a().m();
                for (m.b bVar : (Set) map.get(Long.valueOf(fVar.b()))) {
                    aVarM.a(bVar.f15043a, bVar.f15044b);
                }
                listIterator.set(new b(fVar.b(), fVar.c(), aVarM.b()));
            }
        }
        return arrayListL;
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b bVar) {
        ((Pg.a.InterfaceC0161a) this.f15023a).d(bVar);
        ((Pg.a.InterfaceC0161a) this.f15024b).d(bVar);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        EmojiKeyboardEpoxyController.populateModel$lambda$6$lambda$5$lambda$4((Emoji) this.f15023a, (EmojiKeyboardEpoxyController) this.f15024b, (X) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
