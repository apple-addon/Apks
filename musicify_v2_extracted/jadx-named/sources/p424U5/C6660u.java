package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p066D0.C0737g;
import p170I.C2165y0;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6660u implements InterfaceC6659t {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22442a;

    /* JADX INFO: renamed from: b */
    public final a f22443b = new a();

    /* JADX INFO: renamed from: U5.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6658s> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6658s c6658s) {
            C6658s entity = c6658s;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22440a);
            statement.mo13840J(2, entity.f22441b);
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C6660u(AbstractC9504w abstractC9504w) {
        this.f22442a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6659t
    /* JADX INFO: renamed from: a */
    public final void mo9017a(C6658s c6658s) {
        C23512a.m29830j(this.f22442a, false, true, new C2165y0(this, 1, c6658s));
    }

    @Override // p424U5.InterfaceC6659t
    /* JADX INFO: renamed from: b */
    public final List<String> mo9018b(String workSpecId) {
        C19981l.m26525g(workSpecId, "workSpecId");
        return (List) C23512a.m29830j(this.f22442a, true, false, new C0737g(workSpecId, 1));
    }
}
