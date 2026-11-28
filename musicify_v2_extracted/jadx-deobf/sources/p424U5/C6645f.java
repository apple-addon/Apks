package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p389Sb.C5992Y2;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6645f implements InterfaceC6641b {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22419a;

    /* JADX INFO: renamed from: b */
    public final a f22420b = new a();

    /* JADX INFO: renamed from: U5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6640a> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6640a c6640a) {
            C6640a entity = c6640a;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22411a);
            statement.mo13840J(2, entity.f22412b);
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public C6645f(AbstractC9504w abstractC9504w) {
        this.f22419a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6641b
    /* JADX INFO: renamed from: a */
    public final List<String> mo9006a(String id2) {
        C19981l.m26525g(id2, "id");
        return (List) C23512a.m29830j(this.f22419a, true, false, new C6643d(id2, 0));
    }

    @Override // p424U5.InterfaceC6641b
    /* JADX INFO: renamed from: b */
    public final boolean mo9007b(String id2) {
        C19981l.m26525g(id2, "id");
        return ((Boolean) C23512a.m29830j(this.f22419a, true, false, new C6644e(id2, 0))).booleanValue();
    }

    @Override // p424U5.InterfaceC6641b
    /* JADX INFO: renamed from: c */
    public final void mo9008c(C6640a c6640a) {
        C23512a.m29830j(this.f22419a, false, true, new C5992Y2(this, 1, c6640a));
    }

    @Override // p424U5.InterfaceC6641b
    /* JADX INFO: renamed from: d */
    public final boolean mo9009d(String id2) {
        C19981l.m26525g(id2, "id");
        return ((Boolean) C23512a.m29830j(this.f22419a, true, false, new C6642c(id2, 0))).booleanValue();
    }
}
