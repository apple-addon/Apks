package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1466o;
import p293O.C4198b0;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6656q implements InterfaceC6653n {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22436a;

    /* JADX INFO: renamed from: b */
    public final a f22437b = new a();

    /* JADX INFO: renamed from: U5.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6652m> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6652m c6652m) {
            C6652m entity = c6652m;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22428a);
            statement.mo13848y(2, entity.f22429b);
            statement.mo13848y(3, entity.f22430c);
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }
    }

    public C6656q(AbstractC9504w abstractC9504w) {
        this.f22436a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6653n
    /* JADX INFO: renamed from: a */
    public final C6652m mo9012a(int i10, String workSpecId) {
        C19981l.m26525g(workSpecId, "workSpecId");
        return (C6652m) C23512a.m29830j(this.f22436a, true, false, new C6654o(i10, 0, workSpecId));
    }

    @Override // p424U5.InterfaceC6653n
    /* JADX INFO: renamed from: c */
    public final void mo9014c(C6652m c6652m) {
        C23512a.m29830j(this.f22436a, false, true, new C4198b0(this, 1, c6652m));
    }

    @Override // p424U5.InterfaceC6653n
    /* JADX INFO: renamed from: d */
    public final List<String> mo9015d() {
        return (List) C23512a.m29830j(this.f22436a, true, false, new C1466o(3));
    }

    @Override // p424U5.InterfaceC6653n
    /* JADX INFO: renamed from: e */
    public final void mo9016e(String workSpecId) {
        C19981l.m26525g(workSpecId, "workSpecId");
        C23512a.m29830j(this.f22436a, false, true, new C6655p(workSpecId, 0));
    }
}
