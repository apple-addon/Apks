package p299o9;

import Ck.W;
import K.D;
import Q7.j;
import androidx.room.AbstractC2971e;
import androidx.room.AbstractC2972f;
import androidx.room.w;
import com.apple.android.music.data.emoji.db.dao.d;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p299o9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f67100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f67101b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f67102c = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<f> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, f fVar) {
            f entity = fVar;
            l.g(statement, "statement");
            l.g(entity, "entity");
            statement.J(1, entity.f67106a);
            statement.J(2, entity.f67107b);
            statement.y(3, entity.f67108c);
            statement.y(4, entity.f67109d);
            statement.y(5, entity.f67110e);
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `CachedAudioAnalysis` (`id`,`json_value`,`source`,`timestamp`,`hasFades`) VALUES (?,?,?,?,?)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2971e<f> {
        @Override // androidx.room.AbstractC2971e
        public final void bind(p295o5.c statement, f fVar) {
            f entity = fVar;
            l.g(statement, "statement");
            l.g(entity, "entity");
            statement.J(1, entity.f67106a);
        }

        @Override // androidx.room.AbstractC2971e
        public final String createQuery() {
            return "DELETE FROM `CachedAudioAnalysis` WHERE `id` = ?";
        }
    }

    public c(w wVar) {
        this.f67100a = wVar;
    }

    @Override // p299o9.a
    public final void a(f... fVarArr) {
        p423ue.a.j(this.f67100a, false, true, new p299o9.b(this, 0, fVarArr));
    }

    @Override // p299o9.a
    public final List<String> b() {
        return (List) p423ue.a.j(this.f67100a, true, false, new d(3));
    }

    @Override // p299o9.a
    public final void c(f fVar) {
        p423ue.a.j(this.f67100a, false, true, new j(this, 4, fVar));
    }

    @Override // p299o9.a
    public final void clear() {
        p423ue.a.j(this.f67100a, false, true, new D(7));
    }

    @Override // p299o9.a
    public final f d(String id2) {
        l.g(id2, "id");
        return (f) p423ue.a.j(this.f67100a, true, false, new W(id2, 6));
    }
}
