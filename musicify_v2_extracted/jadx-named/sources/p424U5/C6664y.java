package p424U5;

import androidx.room.AbstractC9487f;
import androidx.room.AbstractC9504w;
import androidx.work.C9553b;
import kotlin.jvm.internal.C19981l;
import p212K.C3059w0;
import p388Sa.C5767D;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;

/* JADX INFO: renamed from: U5.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6664y implements InterfaceC6662w {

    /* JADX INFO: renamed from: a */
    public final AbstractC9504w f22449a;

    /* JADX INFO: renamed from: b */
    public final a f22450b = new a();

    /* JADX INFO: renamed from: U5.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9487f<C6661v> {
        @Override // androidx.room.AbstractC9487f
        public final void bind(InterfaceC21052c statement, C6661v c6661v) {
            C6661v entity = c6661v;
            C19981l.m26525g(statement, "statement");
            C19981l.m26525g(entity, "entity");
            statement.mo13840J(1, entity.f22444a);
            C9553b c9553b = C9553b.f34583b;
            statement.mo13837A(2, C9553b.b.m13932c(entity.f22445b));
        }

        @Override // androidx.room.AbstractC9487f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    public C6664y(AbstractC9504w abstractC9504w) {
        this.f22449a = abstractC9504w;
    }

    @Override // p424U5.InterfaceC6662w
    /* JADX INFO: renamed from: a */
    public final void mo9019a(String workSpecId) {
        C19981l.m26525g(workSpecId, "workSpecId");
        C23512a.m29830j(this.f22449a, false, true, new C3059w0(workSpecId, 1));
    }

    @Override // p424U5.InterfaceC6662w
    /* JADX INFO: renamed from: b */
    public final void mo9020b() {
        C23512a.m29830j(this.f22449a, false, true, new C5767D(1));
    }

    @Override // p424U5.InterfaceC6662w
    /* JADX INFO: renamed from: c */
    public final void mo9021c(C6661v c6661v) {
        C23512a.m29830j(this.f22449a, false, true, new C6663x(this, 0, c6661v));
    }
}
