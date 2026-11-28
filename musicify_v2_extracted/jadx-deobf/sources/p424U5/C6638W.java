package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0300X;
import p314P.C4544e;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6638W implements InterfaceC6636U {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22405a;

    /* JADX INFO: renamed from: b */
    public final a f22406b = new a();

    /* JADX INFO: renamed from: U5.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6635T> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6635T c6635t) {
            C6635T entity = c6635t;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22401a);
            statement.mo13840J(2, entity.f22402b);
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C6638W(AbstractC9504w abstractC9504w) {
        this.f22405a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6636U
    /* JADX INFO: renamed from: a */
    public final List<String> mo8992a(String id2) {
        C19981l.m26525g(id2, "id");
        return (List) C23512a.m29830j(this.f22405a, true, false, new C0300X(id2, 2));
    }

    @Override // p424U5.InterfaceC6636U
    /* JADX INFO: renamed from: b */
    public final void mo8993b(C6635T c6635t) {
        C23512a.m29830j(this.f22405a, false, true, new C4544e(this, 1, c6635t));
    }

    @Override // p424U5.InterfaceC6636U
    /* JADX INFO: renamed from: c */
    public final void mo8994c(String id2) {
        C19981l.m26525g(id2, "id");
        C23512a.m29830j(this.f22405a, false, true, new C6637V(id2, 0));
    }
}
