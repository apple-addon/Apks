package p307Od;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10601X;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;
import p101Ed.EnumC1063e;
import p163Hd.C1947j;
import p163Hd.C1949l;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: Od.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4477h implements C4482m.a, InterfaceC10411b0, InterfaceC4661a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f15212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15213b;

    public /* synthetic */ C4477h(Object obj, Object obj2) {
        this.f15212a = obj;
        this.f15213b = obj2;
    }

    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C4482m c4482m = (C4482m) this.f15212a;
        AbstractC4474e abstractC4474e = c4482m.f15230d;
        int iMo6798c = abstractC4474e.mo6798c();
        C1949l c1949l = (C1949l) this.f15213b;
        ArrayList arrayListM6822l = c4482m.m6822l(sQLiteDatabase, c1949l, iMo6798c);
        for (EnumC1063e enumC1063e : EnumC1063e.values()) {
            if (enumC1063e != c1949l.f6329c) {
                int iMo6798c2 = abstractC4474e.mo6798c() - arrayListM6822l.size();
                if (iMo6798c2 <= 0) {
                    break;
                }
                arrayListM6822l.addAll(c4482m.m6822l(sQLiteDatabase, c1949l.m3266e(enumC1063e), iMo6798c2));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < arrayListM6822l.size(); i10++) {
            sb2.append(((AbstractC4475f) arrayListM6822l.get(i10)).mo6802b());
            if (i10 < arrayListM6822l.size() - 1) {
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
                hashSet.add(new C4482m.b(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th2) {
                cursorQuery.close();
                throw th2;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListM6822l.listIterator();
        while (listIterator.hasNext()) {
            AbstractC4475f abstractC4475f = (AbstractC4475f) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC4475f.mo6802b()))) {
                C1947j.a aVarM3262m = abstractC4475f.mo6801a().m3262m();
                for (C4482m.b bVar : (Set) map.get(Long.valueOf(abstractC4475f.mo6802b()))) {
                    aVarM3262m.m3263a(bVar.f15232a, bVar.f15233b);
                }
                listIterator.set(new C4471b(abstractC4475f.mo6802b(), abstractC4475f.mo6803c(), aVarM3262m.m3248b()));
            }
        }
        return arrayListM6822l;
    }

    @Override // p331Pg.InterfaceC4661a.a
    /* JADX INFO: renamed from: d */
    public void mo2679d(InterfaceC4662b interfaceC4662b) {
        ((InterfaceC4661a.a) this.f15212a).mo2679d(interfaceC4662b);
        ((InterfaceC4661a.a) this.f15213b).mo2679d(interfaceC4662b);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        EmojiKeyboardEpoxyController.populateModel$lambda$6$lambda$5$lambda$4((Emoji) this.f15212a, (EmojiKeyboardEpoxyController) this.f15213b, (C10601X) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
