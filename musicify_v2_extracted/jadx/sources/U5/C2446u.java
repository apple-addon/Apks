package U5;

import I.C1275y0;
import androidx.room.AbstractC2972f;
import java.util.List;

/* JADX INFO: renamed from: U5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2446u implements InterfaceC2445t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22160b = new a();

    /* JADX INFO: renamed from: U5.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<C2444s> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, C2444s c2444s) {
            C2444s entity = c2444s;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22157a);
            statement.J(2, entity.f22158b);
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C2446u(androidx.room.w wVar) {
        this.f22159a = wVar;
    }

    @Override // U5.InterfaceC2445t
    public final void a(C2444s c2444s) {
        p423ue.a.j(this.f22159a, false, true, new C1275y0(this, 1, c2444s));
    }

    @Override // U5.InterfaceC2445t
    public final List<String> b(String workSpecId) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        return (List) p423ue.a.j(this.f22159a, true, false, new D0.g(workSpecId, 1));
    }
}
