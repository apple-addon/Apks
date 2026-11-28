package U5;

import Sb.Y2;
import androidx.room.AbstractC2972f;
import java.util.List;

/* JADX INFO: renamed from: U5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2432f implements InterfaceC2428b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22137b = new a();

    /* JADX INFO: renamed from: U5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<C2427a> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, C2427a c2427a) {
            C2427a entity = c2427a;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22128a);
            statement.J(2, entity.f22129b);
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public C2432f(androidx.room.w wVar) {
        this.f22136a = wVar;
    }

    @Override // U5.InterfaceC2428b
    public final List<String> a(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return (List) p423ue.a.j(this.f22136a, true, false, new C2430d(id2, 0));
    }

    @Override // U5.InterfaceC2428b
    public final boolean b(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Boolean) p423ue.a.j(this.f22136a, true, false, new C2431e(id2, 0))).booleanValue();
    }

    @Override // U5.InterfaceC2428b
    public final void c(C2427a c2427a) {
        p423ue.a.j(this.f22136a, false, true, new Y2(this, 1, c2427a));
    }

    @Override // U5.InterfaceC2428b
    public final boolean d(String id2) {
        kotlin.jvm.internal.l.g(id2, "id");
        return ((Boolean) p423ue.a.j(this.f22136a, true, false, new C2429c(id2, 0))).booleanValue();
    }
}
