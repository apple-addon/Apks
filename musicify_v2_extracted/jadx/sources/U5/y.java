package U5;

import K.C1566w0;
import androidx.room.AbstractC2972f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC2448w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22167b = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<C2447v> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, C2447v c2447v) {
            C2447v entity = c2447v;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22161a);
            androidx.work.b bVar = androidx.work.b.f34062b;
            statement.A(2, androidx.work.b.C0407b.c(entity.f22162b));
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    public y(androidx.room.w wVar) {
        this.f22166a = wVar;
    }

    @Override // U5.InterfaceC2448w
    public final void a(String workSpecId) {
        kotlin.jvm.internal.l.g(workSpecId, "workSpecId");
        p423ue.a.j(this.f22166a, false, true, new C1566w0(workSpecId, 1));
    }

    @Override // U5.InterfaceC2448w
    public final void b() {
        p423ue.a.j(this.f22166a, false, true, new Sa.D(1));
    }

    @Override // U5.InterfaceC2448w
    public final void c(C2447v c2447v) {
        p423ue.a.j(this.f22166a, false, true, new C2449x(this, 0, c2447v));
    }
}
