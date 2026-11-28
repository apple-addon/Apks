package U5;

import O.C1740b0;
import androidx.room.AbstractC2972f;
import java.util.List;

/* JADX INFO: renamed from: U5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2443q implements InterfaceC2440n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22154b = new a();

    /* JADX INFO: renamed from: U5.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<C2439m> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, C2439m c2439m) {
            C2439m entity = c2439m;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22145a);
            statement.y(2, entity.f22146b);
            statement.y(3, entity.f22147c);
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }
    }

    public C2443q(androidx.room.w wVar) {
        this.f22153a = wVar;
    }

    @Override // U5.InterfaceC2440n
    public final C2439m a(int i10, String workSpecId) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        return (C2439m) p423ue.a.j(this.f22153a, true, false, new C2441o(i10, 0, workSpecId));
    }

    @Override // U5.InterfaceC2440n
    public final void c(C2439m c2439m) {
        p423ue.a.j(this.f22153a, false, true, new C1740b0(this, 1, c2439m));
    }

    @Override // U5.InterfaceC2440n
    public final List<String> d() {
        return (List) p423ue.a.j(this.f22153a, true, false, new Fj.o(3));
    }

    @Override // U5.InterfaceC2440n
    public final void e(String workSpecId) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        p423ue.a.j(this.f22153a, false, true, new C2442p(workSpecId, 0));
    }
}
