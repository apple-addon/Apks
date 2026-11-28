package p707j5;

import bi.C10083v;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import java.util.AbstractSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;

/* JADX INFO: renamed from: j5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19307f {

    /* JADX INFO: renamed from: a */
    public final String f61766a;

    /* JADX INFO: renamed from: b */
    public final AbstractSet f61767b;

    /* JADX INFO: renamed from: c */
    public final Set<String> f61768c;

    public C19307f() {
        throw null;
    }

    public C19307f(AbstractSet columns, Set set) {
        C19981l.m26525g(columns, "columns");
        this.f61766a = EmojiClass.FTS_TABLE_NAME;
        this.f61767b = columns;
        this.f61768c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19307f)) {
            return false;
        }
        C19307f c19307f = (C19307f) obj;
        if (C19981l.m26521c(this.f61766a, c19307f.f61766a) && C19981l.m26521c(this.f61767b, c19307f.f61767b)) {
            return C19981l.m26521c(this.f61768c, c19307f.f61768c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61768c.hashCode() + ((this.f61767b.hashCode() + (this.f61766a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C1728s.m2963m("\n            |FtsTableInfo {\n            |   name = '" + this.f61766a + "',\n            |   columns = {" + C19314m.m25643b(C10083v.m14417D0(this.f61767b)) + "\n            |   options = {" + C19314m.m25643b(C10083v.m14417D0(this.f61768c)) + "\n            |}\n        ");
    }
}
