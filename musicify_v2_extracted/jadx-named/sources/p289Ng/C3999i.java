package p289Ng;

import android.content.Context;
import android.content.SharedPreferences;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ng.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3999i {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f13617a;

    public C3999i(Context context, String str) {
        this.f13617a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6075a() {
        try {
            long j10 = this.f13617a.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f13617a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f13617a.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f13617a.edit().putStringSet(key, hashSet).putLong("fire-count", j10 - 1).commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m6076b() {
        try {
            SharedPreferences.Editor editorEdit = this.f13617a.edit();
            int i10 = 0;
            for (Map.Entry<String, ?> entry : this.f13617a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM6078d = m6078d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM6078d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM6078d);
                        i10++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i10 == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i10);
            }
            editorEdit.commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized ArrayList m6077c() {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f13617a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m6078d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C3991a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f13617a.edit().putLong("fire-global", jCurrentTimeMillis).commit();
            }
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m6078d(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized String m6079e(String str) {
        for (Map.Entry<String, ?> entry : this.f13617a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m6080f(String str) {
        try {
            String strM6079e = m6079e(str);
            if (strM6079e == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f13617a.getStringSet(strM6079e, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f13617a.edit().remove(strM6079e).commit();
            } else {
                this.f13617a.edit().putStringSet(strM6079e, hashSet).commit();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m6081g(long j10) {
        if (!this.f13617a.contains("fire-global")) {
            this.f13617a.edit().putLong("fire-global", j10).commit();
            return true;
        }
        long j11 = this.f13617a.getLong("fire-global", -1L);
        synchronized (this) {
            if (m6078d(j11).equals(m6078d(j10))) {
                return false;
            }
            this.f13617a.edit().putLong("fire-global", j10).commit();
            return true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m6082h(long j10, String str) {
        String strM6078d = m6078d(j10);
        if (this.f13617a.getString("last-used-date", "").equals(strM6078d)) {
            String strM6079e = m6079e(strM6078d);
            if (strM6079e == null) {
                return;
            }
            if (strM6079e.equals(str)) {
                return;
            }
            m6083i(str, strM6078d);
            return;
        }
        long j11 = this.f13617a.getLong("fire-count", 0L);
        if (j11 + 1 == 30) {
            m6075a();
            j11 = this.f13617a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f13617a.getStringSet(str, new HashSet()));
        hashSet.add(strM6078d);
        this.f13617a.edit().putStringSet(str, hashSet).putLong("fire-count", j11 + 1).putString("last-used-date", strM6078d).commit();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m6083i(String str, String str2) {
        m6080f(str2);
        HashSet hashSet = new HashSet(this.f13617a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f13617a.edit().putStringSet(str, hashSet).commit();
    }
}
