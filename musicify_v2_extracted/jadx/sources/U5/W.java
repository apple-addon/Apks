package U5;

import androidx.room.AbstractC2972f;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22123b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<T> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, T t9) {
            T entity = t9;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22118a);
            statement.J(2, entity.f22119b);
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public W(androidx.room.w wVar) {
        this.f22122a = wVar;
    }

    @Override // U5.U
    public final List<String> a(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return (List) p423ue.a.j(this.f22122a, true, false, new Ba.X(id2, 2));
    }

    @Override // U5.U
    public final void b(T t9) {
        p423ue.a.j(this.f22122a, false, true, new P.e(this, 1, t9));
    }

    @Override // U5.U
    public final void c(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        p423ue.a.j(this.f22122a, false, true, new V(id2, 0));
    }
}
