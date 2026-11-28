package p197j5;

import Gj.s;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import java.util.AbstractSet;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractSet f60196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f60197c;

    public f() {
        throw null;
    }

    public f(AbstractSet columns, Set set) {
        l.g(columns, "columns");
        this.f60195a = EmojiClass.FTS_TABLE_NAME;
        this.f60196b = columns;
        this.f60197c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (l.c(this.f60195a, fVar.f60195a) && l.c(this.f60196b, fVar.f60196b)) {
            return l.c(this.f60197c, fVar.f60197c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f60197c.hashCode() + ((this.f60196b.hashCode() + (this.f60195a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return s.m("\n            |FtsTableInfo {\n            |   name = '" + this.f60195a + "',\n            |   columns = {" + m.b(v.D0(this.f60196b)) + "\n            |   options = {" + m.b(v.D0(this.f60197c)) + "\n            |}\n        ");
    }
}
