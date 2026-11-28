package U5;

import Sb.C2186e5;
import androidx.room.AbstractC2972f;

/* JADX INFO: renamed from: U5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2436j implements InterfaceC2434h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f22143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22144b = new a();

    /* JADX INFO: renamed from: U5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2972f<C2433g> {
        @Override // androidx.room.AbstractC2972f
        public final void bind(p295o5.c statement, C2433g c2433g) {
            C2433g entity = c2433g;
            kotlin.jvm.internal.l.g(statement, "statement");
            kotlin.jvm.internal.l.g(entity, "entity");
            statement.J(1, entity.f22138a);
            statement.y(2, entity.f22139b.longValue());
        }

        @Override // androidx.room.AbstractC2972f
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public C2436j(androidx.room.w wVar) {
        this.f22143a = wVar;
    }

    @Override // U5.InterfaceC2434h
    public final void a(C2433g c2433g) {
        p423ue.a.j(this.f22143a, false, true, new C2435i(this, 0, c2433g));
    }

    @Override // U5.InterfaceC2434h
    public final Long b(String str) {
        return (Long) p423ue.a.j(this.f22143a, true, false, new C2186e5(str, 1));
    }
}
